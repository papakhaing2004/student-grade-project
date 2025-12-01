import pandas as pd
from sklearn.linear_model import LinearRegression
import joblib

# Load dataset
data = pd.read_csv("student_dataset_60.csv")

# Split features and target
X = data[['Attendance', 'Assignment1', 'Assignment2', 'Quiz', 'Midterm']]
y = data['FinalGrade']

# Train model
model = LinearRegression()
model.fit(X, y)

# Save model
joblib.dump(model, "final_grade_model.pkl")

print("Model saved as final_grade_model.pkl")
