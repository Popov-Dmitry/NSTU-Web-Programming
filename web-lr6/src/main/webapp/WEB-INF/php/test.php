<?php

$answers = array("httpd.conf", "extra", "All", "None");
$checkedAnswers = array("верно", "верно", "верно", "верно");

$i = 0;
foreach($_REQUEST as $k=>$v) {
    if($v == $answers[$i]) {
        $checkedAnswers[$i] = "верно";
    }
    else {
        $checkedAnswers[$i] = "не верно";
    }
    $i++;
}

echo "<html>
<head>
<title>Результаты тестирования</title>
</head>
<body>
    <p>Вы ответили $checkedAnswers[0] на 1 вопрос</p>
    <p>Вы ответили $checkedAnswers[1] на 2 вопрос</p>
    <p>Вы ответили $checkedAnswers[2] на 3 вопрос</p>
    <p>Вы ответили $checkedAnswers[3] на 4 вопрос</p>
</body>
</html>";

?>
