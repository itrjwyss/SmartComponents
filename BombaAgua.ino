const int CISTERN_SENSOR_PIN = A0;
const int WELL_SENSOR_PIN = A1;
const int PUMP_PIN = A2;
const int NUM_READINGS = 20;

int getAverageWaterLevel(int pin) {
  int sum = 0;
  for (int i = 0; i < NUM_READINGS; i++) {
    sum += analogRead(pin);
    delay(5);
  }
  return sum / NUM_READINGS;
}

void setup() {
  Serial.begin(9600);
  pinMode(WELL_SENSOR_PIN, INPUT);
  pinMode(CISTERN_SENSOR_PIN, INPUT);
  pinMode(PUMP_PIN, OUTPUT);
  digitalWrite(PUMP_PIN, LOW);
}

void loop() {
  digitalWrite(PUMP_PIN, LOW);

  int wellLevel = getAverageWaterLevel(WELL_SENSOR_PIN);
  int cisternLevel = getAverageWaterLevel(CISTERN_SENSOR_PIN);
  
  Serial.print("Nivel pozo: ");
  Serial.print(wellLevel);
  Serial.print(" | Nivel cisterna: ");
  Serial.println(cisternLevel);

  if (wellLevel > 200 && cisternLevel < 300) {
    digitalWrite(PUMP_PIN, HIGH);
    Serial.println("Bomba ON - Llenando cisterna");
  } else {
    digitalWrite(PUMP_PIN, LOW);
    Serial.println("Bomba OFF");
    digitalWrite(PUMP_PIN, LOW);
  }

  delay(100);
}