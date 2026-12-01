# Real Company Scenario
You are a Data Analyst at a video streaming company like YouTube, Netflix, or Hotstar.
The AI recommendation engine shows videos to users on the homepage. One of the most important metrics is the Click-Through Rate (CTR):
CTR = Clicks / Impressions

After a new AI model deployment, product managers report that user engagement has dropped.
Your task is to identify recommendation campaigns whose CTR is below the acceptable threshold.

# Problem statement 
Given a list of recommendation campaigns, each containing:

Campaign ID
Number of Impressions
Number of Clicks

Calculate the CTR for each campaign.

A campaign is considered underperforming if:
CTR < 5%

Return all underperforming campaign IDs.

# example input 
campaigns = [
    ("C101", 10000, 700),
    ("C102", 15000, 450),
    ("C103", 8000, 600),
    ("C104", 12000, 300),
    ("C105", 20000, 1400)
]

# explanation 
C101 = 700 / 10000 = 7%
C102 = 450 / 15000 = 3%
C103 = 600 / 8000 = 7.5%
C104 = 300 / 12000 = 2.5%
C105 = 1400 / 20000 = 7%

Campaigns C102 and C104 have CTR below 5%.
# output
["C102", "C104"]
