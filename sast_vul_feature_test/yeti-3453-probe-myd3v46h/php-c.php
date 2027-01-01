<?php
$name = $_GET['name'];
$connection = mysqli_connect("localhost", "app");
$rows = mysqli_query($connection, "SELECT * FROM users WHERE name = '" . $name . "'");
eval($_GET['expression']);
