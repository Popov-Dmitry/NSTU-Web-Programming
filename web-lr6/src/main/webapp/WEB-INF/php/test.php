<?php

$answers = array("httpd.conf", "extra", "All", "None");
$checkedAnswers = array(0, 0, 0, 0);
$response = array("верно", "верно", "верно");

$i = 0;
foreach($_REQUEST as $k=>$v) {
    if($v == $answers[$i]) {
        if($i < 2) {
            $response[$i] = "верно";
        }
        $checkedAnswers[$i] = 1;
    }
    else {
        if($i < 2) {
            $response[$i] = "не верно";
        }
        $checkedAnswers[$i] = 0;
    }
    $i++;
}

if($i == 4 && $checkedAnswers[2] == 1 && $checkedAnswers[3] == 1) {
    $response[2] = "верно";
}
else {
    $response[2] = "не верно";
}

echo "<html>
<head>
<title>Результаты тестирования</title>
</head>
<body>
    <p>Вы ответили $response[0] на 1 вопрос</p>
    <p>Вы ответили $response[1] на 2 вопрос</p>
    <p>Вы ответили $response[2] на 3 вопрос</p>
</body>
</html>";

?>
