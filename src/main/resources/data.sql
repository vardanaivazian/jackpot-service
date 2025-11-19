-- Fixed contribution and fixed reward chance
INSERT INTO jackpots (id,
                      pool_amount,
                      initial_pool_amount,
                      contribution_type,
                      reward_type,
                      fixed_contribution_percent,
                      fixed_reward_chance_percent)
VALUES ('JACKPOT_FIXED',
        1000.00,
        1000.00,
        'FIXED_PERCENTAGE',
        'FIXED_PERCENTAGE',
        0.05,
        0.01); -- increases jackpot chanse

-- Variable contribution and variable reward chance
INSERT INTO jackpots (id,
                      pool_amount,
                      initial_pool_amount,
                      contribution_type,
                      reward_type,
                      variable_min_contribution_percent,
                      variable_max_contribution_percent,
                      variable_min_reward_chance_percent,
                      variable_max_reward_chance_percent,
                      reward_chance_max_pool_limit)
VALUES ('JACKPOT_VARIABLE',
        5000.00,
        5000.00,
        'VARIABLE_PERCENTAGE',
        'VARIABLE_PERCENTAGE',
        0.02,
        0.10,
        0.01,
        0.15,
        10000.00);
