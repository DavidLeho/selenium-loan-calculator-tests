## Notes and assumptions

During the implementation of the automated tests, some conditions described in the task specification could not be directly verified through the user interface.

The specification mentions different maximum allowed installment ratios based on interest period ranges (e.g. less than 5 years, 5–10 years, 10+ years). However, during testing, no option was found in the UI to select or modify the interest period, and the calculator consistently operated with a minimum loan term of 10 years or more.

As a result, automated tests were implemented only for the scenarios that are configurable and observable through the current user interface. Conditions related to shorter interest periods were not tested, as they are not represented in the UI. (Or I didn't find them :) )
