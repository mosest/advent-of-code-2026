
# Index 

|                        |   | Working&#160;Date | Puzzle                                                                             | Tack                                      | 
|------------------------|---|-------------------|------------------------------------------------------------------------------------|-------------------------------------------|
| ✨&#160;**Dec&#160;1**  | ⭐⭐ | Dec 1           | Identify the three most/least common IDs in the list.                          | `HashMap`                                        | 
| ✨&#160;**Dec&#160;2**  | ⭐⭐ | Dec 2           | Determine distance traveled through a pattern| `ASCII` and math                                   | 
| ✨&#160;**Dec&#160;3**  | ⭐⭐ | Dec 3<br>Dec 4<br>Dec 5          | Count squares in a 2D array | Traverse the array and treat your current position as the top-left of a square, then evaluate                         | 
| ✨&#160;**Dec&#160;4**  | ⭐⭐ | Dec 5<br>Dec 6<br>Dec 7           | Count how few characters you need to print a string, with unknown `?`s  | Recursion in Part 1<br><br>Iteratively "stacking strings" in Part 2| 
| ✨&#160;**Dec&#160;5**         | ⭐⭐ | Dec 7<br>Dec 8                 | Press buttons on a fancy microwave and find every number you could possibly end up with                                                                                   | Iterate through all button permutations and keep track with a `HashMap` to ensure distinction<br><br>Same process but with recursion in Part 2                                          | 
| ✨&#160;**Dec&#160;6**         | ⭐⚪ | Dec 8<br>Dec 9               | Given nodes ("lights") and connections, figure out which light is right in the middle of the grid                                                                                   | Remove all outer nodes until one remains<br><br><br>TBA                                          | 
| **Dec&#160;7**         | ⚪⚪ |                   |                                                                                    |                                           | 
| **Dec&#160;8**         | ⚪⚪ |                   |                                                                                    |                                           | 
| **Dec&#160;9**         | ⚪⚪ |                   |                                                                                    |                                           | 
| **Dec&#160;10**        | ⚪⚪ |                   |                                                                                    |                                           | 
| **Dec&#160;11**        | ⚪⚪ |                   |                                                                                    |                                           | 
| **Dec&#160;12**        | ⚪⚪ |                   |                                                                                    |                                           |

### Day 1: Dusty Shed

|                 | Part One    | Part Two   |
|-----------------|-------------|------------|
| **Difficulty**  | ⭐⭐⚪⚪⚪ Rusty     | ⭐⭐⚪⚪⚪    |
| **Fun**         | ⭐⭐⭐⚪⚪ First day excitement, mixed with the post-Thanksgiving slump    | ⭐⭐⭐⚪⚪   |
| **Description** | Given a list of IDs, find the 3 most common IDs in the list.            | Find the 3 LEAST common IDs in the list.           |
| **Method**      | Just a basic map   | |
| **Trip-Ups**    | I'm rusty!! I debugged for a few mins before realizing I'd set the practice input to only use the first 10 lines. :P Tee hee.           |            |
|   | 📺 *RuPaul's Drag Race, Season 18*    | 📺 *RuPaul's Drag Race, Season 18*   |
|                 | Merry Christmas and happy Advent of Code!! I am so excited to be doing this again, it's my favorite time of year! <3            | I thought that the Part 2 spin would be to find the 30 most common IDs, but they flipped the sign on me.           |

### Day 2: Fulminating Farmland

|                 | Part One    | Part Two   |
|-----------------|-------------|------------|
| **Difficulty**  | ⭐⚪⚪⚪⚪      | ⭐⭐⚪⚪⚪    |
| **Fun**         | ⭐⭐⭐⚪⚪ Just happy to be here     | ⭐⭐⭐⭐⚪ MATH! |
| **Description** | Given a pattern and directions, determine distance traveled, including wrapping around the pattern to the beginning          | Maximize distance by altering pattern          |
| **Method**      | I just used the ASCII values of 'a' through 'f'. Not very imaginative but easy peasy!   | I ended up just making a `<Char, Integer> HashMap` to tie each color to its occurrence count, then mostly just multiplied by 6 a lot. |
| **Trip-Ups**    | When choosing my starting character, I accidentally put it as 'r' even though I converted 'r' to 'a'. Silly          | Trying to clean up some code and swapped a `<= 0` to a `< 0`. Rrrrgh. Also math troubles. Shoulda written more tests for the small stuff.          |
|                   | 📺 *Psych, Season 01*                                                                                                                              | 🎵 *Dirty Bombs - Grayscale*                                                                                                                                                                                      |
|                 | I am tired tonight!! Part 2 will wait until probably Thursday, because tomorrow is busy busy for me. Finals!         | I liked this one!! I love the ones where you can use math to avoid a lot of iterations.          |

### Day 3: Foggy Forest

|                 | Part One    | Part Two   |
|-----------------|-------------|------------|
| **Difficulty**  | ⭐⭐⚪⚪⚪      | ⭐⭐⭐⭐⚪ Beer + math did not mix on this day LOL  |
| **Fun**         | ⭐⭐⭐⭐⚪    | ⭐⭐⭐⭐⭐ I love it when I get to rubber-duck with people on the whiteboard ☺️ |
| **Description** | Given a 2D array of trees, find the trees that are laid out in a square on the grid; then count the number of squares     | Now find all the squares, even if they're not aligned with the grid!          |
| **Method**      | The basics: a 2D char array and a handful of for-loops| An extra for-loop that goes through degree of rotation <br><br>(Basically, degree of rotation is how much of a travel distance I split up as movement in the X axis vs Y axis)<br><br>A system of equations in order to get the actual coordinates of the 4 trees|
| **Trip-Ups**    | None       | (1) For the life of me I couldn't figure out the indexes for checking rotated squares!<br/><br>(2) I started my `sideLength` at 2 like I did in part 1, but then the way I did my rotation using that value actually precluded me from getting the 2x2 rotated squares     |
|                   | 🎵 *Garden In The Bones - Periphery*                                                                                                                            | 🎥 *O Brother, Where Art Thou* <br><br> 🎵 *1980s - Ethan Dufault*                                                                                                                                                                                    |
|                 | Classic AoC, we're at the 2D char arrays again! It's funny how every year I forget how to manipulate them. I always fall into the same row-column pitfalls. I guess because I'm rushing and not paying attention    | Drink: <br><br>(1) when a character says a word with 3+ syllables; <br>(2) when Dapper Dan Pomade shows up or is mentioned; <br>(3) when a folk song starts; <br>(4) when Everett fusses over his hair; <br>(5) when Everett tells a clear lie; <br>(6) when you spot an obvious nod to The Odyssey. <br><br>Finish your drink upon: "I'm not sure that's Pete" |

### Day 4: Perilous Pier

|                 | Part One    | Part Two   |
|-----------------|-------------|------------|
| **Difficulty**  | ⭐⭐⭐⭐⚪ Stubbornness is my downfall     | ⭐⚪⚪⚪⚪ |
| **Fun**         | ⭐⭐⭐⚪⚪ Very enjoyable but I wouldn't skip the gym for it   | ⭐⭐⭐⭐⚪ At peace; the evil (recursion) has been defeated |
| **Description** | Given a list of barcodes (ex. `??b?rg?b`), figure out how few characters are needed to print it, if the print loops  | The list of barcodes is now one big barcode. I call this the recursion-breaker         |
| **Method**      | Recursively replace a `?` with a letter already in the barcode| Iteratively take the first `i`-length substring and stack it on top of the barcode over and over. <br><br>If the char on top/bottom is a `?` and its partner isn't, just overwrite the `?` char and keep going. <br><br>If you've made it to the end of the barcode, `i` is a valid solution.|
| **Trip-Ups**    | I banged my head against the wall for a couple days trying to get this to work with a for-loop and some string manipulation.<br><br>Eventually I gave up and made a deal with the Recursion Devil to get the star.     | None  |
|                   | 🎵 *Scarlet - Periphery*                                                                                                                            |  🎵 *Craving - Victors*                                                                                                                                                                                    |
|                 | Today I learned that there is a subreddit for Advent of Code! I will visit it once I'm done with all the puzzles. Unfortunately my horrible pride just can't afford for any tactics to be spoiled. | I KNEW I didn't have to do recursion to win this one!!! I feel vindicated!|

### Day 5: Rhythmic Factory

|                 | Part One    | Part Two   |
|-----------------|-------------|------------|
| **Difficulty**  | ⭐⭐⚪⚪⚪ A gentle puzzle   | ⭐⚪⚪⚪⚪ I'm getting my sea legs! (Every time I say this phrase I want to say, "I'm getting my water wings!")|
| **Fun**         | ⭐⭐⭐⚪⚪| ⭐⭐⭐⚪⚪ ️ |
| **Description** | Fancy microwave has fancy buttons. Find all the numbers you can reach by pressing exactly 3 buttons.    | Press as many buttons as you want, but if there are more than 4 digits, the button will do nothing. Now find all possible outcomes         |
| **Method**      | `class Button`, `enum ButtonType`, a triple for-loop for 3 buttons exactly | |
| **Trip-Ups**    | Nothing! Just a little time and patience :)      |   |
|                   | 🎵 *VICTORS Discography*                                                                                                                            |  🎵 *Listening to nothing*                                                                                                                                                                                    |
|                 | I'm tired and my arms hurt `(v_v' )`. Goodnight world 🌕| This was a quick one. I really love the easy days.|

### Day 6: Obscured Airfield

|                 | Part One    | Part Two   |
|-----------------|-------------|------------|
| **Difficulty**  | ⭐⭐⭐⭐⚪      | ⚪⚪⚪⚪⚪ |
| **Fun**         | ⭐⭐⭐⭐⚪    | ⚪⚪⚪⚪⚪ ️ |
| **Description** | Given nodes ("lights") and connections, figure out which light is right in the middle of the grid    |          |
| **Method**      | Build a node map, and then remove outer nodes until only one remains| |
| **Trip-Ups**    | Attempted to cut corners twice. <br><br>First, I didn't want to track the connections, only the number of connections, but then I realized that I would screw myself over if there were repeat connections in the input.<br><br>Then, I didn't want to make a Node class, so I tried to make it work with `Set`s and that was just too unwieldy.      |   |
|                   | 🎵 *Silence again*                                                                                                                            |  🎵 *X - Y*                                                                                                                                                                                    |
|                 | This one was fun too!! I really love when the trick isn't to know some secret programming tool but to puzzle it out.<br><br>Special thanks to Eddie, whose NyQuil-addled brain helped me figure out what to do here. | |

[//]: # (### Day 4: Perilous Pier)

[//]: # ()
[//]: # (|                 | Part One    | Part Two   |)

[//]: # (|-----------------|-------------|------------|)

[//]: # (| **Difficulty**  | ⚪⚪⚪⚪⚪      | ⚪⚪⚪⚪⚪ |)

[//]: # (| **Fun**         | ⚪⚪⚪⚪⚪    | ⚪⚪⚪⚪⚪ ️ |)

[//]: # (| **Description** |     |          |)

[//]: # (| **Method**      | | |)

[//]: # (| **Trip-Ups**    |       |   |)

[//]: # (|                   | 🎵 *X - Y*                                                                                                                            |  🎵 *X - Y*                                                                                                                                                                                    |)

[//]: # (|                 || |)

