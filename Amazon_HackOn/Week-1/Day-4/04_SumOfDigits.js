const raw=process.argv[2]??"12345";
if(!/^-?\d+$/.test(raw)) console.log("Enter a valid integer");
else {let n=Math.abs(Number(raw)),sum=0;while(n>0){sum+=n%10;n=Math.floor(n/10);}console.log("Sum of digits:",sum);}
