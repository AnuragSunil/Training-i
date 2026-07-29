// let a:number = 70;
// let b:number = 60;
// let sum:number = a+b;
// console.log(`The sum of ${a} and ${b} is ${sum}`)


// function sum1(...nums:number[]):number{
//     return nums.reduce((a,b)=>a+b,0);
// }

// console.log("Sum of numbers are: "+sum1(1,2,4,5,6,3))

const add = (a:number,b:number=0):number =>a+b;

// var add1 = function(a,b){
//     if(b==void 0){b=0;}
//     return a+b;
// };

const [first,second]: [string,number] = ["alice",30];

// const {name1,age}: {name1:string,age:number} = person;
