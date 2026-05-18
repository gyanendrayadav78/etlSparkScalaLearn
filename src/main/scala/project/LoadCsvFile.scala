package project

import org.apache.spark.sql.SparkSession
import org.apache.spark.sql.functions._

object LoadCsvFile {

  def main(args: Array[String]): Unit = {
    val spark = SparkSession.builder().appName("abc").master("local[*]").getOrCreate()
    spark.sparkContext.setLogLevel("ERROR")

    val path = "C:\\Users\\rakes\\IdeaProjects\\etlSparkScalaLearn\\src\\main\\scala\\data.csv"

    val df = spark.read.option("header", "true").csv(path).cache()
    println(df.count())


    df
      .filter(col("address").startsWith("b"))
      .groupBy("address")
      .agg(count("id").as("people_count"))
    .show(false)



    scala.io.StdIn.readInt()
  }
}
