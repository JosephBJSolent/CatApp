class Cat (val name: String, var age: Int, var weight: Int) {

    public fun walk(distance: Int) : Boolean
    {
        if(weight - distance >= 5) {
            weight -= distance
            return true
        }
        return false
    }

    public fun eat(amount: Int) : Boolean {
        var newWeight = weight + amount
        if (newWeight >= 20){
            return false
        }
        else{
            weight = newWeight
            return true
        }
    }

    override fun toString() : String {
        return "Name: $name Age: $age Weight: $weight"
    }
}
