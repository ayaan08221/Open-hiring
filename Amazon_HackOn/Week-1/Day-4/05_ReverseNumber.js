const raw=process.argv[2]??"12345";
if(!/^-?\d+$/.test(raw)) console.log("Enter a valid integer");
else {const sign=raw.startsWith("-")?"-":"";const reversed=raw.replace("-","").split("").reverse().join("").replace(/^0+(?=\d)/,"");console.log("Reversed number:",sign+reversed);}
