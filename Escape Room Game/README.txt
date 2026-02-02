ESCAPE ROOM GAME - SETUP INSTRUCTIONS
======================================

1. PROJECT STRUCTURE:
   EscapeRoomGame/
   ├── EscapeRoomGUI.java
   └── music/
       ├── background.wav
       ├── correct.wav
       ├── wrong.wav
       ├── timeup.wav
       └── win.wav

2. HOW TO COMPILE AND RUN:

   Using Command Prompt/Terminal:
   ------------------------------
   cd path/to/EscapeRoomGame
   javac EscapeRoomGUI.java
   java EscapeRoomGUI

   Using IDE (Eclipse/IntelliJ/NetBeans):
   --------------------------------------
   - Create new Java Project
   - Add EscapeRoomGUI.java as main class
   - Create 'music' folder in project root
   - Add sound files to music folder
   - Run the project

3. SOUND FILES:
   - Download .wav files from freesound.org
   - Or use the beep version (modify SoundPlayer class)
   - Or create empty .wav files for testing

4. FEATURES:
   - 5 Puzzle Rooms
   - 30-second timer per room
   - Background music
   - Sound effects
   - Music toggle ON/OFF
   - Score tracking
   - Play Again option

5. TROUBLESHOOTING:
   - If music files missing: Program will still run
   - Check console for error messages
   - Ensure .wav files are in 'music' folder