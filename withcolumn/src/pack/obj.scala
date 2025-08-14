package pack

import org.apache.spark.SparkConf
import org.apache.spark.SparkContext
import org.apache.spark.sql
import org.apache.spark.sql.SparkSession
import org.apache.spark.sql.expressions._
import org.apache.spark.sql.functions._
import org.apache.spark.sql.types._
import org.apache.spark.sql.{SparkSession,Row}

object obj {
  
def main (args:Array[String]): Unit={
  
  val conf= new SparkConf()
                          .setAppName("first")
                          .setMaster("local[*]")
                          .set("spark.driver.host", "localhost")
                          .set("spark.driver.allowMultipleContexts", "true")
   val sc= new SparkContext(conf)
  sc.setLogLevel("ERROR")     
   val spark=SparkSession.builder().getOrCreate()
   import spark.implicits._
  
  val data1= Seq(
                  (1,"raj"),
                  (2,"ravi"),
                  (3,"rani"),
                  (5,"roy")
                  ).toDF("id","name")
     data1.show() 
   val data2= Seq(
                  (1,"mobile"),
                  (3,"laptop"),
                  (7,"mouse")
                  
                  ).toDF("id","product")
     data2.show() 
     val exceptid= data1.join(data2,Seq("id"),"left_anti")
     exceptid.show()
}
}