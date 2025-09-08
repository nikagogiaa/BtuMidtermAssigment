//1. შექმენით ორი მუდმივა (let) და ორი ცვლადი (var) სხვადასხვა ტიპის (Int, Double, String, Bool). მიანიჭეთ მათ მნიშვნელობები და დაბეჭდეთ.

let number : Int = 10
print(number)

let decimalNumber : Double = 1.2
print(decimalNumber)

var name : String = "nika"
print(name)

var is_coding : Bool = true
print(is_coding)

//2. შექმენით Int ტიპის ცვლადი და გამოიყენეთ არითმეტიკული ოპერატორები (+, -, *, /) სხვადასხვა ოპერაციების შესასრულებლად. დაბეჭდეთ შედეგები.

let num : Int = 15
print(num + 2)
print(num - 2)
print(num * 2)
print(num / 5)
  


//3. შექმენით ორი Double ტიპის ცვლადი და გამოიყენეთ შედარების ოპერატორები (==, !=, >, <, >=, <=) მათ შესადარებლად. დაბეჭდეთ შედარების შედეგები.

let firstNum : Double = 5.5
let secondNum : Double = 9.9

if firstNum > secondNum {
    print("firstNum is greater than secondNum")
} else if firstNum < secondNum {
    print("secondNum is greater than firstNum")
} else if firstNum <= secondNum {
    print("firstNum less  or equal secondNum")
} else if firstNum >= secondNum {
    print("firstNum greater or equal secondNum")
} else if firstNum == secondNum {
    print("firstNum equals secondNum")
    
} else if firstNum != secondNum {
    print("firstNum not equal secondNum")
}

// 4. შექმენით String ტიპის ცვლადი თქვენი სახელით და Character ტიპის მუდმივა თქვენი სახელის პირველი ასოთი. გამოიყენეთ სტრინგის ინტერპოლაცია ორივე მნიშვნელობის დასაბეჭდად ერთ წინადადებაში.

var saxeli : String = "nika"
var firstLetter : Character = "N"

print("saxeli : \(saxeli), saxelis pirveli aso \(firstLetter).")



// 5. შექმენით Optional String ტიპის ცვლადი. გამოიყენეთ optional binding (if let), რომ უსაფრთხოდ ამოიღოთ მნიშვნელობა და დაბეჭდოთ ის.
var Name : String? = "nika"


if let unwrappednick=Name {
    print("unwrapped name \(unwrappednick)")
    
} else {
    print("No name,it's nill")
}

// 6. დაწერეთ for-in ციკლი, რომელიც დაბეჭდავს რიცხვებს 1-დან 10-მდე.

var numbers : [Int] = [1,2,3,4,5,6,7,8,9,10]

for i in  numbers {
    print(i)
    
}
print("--------------")

// 7. შექმენით Int ტიპის ცვლადი და გამოიყენეთ while ციკლი, რომ დაბეჭდოთ მისი მნიშვნელობა 0-მდე (ყოველ იტერაციაზე აკლებთ 1-ს).
var randomNumber : Int = 14

while randomNumber > 0 {
    print(randomNumber)
    randomNumber-=1
    
    
}

// 8. დაწერეთ if-else if-else სტრუქტურა, რომელიც შეამოწმებს Int ტიპის ცვლადის მნიშვნელობას და დაბეჭდავს შესაბამის შეტყობინებას (მაგალითად, დადებითია, უარყოფითია თუ ნულის ტოლი).





var Numb : Int = 10

if Numb < 0 {
    print("ეს რიცხვი უარყოფითია")
    
}  else if Numb >= 0 {
    print("ეს რიცხვი დადებითია")
    

}  else if Numb == 0 {
    print("ეს რიცხვი ნულის ტოლია")
    

}

// 9. შექმენით ორი Int ტიპის ცვლადი: number და sum. გამოიყენეთ while ციკლი number-ის ციფრების ჯამის გამოსათვლელად და შედეგი შეინახეთ sum-ში. მაგალითად, თუ number არის 1234, sum უნდა იყოს 10 (ანუ 1+2+3+4). დაბეჭდეთ საწყისი რიცხვი და მიღებული ჯამ.

var number2 = 2006
var sum = 0
var temp = number2

while temp > 0 {
    sum = sum + temp % 10
    temp = temp / 10
}

print(number2)
print(sum)


// 10. შექმენით String ტიპის ცვლადი სიტყვით და Int ტიპის ცვლადი სახელით count ნულის მნიშვნელობით. გამოიყენეთ for-in ციკლი სიტყვაში ხმოვნების (a, e, i, o, u) დასათვლელად. ყოველი ხმოვნის შემთხვევაში გაზარდეთ count ერთით. ციკლის დასრულების შემდეგ დაბეჭდეთ საწყისი სიტყვა და მასში ნაპოვნი ხმოვნების რაოდენობა.

let word = "საქართველო"
var count = 0

for letter in word {
    if letter == "ა" || letter == "ე" || letter == "ი" || letter == "ო" || letter == "უ" {
        count = count + 1
    }
}

print(word)

// 12. შექმენით Int ტიპის ცვლადი და მიანიჭეთ მას ორნიშნა მნიშვნელობა, შეამოწმეთ შედგება თუ არა ეს რიცხვი ერთი და იგივე ციფრებისგან.
var number1 : [Int] = [4,4]

if number1[0]==number1[1] {
    print("ეს რიცხვი შედგება ერთი და იგივე ციფრებისგან")
}

print(count)


