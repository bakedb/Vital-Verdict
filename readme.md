# Vital Verdict
Vital Verdict is a Life Series-inspired Minecraft plugin.

# Object of the Game
All players start with a green life (starts at 6 lives by default). Every time you die, you lose a life. As you lose lives, you will go down to a light green name, then yellow, then red. Yellow names can kill green names, and red names can kill anyone. You can reverse any illegal kills with `/vv set <player> <lives>`.
Natural regeneration is turned off, so the only way to regenerate is through Golden Apples, Suspicious Stew, Potions, etc.

Every player also has a boosted max health (60 HP or 30 hearts by default).

There is a timer with a set interval (10 minutes by default). Every time the timer elapses, the player with the lowest current health is immediately killed.

Once you lose your last life, you are out and are put into spectator.

# Starting the Game
To start the game, run `/vv start`. This will reset everything and set up gamerules and attributes.

To pause and unpause the game, use `/vv pause` and `/vv unpause`. Note that the timer will start over on a server restart.

After a server restart, use `/vv boot_timer` or the second option in `/vv start` to start a new timer.

To stop the game, run `/vv stop`. Do not use this as a pause function.

Players can use `/lives` to see the amount of lives they have left.

![2026-11-14_19.16.36.png](images/2026-11-14_19.16.36.png)
![2026-11-14_19.16.42.png](images/2026-11-14_19.16.42.png)
![2026-11-14_19.26.04.png](images/2026-11-14_19.26.04.png)
![2026-11-14_19.26.07.png](images/2026-11-14_19.26.07.png)

<!-- 
World seed: -5787118829885266500
-->