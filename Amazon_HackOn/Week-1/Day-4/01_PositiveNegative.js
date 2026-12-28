const n=Number(process.argv[2]??0);
if(!Number.isFinite(n)) console.log("Please enter a valid number");
else if(n>0) console.log("Positive");
else if(n<0) console.log("Negative");
else console.log("Zero");
