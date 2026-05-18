package project

import org.apache.spark.sql.SparkSession

object MyFirstSparkClass {
  def main(args: Array[String]): Unit = {
    val spark = SparkSession
      .builder()
      .appName("MyFirstSparkClass")
      .master("local[*]")
      .getOrCreate()

    val data = Seq((1,"Aman"),(2, "gyan"))
    import spark.implicits._
    val df = data.toDF("id","name")
    df.show()
  }

}
