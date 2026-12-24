# 2.0
- Added `/lives` command
- Added locator bar gamerule config option
- Lightning now strikes when someone loses their last life due to being judged
- Added boot_timer subcommand to start the timer after a server restart
- The timer no longer dies if no judgable player is found
- Players that join during the judgement countdown will now see the titles
- Overhauled timer system, prevents overlapping timers
- Stopping the server now cancels the current timer which can be restarted with `/vv boot_timer` or by choosing the second option in `/vv start`
- The game can now be paused with `/vv pause` and resumed with `/vv resume`
- Default judgement time is now 10 minutes


# 1.1
- Fixed spaces in plugin ID that caused the plugin to never load

# 1.0
- Initial release