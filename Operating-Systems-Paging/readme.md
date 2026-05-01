# Lab 3 – Implementing Paging Replacement Algorithms [see chapter 10]

****

***Name:***   Robert (Andrew) Quaife

***Lab:***    Lab 3

***DUE:***    May, 1, 2026

****

### Files supplied:

• paging.py (template with missing parts of FIFO, LRU and OPT algorithms)

### Deliverables:

• paging.py (with completed FIFO, LRU and OPT algorithms)

• A word/pdf file with a copy of the results printed for each algorithm (FIFO, LRU, OPT),
using:

o pages = (7,0,1,2,0,3,0,4,2,3,0,3,2,1,2,0,1,7,0,1) with page frames = 3

o pages = (7,0,1,2,0,3,0,4,2,3,0,3,2,1,2,0,1,7,0,1) with page frames = 4

…and…

o pages = (2,6,9,2,4,2,1,7,3,0,5,2,1,2,9,5,7,3,8,5) with page frames = 3

o pages = (2,6,9,2,4,2,1,7,3,0,5,2,1,2,9,5,7,3,8,5) with page frames = 4

### Notes:

• The page frames is passed as a parameter when you call paging.py

• The list of pages is available at the main() part of the program, just comment/uncomment for each test

• So you should have (algorithms x pages list x page frames) = (3 x 2 x 2) = 12 results to copy/paste on your word/pdf file

## OUTPUT

### Frame size: 3 Pages: (7, 0, 1, 2, 0, 3, 0, 4, 2, 3, 0, 3, 2, 1, 2, 0, 1, 7, 0, 1)

```
> python paging.py 3 0
FRAME SIZE: 3 PAGES: (7, 0, 1, 2, 0, 3, 0, 4, 2, 3, 0, 3, 2, 1, 2, 0, 1, 7, 0, 1)
FIFO
 faults = 1 inserting 7 memory =  [7]
 faults = 2 inserting 0 memory =  [7, 0]
 faults = 3 inserting 1 memory =  [7, 0, 1]
 faults = 4 inserting 2 memory =  [2, 0, 1]
 faults = 5 inserting 3 memory =  [2, 3, 1]
 faults = 6 inserting 0 memory =  [2, 3, 0]
 faults = 7 inserting 4 memory =  [4, 3, 0]
 faults = 8 inserting 2 memory =  [4, 2, 0]
 faults = 9 inserting 3 memory =  [4, 2, 3]
 faults = 10 inserting 0 memory =  [0, 2, 3]
 faults = 11 inserting 1 memory =  [0, 1, 3]
 faults = 12 inserting 2 memory =  [0, 1, 2]
 faults = 13 inserting 7 memory =  [7, 1, 2]
 faults = 14 inserting 0 memory =  [7, 0, 2]
 faults = 15 inserting 1 memory =  [7, 0, 1]
FIFO: 15 page faults.
LRU
 faults = 1 inserting 7 memory =  [7]
 faults = 2 inserting 0 memory =  [7, 0]
 faults = 3 inserting 1 memory =  [7, 0, 1]
 faults = 4 inserting 2 memory =  [2, 0, 1]
 faults = 5 inserting 3 memory =  [2, 0, 3]
 faults = 6 inserting 4 memory =  [4, 0, 3]
 faults = 7 inserting 2 memory =  [4, 0, 2]
 faults = 8 inserting 3 memory =  [4, 3, 2]
 faults = 9 inserting 0 memory =  [0, 3, 2]
 faults = 10 inserting 1 memory =  [1, 3, 2]
 faults = 11 inserting 0 memory =  [1, 0, 2]
 faults = 12 inserting 7 memory =  [1, 0, 7]
LRU: 12 page faults.
OPT
 faults = 1 inserting 7 memory =  [7]
 faults = 2 inserting 0 memory =  [7, 0]
 faults = 3 inserting 1 memory =  [7, 0, 1]
 faults = 4 inserting 2 memory =  [2, 0, 1]
 faults = 5 inserting 3 memory =  [2, 0, 3]
 faults = 6 inserting 4 memory =  [2, 4, 3]
 faults = 7 inserting 0 memory =  [2, 0, 3]
 faults = 8 inserting 1 memory =  [2, 0, 1]
 faults = 9 inserting 7 memory =  [7, 0, 1]
OPT: 9 page faults.
```

### Frame size: 4 Pages: (7, 0, 1, 2, 0, 3, 0, 4, 2, 3, 0, 3, 2, 1, 2, 0, 1, 7, 0, 1)

```
> python paging.py 4 0
FRAME SIZE: 4 PAGES: (7, 0, 1, 2, 0, 3, 0, 4, 2, 3, 0, 3, 2, 1, 2, 0, 1, 7, 0, 1)
FIFO
 faults = 1 inserting 7 memory =  [7]
 faults = 2 inserting 0 memory =  [7, 0]
 faults = 3 inserting 1 memory =  [7, 0, 1]
 faults = 4 inserting 2 memory =  [7, 0, 1, 2]
 faults = 5 inserting 3 memory =  [3, 0, 1, 2]
 faults = 6 inserting 4 memory =  [3, 4, 1, 2]
 faults = 7 inserting 0 memory =  [3, 4, 0, 2]
 faults = 8 inserting 1 memory =  [3, 4, 0, 1]
 faults = 9 inserting 2 memory =  [2, 4, 0, 1]
 faults = 10 inserting 7 memory =  [2, 7, 0, 1]
FIFO: 10 page faults.
LRU
 faults = 1 inserting 7 memory =  [7]
 faults = 2 inserting 0 memory =  [7, 0]
 faults = 3 inserting 1 memory =  [7, 0, 1]
 faults = 4 inserting 2 memory =  [7, 0, 1, 2]
 faults = 5 inserting 3 memory =  [3, 0, 1, 2]
 faults = 6 inserting 4 memory =  [3, 0, 4, 2]
 faults = 7 inserting 1 memory =  [3, 0, 1, 2]
 faults = 8 inserting 7 memory =  [7, 0, 1, 2]
LRU: 8 page faults.
OPT
 faults = 1 inserting 7 memory =  [7]
 faults = 2 inserting 0 memory =  [7, 0]
 faults = 3 inserting 1 memory =  [7, 0, 1]
 faults = 4 inserting 2 memory =  [7, 0, 1, 2]
 faults = 5 inserting 3 memory =  [3, 0, 1, 2]
 faults = 6 inserting 4 memory =  [3, 0, 4, 2]
 faults = 7 inserting 1 memory =  [1, 0, 4, 2]
 faults = 8 inserting 7 memory =  [1, 0, 7, 2]
OPT: 8 page faults.
```

### Frame size: 3 Pages: (2,6,9,2,4,2,1,7,3,0,5,2,1,2,9,5,7,3,8,5)

```
> python paging.py 3 1
FRAME SIZE: 3 PAGES: (2, 6, 9, 2, 4, 2, 1, 7, 3, 0, 5, 2, 1, 2, 9, 5, 7, 3, 8, 5)
FIFO
 faults = 1 inserting 2 memory =  [2]
 faults = 2 inserting 6 memory =  [2, 6]
 faults = 3 inserting 9 memory =  [2, 6, 9]
 faults = 4 inserting 4 memory =  [4, 6, 9]
 faults = 5 inserting 2 memory =  [4, 2, 9]
 faults = 6 inserting 1 memory =  [4, 2, 1]
 faults = 7 inserting 7 memory =  [7, 2, 1]
 faults = 8 inserting 3 memory =  [7, 3, 1]
 faults = 9 inserting 0 memory =  [7, 3, 0]
 faults = 10 inserting 5 memory =  [5, 3, 0]
 faults = 11 inserting 2 memory =  [5, 2, 0]
 faults = 12 inserting 1 memory =  [5, 2, 1]
 faults = 13 inserting 9 memory =  [9, 2, 1]
 faults = 14 inserting 5 memory =  [9, 5, 1]
 faults = 15 inserting 7 memory =  [9, 5, 7]
 faults = 16 inserting 3 memory =  [3, 5, 7]
 faults = 17 inserting 8 memory =  [3, 8, 7]
 faults = 18 inserting 5 memory =  [3, 8, 5]
FIFO: 18 page faults.
LRU
 faults = 1 inserting 2 memory =  [2]
 faults = 2 inserting 6 memory =  [2, 6]
 faults = 3 inserting 9 memory =  [2, 6, 9]
 faults = 4 inserting 4 memory =  [2, 4, 9]
 faults = 5 inserting 1 memory =  [2, 4, 1]
 faults = 6 inserting 7 memory =  [2, 7, 1]
 faults = 7 inserting 3 memory =  [3, 7, 1]
 faults = 8 inserting 0 memory =  [3, 7, 0]
 faults = 9 inserting 5 memory =  [3, 5, 0]
 faults = 10 inserting 2 memory =  [2, 5, 0]
 faults = 11 inserting 1 memory =  [2, 5, 1]
 faults = 12 inserting 9 memory =  [2, 9, 1]
 faults = 13 inserting 5 memory =  [2, 9, 5]
 faults = 14 inserting 7 memory =  [7, 9, 5]
 faults = 15 inserting 3 memory =  [7, 3, 5]
 faults = 16 inserting 8 memory =  [7, 3, 8]
 faults = 17 inserting 5 memory =  [5, 3, 8]
LRU: 17 page faults.
OPT
 faults = 1 inserting 2 memory =  [2]
 faults = 2 inserting 6 memory =  [2, 6]
 faults = 3 inserting 9 memory =  [2, 6, 9]
 faults = 4 inserting 4 memory =  [2, 4, 9]
 faults = 5 inserting 1 memory =  [2, 1, 9]
 faults = 6 inserting 7 memory =  [2, 1, 7]
 faults = 7 inserting 3 memory =  [2, 1, 3]
 faults = 8 inserting 0 memory =  [2, 1, 0]
 faults = 9 inserting 5 memory =  [2, 1, 5]
 faults = 10 inserting 9 memory =  [9, 1, 5]
 faults = 11 inserting 7 memory =  [7, 1, 5]
 faults = 12 inserting 3 memory =  [3, 1, 5]
 faults = 13 inserting 8 memory =  [8, 1, 5]
OPT: 13 page faults.
```

### Frame size: 4 Pages: (2,6,9,2,4,2,1,7,3,0,5,2,1,2,9,5,7,3,8,5)

```
> python paging.py 4 1
FRAME SIZE: 4 PAGES: (2, 6, 9, 2, 4, 2, 1, 7, 3, 0, 5, 2, 1, 2, 9, 5, 7, 3, 8, 5)
FIFO
 faults = 1 inserting 2 memory =  [2]
 faults = 2 inserting 6 memory =  [2, 6]
 faults = 3 inserting 9 memory =  [2, 6, 9]
 faults = 4 inserting 4 memory =  [2, 6, 9, 4]
 faults = 5 inserting 1 memory =  [1, 6, 9, 4]
 faults = 6 inserting 7 memory =  [1, 7, 9, 4]
 faults = 7 inserting 3 memory =  [1, 7, 3, 4]
 faults = 8 inserting 0 memory =  [1, 7, 3, 0]
 faults = 9 inserting 5 memory =  [5, 7, 3, 0]
 faults = 10 inserting 2 memory =  [5, 2, 3, 0]
 faults = 11 inserting 1 memory =  [5, 2, 1, 0]
 faults = 12 inserting 9 memory =  [5, 2, 1, 9]
 faults = 13 inserting 7 memory =  [7, 2, 1, 9]
 faults = 14 inserting 3 memory =  [7, 3, 1, 9]
 faults = 15 inserting 8 memory =  [7, 3, 8, 9]
 faults = 16 inserting 5 memory =  [7, 3, 8, 5]
FIFO: 16 page faults.
LRU
 faults = 1 inserting 2 memory =  [2]
 faults = 2 inserting 6 memory =  [2, 6]
 faults = 3 inserting 9 memory =  [2, 6, 9]
 faults = 4 inserting 4 memory =  [2, 6, 9, 4]
 faults = 5 inserting 1 memory =  [2, 1, 9, 4]
 faults = 6 inserting 7 memory =  [2, 1, 7, 4]
 faults = 7 inserting 3 memory =  [2, 1, 7, 3]
 faults = 8 inserting 0 memory =  [0, 1, 7, 3]
 faults = 9 inserting 5 memory =  [0, 5, 7, 3]
 faults = 10 inserting 2 memory =  [0, 5, 2, 3]
 faults = 11 inserting 1 memory =  [0, 5, 2, 1]
 faults = 12 inserting 9 memory =  [9, 5, 2, 1]
 faults = 13 inserting 7 memory =  [9, 5, 2, 7]
 faults = 14 inserting 3 memory =  [9, 5, 3, 7]
 faults = 15 inserting 8 memory =  [8, 5, 3, 7]
LRU: 15 page faults.
OPT
 faults = 1 inserting 2 memory =  [2]
 faults = 2 inserting 6 memory =  [2, 6]
 faults = 3 inserting 9 memory =  [2, 6, 9]
 faults = 4 inserting 4 memory =  [2, 6, 9, 4]
 faults = 5 inserting 1 memory =  [2, 1, 9, 4]
 faults = 6 inserting 7 memory =  [2, 1, 9, 7]
 faults = 7 inserting 3 memory =  [2, 1, 9, 3]
 faults = 8 inserting 0 memory =  [2, 1, 9, 0]
 faults = 9 inserting 5 memory =  [2, 1, 9, 5]
 faults = 10 inserting 7 memory =  [7, 1, 9, 5]
 faults = 11 inserting 3 memory =  [3, 1, 9, 5]
 faults = 12 inserting 8 memory =  [8, 1, 9, 5]
OPT: 12 page faults.
```