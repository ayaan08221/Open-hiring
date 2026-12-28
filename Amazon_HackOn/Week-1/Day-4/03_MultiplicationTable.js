const n=Number(process.argv[2]??5);
if(!Number.isInteger(n)) console.log("Enter an integer");
else for(let i=1;i<=10;i++) console.log(n+" x "+i+" = "+(n*i));
