// console.log("Hello, My name is Anurag");

// // Variables
// let a = 5;
// let b = 6.7;

// var c;

// console.log(a + b, c, a - b, a * b);

// // ====================================
// // for loop
// // ====================================

// console.log("\nFor Loop");

// for (let i = 1; i <= 5; i++) {
//     console.log(i);
// }

// // ====================================
// // while loop
// // ====================================

// console.log("\nWhile Loop");

// let i = 1;

// while (i <= 5) {
//     console.log(i);
//     i++;
// }

// // ====================================
// // do...while loop
// // ====================================

// console.log("\nDo While Loop");

// let j = 1;

// do {
//     console.log(j);
//     j++;
// } while (j <= 5);

// // ====================================
// // for...of (Arrays, Strings)
// // ====================================

// console.log("\nFor...of Loop");

let fruits = ["Apple", "Banana", "Mango"];

// for (let fruit of fruits) {
//     console.log(fruit);
// }

// // ====================================
// // for...in (Objects)
// // ====================================

// console.log("\nFor...in Loop");

// let student = {
//     name: "Anurag",
//     age: 22,
//     city: "Kochi"
// };

// for (let key in student) {
//     console.log(key + " : " + student[key]);
// }

// // ====================================
// // forEach()
// // ====================================

// console.log("\nforEach Loop");

// fruits.forEach(function (fruit, index) {
//     console.log(index + " : " + fruit);
// });

// // ====================================
// // forEach() using Arrow Function
// // ====================================

// console.log("\nforEach Arrow Function");

// fruits.forEach((fruit, index) => {
//     console.log(index + " : " + fruit);
// });

// function sum(a=10,b){
//     console.log(a+b);
//     return a+b;
// }

// console.log(sum(10,7));

// function closure(){
//     a2 = 5;
//     console.log(a2);
//     function inner(){
//         console.log(a2);
//     }
//     inner()
//     console.log(a2);
// }

// closure();


// let l = 5;
// var v = 6;
// {
//     let l = 10;
//     var v = 20;
//     console.log("Inside block, l:",l);
//     console.log("Inside block, v:",v);

// }
// console.log("Outside block, l:",l);
// console.log("Outside block, v:",v);

// let str = "Aaryan";

// console.log(str.includes("ryan"))
// console.log(str.toUpperCase())
// console.log(str.length)

arr = [1,true,null,"Anurag",9.8];

arr.forEach(e=> console.log(e));

let s= (a,b)=>{
    return a+b;
}
console.log(s(3,4));

if (typeof a ==="numbner"){
    console.log("a is a number");
}
arr.forEach(element)

let cal = {

    sum: (a, b) => a + b,

    sub: (a, b) => a - b,

    mul: (a, b) => a * b,

    div: (a, b) => a / b,


};

console.log(cal.sum(5, 3));
console.log(cal.sub(5, 3));
console.log(cal.mul(5, 3));
console.log(cal.div(10, 2));

//arr.filter(e => e%2 ==0).forEach=>consol.log(e))
arr.filter(e => typeof e === "number").map(e=> e*2).forEach(e =>console.log(e))
arr.sort()

arr.reduce((acc,e)=>{
    // console.log(acc,e);
    return acc+e
});

let arr = [10, 5, 2];

let cal = {

    sum: (...nums) => nums.reduce((acc, e) => acc + e, 0),

    sub: (...nums) => nums.reduce((acc, e) => acc - e),

    mul: (...nums) => nums.reduce((acc, e) => acc * e, 1),

    div: (...nums) => nums.reduce((acc, e) => acc / e)
};

console.log(cal.sum(10, 20, 30)); // 60
console.log(cal.sub(100, 20, 10)); // 70
console.log(cal.mul(2, 3, 4)); // 24
console.log(cal.div(100, 2, 5)); // 10