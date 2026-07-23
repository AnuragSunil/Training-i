function greet() {
  console.log("good morning");
}

function start(func) {
  func();
}

// [1,2,3].forEach()
// start(greet);

// const c = setTimeout(()=>{
//     console.log('hey aaryan')
// },1000);
// clearTimeout(c);
// let count = 0;
// const d = setInterval(()=>{
//     console.log('hey aaryan3')
//     count++;
//     if(count>5){
//         clearInterval(d)
//     }
// },1000);
// // clearTimeout(d);

// console.log('hey arryan 2')

// function getData() {
//   return new Promise((resolve, object) => {
//     setTimeout(() => {
//       if (false) {
//         resolve("data recieved;");
//       } else {
//         resolve("data rejected");
//       }
//     }, 1000);
//   });
// }

// getData()
//   .then((data) => console.log(data))
//   .catch((err) => console.log(err));

// fetch("https://jsonplaceholder.typicode.com/todos/1")
//     .then((res) => res.json())
//     .then((data) => {
//         console.log(data);

//         if (data.completed) {
//             console.log("Task is completed");
//         } else {
//             console.log("Task is not completed");
//         }
//     })
//     .catch((err) => console.log(err));

    fetch("https://jsonplaceholder.typicode.com/todos")
    .then(res => res.json())
    .then(data => data.filter(todo => todo.completed))
    .then(completed => completed.reduce((acc, curr) => acc + curr.id, 0))
    .then(sum => console.log(sum))
    .catch(err => console.log(err));


let arr3 = ["Anurag", "Smrati", "Sukanta", "Shristi", "Sweta", "AnotherName"];
arr3.pop();
arr3.forEach(element => {
  console.log(element);
});

arr3.push("Joshwa", "Kiran" );
arr3.sort();
console.log(arr3);