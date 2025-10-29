#include <ESP8266WiFi.h>
#include <FirebaseESP8266.h>

const char* WIFI_SSID = "GroguGalaxy";
const char* WIFI_PASSWORD = "";

const char* FIREBASE_HOST = "rtdb.firebaseio.com/";  
const char* FIREBASE_AUTH = "";

const char* COMPONENT_PATH = "/Ph4PSm431MlP";
const char* COMPONENT_PAIRING_PATH = "/Ph4PSm431MlP/pairing";
const char* COMPONENT_STATUS_PATH = "/Ph4PSm431MlP/status";

const int COMPONENT_PIN = D1;
const int PUSH_BUTTON_PIN = D2;
const int LED_INDICATOR_PIN = D3;

FirebaseConfig firebaseConfig;
FirebaseAuth firebaseAuth;
FirebaseData firebaseData;

String currentStatus = "OFF";
int currentpushButtonState = HIGH;
int lastPushButtonState = HIGH;

void serialConnection() {
  Serial.begin(115200);

  while (!Serial) {
    delay(10);
  }

  Serial.println();
  Serial.println("Serial communication stablished.");
}

void wifiConnection() {
  WiFi.begin(WIFI_SSID, WIFI_PASSWORD);

  while (WiFi.status() != WL_CONNECTED) {
    Serial.print(".");
    delay(250);
  }

  Serial.println();
  Serial.println("Wifi connection stablished.");
}

void firebaseConnection() {
  firebaseConfig.host = FIREBASE_HOST;
  firebaseConfig.signer.tokens.legacy_token = FIREBASE_AUTH;
  
  Firebase.begin(&firebaseConfig, &firebaseAuth);
  Firebase.reconnectWiFi(true);
  
  Serial.println("Firebase connection stablished");

  if (Firebase.get(firebaseData, COMPONENT_PATH)) {
    Serial.println("Component exists.");
  } else {
    Serial.println("Component isn't exist.");

    FirebaseJson json;
    json.set("pairing", "DISABLE");
    json.set("status", "OFF");
    json.set("type", "SWITCH");

    Firebase.setJSON(firebaseData, COMPONENT_PATH, json);
    Serial.println("Component created.");
  }

  Firebase.beginStream(firebaseData, COMPONENT_STATUS_PATH);
}

void processStatus() {
  if (currentStatus == "OFF") {
    digitalWrite(COMPONENT_PIN, LOW);
  } else if (currentStatus == "ON") {
    digitalWrite(COMPONENT_PIN, HIGH);
  }
}

void setup() {
  digitalWrite(COMPONENT_PIN, LOW);
  pinMode(COMPONENT_PIN, OUTPUT);
  pinMode(PUSH_BUTTON_PIN, INPUT_PULLUP);
  pinMode(LED_INDICATOR_PIN, OUTPUT);

  serialConnection();
  wifiConnection();
  firebaseConnection();

  digitalWrite(LED_INDICATOR_PIN, HIGH);
  delay(1000);
  digitalWrite(LED_INDICATOR_PIN, LOW);

  if (Firebase.getString(firebaseData, COMPONENT_STATUS_PATH)) {
    currentStatus = firebaseData.stringData();
    processStatus();
  }
}

void loop() {
  if (Firebase.readStream(firebaseData)) {
    if (firebaseData.streamAvailable()) {
      String readStatus = firebaseData.stringData();
      
      if (readStatus != currentStatus) {
        currentStatus = readStatus;
        processStatus();
      }
    }
  }

  currentpushButtonState = digitalRead(PUSH_BUTTON_PIN);
  if (currentpushButtonState == LOW && lastPushButtonState == HIGH) {
    delay(10);
    currentStatus = (currentStatus == "OFF") ? "ON" : "OFF";
    processStatus();
    Firebase.setString(firebaseData, COMPONENT_STATUS_PATH, currentStatus);
  }

  lastPushButtonState = currentpushButtonState;
}
