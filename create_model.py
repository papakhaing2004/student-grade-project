import pandas as pd
from sklearn.linear_model import LinearRegression
import joblib

print("Loading dataset...")
data = pd.read_csv("student_dataset_60.csv")

X = data[['Attendance', 'Assignment1', 'Assignment2', 'Quiz', 'Midterm']]
y = data['FinalGrade']

print("Training model...")
model = LinearRegression()
model.fit(X, y)

print("Saving model...")
joblib.dump(model, "final_grade_model.pkl")

print("DONE: final_grade_model.pkl created!")

import pandas as pd
from sklearn.linear_model import LinearRegression
import joblib

print("Loading dataset...")
data = pd.read_csv("student_dataset_60.csv")

X = data[['Attendance', 'Assignment1', 'Assignment2', 'Quiz', 'Midterm']]
y = data['FinalGrade']

print("Training model...")
model = LinearRegression()
model.fit(X, y)

print("Saving model...")
joblib.dump(model, "final_grade_model.pkl")

print("DONE: final_grade_model.pkl created!")
