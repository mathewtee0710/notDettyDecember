function calculatePay(successful) {
    let rate;
    if (successful < 50) {
        rate = 160;
    } else if (successful < 60) {
        rate = 200;
    } else if (successful < 70) {
        rate = 250;
    } else {
        rate = 500;
    }
    return successful * rate + 5000;
    }
console.log(calculatePay(80));
console.log(calculatePay(25));    