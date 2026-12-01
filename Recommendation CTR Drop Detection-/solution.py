def find_low_ctr_campaigns(campaigns):
    result = []

    for campaign_id, impressions, clicks in campaigns:
        ctr = clicks / impressions

        if ctr < 0.05:
            result.append(campaign_id)

    return result


campaigns = [
    ("C101", 10000, 700),
    ("C102", 15000, 450),
    ("C103", 8000, 600),
    ("C104", 12000, 300),
    ("C105", 20000, 1400)
]

print(find_low_ctr_campaigns(campaigns))
