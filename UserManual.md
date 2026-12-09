Upon starting the application, a full-screen window will display with a chess board display. Placeholder names "Player 1" and "Player 2" will display on either side of the board, indicating which side of pieces each player controls.
<img width="1245" height="886" alt="image" src="https://github.com/user-attachments/assets/cb124c21-2f23-48a0-b9b2-a48eda875bec" />

1) Click "New Game" to start. A menu will display prompting the user to enter a name and element for Player 1.
<img width="686" height="321" alt="image" src="https://github.com/user-attachments/assets/755934b4-dec3-4c3f-b3d2-666fa56d6ded" />

2) Enter a non-empty input for Player 1's name and select an element from the dropdown list. Click the "Confirm" button when ready.

3) Player 2 will now be prompted to do the same as Player 1. Do the same and click "Confirm". Player 2 is not permitted to select the same element as Player 1.
<img width="1345" height="880" alt="image" src="https://github.com/user-attachments/assets/15a054b4-49c8-483b-aa7b-1965d616aeb2" />

Both player's names and element choices should be updated on their respective side of the board. The board populates with pieces of the correct element next to each player. Earth pieces will display brown, fire pieces will be red, and water pieces will appear blue. A new prompt displays, telling the user to input coordinates for the starting and ending square of a move.

4) In the top TextFields, Player 1 should enter the index for the column number of the piece they want to move. The far left column is 0 and the far right column is 7. Do the same for the row number of the piece they want to move. In the bottom two TextFields, input the column and row indices for the square they want the piece to move to. Once complete, click "Play Move" and the piece will move as instructed.
<img width="1365" height="890" alt="image" src="https://github.com/user-attachments/assets/1f1f4667-496b-4513-91f8-2f95b6e15204" />

5) Next, Player 2 should do the same thing for their move. The two players will alternate turns until the game reaches a conclusion. 

Whether playing traditional chess or elemental chess, the players are expected to offer/accept/reject their own draws or resign on their own. There is no indication when the game is over. The players are expected to understand the rules of the variant they are playing and adjudicate the result.
If playing elemental chess, the abilities will need to be tracked by the players themselves, as there is no way to perform the abilities or visually represent them in game. The rules of elemental chess are as follows:

1) The game is complete when the winning side captures the other's king. Checkmate is not relevant to elemental chess and a player does not have to move out of check. Stalemate does not exist.

2) There is no en passant in elemental chess.

3) If a player uses a piece's ability, that consumes the turn. A player may not move a piece and use an ability in the same turn.

4) The pieces and their abilities are as follows:

Earth Pawn – Moves only one square forward when not capturing, captures like a normal chess pawn. Ability - Protect: Makes a bordering friendly piece invulnerable for one turn.

Fire Pawn – Moves like a pawn in normal chess. Ability - Incinerate: trades one-for-one with piece in square directly in front.

Water Pawn – Moves like a pawn in normal chess, but can also move backwards one square. Ability - Douse: Makes an adjacent enemy piece unable to use ability next turn.

Earth Knight – Moves like a knight in normal chess. Ability - Trample: Destroys all pieces within one square.

Fire Knight – Moves like a knight in normal chess. Ability - Ring of fire: All adjacent enemies are unable to move next turn.

Water Knight – Moves like a knight in normal chess. Ability - Glaciate: All adjacent enemies unable to use abilities.

Earth Bishop – Moves like a bishop in normal chess. Ability - Mud shot: Kills any piece from range in a diagonal within 3 squares.

Fire Bishop – Moves like a bishop in normal chess. Ability - Fire ball: Kills all pieces within a single diagonal direction.

Water Bishop - Moves like a bishop in normal chess. Ability - Well of revival: Revives a captured pawn, place within one square of this piece.

Earth Rook – Moves like a rook in normal chess. Ability - Quicksand: Roots an uninterrupted enemy piece in any horizontal/vertical direction for 3 turns.

Fire Rook – Moves like a rook in normal chess. Ability - Volcanic eruption: Self destructs and destroys all pieces within a two square radius.

Water Rook - Moves like a rook in normal chess. Ability - Flash flood: Destroys all pieces in one horizontal and one vertical direction.

Earth Queen – Moves like a queen in normal chess. Ability - Rock Slide: Kills 3 random opponent pieces and self-destructs in the process.

Fire Queen – Moves like a queen in normal chess. Ability - Inferno: Kills all pieces in all horizontal, vertical, and diagonal directions, self-destructing in the process.

Water Queen – Moves like a queen in normal chess. Ability - Blizzard: All pieces in any horizontal, vertical, and diagonal directions cannot move for 3 turns.

Earth King – Moves like a king in normal chess. Ability - Sentinel: King is invulnerable for 3 turns. Cannot be used consecutively.

Fire King – Moves like a king in normal chess. Ability - Flame body: Anyone who attacks a piece adjacent to this piece for next 3 turns dies.

Water King – Moves like a king in normal chess. Ability - Formless: King can slip away and teleport to any square on the board. Can only be used once per 3 turns.
