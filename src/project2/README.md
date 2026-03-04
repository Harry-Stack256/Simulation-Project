# Project #2 - Simulation

##Classes

**Driver**
-This is were I host the simulation to be ran. The job of this class is to get the parameters I need for the simulation. Once I get the parameter I need I run 
the simulation with a method called `simulation_engine()`. That is where the bulk of the logic for the simulation is located. My driver uses this objects to run a instances 
of a simulation for as long as the user wants to keep putting in parameters for more simulations.<br><br>
*Key Methods ,variables and objects*<br><br>
** Simulation**-This class contains all the data needed to run the simulation. When this object is constructed it is given the length of the simulation,
average time between dial-in attempts, number of modems in the bank, average connection time, and the size of the queue.When constructed a 
final variable `capacity` is set to the number of possible modems in the bank. The most important method in this class is called `simulation_engine()`. This 
method starts by putting events into the event and then loop for as long the `counter`  is less then the length of the simulation with `counter` being what I'm using
to track the individual time units. <br> To track the the averaging waiting time in the waiting queue
I used a variable called `exit`-to track how many people left the waiting queue , `total waiting`- this variable tracked the the waiting time for very person that left the waiting queue and combined it to eventually be divide by `exit` to get a average
waiting time. I was able to get instances of waiting time because for every event I got the time the event came into the simulation 
and the time it left the waiting queue. <br><br>
To get  the the percentage of how busy the modems were I just used a variable called `total` to track the busy modems.
I used a method called `process_Busy()` to do this. To get the percentage that the modems were busy I just used the 
equation Professor Tehranipour gave us which was ((double)total/(capacity *length_of_Simulation))*100; 
<br> <br>
** Simulation_Parameters**- keeps track of instances of parameters and allows the driver class to use the class as a 
gate-keeper before using the simulation class
<br> <br>
** Customer **-acts a identifier for the event since every event has a customer 
<br><br>
** Waiting Queue **-This class is the same as Professor Tehranipour. The only change I made was adding a method called 
`isFull()`that checks to see if the waiting queue is full, I also made a method for the 
waiting queue capacity. This one is the Circular Array.<br> <br>
** Poisson** -No changes to Professor Tehranipour class. I used it to generate a random number based on poisson distribution.
<br> <br>
**Event **- The event class is made up of the time the event shows in the simulation and the time they leave the waiting queue 
(if there are ever place in the  waiting queue). The event also has a boolean that tells the program if its a dial in event or not 
a dial event (hang-up event). We compare events by time . If there is equal time and the type of event is different I prioritized the hang-up event. <br> <br>
** InputValidator**- This is a utility class I made to be able to validate input of different types .
<br> <br>
**EventQueue**- This class is almost the same as Professors SSL queue. The only change I made was that I made a method called `orderList()` that puts the event in the 
queue where it needs to go in the queue.


