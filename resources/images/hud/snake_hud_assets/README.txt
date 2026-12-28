AZTEC SNAKE - HUD ASSETS
All artwork is transparent PNG, designed for nearest-neighbor rendering.

HEALTH
  health/heart_full_60x60.png  - filled heart
  health/heart_empty_60x60.png - depleted heart
  Draw two 60x60 images; swap full/empty without changing their positions.
  Suggested positions for a 1920x1080 arena: (120,18) and (188,18).

SCORE
  score/score_hud_360x80.png - label and empty dark value field.
  Place the changing number centered near local coordinate (232,40).
  Keep the score text as a separate Java text object. Suggested warm gold #FFE18A.
  Suggested plaque top-left: (1440,8) in a 1920x1080 arena.

TIMER
  timer/food_60px/maize_food_10.png through maize_food_01.png
    Ready-to-display 60x60 food sprites, with smaller (40x40) maize and the
    countdown ring together. One per second remaining; remove at 0 seconds.
    These fit a single 60x60 gameplay tile.

  timer/overlay_80px/maize_timer_10.png through maize_timer_00.png
    Separate 80x80 rings with a transparent center. Center over your existing
    60x60 maize at tileX-10, tileY-10. This version extends outside the tile.
    An unlit bronze track shows the elapsed portion; 00 is fully unlit.
    Remove the original food and overlay when the time reaches zero.

  Use the ceiling of elapsed time remaining in seconds to select the frame.
  Frame 10 is fully illuminated, and frame 01 has only the last segment lit.
  All countdown frames have consistent bounding boxes. Frame the food's position
  independently of any visual animation so collision stays unchanged.
