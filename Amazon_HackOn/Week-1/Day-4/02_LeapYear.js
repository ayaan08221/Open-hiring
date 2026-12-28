const year=Number(process.argv[2]??2000);
const leap=Number.isInteger(year)&&(year%400===0||(year%4===0&&year%100!==0));
console.log(Number.isInteger(year)&&year>0?(leap?"Leap year":"Not a leap year"):"Enter a valid positive year");
