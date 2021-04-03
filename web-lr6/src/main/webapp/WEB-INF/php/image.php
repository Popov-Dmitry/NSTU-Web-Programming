<?php
$image = imagecreatetruecolor(200, 200); // квадрат

imagefill($image, 0, 0, imagecolorallocate($image, 255, 255, 255));
session_start();
$result = $_SESSION['result'];

imagefilledarc($image, 100, 100, 200, 200, $result[0], $result[1] ,
    imagecolorallocate($image, 0, 255, 0), IMG_ARC_PIE);
if($result[1] != 360)
{
    imagefilledarc($image, 100, 100, 200, 200, $result[2], $result[3] ,
        imagecolorallocate($image, 255, 0, 0), IMG_ARC_PIE);
}
imagefilledarc($image, 100, 100, 100, 100, 0, 360 ,
    imagecolorallocate($image, 255, 255, 255), IMG_ARC_PIE);


header('Content-type: image/png');
imagepng($image);

imagedestroy($image);
?>