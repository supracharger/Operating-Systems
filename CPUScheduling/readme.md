# CPU Scheduling

****Name:****       Robert (Andrew) Quaife

****Class:****      OS

****Lab:****        1

****Due:****        April 3, 2026

## Description

Simulation of CPU Scheduling for Priority (PRI), Round Robin (RR), First Come First Server (FCFS), and Sortest Job First (SJF) scheduling.



## Priority Scheduling (PRI)

### schedule.txt

<code>
Priority Scheduling 

Will run Name: T8
Tid: 7
Priority: 10
Burst: 25

Task T8 finished.

Will run Name: T4
Tid: 3
Priority: 5
Burst: 15

Task T4 finished.

Will run Name: T5
Tid: 4
Priority: 5
Burst: 20

Task T5 finished.

Will run Name: T1
Tid: 0
Priority: 4
Burst: 20

Task T1 finished.

Will run Name: T2
Tid: 1
Priority: 3
Burst: 25

Task T2 finished.

Will run Name: T3
Tid: 2
Priority: 3
Burst: 25

Task T3 finished.

Will run Name: T7
Tid: 6
Priority: 3
Burst: 30

Task T7 finished.

Will run Name: T6
Tid: 5
Priority: 1
Burst: 10

Task T6 finished.
</code>

### 1-sched.txt

<code>
Priority Scheduling 

Will run Name: T6
Tid: 5
Priority: 40
Burst: 50

Task T6 finished.

Will run Name: T1
Tid: 0
Priority: 10
Burst: 50

Task T1 finished.

Will run Name: T2
Tid: 1
Priority: 10
Burst: 50

Task T2 finished.

Will run Name: T3
Tid: 2
Priority: 10
Burst: 50

Task T3 finished.

Will run Name: T4
Tid: 3
Priority: 10
Burst: 50

Task T4 finished.

Will run Name: T5
Tid: 4
Priority: 10
Burst: 50

Task T5 finished.
</code>

### rr-schedule.txt

<code>
Priority Scheduling 

Will run Name: T1
Tid: 0
Priority: 40
Burst: 50

Task T1 finished.

Will run Name: T2
Tid: 1
Priority: 40
Burst: 50

Task T2 finished.

Will run Name: T3
Tid: 2
Priority: 40
Burst: 50

Task T3 finished.

Will run Name: T4
Tid: 3
Priority: 40
Burst: 50

Task T4 finished.

Will run Name: T5
Tid: 4
Priority: 40
Burst: 50

Task T5 finished.

Will run Name: T6
Tid: 5
Priority: 40
Burst: 50

Task T6 finished.
</code>



## Round Robin (RR)

### schedule.txt

<code>
RR Scheduling 

Will run Name: T1
Tid: 0
Priority: 4
Burst: 20

Will run Name: T2
Tid: 1
Priority: 3
Burst: 25

Will run Name: T3
Tid: 2
Priority: 3
Burst: 25

Will run Name: T4
Tid: 3
Priority: 5
Burst: 15

Will run Name: T5
Tid: 4
Priority: 5
Burst: 20

Will run Name: T6
Tid: 5
Priority: 1
Burst: 10

Task T6 finished.

Will run Name: T8
Tid: 7
Priority: 10
Burst: 25

Will run Name: T1
Tid: 0
Priority: 4
Burst: 10

Task T1 finished.

Will run Name: T3
Tid: 2
Priority: 3
Burst: 15

Will run Name: T4
Tid: 3
Priority: 5
Burst: 5

Task T4 finished.

Will run Name: T7
Tid: 6
Priority: 3
Burst: 30

Will run Name: T8
Tid: 7
Priority: 10
Burst: 15

Will run Name: T2
Tid: 1
Priority: 3
Burst: 15

Will run Name: T3
Tid: 2
Priority: 3
Burst: 5

Task T3 finished.

Will run Name: T7
Tid: 6
Priority: 3
Burst: 20

Will run Name: T8
Tid: 7
Priority: 10
Burst: 5

Task T8 finished.

Will run Name: T2
Tid: 1
Priority: 3
Burst: 5

Task T2 finished.

Will run Name: T7
Tid: 6
Priority: 3
Burst: 10

Task T7 finished.

Will run Name: T5
Tid: 4
Priority: 5
Burst: 10

Task T5 finished.
</code>

### 1-sched.txt

<code>
RR Scheduling 

Will run Name: T1
Tid: 0
Priority: 10
Burst: 50

Will run Name: T2
Tid: 1
Priority: 10
Burst: 50

Will run Name: T3
Tid: 2
Priority: 10
Burst: 50

Will run Name: T4
Tid: 3
Priority: 10
Burst: 50

Will run Name: T5
Tid: 4
Priority: 10
Burst: 50

Will run Name: T6
Tid: 5
Priority: 40
Burst: 50

Will run Name: T1
Tid: 0
Priority: 10
Burst: 40

Will run Name: T2
Tid: 1
Priority: 10
Burst: 40

Will run Name: T3
Tid: 2
Priority: 10
Burst: 40

Will run Name: T4
Tid: 3
Priority: 10
Burst: 40

Will run Name: T5
Tid: 4
Priority: 10
Burst: 40

Will run Name: T6
Tid: 5
Priority: 40
Burst: 40

Will run Name: T1
Tid: 0
Priority: 10
Burst: 30

Will run Name: T2
Tid: 1
Priority: 10
Burst: 30

Will run Name: T3
Tid: 2
Priority: 10
Burst: 30

Will run Name: T4
Tid: 3
Priority: 10
Burst: 30

Will run Name: T5
Tid: 4
Priority: 10
Burst: 30

Will run Name: T6
Tid: 5
Priority: 40
Burst: 30

Will run Name: T1
Tid: 0
Priority: 10
Burst: 20

Will run Name: T2
Tid: 1
Priority: 10
Burst: 20

Will run Name: T3
Tid: 2
Priority: 10
Burst: 20

Will run Name: T4
Tid: 3
Priority: 10
Burst: 20

Will run Name: T5
Tid: 4
Priority: 10
Burst: 20

Will run Name: T6
Tid: 5
Priority: 40
Burst: 20

Will run Name: T1
Tid: 0
Priority: 10
Burst: 10

Task T1 finished.

Will run Name: T3
Tid: 2
Priority: 10
Burst: 10

Task T3 finished.

Will run Name: T5
Tid: 4
Priority: 10
Burst: 10

Task T5 finished.

Will run Name: T2
Tid: 1
Priority: 10
Burst: 10

Task T2 finished.

Will run Name: T6
Tid: 5
Priority: 40
Burst: 10

Task T6 finished.

Will run Name: T4
Tid: 3
Priority: 10
Burst: 10

Task T4 finished.
</code>

### rr-schedule.txt

<code>
RR Scheduling 

Will run Name: T1
Tid: 0
Priority: 40
Burst: 50

Will run Name: T2
Tid: 1
Priority: 40
Burst: 50

Will run Name: T3
Tid: 2
Priority: 40
Burst: 50

Will run Name: T4
Tid: 3
Priority: 40
Burst: 50

Will run Name: T5
Tid: 4
Priority: 40
Burst: 50

Will run Name: T6
Tid: 5
Priority: 40
Burst: 50

Will run Name: T1
Tid: 0
Priority: 40
Burst: 40

Will run Name: T2
Tid: 1
Priority: 40
Burst: 40

Will run Name: T3
Tid: 2
Priority: 40
Burst: 40

Will run Name: T4
Tid: 3
Priority: 40
Burst: 40

Will run Name: T5
Tid: 4
Priority: 40
Burst: 40

Will run Name: T6
Tid: 5
Priority: 40
Burst: 40

Will run Name: T1
Tid: 0
Priority: 40
Burst: 30

Will run Name: T2
Tid: 1
Priority: 40
Burst: 30

Will run Name: T3
Tid: 2
Priority: 40
Burst: 30

Will run Name: T4
Tid: 3
Priority: 40
Burst: 30

Will run Name: T5
Tid: 4
Priority: 40
Burst: 30

Will run Name: T6
Tid: 5
Priority: 40
Burst: 30

Will run Name: T1
Tid: 0
Priority: 40
Burst: 20

Will run Name: T2
Tid: 1
Priority: 40
Burst: 20

Will run Name: T3
Tid: 2
Priority: 40
Burst: 20

Will run Name: T4
Tid: 3
Priority: 40
Burst: 20

Will run Name: T5
Tid: 4
Priority: 40
Burst: 20

Will run Name: T6
Tid: 5
Priority: 40
Burst: 20

Will run Name: T1
Tid: 0
Priority: 40
Burst: 10

Task T1 finished.

Will run Name: T3
Tid: 2
Priority: 40
Burst: 10

Task T3 finished.

Will run Name: T5
Tid: 4
Priority: 40
Burst: 10

Task T5 finished.

Will run Name: T2
Tid: 1
Priority: 40
Burst: 10

Task T2 finished.

Will run Name: T6
Tid: 5
Priority: 40
Burst: 10

Task T6 finished.

Will run Name: T4
Tid: 3
Priority: 40
Burst: 10

Task T4 finished.
</code>



## First Come First Server (FCFS)

### schedule.txt

<code>
FCFS Scheduling 

Will run Name: T1
Tid: 0
Priority: 4
Burst: 20

Will run Name: T2
Tid: 1
Priority: 3
Burst: 25

Will run Name: T3
Tid: 2
Priority: 3
Burst: 25

Will run Name: T4
Tid: 3
Priority: 5
Burst: 15

Will run Name: T5
Tid: 4
Priority: 5
Burst: 20

Will run Name: T6
Tid: 5
Priority: 1
Burst: 10

Will run Name: T7
Tid: 6
Priority: 3
Burst: 30

Will run Name: T8
Tid: 7
Priority: 10
Burst: 25
</code>

### 1-sched.txt

<code>
FCFS Scheduling 

Will run Name: T1
Tid: 0
Priority: 10
Burst: 50

Will run Name: T2
Tid: 1
Priority: 10
Burst: 50

Will run Name: T3
Tid: 2
Priority: 10
Burst: 50

Will run Name: T4
Tid: 3
Priority: 10
Burst: 50

Will run Name: T5
Tid: 4
Priority: 10
Burst: 50

Will run Name: T6
Tid: 5
Priority: 40
Burst: 50
</code>

### rr-schedule.txt

<code>
FCFS Scheduling 

Will run Name: T1
Tid: 0
Priority: 40
Burst: 50

Will run Name: T2
Tid: 1
Priority: 40
Burst: 50

Will run Name: T3
Tid: 2
Priority: 40
Burst: 50

Will run Name: T4
Tid: 3
Priority: 40
Burst: 50

Will run Name: T5
Tid: 4
Priority: 40
Burst: 50

Will run Name: T6
Tid: 5
Priority: 40
Burst: 50
</code>



## Sortest Job First (SJF)

### schedule.txt

<code>
SJF Scheduling

Will run Name: T6
Tid: 5
Priority: 1
Burst: 10

Will run Name: T4
Tid: 3
Priority: 5
Burst: 15

Will run Name: T1
Tid: 0
Priority: 4
Burst: 20

Will run Name: T5
Tid: 4
Priority: 5
Burst: 20

Will run Name: T2
Tid: 1
Priority: 3
Burst: 25

Will run Name: T3
Tid: 2
Priority: 3
Burst: 25

Will run Name: T8
Tid: 7
Priority: 10
Burst: 25

Will run Name: T7
Tid: 6
Priority: 3
Burst: 30
</code>

### 1-sched.txt

<code>
SJF Scheduling

Will run Name: T1
Tid: 0
Priority: 10
Burst: 50

Will run Name: T2
Tid: 1
Priority: 10
Burst: 50

Will run Name: T3
Tid: 2
Priority: 10
Burst: 50

Will run Name: T4
Tid: 3
Priority: 10
Burst: 50

Will run Name: T5
Tid: 4
Priority: 10
Burst: 50

Will run Name: T6
Tid: 5
Priority: 40
Burst: 50
</code>

### rr-schedule.txt

<code>
SJF Scheduling

Will run Name: T1
Tid: 0
Priority: 40
Burst: 50

Will run Name: T2
Tid: 1
Priority: 40
Burst: 50

Will run Name: T3
Tid: 2
Priority: 40
Burst: 50

Will run Name: T4
Tid: 3
Priority: 40
Burst: 50

Will run Name: T5
Tid: 4
Priority: 40
Burst: 50

Will run Name: T6
Tid: 5
Priority: 40
Burst: 50
</code>