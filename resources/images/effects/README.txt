AZTEC SNAKE - ADDITIONAL EFFECTS PACK
Assets and placement coordinates below assume a 1920x1080 arena and 60x60 gameplay tiles. All positions are relative to the arena's own top-left corner (add your canvas padding if applicable).

FLOATING POINTS
  floating_points/points_plus_1_72x60.png -- if normal food awards one point.
  floating_points/points_plus_3_72x60.png -- if Golden Maize awards three points.
  Both are transparent. Center the popup over an eaten food item and move it upward for about 500 ms before removing it.
  If your actual point values differ, use the gold/jade 120x48 flourish sprites instead. The middle is transparent; draw your dynamic score text centered at local (60,24). Move the graphic and text together.

FOOD SPAWN
  food_spawn/spawn_01_60x60.png through spawn_04_60x60.png
  Transparent frames for a short expanding gold-and-jade particle burst. Draw at the spawning food's own tile coordinates. Show each frame for around 65 ms, then remove the effect.

TORCHES
  torches/{top_left,top_right,bottom_left,bottom_right}/torch_01.png through torch_06.png
  Each frame is an intentionally OPAQUE 106x106 corner replacement patch: the original flame is covered, so it cannot show underneath, and the original corner edges are retained. The rest of the arena is unchanged.
  These patches match arena1_reference_1920x1080.png (included, same artwork resized to 1920x1080 for alignment).
  Corner top-left coordinates: (0,0), (1814,0), (0,974), (1814,974).
  Loop frames 01-06 every ~110 ms, independently of the game movement tick. Offset each corner's frame index so the torches do not all flicker in sync. Preload the sprites; swap the picture at a fixed position, without stacking successive frames.
  If your actual arena rendering uses a different size or crop, adjust dimensions and placement proportionately; you may see a seam if the arena is resized with a different filter.

NEW HIGH SCORE
  overlays/new_high_score_1000x400.png -- transparent panel; centered top-left (460,340).
  The value field is blank so you can display the actual record. Suggested local center (500,285); screen center (960,625).

PAUSE
  overlays/pause_800x220.png -- transparent panel; centered top-left (560,430).
  No keys or buttons are baked into the overlay. Use your existing menu logic and controls prompts if needed.
