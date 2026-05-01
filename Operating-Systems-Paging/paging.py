'''
Demonstration of simple page replacement algorithms

FIFO
LRU
Optimal

****

Name:   Robert (Andrew) Quaife
Lab:    Lab 3
DUE:    May, 1, 2026

****

Usage

    python paging.py <number of page frames> <select pages data 0 or 1>

## def FIFO():
First-In, First-Out page replacement.
Replaces the page that has been in memory the longest.

## def LRU():
Least Recently Used page replacement.
Replaces the page that has not been used for the longest time.

## def OPT
Optimal page replacement.
Replaces the page that will not be used for the longest time in the future.
If a page is never used again, it is chosen for replacement.
'''

# for obtaining command line parameters
import sys

# FIFO algorithm
def FIFO(size, pages):
    """
    First-In, First-Out page replacement.
    Replaces the page that has been in memory the longest.
    """
    print('FIFO')
    SIZE = size
    count = 0
    memory = []
    que = []
    faults = 0

    for page in pages:
        if memory.count(page) == 0 and count < SIZE:
            # memory not full - insert page - page fault
            memory.append(page)
            que.append(page)
            count += 1
            faults += 1
            print(' faults =', faults, 'inserting', page, 'memory = ', memory)
        elif memory.count(page) == 0 and count == SIZE:
            # memory is full - replace FIFO page - page fault
            memory[memory.index(que[0])] = page
            del que[0]
            que.append(page)
            faults += 1
            print(' faults =', faults, 'inserting', page, 'memory = ', memory)
        else:
            # hit - nothing changes
            pass

    return faults

'''
LRU algorithm
'''
def LRU(size, pages):
    """
    Least Recently Used page replacement.
    Replaces the page that has not been used for the longest time.
    """
    print('LRU')
    SIZE = size
    count = 0
    memory = []
    faults = 0
    lastUsed = {}

    for i,page in enumerate(pages):
        if memory.count(page) == 0 and count < SIZE:
            # memory not full - insert page - page fault
            faults += 1
            memory.append(page)
            count += 1
            print(' faults =', faults, 'inserting', page, 'memory = ', memory)
        
        elif memory.count(page) == 0 and count == SIZE:
            # memory is full - replace LRU page - page fault
                       # remove least-recently-used page
            faults += 1
            # Find Next victim to replace
            victim = min(memory, key=lambda p: lastUsed[p])
            memory[memory.index(victim)] = page
            print(' faults =', faults, 'inserting', page, 'memory = ', memory)
        
        else:
            # hit - move page to most-recently-used position
            # Not needed: Instead of updating map in each branch, I moved to outside branch.
            pass
        
        # Last used
        lastUsed[page] = i

    return faults

'''
OPTimal algorithm
'''
def OPT(size, pages):
    """
    Optimal page replacement.
    Replaces the page that will not be used for the longest time in the future.
    If a page is never used again, it is chosen for replacement.
    """
    print('OPT')
    SIZE = size
    count = 0
    memory = []
    faults = 0

    for x, page in enumerate(pages):
        if memory.count(page) == 0 and count < SIZE:
            # memory not full - insert page - page fault
            faults += 1
            memory.append(page)
            count += 1
            print(' faults =', faults, 'inserting', page, 'memory = ', memory)
        elif memory.count(page) == 0 and count == SIZE:
            # memory is full - replace OPT page - page fault
            faults += 1
            # find page whose next use is farthest in future
            future = pages[x + 1:]              # Future pages
            victim, dist = None, float('-inf')  # Best victim
            # Loop indexs in memory to find best victim
            for i in memory:
                # If not in future at all: use this victim
                if not i in future:
                    victim = i
                    break
                # Else Get earliest dist to find best victim
                else:
                    df = future.index(i)    # Distance
                    # Save: if Best victim so far
                    if df > dist:
                        victim = i
                        dist = df
            # perform eviction and insertion
            memory[memory.index(victim)] = page
            print(' faults =', faults, 'inserting', page, 'memory = ', memory)
        else:
            # hit - nothing changes
            pass

    return faults

def main():
    # Args
    size, select = [int(a) for a in sys.argv[1:]]

    # Data to select
    if select == 0:
        pages = (7,0,1,2,0,3,0,4,2,3,0,3,2,1,2,0,1,7,0,1)
    elif select == 1:
        pages = (2,6,9,2,4,2,1,7,3,0,5,2,1,2,9,5,7,3,8,5)
    else:
        print('Invalid select(%d) should be [0-1].' % select)
        return

    print('FRAME SIZE:', size, 'PAGES:', pages)

    # Run memory paging algos
    print('FIFO:', FIFO(size, pages), 'page faults.')
    print('LRU:', LRU(size, pages), 'page faults.')
    print('OPT:', OPT(size, pages), 'page faults.')

if __name__ == "__main__":
    if len(sys.argv) != 3:
        print('Usage: python paging.py <number of pages frames> <select pages 0 or 1>')
    else:
        main()
