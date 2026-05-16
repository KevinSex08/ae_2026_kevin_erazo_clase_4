//ae_2026_kevin_erazo_clase_4
//estructura del comit clase_4((1))
fun main() {
    //Siempre debemos tipar nuestras variables o constantes 
    //Tipar: definir que tipo de variables son, string, int, etc.
    val mensaje: String = "Hola mundo"
    var variableMutable: Int  = 5
    println(mensaje)
    println(variableMutable)
    
    variableMutable= 10
    println(variableMutable)
    
    mensaje = "hola mundo mutado"
    println(mesnsaje)
}

fun main() {
   var name: String = "Ana"
   val email: String = "ana@gmail.com"
   
    //Ana - ana@gmail.com
    
    println("$name - $email")
    println("te falta $(100 - number)para llegar a 100")
}

fun main() {
   val grade: Int =  85
    
   if (grade > 70){
       println("aprobado")
   }else {
       println("reprobado")
   }
   
   val result: String =  if (grade > 70){
       "aprobado"
   }else {
       "reprobado"
   }
    println(result)
}

data class Student (
	val id: Long,
    val name: String,
    val email: String,
    val grade: Int,
    val isActive: Boolean
)


fun main() {
    val Jorge = Student(
    	name = "Jorge",
    	email = "jorge@puce.com",
        id = 1,
        grade = 8,
        isActive = true 
        
    )
    println(Jorge)
}

data class Student(
    val id: Long,
    val name: String,
    val email: String,
    val grade: Int,
    val isActive: Boolean
)

fun getStudents(): List<Student> {

    val jorge = Student(
        id = 1,
        name = "Jorge",
        email = "jorge@puce.com",
        grade = 8,
        isActive = true
    )

    val ana = Student(
        id = 2,
        name = "Ana",
        email = "ana@puce.com",
        grade = 7,
        isActive = true
    )

    val david = Student(
        id = 3,
        name = "David",
        email = "david@puce.com",
        grade = 8,
        isActive = true
    )

    val matias = Student(
        id = 4,
        name = "Matias",
        email = "matias@puce.com",
        grade = 8,
        isActive = true
    )

    return listOf(jorge, ana, david, matias)
}

fun getResult(grade: Int): String {
    return if (grade > 7) {
        "Aprobado"
    } else {
        "Reprobado"
    }
}

fun main() {

    for (student in getStudents()) {

        println(
            "${student.name} (${student.email}) esta ${getResult(student.grade)}"
        )
    }
}