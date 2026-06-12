# ML model directory

Place your TensorFlow Lite model file here:

- **File name**: `diabetes_model.tflite`
- **Location**: `app/src/main/assets/models/diabetes_model.tflite`

## Model requirements

- Format: TensorFlow Lite (`.tflite`)
- Input: 8 float features in this order:  
  `pregnancies`, `glucose`, `bloodPressure`, `skinThickness`, `insulin`, `bmi`, `diabetesPedigreeFunction`, `age`  
  (same ordering as the classic Pima Indians diabetes dataset.)
- Output: 2 values (e.g. logits or probabilities for **no diabetes** vs **diabetes**). The app picks the larger value as the predicted class.
- Training/export: ensure input scale matches what you used during training (raw counts vs normalized).

If no model file is present, the app uses a built-in heuristic scorer for demonstration only—not for clinical use.
