"use strict";
// let a:number = 70;
// let b:number = 60;
// let sum:number = a+b;
// console.log(`The sum of ${a} and ${b} is ${sum}`)
function sum(...nums) {
    return nums.reduce((a, b) => a + b, 0);
}
console.log("Sum of numbers are: " + sum(1, 2, 4, 5, 6, 3));
