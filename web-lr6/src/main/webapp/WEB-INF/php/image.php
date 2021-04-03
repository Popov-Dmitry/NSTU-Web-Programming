<?php
// создание изображения
$image = imagecreatetruecolor(200, 200); // квадрат

// Закрашивание фона выбранным цветом.
imagefill($image, 0, 0, imagecolorallocate($image, 0, 0, 0));

//imagefilledarc — Рисование и заливка дуги
imagefilledarc($image, 100, 100, 200, 200, 0, 180 ,
    imagecolorallocate($image, 0xC0, 0xC0, 0xC0), IMG_ARC_PIE); // Расположение в черном квадрате
imagefilledarc($image, 100, 100, 200, 200, 180, 360 ,
    imagecolorallocate($image, 0xFF, 0x00, 0x00), IMG_ARC_PIE);
imagefilledarc($image, 100, 100, 100, 100, 0, 360 ,
    imagecolorallocate($image, 0x00, 0x00, 0x00), IMG_ARC_PIE);


// вывод изображения
header('Content-type: image/png');
imagepng($image);
imagedestroy($image);
?>