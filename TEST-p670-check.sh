#!/bin/sh
# TEST check of the parallel builds proof
sleep 240
n=$(ls TEST-p670-*.txt | wc -l)
echo "TEST files: $n"
test "$n" -ge 1
