from scipy.stats import ks_2samp
import numpy as np

# Training data
train_age = np.array([
    25, 30, 35, 40, 45, 33, 36, 38,
    29, 41, 34, 37, 32, 39, 35
])

# Production data
prod_age = np.array([
    55, 60, 58, 62, 54, 63, 57,
    61, 59, 56, 64, 58, 60
])

# Kolmogorov-Smirnov Test
statistic, p_value = ks_2samp(train_age, prod_age)

print("KS Statistic:", statistic)
print("P-value:", p_value)

if p_value < 0.05:
    print("DRIFT DETECTED")
else:
    print("NO DRIFT")
