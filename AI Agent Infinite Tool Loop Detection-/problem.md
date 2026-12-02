# Real Production Issue
An AI agent can use tools:

SearchWeb
ReadFile
QueryDB
SendEmail

Sometimes the agent gets stuck in a loop:
SearchWeb
ReadFile
SearchWeb
ReadFile
SearchWeb
ReadFile
...

This wastes API money and never reaches a final answer.

Your task is to detect whether a sequence of tool calls contains a repeating pattern of length 2 or 3 occurring at least 3 consecutive times.
# example 1 
logs = [
    "SearchWeb",
    "ReadFile",
    "SearchWeb",
    "ReadFile",
    "SearchWeb",
    "ReadFile"
]
# output
True

# Pattern:

[SearchWeb, ReadFile]
repeated 3 times

# example 2
logs = [
    "SearchWeb",
    "QueryDB",
    "SendEmail"
]
# output 
false 
