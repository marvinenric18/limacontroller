package APIService;

import APIService.data.AuthResponse;
import APIService.data.ErrorCode;
import APIService.data.ExportAuditTrailModel;
import APIService.data.ExportBookSaleReportModel;
import APIService.data.LoginModel;
import APIService.data.PaymentModel;
import APIService.data.PenaltyModel;
import APIService.data.PrintGrandModel;
import APIService.data.PrintReceiptModel;
import APIService.data.PrintXReadingModel;
import APIService.data.PrintZReadingModel;
import APIService.data.RfidModel;
import APIService.data.TransactionModel;
import APIService.data.XReadingModel;
import APIService.data.XZGetModel;
import APIService.data.ZReadingModel;
import Config.Config;
import Database.connection;
import io.socket.client.IO;
import io.socket.client.Socket;
import io.socket.client.IO.Options;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.naming.NamingException;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

@Path("v1")
public class APIService {
   static SimpleDateFormat date_12 = new SimpleDateFormat("MMMM dd, yyyy");
   static SimpleDateFormat time_12 = new SimpleDateFormat("hh:mm a");
   public static Integer z_id = 0;
   static SimpleDateFormat date_time = new SimpleDateFormat("MMMM dd, yyyy hh:mm a");
   static DateTimeFormatter time = DateTimeFormatter.ofPattern("HH:mm a");
   public static List<Integer> id_array = null;
   public static Integer classification_type_id = 0;
   public static String transaction_type = "";
   private static final Logger logger = LogManager.getLogger(APIService.class);
   public static String pm_id = null;
   public static String pi_id = null;
   public static String client_key = null;
   public static ArrayList<String> payment_method_allowed = null;
   public static String amount2 = null;
   public static Boolean is_fresh_data = false;
   public static String status_sp = "";
   public static Integer or_id = 0;
   public static String action = "";
   public static String sql = "";
   public static String sql2 = "";
   public static String sql3 = "";
   public static String sql4 = "";
   public static String sql5 = "";
   public static String sql6 = "";
   public static String sql7 = "";
   public static String sql8 = "";
   public static String sql9 = "";
   public static String sql10 = "";
   public static Integer user_id = null;
   public static String username = null;
   public static String password = null;
   public static String fullname = null;
   public static String description = "";
   public static String image_filename = "";
   public static String status = null;
   public static JSONObject result = null;
   public static JSONObject request = null;
   public static String card_number = null;
   public static String reason = "";
   public static String audit_date = "";
   public static Integer user_id_x = null;
   public static Integer or_start_x = null;
   public static Integer or_end_x = null;
   public static String start_date_x = null;
   public static String end_date_x = null;
   public static Double start_fund_x = null;
   public static Double end_fund_x = null;
   public static Double cash_in_drawer_x = null;
   public static Double short_or_over_x = null;
   public static String fullname_x = null;
   public static Integer print_count_x = null;
   public static Date report_date_x = null;
   public static Time report_time_x = null;
   public static Date report_date_z = null;
   public static Time report_time_z = null;
   public static Integer or_start_z = null;
   public static Integer or_end_z = null;
   public static String start_date_z = null;
   public static String end_date_z = null;
   public static Double previous_accumualated_sales_z = null;
   public static Double sales_of_the_day_z = null;
   public static Double present_accumulated_sales_z = null;
   public static Double vatable_sales_z = null;
   public static Double vat_amount_z = null;
   public static Double gross_amount_z = null;
   public static Double net_amount_z = null;
   public static Double cash_in_drawer_z = null;
   public static Double short_or_over_z = null;
   public static String fullname_z = null;
   public static String booksale_date = "";
   public static Integer book_sale_or_start = 0;
   public static Integer book_sale_or_end = 0;
   public static Double book_grand_accu_end_balance = 0.00;
   public static Double book_grand_accu_start_balance = 0.00;
   public static String sales_issue_manual_si_or = "";
   public static Double gross_sales_for_the_day = 0.0;
   public static Double vatable_sales = 0.00;
   public static Double vat_amount = 0.00;
   public static Double vat_exempt_sales = 0.00;
   public static Double zero_rated_sales = 0.00;
   public static Double vat_payable = 0.00;
   public static Double net_sales = 0.00;
   public static Double total_income = 0.00;
   public static Integer z_counter = 0;
   public static Date entry_time_date = null;
   public static Time entry_time_datetime = null;
   public static Double total_amount_due = 0.00;
   public static Double change = 0.00;
   public static Double paid_amount = 0.00;
   public static String company_name = "";
   public static String company_address = "";
   public static String tin = "";
   public static String accr_id = "";
   public static String description_e_journal = "";
   public static String company_name_sysnet = "";
   public static String company_address_sysnet = "";
   public static String tin_sysnet = "";
   public static String accr_id_sysnet = "";
   public static String app_name = "";
   public static String serial_number = "";
   public static String min = "";
   public static String terminal_number = "";
   public static String product_number = "";
   public static String accr_id_no = "";
   public static Date date_issued = null;
   public static String cashier_name = "";
   public static Integer or_number = 0;
   public static Integer receipt_num = 0;
   public static Integer action_id = 0;
   public static String fullname_decrypted_2 = "";
   public static JSONObject response = new JSONObject();
   public static ArrayList<JSONObject> type = null;
   public static String type_id = "";
   public static Integer penalty_amount = null;
   public static Integer amount = null;
   public static String entry_time = "";
   public static String entry_time_final = "";
   public static String entry_gate = "";
   public static String exit_time = "";
   public static String exit_gate = "";
   public static String sort = "";
   public static long last_id;
   public static int count = 0;
   public static JSONObject default_obj = null;
   public static JSONObject x_reading_obj = null;
   public static JSONObject z_reading_obj = null;
   public static ArrayList<ArrayList<JSONObject>> final_array = null;
   public static int total = 0;
   public static int final_total = 0;
   public static String gate = "";
   public static JSONObject types = null;
   public static String type_history = "";
   public static String cashier = "";
   public static ArrayList<String> cashier_array = null;
   public static int offset = 0;
   public static int vat_percentage = 0;
   public static int transaction_id = 0;
   public static int rfid_classification_type_id = 0;
   public static Integer rows_count = 0;
   public static int id = 0;
   public static ArrayList<JSONObject> result_data = null;
   public static JSONObject data = null;
   public static ArrayList<JSONObject> x_result_data = null;
   public static JSONObject x_data = null;
   public static ArrayList<JSONObject> z_result_data = null;
   public static JSONObject z_data = null;
   public static ArrayList<JSONObject> x_reading_array = null;
   public static ArrayList<JSONObject> z_reading_array = null;
   public static Integer or_start = 0;
   public static Integer or_end = 0;
   public static Double start_fund = 0.00;
   public static Double end_fund = 0.00;
   public static Date start_date = null;
   public static Date end_date = null;
   public static Double cash_in_drawer = 0.00;
   public static Double short_or_over = 0.00;
   public static Integer print_count = 0;
   static String skey = "Xzvz9PFo0okNOZoT0xjb6hfqkWn8u2Rb";
   static byte[] iv = "mhUr6dikJB7KNFQ4".getBytes();
   public static Integer last_transaction = 0;
   public static Integer total_transaction_records = 0;
   private static final int GPIO_PIN = 17;
   private static final DecimalFormat df = new DecimalFormat("0.00");

   @POST
   @Path("login")
   @Consumes({"application/json"})
   @Produces({"application/json"})
   public Object login(LoginModel loginmodel) {
      try {
         logger.info("Start Login API..");
         byte[] key = skey.getBytes();
         SecretKey originalKey = new SecretKeySpec(key, 0, key.length, "AES");
         byte[] cipherText = encrypt(loginmodel.username, originalKey, iv);
         connection con = new connection();
         con.connect();
         logger.info("Request data = {" + loginmodel.username + "," + loginmodel.password + "}");
         sql = "SELECT * FROM users where username = '" + Base64.getEncoder().encodeToString(cipherText) + "' AND password = '" + getMd5(loginmodel.password) + "' AND status = 'active'";
         logger.info("SQL: " + sql);
         con.rss = con.st.executeQuery(sql);
         con.pst = con.con.prepareStatement(sql);
         int row = 0;
         result = new JSONObject();
         if (!con.rss.next()) {
            con.rss.close();
            result.put("message", "not_record_found");
            result.put("status", "failed");
            logger.info("===============================");
            logger.info("RESPONSE:" + result);
            //con.close();
            return Response.status(Status.OK).entity(result).build();
         } else {
            do {
               user_id = con.rss.getInt("id");
               username = con.rss.getString("username");
               password = con.rss.getString("password");
            } while(con.rss.next());

            boolean isUsernameValid = Base64.getEncoder().encodeToString(cipherText).equals(username);
            logger.info("Username-inputuser: " + Base64.getEncoder().encodeToString(cipherText));
            logger.info("Username-database: " + username);
            if (!isUsernameValid) {
               logger.debug("input username invalid");
               AuthResponse response = new AuthResponse();
               response.setError(ErrorCode.INVALID_CLIENT);
               result.put("status", "invalid_user");
               logger.info("===============================");
               logger.info("RESPONSE: " + result);
               con.rss.close();
               //con.close();
               return Response.status(Status.OK).entity(result).build();
            } else {
               boolean isPasswordValid = getMd5(loginmodel.password).equals(password);
               if (!isPasswordValid) {
                  logger.debug("input password invalid");
                  AuthResponse response = new AuthResponse();
                  response.setError(ErrorCode.INVALID_CLIENT);
                  result.put("status", "invalid_user");
                  logger.info("===============================");
                  logger.info("RESPONSE: " + result);
                  con.rss.close();
                  //con.close();
                  return Response.status(Status.OK).entity(result).build();
               } else {
                  sql = "SELECT fullname FROM user_details where user_id = '" + user_id + "'";
                  con.rss = con.st.executeQuery(sql);

                  for(con.pst = con.con.prepareStatement(sql); con.rss.next(); fullname = con.rss.getString("fullname")) {
                  }

                  byte[] decrypt = Base64.getDecoder().decode(fullname);
                  String fullname_decrypted = decrypt(decrypt, originalKey, iv);
                  result.put("name", fullname_decrypted);
                  result.put("user_id", user_id);
                  result.put("status", "success");
                  logger.info("===============================");
                  logger.info("RESPONSE:" + result);
                  sql = "INSERT INTO audit_trails(user_id,rfid_transaction_record_id,action_id,reason,date_created) VALUES(" + user_id + ", null,1,'success to login the cashier',NOW())";
                  logger.info("SQL1: " + sql);
                  logger.info("SQL1: " + sql);
                  PreparedStatement st = con.con.prepareStatement(sql);
                  int rowCount = con.st.executeUpdate(sql);
                  con.close();
                  con.rss.close();
                  return Response.status(Status.OK).entity(result).build();
               }
            }
         }
      } catch (Exception var13) {
         JSONObject finalresponse = new JSONObject();
         finalresponse.put("status", "invalid_request");
         logger.info("Invalid Request.. " + var13.getStackTrace());
         logger.info("Response data: " + finalresponse);
         logger.info("===============================");
         logger.info("RESPONSE: " + finalresponse);
         return Response.status(Status.BAD_REQUEST).entity(finalresponse).build();
      }
   }

   @POST
   @Path("adminLogin")
   @Consumes({"application/json"})
   @Produces({"application/json"})
   public Object AdminLogin(LoginModel loginmodel) throws Exception {
      logger.info("Start Admin Login API..");
      byte[] key = skey.getBytes();
      SecretKey originalKey = new SecretKeySpec(key, 0, key.length, "AES");
      byte[] cipherText = encrypt(loginmodel.username, originalKey, iv);
      connection con = new connection();
      con.connect();
      logger.info("Request data = {" + loginmodel.username + "," + loginmodel.password + "}");
      sql = "SELECT * FROM users where username = '" + Base64.getEncoder().encodeToString(cipherText) + "' AND password = '" + getMd5(loginmodel.password) + "' AND status = 'active' AND user_type = 'admin'";
      logger.info("SQL: " + sql);
      con.rss = con.st.executeQuery(sql);
      con.pst = con.con.prepareStatement(sql);
      int card = 0;
      int row = 0;
      result = new JSONObject();
      if (!con.rss.next()) {
         con.close();
         con.rss.close();
         result.put("message", "no_record_found");
         result.put("status", "failed");
         logger.info("===============================");
         logger.info("RESPONSE:" + result);
         return Response.status(Status.OK).entity(result).build();
      } else {
         do {
            user_id = con.rss.getInt("id");
            username = con.rss.getString("username");
            password = con.rss.getString("password");
         } while(con.rss.next());

         boolean isPasswordValid = getMd5(loginmodel.password).equals(password);
         if (!isPasswordValid) {
            logger.debug("input password invalid");
            AuthResponse response = new AuthResponse();
            response.setError(ErrorCode.INVALID_CLIENT);
            result.put("status", "invalid_user");
            logger.info("===============================");
            logger.info("RESPONSE: " + result);
            return Response.status(Status.OK).entity(result).build();
         } else {
            sql = "SELECT fullname FROM user_details where user_id = '" + user_id + "'";
            con.rss = con.st.executeQuery(sql);

            for(con.pst = con.con.prepareStatement(sql); con.rss.next(); fullname = con.rss.getString("fullname")) {
            }

            byte[] decrypt = Base64.getDecoder().decode(fullname);
            String fullname_decrypted = decrypt(decrypt, originalKey, iv);
            result.put("name", fullname_decrypted);
            result.put("user_id", user_id);
            result.put("status", "success");
            logger.info("===============================");
            logger.info("RESPONSE:" + result);
            sql = "INSERT INTO audit_trails(user_id,rfid_transaction_record_id,action_id,reason,date_created) VALUES(" + user_id + ", null,1,'success to login admin',NOW())";
            logger.info("SQL1: " + sql);
            logger.info("SQL1: " + sql);
            PreparedStatement st = con.con.prepareStatement(sql);
            int rowCount = con.st.executeUpdate(sql);
            return Response.status(Status.OK).entity(result).build();
         }
      }
   }

   @POST
   @Path("rfid")
   @Consumes({"application/json"})
   @Produces({"application/json"})
   public Object source(RfidModel rfidmodel) throws SQLException, NamingException, ClassNotFoundException {
      try {
         logger.info("Checking RFID CARD Number..");
         connection con = new connection();
         con.connect();
         logger.info("CARD_NUMBER: " + rfidmodel.card_number);
         String final_card_number = "";
         if (rfidmodel.card_number.length() == 10) {
            final_card_number = rfidmodel.card_number;
         } else {
            int cardnumber_num = Integer.valueOf(rfidmodel.card_number);
            final_card_number = String.format("%010d", cardnumber_num);
         }

         APIService.sql = "select * from rfid_cards WHERE card_number = '" + final_card_number + "'";
         card_number = rfidmodel.card_number;
         logger.info("Query.. " + APIService.sql);
         con.rss = con.st.executeQuery(APIService.sql);
         con.pst = con.con.prepareStatement(APIService.sql);
         result = new JSONObject();
         if (!con.rss.next()) {
            con.rss.close();
            con.st.close();
            con.pst.close();
            con.close();
            logger.debug("Connection Closed: " + con.pst.hashCode());
            logger.info("===============================");
            logger.info("NO CARD NUMBER FOUND!");
            result.put("card_status", "no_card_number_found");
            result.put("status", "success");
            logger.info("RESPONSE: " + result);
            return Response.status(Status.OK).entity(result).build();
         } else {
            do {
               status = con.rss.getString("status");
            } while(con.rss.next());

            logger.info("CARD NUMBER: " + card_number);
            if (status == null) {
               con.rss.close();
               con.st.close();
               con.pst.close();
               con.close();
               logger.debug("Connection Closed: " + con.pst.hashCode());
               logger.info("===============================");
               result.put("status", "success");
               result.put("card_status", "no_card_number_found");
               logger.info("RESPONSE: " + result);
               return Response.status(Status.OK).entity(result).build();
            } else if (status.equals("available")) {
               sql2 = "select a.id, a.description, a.amount, b.image_filename from rfid_classification_types a left join type_images b on a.id = b.rfid_classification_type_id where a.status = 'available'";
               logger.info("Query.. " + sql2);
               con.rss = con.st.executeQuery(sql2);
               con.pst = con.con.prepareStatement(sql2);
               type = new ArrayList();
               if (!con.rss.next()) {
                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  logger.debug("Connection Closed: " + con.pst.hashCode());
                  logger.info("===============================");
                  logger.info("NO CARD NUMBER FOUND!");
                  result.put("card_status", "no_card_number_found");
                  result.put("status", "success");
                  logger.info("RESPONSE: " + result);
                  return Response.status(Status.OK).entity(result).build();
               } else {
                  do {
                     types = new JSONObject();
                     type_id = con.rss.getString("id");
                     description = con.rss.getString("description");
                     amount = con.rss.getInt("amount");
                     image_filename = con.rss.getString("image_filename");
                     types.put("id", type_id);
                     types.put("description", description);
                     types.put("amount", amount);
                     types.put("image_filename", image_filename);
                     type.add(types);
                  } while(con.rss.next());

                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  logger.debug("Connection Closed: " + con.pst.hashCode());
                  result.put("status", "success");
                  result.put("card_number", card_number);
                  result.put("type", type);
                  result.put("entry_time", "no_data");
                  result.put("entry_gate", "no_data");
                  result.put("card_status", status);
                  logger.info("===============================");
                  logger.info("RESPONSE: " + result);
                  return Response.status(Status.OK).entity(result).build();
               }
            } else if (!status.equals("in_use")) {
               if (status.equals("overstay")) {
                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  logger.debug("Connection Closed: " + con.pst.hashCode());
                  logger.info("===============================");
                  result.put("status", "success");
                  result.put("card_status", status);
                  logger.info("RESPONSE: " + result);
                  return Response.status(Status.OK).entity(result).build();
               } else if (status.equals("overstay-paid")) {
                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  logger.debug("Connection Closed: " + con.pst.hashCode());
                  logger.info("===============================");
                  result.put("status", "success");
                  result.put("card_status", status);
                  logger.info("RESPONSE: " + result);
                  return Response.status(Status.OK).entity(result).build();
               } else {
                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  logger.info("===============================");
                  logger.info("NO CARD NUMBER FOUND!");
                  result.put("card_status", "no_card_number_found");
                  result.put("status", "success");
                  logger.info("RESPONSE: " + result);
                  return Response.status(Status.OK).entity(result).build();
               }
            } else {
               APIService.sql = "SELECT * FROM rfid_transaction_records WHERE card_number = '" + card_number + "' ORDER BY entry_time DESC LIMIT 1";
               con.rss = con.st.executeQuery(APIService.sql);
               con.pst = con.con.prepareStatement(APIService.sql);
               if (!con.rss.next()) {
                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  logger.debug("Connection Closed: " + con.pst.hashCode());
                  logger.info("===============================");
                  logger.info("NO CARD NUMBER FOUND!");
                  result.put("card_status", "no_card_number_found");
                  result.put("status", "success");
                  logger.info("RESPONSE: " + result);
                  return Response.status(Status.OK).entity(result).build();
               } else {
                  do {
                     card_number = con.rss.getString("card_number");
                     entry_time = con.rss.getString("entry_time");
                     entry_gate = con.rss.getString("entry_gate");
                  } while(con.rss.next());

                  APIService.sql = "SELECT DATE_FORMAT('" + entry_time + "', '%M %d, %Y %h:%i:%s %p') AS entry_time";
                  con.rss = con.st.executeQuery(APIService.sql);
                  con.pst = con.con.prepareStatement(APIService.sql);

                  do {
                     entry_time_final = con.rss.getString("entry_time");
                  } while(con.rss.next());

                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  logger.debug("Connection Closed: " + con.pst.hashCode());
                  result.put("status", "success");
                  result.put("card_number", card_number);
                  result.put("type", (Object)null);
                  result.put("entry_time", entry_time_final);
                  result.put("entry_gate", entry_gate);
                  result.put("card_status", status);
                  logger.info("===============================");
                  logger.info("RESPONSE: " + result);
                  return Response.status(Status.OK).entity(result).build();
               }
            }
         }
      } catch (Exception var29) {
         var29.printStackTrace();
         logger.info(var29);
         connection con = new connection();
         con.connect();
         logger.info("INVALID RFID CARD!");
         String sql = "INSERT INTO other_rfid(card_number, entry_time, entry_gate, exit_time, exit_gate, `status`) VALUES (?, NOW(), ?, NULL, NULL, ?)";

         try {
            Throwable var5 = null;
            Object var6 = null;

            try {
               Connection connection = con.con;

               try {
                  PreparedStatement preparedStatement = connection.prepareStatement(sql, 1);

                  try {
                     preparedStatement.setString(1, rfidmodel.card_number);
                     preparedStatement.setString(2, rfidmodel.entry_gate);
                     preparedStatement.setString(3, "Invalid");
                     int rowCount = preparedStatement.executeUpdate();
                     result = new JSONObject();
                     if (rowCount > 0) {
                        logger.info("INVALID RFID CARD! SUCCESSFULLY INSERTED INTO DATABASE.");
                        result.put("status", "success");
                        result.put("card_status", "invalid_card_number");
                     } else {
                        logger.warn("Failed to insert invalid RFID card into the database.");
                        result.put("status", "failure");
                     }
                  } finally {
                     if (preparedStatement != null) {
                        preparedStatement.close();
                     }

                  }
               } catch (Throwable var26) {
                  if (var5 == null) {
                     var5 = var26;
                  } else if (var5 != var26) {
                     var5.addSuppressed(var26);
                  }

                  if (connection != null) {
                     connection.close();
                  }

                  throw var5;
               }

               if (connection != null) {
                  connection.close();
               }
            } catch (Throwable var27) {
               if (var5 == null) {
                  var5 = var27;
               } else if (var5 != var27) {
                  var5.addSuppressed(var27);
               }

               throw new RuntimeException(var5);
            }
         } catch (Exception  var28) {
            logger.error("Error while inserting RFID data", var28);
         }

         return Response.status(Status.OK).entity(result).build();
      }
   }

   @POST
   @Path("payment")
   @Consumes({"application/json"})
   @Produces({"application/json"})
   public Object insert_transaction(PaymentModel paymentmodel) throws SQLException, NamingException, ClassNotFoundException {
      connection con = new connection();
      con.connect();

      Response var24;
      try {
         logger.info("Start Payment API..");
         result = new JSONObject();
         or_id = 0;
         id = 0;
         z_id = 0;
         String cardnumber = paymentmodel.card_number;
         String final_card_number = "";
         if (paymentmodel.card_number.length() == 10) {
            final_card_number = paymentmodel.card_number;
         } else {
            int cardnumber_num = Integer.valueOf(paymentmodel.card_number);
            final_card_number = String.format("%0100", cardnumber_num);
         }

         //getting vat from DB
         sql = "SELECT vat_percentage FROM settings";
         con.rss = con.st.executeQuery(sql);
         con.pst = con.con.prepareStatement(sql);
         if (!con.rss.next()) {
            logger.info("NO RECORD FOUND!");
            con.rss.close();
            con.pst.close();
            con.st.close();
            con.close();
            logger.debug("Connection Closed: " + con.pst.hashCode());
            var24 = Response.status(200).entity(result).build();
            return var24;
         }

         do {
            vat_percentage = con.rss.getInt("vat_percentage");
         } while(con.rss.next());

         double vat_pecentage = (double)vat_percentage;
         double VATable = 0.00;
         double VAT = 0.00;
         double totalAmountDue = (double)paymentmodel.amount;
         VATable = totalAmountDue / (1.00 + (double)vat_percentage * 0.01D);
         VAT = VATable * (double)vat_percentage * 0.01D;
         logger.info("PAYMENT AMOUNT!: " + paymentmodel.paid_amount);
         logger.info("PAYMENT CHANGE !: " + paymentmodel.change);
         
         //checking car type
         if (paymentmodel.rfid_classification_type_id == 1) {
            logger.info("VIP HERE!");
            sql = "INSERT into rfid_transaction_records(transaction_type, transaction_id, user_id, rfid_classification_type_id, card_number, entry_time, entry_gate, exit_time, exit_gate,amount, vat_percentage, vat_amount, sub_total, total_amount_due, paid_amount, `change`, print_count,status,  grace_period, is_x_report_printed, is_z_report_printed, is_latest_data, cloud_transaction_id, date_created,or_id,z_id) values('normal', null," + paymentmodel.user_id + "," + paymentmodel.rfid_classification_type_id + ",'" + final_card_number + "', NOW(), '" + paymentmodel.gate + "'," + " null, null, " + paymentmodel.amount + ", " + vat_percentage + ", " + df.format(VAT) + ", " + df.format(VATable) + ", " + paymentmodel.amount + ", " + paymentmodel.paid_amount + ", " + paymentmodel.change + ", 0, 'paid', null,0, 0,0, null, NOW(),0,0)";
            logger.info("SQL: " + sql);
            PreparedStatement st = con.con.prepareStatement(sql, 1);
            result = new JSONObject();
            int rowCount = con.st.executeUpdate(sql, 1);
            PreparedStatement st3;
            int rowcount3;
            if (rowCount > 0) {
               logger.info("Successfully inserted to the database");
               con.rss = con.st.getGeneratedKeys();
               if (con.rss.next()) {
                  last_id = con.rss.getLong(1);
                  logger.info("LAST INSERT." + last_id);
               }

               sql2 = "UPDATE rfid_cards set `status` = 'available', rfid_transaction_record_id = null where card_number = '" + paymentmodel.card_number + "'";
               logger.info("SQL: " + sql2);
               st3 = con.con.prepareStatement(sql2);
               rowcount3 = con.st.executeUpdate(sql2);
               System.out.println("ROW2: " + rowcount3);
               if (rowcount3 > 0) {
                  logger.info("Succesfully updated to the database (card update)..");
               }
            }

            result.put("status", "success");
            result.put("entry_time", entry_time);
            result.put("entry_gate", gate);
            result.put("transaction_id", 0);
            logger.info("===============================");
            logger.info("HERE");
            logger.info("RESPONSE: " + result);
            sql = "INSERT INTO audit_trails(user_id,rfid_transaction_record_id,action_id,reason,date_created) VALUES(" + paymentmodel.user_id + "," + last_id + ",3,'success to payment',NOW())";
            logger.info("SQL1: " + sql);
            logger.info("SQL1: " + sql);
            st3 = con.con.prepareStatement(sql);
            rowcount3 = con.st.executeUpdate(sql);
            con.rss.close();
            con.pst.close();
            con.st.close();
            con.close();
            logger.debug("Connection Closed: " + con.pst.hashCode());
            var24 = Response.status(200).entity(result).build();
            return var24;
         }

         logger.info("NORMAL TRANSACTION HERE!");
        
         //Getting previous OR-ID to increment
         sql = "SELECT or_id FROM rfid_transaction_records WHERE or_id IS NOT NULL ORDER BY or_id DESC LIMIT 1";
         logger.info("SQL(1): " + sql);
         con.rss = con.st.executeQuery(sql);
         con.pst = con.con.prepareStatement(sql);
         if (!con.rss.next()) {
            logger.debug("Connection Closed: " + con.pst.hashCode());
            logger.info("===============================");
            logger.info("FRESH DATA.. (1)");
            or_id = 1;
            is_fresh_data = true;
         } else {
            logger.info("NO FRESH-DATA (1)");

            do {
               or_id = con.rss.getInt("or_id");
               is_fresh_data = false;
            } while(con.rss.next());
         }

         logger.info("CURRENT-OR: " + or_id);
         sql = "SELECT id FROM z_reading_reports ORDER BY id DESC LIMIT 1";
         logger.info("SQL(2):" + sql);
         con.rss = con.st.executeQuery(sql);
         con.pst = con.con.prepareStatement(sql);
         Integer or_id_final;
         PreparedStatement st2;
         int rowCount2;
         PreparedStatement st3;
         int rowcount2;
         int total_records;
         PreparedStatement st4;
         int rowcount4;
         PreparedStatement st1;
         int rowCount1;
         int var37;
         if (con.rss.next()) {
            do {
               z_id = con.rss.getInt("id");
            } while(con.rss.next());

            z_id = z_id + 1;
            or_id_final = or_id + 1;
            sql = "INSERT into rfid_transaction_records(transaction_type, transaction_id, user_id, rfid_classification_type_id, card_number, entry_time, entry_gate, exit_time, exit_gate,amount, vat_percentage, vat_amount, sub_total, total_amount_due, paid_amount, `change`, print_count,status,  grace_period, is_x_report_printed, is_z_report_printed, is_latest_data, cloud_transaction_id, date_created,or_id,z_id) values('normal', null," + paymentmodel.user_id + "," + paymentmodel.rfid_classification_type_id + ",'" + final_card_number + "', NOW(), '" + paymentmodel.gate + "'," + " null, null, " + paymentmodel.amount + ", " + vat_percentage + ", " + df.format(VAT) + ", " + df.format(VATable) + ", " + paymentmodel.amount + ", " + paymentmodel.paid_amount + ", " + paymentmodel.change + ", 0, 'paid', null,0, 0,0, null, NOW()," + or_id_final + "," + z_id + ")";
            logger.info("SQL: " + sql);
            st2 = con.con.prepareStatement(sql, 1);
            result = new JSONObject();
            rowCount2 = con.st.executeUpdate(sql, 1);
            if (rowCount2 <= 0) {
               logger.info("Failed to inserted to the database");
               result.put("status", "failed");
               logger.info("UPDATE Failed");
               sql = "INSERT INTO audit_trails(user_id,rfid_transaction_record_id,action_id,reason,date_created) VALUES(" + paymentmodel.user_id + "," + or_id_final + ",3,'failed to payment',NOW())";
               logger.info("SQL1: " + sql);
               logger.info("SQL1: " + sql);
               st3 = con.con.prepareStatement(sql);
               rowcount2 = con.st.executeUpdate(sql);
               con.rss.close();
               con.pst.close();
               con.st.close();
               con.close();
               logger.debug("Connection Closed: " + con.pst.hashCode());
               logger.info("===============================");
               logger.info("RESPONSE: " + result);
               var24 = Response.status(400).entity(result).build();
               return var24;
            }

            logger.info("Successfully inserted to the database");
            con.rss = con.st.getGeneratedKeys();
            if (con.rss.next()) {
               last_id = con.rss.getLong(1);
               logger.info("LAST INSERT." + last_id);
            }

            sql2 = "UPDATE rfid_cards set `status` = 'available', rfid_transaction_record_id = null where card_number = '" + paymentmodel.card_number + "'";
            System.out.println("SQL: " + sql2);
            st3 = con.con.prepareStatement(sql2);
            rowcount2 = con.st.executeUpdate(sql2);
            System.out.println("ROW2: " + rowcount2);
            if (rowcount2 <= 0) {
               logger.info("UPDATE Failed");
               sql = "INSERT INTO audit_trails(user_id,rfid_transaction_record_id,action_id,reason,date_created) VALUES(" + paymentmodel.user_id + "," + or_id_final + ",3,'failed to update status of rfid in the database',NOW())";
               logger.info("SQL1: " + sql);
               logger.info("SQL1: " + sql);
               st1 = con.con.prepareStatement(sql);
               var37 = con.st.executeUpdate(sql);
               con.rss.close();
               con.pst.close();
               con.st.close();
               con.close();
               logger.debug("Connection Closed: " + con.pst.hashCode());
               logger.info("===============================");
               logger.info("RESPONSE: " + result);
               var24 = Response.status(200).entity(result).build();
               return var24;
            }

            logger.info("Succesfully updated to the database..");
            sql3 = "SELECT entry_gate, DATE_FORMAT(entry_time, '%b %d, %Y %l:%i:%s %p') as 'entry_time' FROM rfid_transaction_records where or_id = " + or_id_final;
            logger.info("SQL3: " + sql3);
            con.rss = con.st.executeQuery(sql3);

            for(con.pst = con.con.prepareStatement(sql3); con.rss.next(); entry_time = con.rss.getString("entry_time")) {
               gate = con.rss.getString("entry_gate");
            }

            sql = "SELECT transaction_record_count, total_transaction_records FROM accu_grand_total";
            logger.info("Query.. " + sql);
            con.rss = con.st.executeQuery(sql);
            con.pst = con.con.prepareStatement(sql);
            result = new JSONObject();
            if (!con.rss.next()) {
               con.rss.close();
               con.pst.close();
               con.st.close();
               con.close();
               logger.debug("Connection Closed: " + con.pst.hashCode());
               logger.info("===============================");
               logger.info("NO LAST TRANSACTION FOUND!");
               result.put("message", "no_last_transaction_found");
               result.put("status", "success");
               logger.info("RESPONSE: " + result);
               var24 = Response.status(Status.OK).entity(result).build();
               return var24;
            }

            do {
               last_transaction = con.rss.getInt("transaction_record_count");
               total_transaction_records = con.rss.getInt("total_transaction_records");
            } while(con.rss.next());

            total_records = total_transaction_records + paymentmodel.amount;
            sql2 = "UPDATE accu_grand_total SET transaction_record_count = " + or_id_final + ", total_transaction_records = " + total_records;
            st4 = con.con.prepareStatement(sql2);
            rowcount4 = con.st.executeUpdate(sql2);
            logger.info("===============================");
            logger.info("SQL2: " + sql2);
            System.out.println("ROW2: " + rowcount2);
            if (rowcount2 > 0) {
               logger.info("SUCCESSFULLY UPDATED");
            }

            result.put("status", "success");
            result.put("entry_time", entry_time);
            result.put("entry_gate", gate);
            result.put("transaction_id", or_id_final);
            logger.info("===============================");
            logger.info("RESPONSE: " + result);
            sql = "INSERT INTO audit_trails(user_id,rfid_transaction_record_id,action_id,reason,date_created) VALUES(" + paymentmodel.user_id + "," + last_id + ",3,'success to payment',NOW())";
            logger.info("SQL1: " + sql);
            logger.info("SQL1: " + sql);
            st1 = con.con.prepareStatement(sql);
            rowCount1 = con.st.executeUpdate(sql);
            con.rss.close();
            con.pst.close();
            con.st.close();
            con.close();
            logger.debug("Connection Closed: " + con.pst.hashCode());
            var24 = Response.status(200).entity(result).build();
            return var24;
         }

         logger.info("===============================");
         logger.info("FRESH DATA.. Z-REPORTS (2)");
         z_id = 1;
         or_id_final = or_id + 1;
         logger.info("IS-FRESH-DATA: " + is_fresh_data);
         if (is_fresh_data) {
            sql = "INSERT into rfid_transaction_records(transaction_type, transaction_id, user_id, rfid_classification_type_id, card_number, entry_time, entry_gate, exit_time, exit_gate,amount, vat_percentage, vat_amount, sub_total, total_amount_due, paid_amount, `change`, print_count,status,  grace_period, is_x_report_printed, is_z_report_printed, is_latest_data, cloud_transaction_id, date_created,or_id,z_id) values('normal', null," + paymentmodel.user_id + "," + paymentmodel.rfid_classification_type_id + ",'" + final_card_number + "', NOW(), '" + paymentmodel.gate + "'," + " null, null, " + paymentmodel.amount + ", " + vat_percentage + ", " + df.format(VAT) + ", " + df.format(VATable) + ", " + paymentmodel.amount + ", " + paymentmodel.paid_amount + ", " + paymentmodel.change + ", 0, 'paid', null,0, 0,0, null, NOW()," + or_id + "," + z_id + ")";
         } else {
            sql = "INSERT into rfid_transaction_records(transaction_type, transaction_id, user_id, rfid_classification_type_id, card_number, entry_time, entry_gate, exit_time, exit_gate,amount, vat_percentage, vat_amount, sub_total, total_amount_due, paid_amount, `change`, print_count,status,  grace_period, is_x_report_printed, is_z_report_printed, is_latest_data, cloud_transaction_id, date_created,or_id,z_id) values('normal', null," + paymentmodel.user_id + "," + paymentmodel.rfid_classification_type_id + ",'" + final_card_number + "', NOW(), '" + paymentmodel.gate + "'," + " null, null, " + paymentmodel.amount + ", " + vat_percentage + ", " + df.format(VAT) + ", " + df.format(VATable) + ", " + paymentmodel.amount + ", " + paymentmodel.paid_amount + ", " + paymentmodel.change + ", 0, 'paid', null,0, 0,0, null, NOW()," + or_id_final + "," + z_id + ")";
         }

         logger.info("SQL: " + sql);
         st2 = con.con.prepareStatement(sql, 1);
         result = new JSONObject();
         rowCount2 = con.st.executeUpdate(sql, 1);
         if (rowCount2 <= 0) {
            logger.info("Failed to inserted to the database");
            result.put("status", "failed");
            logger.info("UPDATE Failed");
            sql = "INSERT INTO audit_trails(user_id,rfid_transaction_record_id,action_id,reason,date_created) VALUES(" + paymentmodel.user_id + "," + or_id_final + ",3,'failed to payment',NOW())";
            logger.info("SQL1: " + sql);
            logger.info("SQL1: " + sql);
            st3 = con.con.prepareStatement(sql);
            rowcount2 = con.st.executeUpdate(sql);
            con.rss.close();
            con.pst.close();
            con.st.close();
            con.close();
            logger.debug("Connection Closed: " + con.pst.hashCode());
            logger.info("===============================");
            logger.info("RESPONSE: " + result);
            var24 = Response.status(400).entity(result).build();
            return var24;
         }

         logger.info("Successfully inserted to the database");
         con.rss = con.st.getGeneratedKeys();
         if (con.rss.next()) {
            last_id = con.rss.getLong(1);
            logger.info("LAST INSERT." + last_id);
         }

         sql2 = "UPDATE rfid_cards set `status` = 'available', rfid_transaction_record_id = null where card_number = '" + paymentmodel.card_number + "'";
         System.out.println("SQL: " + sql2);
         st3 = con.con.prepareStatement(sql2);
         rowcount2 = con.st.executeUpdate(sql2);
         System.out.println("ROW2: " + rowcount2);
         if (rowcount2 <= 0) {
            logger.info("UPDATE Failed");
            sql = "INSERT INTO audit_trails(user_id,rfid_transaction_record_id,action_id,reason,date_created) VALUES(" + paymentmodel.user_id + "," + or_id_final + ",3,'failed to update status of rfid in the database',NOW())";
            logger.info("SQL1: " + sql);
            logger.info("SQL1: " + sql);
            st1 = con.con.prepareStatement(sql);
            var37 = con.st.executeUpdate(sql);
            con.rss.close();
            con.pst.close();
            con.st.close();
            con.close();
            logger.debug("Connection Closed: " + con.pst.hashCode());
            logger.info("===============================");
            logger.info("RESPONSE: " + result);
            var24 = Response.status(200).entity(result).build();
            return var24;
         }

         logger.info("Succesfully updated to the database (card update)..");
         if (is_fresh_data) {
            sql3 = "SELECT or_id, entry_gate, DATE_FORMAT(entry_time, '%b %d, %Y %l:%i:%s %p') as 'entry_time' FROM rfid_transaction_records where or_id = " + or_id;
         } else {
            sql3 = "SELECT or_id, entry_gate, DATE_FORMAT(entry_time, '%b %d, %Y %l:%i:%s %p') as 'entry_time' FROM rfid_transaction_records where or_id = " + or_id_final;
         }

         logger.info("SQL3: " + sql3);
         con.rss = con.st.executeQuery(sql3);

         for(con.pst = con.con.prepareStatement(sql3); con.rss.next(); entry_time = con.rss.getString("entry_time")) {
            id = con.rss.getInt("or_id");
            gate = con.rss.getString("entry_gate");
         }

         logger.info("ID: " + id);
         sql = "SELECT transaction_record_count, total_transaction_records FROM accu_grand_total";
         logger.info("Query.. " + sql);
         con.rss = con.st.executeQuery(sql);
         con.pst = con.con.prepareStatement(sql);
         result = new JSONObject();
         if (con.rss.next()) {
            do {
               last_transaction = con.rss.getInt("transaction_record_count");
               total_transaction_records = con.rss.getInt("total_transaction_records");
            } while(con.rss.next());

            total_records = total_transaction_records + paymentmodel.amount;
            if (is_fresh_data) {
               sql2 = "UPDATE accu_grand_total SET transaction_record_count = " + or_id + ", total_transaction_records = " + total_records;
            } else {
               sql2 = "UPDATE accu_grand_total SET transaction_record_count = " + or_id_final + ", total_transaction_records = " + total_records;
            }

            st4 = con.con.prepareStatement(sql2);
            rowcount4 = con.st.executeUpdate(sql2);
            logger.info("===============================");
            logger.info("SQL2: " + sql2);
            logger.info("ROW4: " + rowcount4);
            if (rowcount4 > 0) {
               logger.info("SUCCESSFULLY UPDATED");
            }

            result.put("status", "success");
            result.put("entry_time", entry_time);
            result.put("entry_gate", gate);
            result.put("transaction_id", id);
            logger.info("===============================");
            logger.info("HERE");
            logger.info("RESPONSE: " + result);
            sql = "INSERT INTO audit_trails(user_id,rfid_transaction_record_id,action_id,reason,date_created) VALUES(" + paymentmodel.user_id + "," + or_id_final + ",3,'success to payment',NOW())";
            logger.info("SQL1: " + sql);
            logger.info("SQL1: " + sql);
            st1 = con.con.prepareStatement(sql);
            rowCount1 = con.st.executeUpdate(sql);
            con.rss.close();
            con.pst.close();
            con.st.close();
            con.close();
            logger.debug("Connection Closed: " + con.pst.hashCode());
            var24 = Response.status(200).entity(result).build();
            return var24;
         }

         con.rss.close();
         con.pst.close();
         con.st.close();
         con.close();
         logger.debug("Connection Closed: " + con.pst.hashCode());
         logger.info("===============================");
         logger.info("NO LAST TRANSACTION FOUND!");
         result.put("message", "no_last_transaction_found");
         result.put("status", "success");
         logger.info("RESPONSE: " + result);
         var24 = Response.status(Status.OK).entity(result).build();
      } catch (Exception var27) {
         JSONObject finalresponse = new JSONObject();
         finalresponse.put("status", "invalid_request");
         logger.info("Invalid Request.. " + var27.getCause());
         logger.info("Invalid Request MESSAGE: " + var27.getMessage());
         logger.info("UPDATE Failed");
         con.connect();
         sql = "INSERT INTO audit_trails(user_id,rfid_transaction_record_id,action_id,reason,date_created) VALUES(" + paymentmodel.user_id + "," + last_id + ",3,'invalid request',NOW())";
         logger.info("SQL1: " + sql);
         logger.info("SQL1: " + sql);
         PreparedStatement st1 = con.con.prepareStatement(sql);
         int rowCount1 = con.st.executeUpdate(sql);
         con.rss.close();
         con.pst.close();
         con.st.close();
         con.close();
         logger.debug("Connection Closed: " + con.pst.hashCode());
         logger.info("===============================");
         logger.info("RESPONSE: " + finalresponse);
         var24 = Response.status(Status.BAD_REQUEST).entity(finalresponse).build();
         return var24;
      } finally {
         con.close();
         if (con.rss != null) {
            con.rss.close();
         }

         if (con.pst != null) {
            con.pst.close();
         }

         if (con.st != null) {
            con.st.close();
         }

         if (con.con != null) {
            //con.con.close();
         }

      }

      return var24;
   }

   public static String getMd5(String input) {
      try {
         MessageDigest md = MessageDigest.getInstance("MD5");
         byte[] messageDigest = md.digest(input.getBytes());
         BigInteger no = new BigInteger(1, messageDigest);

         String hashtext;
         for(hashtext = no.toString(16); hashtext.length() < 32; hashtext = "0" + hashtext) {
         }

         return hashtext;
      } catch (NoSuchAlgorithmException var5) {
         throw new RuntimeException(var5);
      }
   }

   @POST
   @Path("xzlastTransaction")
   @Consumes({"application/json"})
   @Produces({"application/json"})
   public Object xzgetmodel(XZGetModel xzgetmodel) throws Exception {
      logger.info("Start Getting X or Z Transaction History.. ");
      result = new JSONObject();
      String print_status = "";
      connection con = new connection();
      con.connect();
      if (xzgetmodel.filter_type.equals("x_reading")) {
         sql = "SELECT * FROM x_reading_reports ORDER BY id DESC LIMIT 1";
      } else if (xzgetmodel.filter_type.equals("z_reading")) {
         sql = "SELECT * FROM z_reading_reports ORDER BY id DESC LIMIT 1";
      }

      logger.info("SQL: " + sql);
      logger.info("Executing Query..");
      con.pst = con.con.prepareStatement(sql);
      con.rss = con.st.executeQuery(sql);
      if (!con.rss.next()) {
         con.rss.close();
         con.pst.close();
         con.st.close();
         con.close();
         logger.debug("Connection Closed: " + con.pst.hashCode());
         logger.info("===============================");
         logger.info("RESPONSE: " + result);
         result = new JSONObject();
         result.put("status", "no_record_found");
         return Response.status(Status.OK).entity(result).build();
      } else {
         do {
            id = con.rss.getInt("id");
            print_count = con.rss.getInt("print_count");
         } while(con.rss.next());

         if (print_count == 0) {
            print_status = "pending";
         } else {
            print_status = "completed";
         }

         logger.info("LAST-STATUS: " + print_status);
         result.put("status", "success");
         result.put("last_print_status", print_status);
         result.put("id", id);
         logger.info("===============================");
         logger.info("RESPONSE: " + result);
         return Response.status(Status.OK).entity(result).build();
      }
   }

   @SuppressWarnings("unchecked")
   @GET
   @Path("lastTransaction")
   @Consumes({"application/json"})
   @Produces({"application/json"})
   public Object last_3_transaction() throws Exception {
      logger.info("Start Getting Last Transaction.. "); //updated as of 03/21/26
      result = new JSONObject();
      id = 0;
      id_array = new ArrayList();
      connection con = new connection();
      con.connect();
      try
      {
    	  sql = "SELECT print_count , entry_gate, entry_time, amount FROM rfid_transaction_records WHERE or_id IS NOT NULL AND or_id != 0 ORDER BY id DESC LIMIT 1";
          logger.info("SQL: " + sql);
          logger.info("Executing Query..");
          con.pst = con.con.prepareStatement(sql);
          con.rss = con.st.executeQuery(sql);
          if (!con.rss.next()) {
             logger.debug("Connection Closed: " + con.pst.hashCode());
             logger.info("===============================");
             logger.info("RESPONSE: " + result);
             result = new JSONObject();
             result.put("result", "no_record_found");
             return Response.status(Status.OK).entity(result).build();
          } 
          else 
          {
             do {
                print_count = con.rss.getInt("print_count");
                entry_time = con.rss.getString("entry_time");
                entry_gate = con.rss.getString("entry_gate");
                amount = con.rss.getInt("amount");
             } while(con.rss.next());

             id_array = new ArrayList();
             
             sql2 = "SELECT or_id, print_count FROM rfid_transaction_records WHERE or_id IS NOT NULL AND or_id != 0 ORDER BY id DESC LIMIT 3";
            
             logger.info("SQL: " + sql2);
             logger.info("Executing Query..");
             con.pst = con.con.prepareStatement(sql2);
             con.rss = con.st.executeQuery(sql2);
             
             if (!con.rss.next()) {
                logger.debug("Connection Closed: " + con.pst.hashCode());
                logger.info("===============================");
                logger.info("RESPONSE: " + result);
                result = new JSONObject();
                result.put("result", "no_record_found");
                return Response.status(Status.OK).entity(result).build();
             } 
             else 
             {
                do 
                {
                   id = con.rss.getInt("or_id");
                   id_array.add(id);
                } 
                while(con.rss.next());
             }
    	  
             con.rss.close();
             con.pst.close();
                       
            logger.debug("Connection Closed: " + con.pst.hashCode());
            String print_status = "";
            
            if (print_count == 0) {
               print_status = "pending";
            } else {
               print_status = "completed";
            }

            logger.info("LAST-STATUS: " + print_status);
            result.put("id", id_array);
            result.put("status", "success");
            result.put("last_print_status", print_status);
            result.put("entry_gate", entry_gate);
            result.put("entry_time", entry_time);
            result.put("amount", amount);
            logger.info("===============================");
            logger.info("RESPONSE: " + result);
            return Response.status(Status.OK).entity(result).build();  
          }
      }
      catch(Exception e)
      {
    	  logger.error("Error getting last transaction", e);

    	  result.put("status", "error");
    	  result.put("message", "internal_error");

    	  return Response.status(Status.INTERNAL_SERVER_ERROR).entity(result).build();
      }
      finally
      {
    	  try 
    	  {
    		  con.close();
    		  logger.debug("Connection closed");
    	  } 
    	  catch (Exception e) 
    	  {
    		  logger.error("Error closing connection", e);
    	  }
      }
   }

   @POST
   @Path("printer")
   @Consumes({"application/json"})
   @Produces({"application/json"})
   public Response printReceipt(PrintReceiptModel printreceiptmodel) throws Exception {
      CompletableFuture<JSONObject> futureResponse = new CompletableFuture();
      logger.info("==================================================");
      logger.info("LIMA Printer Controller - TRANSACTION");
      logger.info("SysNet Integrators Incorporated");
      logger.info("Ideawurx Incorporated");
      result = new JSONObject();
      request = new JSONObject();
      CountDownLatch latch = new CountDownLatch(1);
      Options opts = new Options();
      opts.forceNew = true;
      opts.reconnection = true;
      opts.reconnectionAttempts = 10;
      opts.reconnectionDelay = 1000L;
      Socket socket = IO.socket("http://localhost:8085", opts);
      socket.connect();
      request.put("transaction_id", printreceiptmodel.transaction_id);
      request.put("user_id", printreceiptmodel.user_id);
      request.put("request_type","print_receipt");
      logger.info("REQUEST: " + request);
      socket.emit("print_receipt", new Object[]{request}, (ackData) -> {
         try {
            if (ackData.length > 0) {
               Object data = ackData[0];
               logger.info("DATA: " + data);
               JSONParser parser = new JSONParser();
               response = (JSONObject)parser.parse(String.valueOf(data));
               logger.info("CONVERTED: " + response);
            } else {
               response = new JSONObject();
               response.put("status", "Invalid or missing acknowledgment from server.");
            }

            futureResponse.complete(response);
         } catch (Exception var8) {
            response = new JSONObject();
            response.put("status", "error");
            response.put("message", var8.getMessage());
            System.out.println("Error processing acknowledgment: " + var8.getMessage());
         } finally {
            latch.countDown();
         }

      });
      logger.info("RESPONSE: " + response);
      boolean received = latch.await(20L, TimeUnit.SECONDS);
      logger.info("RECEIVED: " + received);
      if (!received) {
         response.put("status", "failed");
         response.put("message", "No acknowledgment received from server.");
         logger.warn("No acknowledgment received within timeout.");
         logger.info("RESPONSE: " + result);
         logger.info("==================================================");
         socket.close();
         socket.off();
         return Response.status(Status.OK).entity(response).build();
      } else {
         logger.info("RESPONSE: " + response);
         logger.info("==================================================");
         socket.close();
         socket.off();
         return Response.status(Status.OK).entity(response).build();
      }
   }

   @POST
   @Path("print_penalty")
   @Consumes({"application/json"})
   @Produces({"application/json"})
   public Object penalty(PrintReceiptModel printreceiptmodel) throws Exception {
      CompletableFuture<JSONObject> futureResponse = new CompletableFuture();
      CountDownLatch latch = new CountDownLatch(1);
      logger.info("LIMA Printer Controller - TRANSACTION");
      logger.info("SysNet Integrators Incorporated");
      logger.info("Ideawurx Incorporated");
      result = new JSONObject();
      request = new JSONObject();
      Options opts = new Options();
      opts.forceNew = true;
      opts.reconnection = true;
      opts.reconnectionAttempts = 10;
      opts.reconnectionDelay = 1000L;
      Socket socket = IO.socket("http://localhost:8085", opts);
      socket.connect();
      request.put("transaction_id", printreceiptmodel.transaction_id);
      request.put("user_id", printreceiptmodel.user_id);
      socket.emit("print_receipt", new Object[]{request}, (ackData) -> {
         try {
            if (ackData.length > 0) {
               Object data = ackData[0];
               logger.info("DATA: " + data);
               JSONParser parser = new JSONParser();
               response = (JSONObject)parser.parse(String.valueOf(data));
               logger.info("CONVERTED: " + response);
            } else {
               response = new JSONObject();
               response.put("status", "Invalid or missing acknowledgment from server.");
            }

            futureResponse.complete(response);
         } catch (Exception var8) {
            response = new JSONObject();
            response.put("status", "error");
            response.put("message", var8.getMessage());
            System.out.println("Error processing acknowledgment: " + var8.getMessage());
         } finally {
            latch.countDown();
         }

      });
      logger.info("RESPONSE: " + response);
      boolean received = latch.await(20L, TimeUnit.SECONDS);
      logger.info("RECEIVED: " + received);
      if (!received) {
         response.put("status", "failed");
         response.put("message", "No acknowledgment received from server.");
         logger.warn("No acknowledgment received within timeout.");
         logger.info("RESPONSE: " + result);
         socket.close();
         socket.off();
         return Response.status(Status.OK).entity(response).build();
      } else {
         logger.info("RESPONSE: " + response);
         socket.close();
         socket.off();
         return Response.status(Status.OK).entity(response).build();
      }
   }

   @POST
   @Path("printGrand")
   @Consumes({"application/json"})
   @Produces({"application/json"})
   public Object printerGrand(PrintGrandModel printgrandmodel) throws Exception {
      CompletableFuture<JSONObject> futureResponse = new CompletableFuture();
      CountDownLatch latch = new CountDownLatch(1);
      logger.info("Printer Controller - ACCUMULATIVE GRAND TOTAL..");
      result = new JSONObject();
      request = new JSONObject();
      Options opts = new Options();
      opts.forceNew = true;
      opts.reconnection = true;
      opts.reconnectionAttempts = 10;
      opts.reconnectionDelay = 1000L;
      Socket socket = IO.socket("http://localhost:8085", opts);
      socket.connect();
      request.put("user_id", printgrandmodel.user_id);
      socket.emit("print_grand", new Object[]{request}, (ackData) -> {
         try {
            if (ackData.length > 0) {
               Object data = ackData[0];
               logger.info("DATA: " + data);
               JSONParser parser = new JSONParser();
               response = (JSONObject)parser.parse(String.valueOf(data));
               logger.info("CONVERTED: " + response);
            } else {
               response = new JSONObject();
               response.put("status", "Invalid or missing acknowledgment from server.");
            }

            futureResponse.complete(response);
         } catch (Exception var8) {
            response = new JSONObject();
            response.put("status", "error");
            response.put("message", var8.getMessage());
            System.out.println("Error processing acknowledgment: " + var8.getMessage());
         } finally {
            latch.countDown();
         }

      });
      logger.info("RESPONSE: " + response);
      boolean received = latch.await(20L, TimeUnit.SECONDS);
      logger.info("RECEIVED: " + received);
      if (!received) {
         response.put("status", "failed");
         response.put("message", "No acknowledgment received from server.");
         logger.warn("No acknowledgment received within timeout.");
         logger.info("RESPONSE: " + result);
         socket.close();
         return Response.status(Status.OK).entity(response).build();
      } else {
         logger.info("RESPONSE: " + response);
         socket.close();
         return Response.status(Status.OK).entity(response).build();
      }
   }

   @POST
   @Path("print_xreading")
   @Consumes({"application/json"})
   @Produces({"application/json"})
   public Object xreading(PrintXReadingModel printxreadingmodel) throws Exception {
      CompletableFuture<JSONObject> futureResponse = new CompletableFuture();
      CountDownLatch latch = new CountDownLatch(1);
      logger.info("LIMA Printer Controller - X READING REPORT");
      result = new JSONObject();
      request = new JSONObject();
      Options opts = new Options();
      opts.forceNew = true;
      opts.reconnection = true;
      opts.reconnectionAttempts = 10;
      opts.reconnectionDelay = 1000L;
      Socket socket = IO.socket("http://localhost:8085", opts);
      socket.connect();
      logger.info("REQUEST DATA: " + printxreadingmodel.x_report_id + "," + printxreadingmodel.user_id);
      request.put("x_report_id", printxreadingmodel.x_report_id);
      request.put("user_id", printxreadingmodel.user_id);
      socket.emit("print_xread", new Object[]{request}, (ackData) -> {
         try {
            if (ackData.length > 0) {
               Object data = ackData[0];
               logger.info("DATA: " + data);
               JSONParser parser = new JSONParser();
               response = (JSONObject)parser.parse(String.valueOf(data));
               logger.info("CONVERTED: " + response);
            } else {
               response = new JSONObject();
               response.put("status", "Invalid or missing acknowledgment from server.");
            }

            futureResponse.complete(response);
         } catch (Exception var8) {
            response = new JSONObject();
            response.put("status", "error");
            response.put("message", var8.getMessage());
            System.out.println("Error processing acknowledgment: " + var8.getMessage());
         } finally {
            latch.countDown();
         }

      });
      logger.info("RESPONSE: " + response);
      boolean received = latch.await(20L, TimeUnit.SECONDS);
      logger.info("RECEIVED: " + received);
      if (!received) {
         response.put("status", "failed");
         response.put("message", "No acknowledgment received from server.");
         logger.warn("No acknowledgment received within timeout.");
         logger.info("RESPONSE: " + result);
         socket.close();
         return Response.status(Status.OK).entity(response).build();
      } else {
         logger.info("RESPONSE: " + response);
         socket.close();
         return Response.status(Status.OK).entity(response).build();
      }
   }

   @POST
   @Path("print_zreading")
   @Consumes({"application/json"})
   @Produces({"application/json"})
   public Object zreading(PrintZReadingModel printzreadingmodel) throws Exception {
      CompletableFuture<JSONObject> futureResponse = new CompletableFuture();
      CountDownLatch latch = new CountDownLatch(1);
      logger.info("LIMA Printer Controller - Z READING REPORT");
      result = new JSONObject();
      request = new JSONObject();
      Options opts = new Options();
      opts.forceNew = true;
      opts.reconnection = true;
      opts.reconnectionAttempts = 10;
      opts.reconnectionDelay = 1000L;
      Socket socket = IO.socket("http://localhost:8085", opts);
      socket.connect();
      logger.info("REQUEST DATA: " + printzreadingmodel.z_report_id + "," + printzreadingmodel.user_id);
      request.put("z_report_id", printzreadingmodel.z_report_id);
      request.put("user_id", printzreadingmodel.user_id);
      socket.emit("print_zread", new Object[]{request}, (ackData) -> {
         try {
            if (ackData.length > 0) {
               Object data = ackData[0];
               logger.info("DATA: " + data);
               JSONParser parser = new JSONParser();
               response = (JSONObject)parser.parse(String.valueOf(data));
               logger.info("CONVERTED: " + response);
            } else {
               response = new JSONObject();
               response.put("status", "Invalid or missing acknowledgment from server.");
            }

            futureResponse.complete(response);
         } catch (Exception var8) {
            response = new JSONObject();
            response.put("status", "error");
            response.put("message", var8.getMessage());
            System.out.println("Error processing acknowledgment: " + var8.getMessage());
         } finally {
            latch.countDown();
         }

      });
      logger.info("RESPONSE: " + response);
      boolean received = latch.await(20L, TimeUnit.SECONDS);
      logger.info("RECEIVED: " + received);
      if (!received) {
         response.put("status", "failed");
         response.put("message", "No acknowledgment received from server.");
         logger.warn("No acknowledgment received within timeout.");
         logger.info("RESPONSE: " + result);
         socket.close();
         return Response.status(Status.OK).entity(response).build();
      } else {
         logger.info("RESPONSE: " + response);
         socket.close();
         return Response.status(Status.OK).entity(response).build();
      }
   }

   @POST
   @Path("transaction")
   @Consumes({"application/json"})
   @Produces({"application/json"})
   public Object view_transaction(TransactionModel transactionmodel) throws Exception {
      try {
         logger.info("Start Viewing Transaction History.. ");
         result = new JSONObject();
         if (transactionmodel.sorting.equals("ascending")) {
            sort = " ASC";
         } else {
            if (!transactionmodel.sorting.equals("descending")) {
               result = new JSONObject();
               result.put("status", "failed");
               result.put("result", "invalid_input_sorting");
               return Response.status(Status.OK).entity(result).build();
            }

            sort = " DESC";
         }

         if (transactionmodel.type.equals("")) {
            type_history = " ";
         } else if (transactionmodel.type.equals("normal")) {
            type_history = " AND transaction_type = 'normal' ";
         } else if (transactionmodel.type.equals("penalty")) {
            type_history = " AND transaction_type = 'penalty' ";
         } else {
            result = new JSONObject();
            result.put("status", "failed");
            result.put("result", "invalid_input_type");
         }

         connection con = new connection();
         con.connect();
         byte[] key = skey.getBytes();
         SecretKey originalKey = new SecretKeySpec(key, 0, key.length, "AES");
         byte[] cipherText = encrypt(transactionmodel.fullname, originalKey, iv);
         offset = transactionmodel.page_number * transactionmodel.data_counts - transactionmodel.data_counts;
         logger.info("TRANSACTION MODEL FULLNAME: " + transactionmodel.fullname);
         if (transactionmodel.transaction_id == null) {
            con.rss.close();
            con.pst.close();
            con.st.close();
            con.close();
            logger.debug("Connection Closed: " + con.pst.hashCode());
            logger.info("===============================");
            result.put("status", "failed");
            result.put("message", "no_transaction_id");
            logger.info("RESPONSE: " + result);
            return Response.status(Status.OK).entity(result).build();
         } else {
            if (transactionmodel.transaction_id != 0) {
               if (transactionmodel.fullname != "") {
                  sql = "SELECT ROW_NUMBER() OVER(ORDER BY MIN(" + transactionmodel.filter_data +") "+ sort + ", MIN(a.entry_time) DESC) AS row_num, " +
								"a.or_id AS id, MIN(a.transaction_type) AS type, MIN(a.entry_time) AS entry_time, " +
								"MIN(a.entry_gate) AS entry_gate, MIN(a.exit_time) AS exit_time, MIN(a.exit_gate) AS exit_gate, " +
								"MIN(b.fullname) AS fullname, IFNULL(MIN(a.amount),0) AS amount, MIN(a.print_count) AS print_count " +
							"FROM rfid_transaction_records a " +
							"LEFT JOIN user_details b ON a.user_id = b.user_id " +
							"WHERE fullname = '" + Base64.getEncoder().encodeToString(cipherText) + "' " +
								"AND (date(a.entry_time) between '" + transactionmodel.date_start + "' " +
								"AND '" + transactionmodel.date_end +"') AND a.id LIKE ('" + transactionmodel.transaction_id + "%') "+
								type_history + " AND a.or_id IS NOT NULL GROUP BY a.or_id " +
							"LIMIT " + transactionmodel.data_counts + " OFFSET " + offset;

						sql3 = "SELECT COUNT(or_id) AS `ROW`, SUM(amount) AS total_amount " +
							"FROM (" +
								"SELECT or_id, MAX(amount) AS amount " +
								"FROM rfid_transaction_records " +
								"WHERE fullname = '" + Base64.getEncoder().encodeToString(cipherText) + "' "+
									"AND (date(entry_time) between '" + transactionmodel.date_start + "' AND '" + transactionmodel.date_end +"') " +
									"AND id LIKE ('" + transactionmodel.transaction_id + "%') " + 
									type_history + " AND or_id IS NOT NULL GROUP BY or_id) AS result;";
               } else {
                  if (!transactionmodel.fullname.equals("")) {
                     result = new JSONObject();
                     con.rss.close();
                     con.pst.close();
                     con.st.close();
                     con.close();
                     logger.debug("Connection Closed: " + con.pst.hashCode());
                     result.put("status", "failed");
                     result.put("result", "invalid_request");
                     logger.info("==================");
                     logger.info("RESPONSE: " + result);
                     return Response.status(Status.BAD_REQUEST).entity(result).build();
                  }

                  sql = "SELECT ROW_NUMBER() OVER(ORDER BY MIN(" + transactionmodel.filter_data +") " + sort + ", MIN(a.entry_time) DESC) AS row_num, " +
								"a.or_id AS id, MIN(a.transaction_type) AS type, MIN(a.entry_time) AS entry_time, " +
								"MIN(a.entry_gate) AS entry_gate, MIN(a.exit_time) AS exit_time, MIN(a.exit_gate) AS exit_gate, " +
								"MIN(b.fullname) AS fullname, IFNULL(MIN(a.amount),0) AS amount, MIN(a.print_count) AS print_count " +
							"FROM rfid_transaction_records a " +
							"LEFT JOIN user_details b ON a.user_id = b.user_id " +
							"WHERE date(a.entry_time) between '" + transactionmodel.date_start + "' " +
								"AND '" + transactionmodel.date_end +"') " +
								"AND a.id LIKE ('" + transactionmodel.transaction_id + "%') "+
								type_history + " AND a.or_id IS NOT NULL GROUP BY a.or_id " +
							"LIMIT " + transactionmodel.data_counts + " OFFSET " + offset;

						sql3 = "SELECT COUNT(or_id) AS `ROW`, SUM(amount) AS total_amount " +
							"FROM (" +
								"SELECT or_id, MAX(amount) AS amount " +
								"FROM rfid_transaction_records " +
								"WHERE (date(entry_time) between '" + transactionmodel.date_start + "' AND '" + transactionmodel.date_end +"') " +
									type_history + " AND or_id IS NOT NULL GROUP BY or_id) AS result;";
               }
            } else if (transactionmodel.fullname != "") {
               sql = "SELECT ROW_NUMBER() OVER(ORDER BY MIN(" + transactionmodel.filter_data +") " + sort + ", MIN(a.entry_time) DESC) AS row_num, " +
								"a.or_id AS id, MIN(a.transaction_type) AS type, MIN(a.entry_time) AS entry_time, " +
								"MIN(a.entry_gate) AS entry_gate, MIN(a.exit_time) AS exit_time, MIN(a.exit_gate) AS exit_gate, " +
								"MIN(b.fullname) AS fullname, IFNULL(MIN(a.amount),0) AS amount, MIN(a.print_count) AS print_count " +
							"FROM rfid_transaction_records a " +
							"LEFT JOIN user_details b ON a.user_id = b.user_id " +
							"WHERE fullname = '" + Base64.getEncoder().encodeToString(cipherText) + "' " +
								"AND (date(a.entry_time) between '" + transactionmodel.date_start + "' " +
								"AND '" + transactionmodel.date_end +"') " +
								type_history + " AND a.or_id IS NOT NULL GROUP BY a.or_id " +
							"LIMIT " + transactionmodel.data_counts + " OFFSET " + offset;

						sql3 = "SELECT COUNT(or_id) AS `ROW`, SUM(amount) AS total_amount " +
							"FROM (" +
								"SELECT a.or_id, MAX(a.amount) AS amount " +
								"FROM rfid_transaction_records a " +
                        "LEFT JOIN user_details b ON b.user_id = a.user_id " +
								"WHERE b.fullname = '" + Base64.getEncoder().encodeToString(cipherText) + "' "+
									"AND (date(a.entry_time) between '" + transactionmodel.date_start + "' AND '" + transactionmodel.date_end +"') " +
									type_history + " AND a.or_id IS NOT NULL GROUP BY a.or_id) AS result";
            } else {
               if (!transactionmodel.fullname.equals("")) {
                  result = new JSONObject();
                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  logger.debug("Connection Closed: " + con.pst.hashCode());
                  result.put("status", "failed");
                  result.put("result", "invalid_request");
                  logger.info("==================");
                  logger.info("RESPONSE: " + result);
                  return Response.status(Status.BAD_REQUEST).entity(result).build();
               }

               sql = "SELECT ROW_NUMBER() OVER(ORDER BY MIN(" + transactionmodel.filter_data +") " + sort + ", MIN(a.entry_time) DESC) AS row_num, " +
								"a.or_id AS id, MIN(a.transaction_type) AS type, MIN(a.entry_time) AS entry_time, " +
								"MIN(a.entry_gate) AS entry_gate, MIN(a.exit_time) AS exit_time, MIN(a.exit_gate) AS exit_gate, " +
								"MIN(b.fullname) AS fullname, IFNULL(MIN(a.amount),0) AS amount, MIN(a.print_count) AS print_count " +
							"FROM rfid_transaction_records a " +
							"LEFT JOIN user_details b ON a.user_id = b.user_id " +
							"WHERE (date(a.entry_time) between '" + transactionmodel.date_start + "' " +
								"AND '" + transactionmodel.date_end +"') " +
								type_history + " AND a.or_id IS NOT NULL GROUP BY a.or_id " +
							"LIMIT " + transactionmodel.data_counts + " OFFSET " + offset;

						sql3 = "SELECT COUNT(or_id) AS `ROW`, SUM(amount) AS total_amount " +
							"FROM (" +
								"SELECT or_id, MAX(amount) AS amount " +
								"FROM rfid_transaction_records " +
								"WHERE (date(entry_time) between '" + transactionmodel.date_start + "' AND '" + transactionmodel.date_end +"') " +
									type_history + " AND or_id IS NOT NULL GROUP BY or_id) AS result;";
            }

            logger.info("SQL1: " + sql);
            logger.info("SQL3: " + sql3);
            con.pst = con.con.prepareStatement(sql);
            con.rss = con.st.executeQuery(sql);
            result = new JSONObject();
            result_data = new ArrayList();
            if (!con.rss.next()) {
               con.rss.close();
               con.pst.close();
               con.st.close();
               con.close();
               logger.debug("Connection Closed: " + con.pst.hashCode());
               result.put("status", "success");
               result.put("result", "no_record_found");
               logger.info("===============================");
               logger.info("RESPONSE: result");
               return Response.status(Status.OK).entity(result).build();
            } else {
               data = new JSONObject();

               do {
                  data = new JSONObject();
                  fullname = con.rss.getString("fullname");
                  if (fullname != null && !fullname.isEmpty()) {
                     try {
                        byte[] decryptBytes = Base64.getDecoder().decode(fullname);
                        String fullnameDecrypted = decrypt(decryptBytes, originalKey, iv);
                        data.put("fullname", fullnameDecrypted);
                     } catch (Exception e) {
                        // Log or handle decode/decrypt error gracefully
                        data.put("fullname", ""); // or "ERROR_DECODING"
                     }
                  } else {
                     data.put("fullname", ""); // or "N/A"
                  }

                  Double amount_final = con.rss.getDouble("amount");
                  //byte[] decrypt = Base64.getDecoder().decode(fullname);
                  //String fullname_decrypted = decrypt(decrypt, originalKey, iv);
                  data.put("id", con.rss.getInt("id"));
                  data.put("entry_time", con.rss.getString("entry_time"));
                  data.put("exit_time", exit_time = con.rss.getString("exit_time"));
                  data.put("entry_gate", con.rss.getString("entry_gate"));
                  data.put("exit_gate", con.rss.getString("exit_gate"));
                  data.put("amount", df.format(amount_final));
                  //data.put("fullname", fullname_decrypted);
                  data.put("type", con.rss.getString("type"));
                  data.put("print_count", con.rss.getInt("print_count"));
                  result_data.add(data);
               } while(con.rss.next());

               logger.info("Executing Query3..");
               con.pst = con.con.prepareStatement(sql3);
               con.rss = con.st.executeQuery(sql3);
               if (!con.rss.next()) {
                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  logger.debug("Connection Closed: " + con.pst.hashCode());
                  result.put("result", "no_record_found");
                  logger.info("===============================");
                  logger.info("RESPONSE:" + result);
                  return Response.status(Status.OK).entity(result).build();
               } else {
                  do {
                     logger.info("ROW COUNT RESULT1:" + con.rss.getInt("ROW"));
                     rows_count = con.rss.getInt("ROW");
                     final_total = con.rss.getInt("total_amount");
                  } while(con.rss.next());

                  int row_counts = rows_count;
                  Double final_total_double = (double)final_total;
                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  logger.debug("Connection Closed: " + con.pst.hashCode());
                  result.put("rows_count", row_counts);
                  result.put("total_amount", df.format(final_total_double));
                  result.put("status", "success");
                  result.put("result", result_data);
                  logger.info("===============================");
                  logger.info("RESPONSE: " + result);
                  return Response.status(Status.OK).entity(result).build();
               }
            }
         }
      } catch (Exception var9) {
         var9.printStackTrace();
         return Response.status(Status.BAD_REQUEST).entity(result).build();
      }
   }

   @GET
   @Path("exportBookSaleDetails")
   @Consumes({"application/json"})
   @Produces({"application/json"})
   public Object exportBook1() throws Exception {
      logger.info("Exporting Booksale Records..");
      result = new JSONObject();
      connection con = new connection();
      con.connect();
      sql = "SELECT * FROM company_details  WHERE name = 'Lima Land Inc.'";
      logger.info("SQL: " + sql);
      con.rss = con.st.executeQuery(sql);
      con.pst = con.con.prepareStatement(sql);
      if (!con.rss.next()) {
         con.rss.close();
         con.pst.close();
         con.st.close();
         con.close();
         logger.debug("Connection Closed: " + con.pst.hashCode());
         result.put("status", "success");
         result.put("result", "no_record_found");
         logger.info("===============================");
         logger.info("RESPONSE: " + result);
         return Response.status(Status.OK).entity(result).build();
      } else {
         do {
            company_name = con.rss.getString("name");
            company_address = con.rss.getString("address");
            tin = con.rss.getString("tin");
            accr_id = con.rss.getString("accr_id");
         } while(con.rss.next());

         Config config = Config.getInstance();
         con.rss.close();
         con.pst.close();
         con.st.close();
         con.close();
         logger.debug("Connection Closed: " + con.pst.hashCode());
         app_name = config.getString("app.name");
         serial_number = config.getString("app.serial.no");
         min = config.getString("app.min");
         terminal_number = config.getString("app.terminal.no");
         result.put("company_name", company_name);
         result.put("company_address", company_address);
         result.put("tin", tin);
         result.put("app_name", app_name);
         result.put("serial_number", serial_number);
         result.put("min", min);
         result.put("terminal_number", terminal_number);
         return Response.status(Status.OK).entity(result).build();
      }
   }

   @GET
   @Path("getEndOfDay")
   @Consumes({"application/json"})
   @Produces({"application/json"})
   public Object endOfDay() throws Exception {
      logger.info("Checking if Z-Report is already printed ");
      connection con = new connection();
      con.connect();
      result = new JSONObject();
      sql = " SELECT * FROM z_reading_reports WHERE DATE(start_date) = DATE(NOW())";
      logger.info("SQL: " + sql);
      con.rss = con.st.executeQuery(sql);
      con.pst = con.con.prepareStatement(sql);
      if (!con.rss.next()) {
         con.rss.close();
         con.pst.close();
         con.st.close();
         con.close();
         logger.debug("Connection Closed: " + con.pst.hashCode());
         logger.info("===============================");
         result.put("status", "success");
         result.put("message", "no_record_found");
         logger.info("RESPONSE: " + result);
         return Response.status(Status.OK).entity(result).build();
      } else {
         do {
            id = con.rss.getInt("id");
         } while(con.rss.next());

         con.rss.close();
         con.pst.close();
         con.st.close();
         con.close();
         logger.debug("Connection Closed: " + con.pst.hashCode());
         result.put("status", "success");
         result.put("message", "record_found");
         result.put("z_report_id", id);
         return Response.status(Status.OK).entity(result).build();
      }
   }

   @POST
   @Path("exportBookSaleReports")
   @Consumes({"application/json"})
   @Produces({"application/json"})
   public Object exportBook2(ExportBookSaleReportModel exportbooksalereportmodel) throws Exception {
      logger.info("Exporting Booksale Records..");
      connection con = new connection();
      con.connect();
      String date_start = "";
      String date_end = "";
      sql = "select * from sales_book_records where date(`date`) between '" + exportbooksalereportmodel.date_start + "' AND '" + exportbooksalereportmodel.date_end + "'";
      logger.info("SQL: " + sql);
      con.rss = con.st.executeQuery(sql);
      con.pst = con.con.prepareStatement(sql);
      if (!con.rss.next()) {
         con.rss.close();
         con.pst.close();
         con.st.close();
         con.close();
         logger.debug("Connection Closed: " + con.pst.hashCode());
         logger.info("===============================");
         result.put("status", "success");
         result.put("result", "no_record_found");
         logger.info("RESPONSE: " + result);
         return Response.status(Status.OK).entity(result).build();
      } else {
         logger.info("QUERY...");
         StringBuilder sb = new StringBuilder();
         sb.append("Date ;Beginning SI/OR No.;Ending SI/OR No.;Grand Accum. Sales Ending Balance;Grand Accum. Beg.Balance;Sales Issued w/ Manual SI/OR (per RR 16-2018);Gross Sales for the Day;VATable Sales;VAT Amount;VAT-Exempt Sales;Zero-Rated Sales;Deductions;;;;;;;;Adjustment on VAT;;;;;;VAT Payable;Net Sales;Sales Overrun /Overflow;Total Income;Reset Counter;Z -Counter;Remarks\r\n;;;;;;;;;;;Discount;;;;;Returns;Voids;Total Deductions;Discount;;;VAT on Returns;Others;Total VAT Adjustment;;;;;;;\r\n;;;;;;;;;;;SC;PWD;NAAC;Solo Parent;Others;;;;SC;PWD;Others;;;;;;;;;;\n");

         do {
            booksale_date = con.rss.getString("date");
            book_sale_or_start = con.rss.getInt("or_start");
            book_sale_or_end = con.rss.getInt("or_end");
            book_grand_accu_end_balance = con.rss.getDouble("grand_accu_ending_balance");
            book_grand_accu_start_balance = con.rss.getDouble("grand_accu_starting_balance");
            sales_issue_manual_si_or = con.rss.getString("sales_issue_manual_si_or");
            gross_sales_for_the_day = con.rss.getDouble("gross_sales_for_the_day");
            vatable_sales = con.rss.getDouble("vatable_sales");
            vat_amount = con.rss.getDouble("vat_amount");
            vat_exempt_sales = con.rss.getDouble("vat_exempt_sales");
            zero_rated_sales = con.rss.getDouble("zero_rated_sales");
            vat_payable = con.rss.getDouble("vat_payable");
            net_sales = con.rss.getDouble("net_sales");
            total_income = con.rss.getDouble("total_income");
            z_counter = con.rss.getInt("z_counter");
            sb.append(booksale_date);
            sb.append(";");
            sb.append(book_sale_or_start);
            sb.append(";");
            sb.append(book_sale_or_end);
            sb.append(";");
            sb.append(df.format(book_grand_accu_end_balance));
            sb.append(";");
            sb.append(df.format(book_grand_accu_start_balance));
            sb.append(";");
            sb.append(sales_issue_manual_si_or);
            sb.append(";");
            sb.append(df.format(gross_sales_for_the_day));
            sb.append(";");
            sb.append(df.format(vatable_sales));
            sb.append(";");
            sb.append(df.format(vat_amount));
            sb.append(";");
            sb.append(df.format(vat_exempt_sales));
            sb.append(";");
            sb.append(df.format(zero_rated_sales));
            sb.append(";");
            sb.append("N/A");
            sb.append(";");
            sb.append("N/A");
            sb.append(";");
            sb.append("N/A");
            sb.append(";");
            sb.append("N/A");
            sb.append(";");
            sb.append("N/A");
            sb.append(";");
            sb.append("N/A");
            sb.append(";");
            sb.append("N/A");
            sb.append(";");
            sb.append("N/A");
            sb.append(";");
            sb.append("N/A");
            sb.append(";");
            sb.append("N/A");
            sb.append(";");
            sb.append("N/A");
            sb.append(";");
            sb.append("N/A");
            sb.append(";");
            sb.append("N/A");
            sb.append(";");
            sb.append("N/A");
            sb.append(";");
            sb.append(df.format(vat_payable));
            sb.append(";");
            sb.append(df.format(net_sales));
            sb.append(";");
            sb.append("N/A");
            sb.append(";");
            sb.append(df.format(total_income));
            sb.append(";");
            sb.append("N/A");
            sb.append(";");
            sb.append(z_counter);
            sb.append(";");
            sb.append("-");
            sb.append("\n");
         } while(con.rss.next());

         logger.info("SB: " + sb);
         con.rss.close();
         con.pst.close();
         con.st.close();
         con.close();
         logger.debug("Connection Closed: " + con.pst.hashCode());
         return Response.ok(sb.toString()).build();
      }
   }

   @POST
   @Path("generateEJournal")
   @Consumes({"application/json"})
   @Produces({"application/json"})
   public Object e_journal(ExportBookSaleReportModel exportbooksalereportmodel) throws Exception {
      logger.info("Generating E-Journal..");
      result = new JSONObject();
      connection con = new connection();
      con.connect();
      sql = "SELECT * FROM company_details WHERE id = 1";
      logger.info("===============================");
      logger.info("SQL: " + sql);
      con.rss = con.st.executeQuery(sql);
      con.pst = con.con.prepareStatement(sql);
      if (!con.rss.next()) {
         con.rss.close();
         con.pst.close();
         con.st.close();
         con.close();
         logger.debug("Connection Closed: " + con.pst.hashCode());
         result.put("status", "success");
         result.put("result", "no_record_found");
         logger.info("===============================");
         logger.info("RESPONSE: " + result);
         return Response.status(Status.OK).entity(result).build();
      } else {
         do {
            company_name = con.rss.getString("name");
            company_address = con.rss.getString("address");
            tin = con.rss.getString("tin");
            accr_id = con.rss.getString("accr_id");
            date_issued = con.rss.getDate("date_issued");
         } while(con.rss.next());

         sql2 = "SELECT * FROM company_details WHERE id = 2";
         logger.info("===============================");
         logger.info("SQL2: " + sql2);
         con.rss = con.st.executeQuery(sql2);
         con.pst = con.con.prepareStatement(sql2);
         if (!con.rss.next()) {
            con.rss.close();
            con.pst.close();
            con.st.close();
            con.close();
            logger.debug("Connection Closed: " + con.pst.hashCode());
            result.put("status", "success");
            result.put("result", "no_record_found");
            logger.info("===============================");
            logger.info("RESPONSE: " + result);
            return Response.status(Status.OK).entity(result).build();
         } else {
            do {
               company_name_sysnet = con.rss.getString("name");
               company_address_sysnet = con.rss.getString("address");
               tin_sysnet = con.rss.getString("tin");
               accr_id_sysnet = con.rss.getString("accr_id");
            } while(con.rss.next());

            byte[] key = skey.getBytes();
            SecretKey originalKey = new SecretKeySpec(key, 0, key.length, "AES");
            result = new JSONObject();
            result_data = new ArrayList();
            sql3 = "SELECT a.*, b.fullname, c.description from rfid_transaction_records a LEFT JOIN user_details b ON a.user_id = b.user_id LEFT JOIN rfid_classification_types c ON a.rfid_classification_type_id = c.id  where  DATE(`entry_time`) BETWEEN '" + exportbooksalereportmodel.date_start + "' AND '" + exportbooksalereportmodel.date_end + "'";
            logger.info("SQL: " + sql3);
            con.rss = con.st.executeQuery(sql3);
            con.pst = con.con.prepareStatement(sql3);
            if (!con.rss.next()) {
               con.rss.close();
               con.pst.close();
               con.st.close();
               con.close();
               logger.debug("Connection Closed: " + con.pst.hashCode());
               result.put("status", "success");
               result.put("result", "no_record_found");
               logger.info("===============================");
               logger.info("RESPONSE: " + result);
               return Response.status(Status.OK).entity(result).build();
            } else {
               result_data = new ArrayList();

               do {
                  fullname = con.rss.getString("b.fullname");
                  byte[] decrypt = Base64.getDecoder().decode(fullname);
                  String fullname_decrypted = decrypt(decrypt, originalKey, iv);
                  entry_time_date = con.rss.getDate("a.entry_time");
                  entry_time_datetime = con.rss.getTime("a.entry_time");
                  vatable_sales = con.rss.getDouble("a.sub_total");
                  vat_amount = con.rss.getDouble("a.vat_amount");
                  total_amount_due = con.rss.getDouble("a.total_amount_due");
                  transaction_type = con.rss.getString("a.transaction_type");
                  description_e_journal = con.rss.getString("c.description");
                  paid_amount = con.rss.getDouble("a.paid_amount");
                  change = con.rss.getDouble("a.change");
                  data = new JSONObject();
                  data.put("transaction_header", transaction_type);
                  data.put("cashier_name", fullname_decrypted);
                  data.put("date", date_12.format(entry_time_date));
                  data.put("time", time_12.format(entry_time_datetime));
                  data.put("item_number", 1);
                  if (description_e_journal == null) {
                     description_e_journal = "Penalty";
                  }

                  data.put("description", description_e_journal);
                  String or_id = String.format("%015d", con.rss.getInt("a.id"));
                  data.put("or_id", or_id);
                  Double amount = (double)con.rss.getInt("a.amount");
                  String amount_str = df.format(amount);
                  data.put("amount", amount_str);
                  data.put("VATable", vatable_sales);
                  data.put("vat_amount", vat_amount);
                  Double vat_exempted = 0.00;
                  Double vat_zero_rated = 0.00;
                  String vat_exempted_str = df.format(vat_exempted);
                  String vat_zero_rated_str = df.format(vat_zero_rated);
                  data.put("vat_exempted", vat_exempted_str);
                  data.put("vat_zero_rated", vat_zero_rated_str);
                  String total_amount_due_str = df.format(total_amount_due);
                  data.put("total_amount_due", total_amount_due_str);
                  String paid_amount_str = df.format(paid_amount);
                  data.put("cash_tendered", paid_amount_str);
                  String change_str = df.format(change);
                  data.put("change", change_str);
                  data.put("transaction_type", "CASH");
                  result_data.add(data);
               } while(con.rss.next());

               x_reading_report(originalKey, exportbooksalereportmodel.date_start, exportbooksalereportmodel.date_end);
               z_reading_report(originalKey, exportbooksalereportmodel.date_start, exportbooksalereportmodel.date_end);
               default_obj = new JSONObject();
               x_reading_obj = new JSONObject();
               z_reading_obj = new JSONObject();
               final_array = new ArrayList();
               default_obj.put("default", result_data);
               if (x_result_data.contains((Object)null)) {
                  logger.info("=================== NULL =================");
                  x_reading_obj.put("x_reading_report", (Object)null);
               } else {
                  logger.info("=================== NOT NULL =================");
                  x_reading_obj.put("x_reading_report", x_result_data);
               }

               if (z_result_data.contains((Object)null)) {
                  logger.info("=================== NULL =================");
                  z_reading_obj.put("z_reading_report", (Object)null);
               } else {
                  logger.info("=================== NOT NULL =================");
                  z_reading_obj.put("z_reading_report", z_result_data);
               }

               final_array.add(result_data);
               final_array.add(x_result_data);
               final_array.add(z_result_data);
               logger.info("FINAL ARRAY: " + final_array);
               Config config = Config.getInstance();
               app_name = config.getString("app.name");
               serial_number = config.getString("app.serial.no");
               min = config.getString("app.min");
               terminal_number = config.getString("app.terminal.no");
               accr_id_no = config.getString("app.accr.no");
               result.put("status", "success");
               result.put("result", final_array);
               result.put("company_name_top", company_name);
               result.put("address_top", company_address);
               result.put("tin_top", tin);
               result.put("pos_serial", serial_number);
               result.put("pos_min", min);
               result.put("pos_product", terminal_number);
               result.put("accr_id_no", accr_id_no);
               result.put("company_name_below", company_name_sysnet);
               result.put("address_below", company_address_sysnet);
               result.put("tin_below", tin_sysnet);
               result.put("date_issued_below", date_12.format(date_issued));
               app_name = config.getString("app.name");
               con.rss.close();
               con.pst.close();
               con.st.close();
               logger.debug("Connection Closed: " + con.pst.hashCode());
               result.put("version", app_name);
               logger.info("TIME: " + entry_time_date);
               return Response.status(Status.OK).entity(result).build();
            }
         }
      }
   }

   @POST
   @Path("xReading")
   @Consumes({"application/json"})
   @Produces({"application/json"})
   public Object xReading(XReadingModel xreadingmodel) throws SQLException {
      try {
         result = new JSONObject();
         logger.info("Starting X-READING API..");
         byte[] key = skey.getBytes();
         new SecretKeySpec(key, 0, key.length, "AES");
         connection con = new connection();
         con.connect();
         double cash_in_drawer = (double)xreadingmodel.cash_in_drawer;
         sql = "CALL JAVA_X_READING_INSERT(" + cash_in_drawer + ", " + xreadingmodel.is_reset_fund + ", " + xreadingmodel.user_id + ")";
         logger.info("SQL: " + sql);
         con.rss = con.st.executeQuery(sql);
         con.pst = con.con.prepareStatement(sql);
         if (!con.rss.next()) {
            con.rss.close();
            con.pst.close();
            con.st.close();
            con.close();
            logger.debug("Connection Closed: " + con.pst.hashCode());
            result.put("status", "success");
            result.put("result", "no_record_found");
            logger.info("===============================");
            logger.info("RESPONSE: " + result);
            return Response.status(Status.OK).entity(result).build();
         } else {
            do {
               status_sp = con.rss.getString("STATUS");
            } while(con.rss.next());

            if (!status_sp.equals("SUCCESS")) {
               if (status_sp.equals("ALREADY_EXIST")) {
                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  result.put("status", "success");
                  result.put("message", "already_exist");
                  logger.info("=====================");
                  logger.info("RESULT: " + result);
                  return Response.status(Status.OK).entity(result).build();
               } else {
                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  logger.debug("Connection Closed: " + con.pst.hashCode());
                  result.put("status", "success");
                  result.put("message", "database_error");
                  logger.info("=====================");
                  logger.info("RESULT: " + result);
                  return Response.status(Status.OK).entity(result).build();
               }
            } else {
               sql2 = "SELECT max(id) as 'last_id' from x_reading_reports";
               con.rss = con.st.executeQuery(sql2);
               con.pst = con.con.prepareStatement(sql2);
               logger.info("SQL2: " + sql2);
               if (!con.rss.next()) {
                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  logger.debug("Connection Closed: " + con.pst.hashCode());
                  result.put("status", "success");
                  result.put("result", "no_record_found");
                  logger.info("===============================");
                  logger.info("RESPONSE: " + result);
                  return Response.status(Status.OK).entity(result).build();
               } else {
                  do {
                     last_id = (long)con.rss.getInt("last_id");
                  } while(con.rss.next());

                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  logger.debug("Connection Closed: " + con.pst.hashCode());
                  result.put("status", "success");
                  result.put("x_report_id", last_id);
                  result.put("message", "successfully_Inserted");
                  logger.info("=====================");
                  logger.info("RESULT: " + result);
                  return Response.status(Status.OK).entity(result).build();
               }
            }
         }
      } catch (Exception var7) {
         result = new JSONObject();
         var7.printStackTrace();
         logger.info("INVALID REQUEST");
         result.put("status", "failed");
         result.put("result", "invalid_request");
         return Response.status(Status.BAD_REQUEST).entity(result).build();
      }
   }

   @GET
   @Path("checkZreadingReport")
   @Consumes({"application/json"})
   @Produces({"application/json"})
   public Object checkZReadingReport() throws SQLException, NamingException, ClassNotFoundException {
      result = new JSONObject();
      logger.info("Starting Check Z-READING if already printed or not..");
      byte[] key = skey.getBytes();
      new SecretKeySpec(key, 0, key.length, "AES");
      connection con = new connection();
      con.connect();
      sql = "SELECT * FROM z_reading_reports WHERE DATE(date_created) = DATE(NOW())";
      con.rss = con.st.executeQuery(sql);
      con.pst = con.con.prepareStatement(sql);
      if (!con.rss.next()) {
         con.rss.close();
         con.pst.close();
         con.st.close();
         con.close();
         logger.debug("Connection Closed: " + con.pst.hashCode());
         result.put("status", "success");
         result.put("result", "no_record_found");
         logger.info("===============================");
         logger.info("RESPONSE: " + result);
         return Response.status(Status.OK).entity(result).build();
      } else {
         do {
            id = con.rss.getInt("id");
         } while(con.rss.next());

         con.rss.close();
         con.pst.close();
         con.st.close();
         con.close();
         logger.debug("Connection Closed: " + con.pst.hashCode());
         result.put("status", "success");
         result.put("message", "z_reading_report_is_already_printed");
         logger.info("===============================");
         logger.info("RESPONSE: " + result);
         return Response.status(Status.OK).entity(result).build();
      }
   }

   @POST
   @Path("zReading")
   @Consumes({"application/json"})
   @Produces({"application/json"})
   public Object zReading(ZReadingModel zreadingmodel) throws SQLException {
      try {
         result = new JSONObject();
         logger.info("Starting Z-READING API..");
         byte[] key = skey.getBytes();
         z_id = 0;
         new SecretKeySpec(key, 0, key.length, "AES");
         connection con = new connection();
         con.connect();
         double cash_in_drawer = (double)zreadingmodel.cash_in_drawer;
         sql = "SELECT id FROM z_reading_reports ORDER BY id DESC LIMIT 1";
         con.rss = con.st.executeQuery(sql);
         con.pst = con.con.prepareStatement(sql);
         if (!con.rss.next()) {
            is_fresh_data = true;
            z_id = 1;
         } else {
            do {
               is_fresh_data = false;
               z_id = con.rss.getInt("id");
            } while(con.rss.next());
         }

         if (is_fresh_data) {
            sql = "CALL JAVA_Z_READING_INSERT(" + cash_in_drawer + ", " + zreadingmodel.user_id + "," + z_id + ")";
         } else {
            z_id = z_id + 1;
            sql = "CALL JAVA_Z_READING_INSERT(" + cash_in_drawer + ", " + zreadingmodel.user_id + "," + z_id + ")";
         }

         logger.info("SQL: " + sql);
         con.rss = con.st.executeQuery(sql);
         con.pst = con.con.prepareStatement(sql);
         if (!con.rss.next()) {
            con.rss.close();
            con.pst.close();
            con.st.close();
            con.close();
            logger.debug("Connection Closed: " + con.pst.hashCode());
            result.put("status", "success");
            result.put("result", "no_record_found");
            logger.info("===============================");
            logger.info("RESPONSE: " + result);
            return Response.status(Status.OK).entity(result).build();
         } else {
            do {
               status_sp = con.rss.getString("STATUS");
            } while(con.rss.next());

            if (!status_sp.equals("SUCCESS")) {
               if (status_sp.equals("ALREADY_EXIST")) {
                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  logger.debug("Connection Closed: " + con.pst.hashCode());
                  result.put("status", "success");
                  result.put("message", "already_exist");
                  logger.info("=====================");
                  logger.info("RESULT: " + result);
                  return Response.status(Status.OK).entity(result).build();
               } else {
                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  logger.debug("Connection Closed: " + con.pst.hashCode());
                  result.put("status", "success");
                  result.put("message", "database_error");
                  logger.info("=====================");
                  logger.info("RESULT: " + result);
                  return Response.status(Status.OK).entity(result).build();
               }
            } else {
               sql2 = "SELECT max(id) as 'last_id' from z_reading_reports";
               con.rss = con.st.executeQuery(sql2);
               con.pst = con.con.prepareStatement(sql2);
               logger.info("SQL2: " + sql2);
               if (!con.rss.next()) {
                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  logger.debug("Connection Closed: " + con.pst.hashCode());
                  result.put("status", "success");
                  result.put("result", "no_record_found");
                  logger.info("===============================");
                  logger.info("RESPONSE: " + result);
                  return Response.status(Status.OK).entity(result).build();
               } else {
                  do {
                     last_id = (long)con.rss.getInt("last_id");
                  } while(con.rss.next());

                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  logger.debug("Connection Closed: " + con.pst.hashCode());
                  result.put("status", "success");
                  result.put("z_report_id", last_id);
                  result.put("message", "successfully_Inserted");
                  logger.info("=====================");
                  logger.info("RESULT: " + result);
                  return Response.status(Status.OK).entity(result).build();
               }
            }
         }
      } catch (Exception var7) {
         result = new JSONObject();
         var7.printStackTrace();
         logger.info("INVALID REQUEST");
         result.put("status", "failed");
         result.put("result", "invalid_request");
         return Response.status(Status.BAD_REQUEST).entity(result).build();
      }
   }

   @POST
   @Path("generateAuditTrail")
   @Consumes({"application/json"})
   @Produces({"application/json"})
   public Object generateAuditTrails(ExportAuditTrailModel exportaudittrailmodel) throws Exception {
      logger.info("Generating Audit Trails..");
      connection con = new connection();
      con.connect();
      result = new JSONObject();
      sql = "SELECT a.*, b.description, c.fullname FROM audit_trails a LEFT JOIN audit_trail_actions b ON a.action_id = b.id LEFT JOIN user_details c ON a.user_id = c.user_id where date(a.date_created) between '" + exportaudittrailmodel.date_start + "' AND '" + exportaudittrailmodel.date_end + "'";
      logger.info("SQL: " + sql);
      con.rss = con.st.executeQuery(sql);
      con.pst = con.con.prepareStatement(sql);
      if (!con.rss.next()) {
         con.rss.close();
         con.pst.close();
         con.st.close();
         con.close();
         logger.debug("Connection Closed: " + con.pst.hashCode());
         result.put("status", "success");
         result.put("result", "no_record_found");
         logger.info("===============================");
         logger.info("RESPONSE: " + result);
         return Response.status(Status.OK).entity(result).build();
      } else {
         result_data = new ArrayList();

         do {
            user_id = con.rss.getInt("a.user_id");
            reason = con.rss.getString("a.reason");
            action_id = con.rss.getInt("a.action_id");
            audit_date = con.rss.getString("a.date_created");
            transaction_id = con.rss.getInt("a.rfid_transaction_record_id");
            action = con.rss.getString("b.description");
            data = new JSONObject();
            String inputFormat = "yyyy-MM-dd HH:mm:ss";
            String outputFormat = "MM:dd:yyyy-hh:mm:a";
            DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern(inputFormat);
            LocalDateTime dateTime = LocalDateTime.parse(audit_date, inputFormatter);
            DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern(outputFormat);
            String formattedDate = dateTime.format(outputFormatter);
            cashier_name = con.rss.getString("c.fullname");
            byte[] key = skey.getBytes();
            SecretKey originalKey = new SecretKeySpec(key, 0, key.length, "AES");
            byte[] decrypt = Base64.getDecoder().decode(cashier_name);
            fullname_decrypted_2 = decrypt(decrypt, originalKey, iv);
            String transactions_id = "";
            if (transaction_id == 0) {
               transactions_id = "-";
            } else {
               transactions_id = String.valueOf(transaction_id);
            }

            data.put("user_id", user_id);
            data.put("cashier_name", fullname_decrypted_2);
            data.put("reason", reason);
            data.put("action", action);
            data.put("audit_date", "[" + formattedDate + "]");
            data.put("transaction_id", transactions_id);
            result_data.add(data);
         } while(con.rss.next());

         con.rss.close();
         con.pst.close();
         con.st.close();
         con.close();
         logger.debug("Connection Closed: " + con.pst.hashCode());
         result.put("result", result_data);
         return Response.status(Status.OK).entity(result).build();
      }
   }

   @POST
   @Path("check_rfid")
   @Consumes({"application/json"})
   @Produces({"application/json"})
   public Object check_rfid(RfidModel rfidmodel) throws SQLException {
      try {
         logger.info("Start Check RFID API..");
         logger.info("Checking RFID CARD Number..");
         connection con = new connection();
         con.connect();
         String final_card_number = "";
         if (rfidmodel.card_number.length() == 10) {
            final_card_number = rfidmodel.card_number;
         } else {
            int cardnumber_num = Integer.valueOf(rfidmodel.card_number);
            final_card_number = String.format("%0100", cardnumber_num);
         }

         sql = "SELECT a.card_number, a.rfid_transaction_record_id,a.status, b.rfid_classification_type_id,b.entry_time, b.entry_gate FROM rfid_cards a LEFT JOIN rfid_transaction_records b ON a.rfid_transaction_record_id = b.id WHERE a.card_number = '" + final_card_number + "'";
         logger.info("SQL: " + sql);
         con.rss = con.st.executeQuery(sql);
         con.pst = con.con.prepareStatement(sql);
         int card = 0;
         int row = 0;
         result = new JSONObject();
         status = null;
         if (!con.rss.next()) {
            con.rss.close();
            con.pst.close();
            con.st.close();
            con.close();
            logger.debug("Connection Closed: " + con.pst.hashCode());
            result.put("status", "success");
            result.put("result", "no_record_found");
            logger.info("===============================");
            logger.info("RESPONSE: " + result);
            return Response.status(Status.OK).entity(result).build();
         } else {
            do {
               card_number = con.rss.getString("card_number");
               status = con.rss.getString("status");
               rfid_classification_type_id = con.rss.getInt("rfid_classification_type_id");
               transaction_id = con.rss.getInt("rfid_transaction_record_id");
               entry_time = con.rss.getString("entry_time");
               entry_gate = con.rss.getString("entry_gate");
            } while(con.rss.next());

            logger.info("STATUS: " + status);
            if (rfid_classification_type_id == 1) {
               result = new JSONObject();
               sql9 = "SELECT id, card_number, status, TIMESTAMPDIFF(HOUR,\tentry_time, NOW()) AS final_date FROM rfid_transaction_records WHERE card_number = '" + card_number + "' AND STATUS = 'paid' AND exit_time IS NULL ORDER BY final_date  LIMIT 1";
               con.rss = con.st.executeQuery(sql9);
               con.pst = con.con.prepareStatement(sql9);
               if (!con.rss.next()) {
                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  logger.debug("Connection Closed: " + con.pst.hashCode());
                  logger.info("IN USE...");
                  result.put("status", "no_record_found");
                  return Response.status(Status.OK).entity(result).build();
               } else {
                  do {
                     logger.info("Inserted Card Number is " + card_number);
                     id = con.rss.getInt("id");
                     count = con.rss.getInt("final_date");
                  } while(con.rss.next());

                  logger.info("========= IN USE - NOT OVERSTAY ===========");
                  logger.info("CARD NUMBER: " + card_number);
                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  logger.debug("Connection Closed: " + con.pst.hashCode());
                  result.put("card_number", card_number);
                  result.put("card_status", status);
                  result.put("entry_time", entry_time);
                  result.put("entry_gate", entry_gate);
                  result.put("transaction_id", transaction_id);
                  logger.info("===============================");
                  logger.info("RESPONSE: " + result);
                  return Response.status(Status.OK).entity(result).build();
               }
            } else if (status.equals("in_use")) {
               logger.info("IN USE");
               result = new JSONObject();
               sql9 = "SELECT id, card_number, status, TIMESTAMPDIFF(MINUTE, entry_time, NOW()) AS final_date FROM rfid_transaction_records WHERE card_number = '" + card_number + "' AND STATUS = 'paid' AND exit_time IS NULL ORDER BY final_date  LIMIT 1";
               con.rss = con.st.executeQuery(sql9);
               con.pst = con.con.prepareStatement(sql9);
               logger.info("SQL9: " + sql9);
               if (!con.rss.next()) {
                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  logger.debug("Connection Closed: " + con.pst.hashCode());
                  result.put("status", "no_record_found");
                  return Response.status(Status.OK).entity(result).build();
               } else {
                  do {
                     logger.info("Inserted Card Number is " + card_number);
                     id = con.rss.getInt("id");
                     count = con.rss.getInt("final_date");
                  } while(con.rss.next());

                  if (count <= 1440) {
                     logger.info("========= IN USE - NOT OVERSTAY ===========");
                     logger.info("CARD NUMBER: " + card_number);
                     con.rss.close();
                     con.pst.close();
                     con.st.close();
                     con.close();
                     logger.debug("Connection Closed: " + con.pst.hashCode());
                     result.put("status", "success");
                     result.put("card_number", card_number);
                     result.put("card_status", status);
                     result.put("entry_time", entry_time);
                     result.put("entry_gate", entry_gate);
                     result.put("transaction_id", transaction_id);
                     logger.info("===============================");
                     logger.info("RESPONSE: " + result);
                     return Response.status(Status.OK).entity(result).build();
                  } else {
                     logger.info("========= IN USE -> OVERSTAY ===========");
                     sql3 = "UPDATE rfid_transaction_records SET exit_time = NOW(), exit_gate = '" + rfidmodel.entry_gate + "', status = 'overstay',is_latest_data = 0 WHERE id = " + id;
                     PreparedStatement st = con.con.prepareStatement(sql3);
                     int rowcount = con.st.executeUpdate(sql3);
                     if (rowcount <= 0) {
                        con.rss.close();
                        con.pst.close();
                        con.st.close();
                        con.close();
                        logger.debug("Connection Closed: " + con.pst.hashCode());
                        logger.info("FAILED INSERT INTO DATABASE");
                        result.put("status", "failed");
                        return Response.status(Status.OK).entity(result).build();
                     } else {
                        logger.info("SUCCESSFULLY UPDATE INTO DATABASE");
                        result.put("status", "success");
                        sql4 = "UPDATE rfid_cards SET STATUS = 'overstay' where card_number = '" + card_number + "'";
                        PreparedStatement st2 = con.con.prepareStatement(sql4);
                        int rowcount2 = con.st.executeUpdate(sql4);
                        if (rowcount2 <= 0) {
                           con.rss.close();
                           con.pst.close();
                           con.st.close();
                           con.close();
                           logger.debug("Connection Closed: " + con.pst.hashCode());
                           logger.info("FAILED INSERT INTO DATABASE");
                           result.put("status", "failed");
                           return Response.status(Status.OK).entity(result).build();
                        } else {
                           logger.info("SUCCESSFULLY UPDATE INTO DATABASE");
                           result.put("status", "success");
                           sql10 = " SELECT id, card_number, STATUS, TIMESTAMPDIFF(HOUR,entry_time, NOW()) AS final_date, entry_time, entry_gate FROM rfid_transaction_records  WHERE card_number = '" + card_number + "' AND STATUS = 'overstay'  ORDER BY final_date  LIMIT 1";
                           con.rss = con.st.executeQuery(sql10);
                           con.pst = con.con.prepareStatement(sql10);
                           if (!con.rss.next()) {
                              con.rss.close();
                              con.pst.close();
                              con.st.close();
                              con.close();
                              logger.debug("Connection Closed: " + con.pst.hashCode());
                              logger.info("IN USE...");
                              result.put("status", "no_record_found");
                              return Response.status(Status.OK).entity(result).build();
                           } else {
                              logger.info("IM IN!");

                              do {
                                 card_number = con.rss.getString("card_number");
                                 status = con.rss.getString("status");
                                 transaction_id = con.rss.getInt("id");
                                 entry_time = con.rss.getString("entry_time");
                                 entry_gate = con.rss.getString("entry_gate");
                              } while(con.rss.next());

                              logger.info("RESPONSEEEE: " + status);
                              result = new JSONObject();
                              logger.info("CARD NUMBER: " + card_number);
                              sql8 = "SELECT * from rfid_penalty";
                              con.rss = con.st.executeQuery(sql8);
                              con.pst = con.con.prepareStatement(sql8);
                              result = new JSONObject();
                              if (!con.rss.next()) {
                                 con.rss.close();
                                 con.pst.close();
                                 con.st.close();
                                 con.close();
                                 logger.debug("Connection Closed: " + con.pst.hashCode());
                                 result.put("status", "no_record_found");
                                 return Response.status(Status.OK).entity(result).build();
                              } else {
                                 do {
                                    penalty_amount = con.rss.getInt("amount");
                                 } while(con.rss.next());

                                 con.rss.close();
                                 con.pst.close();
                                 con.st.close();
                                 con.close();
                                 logger.debug("Connection Closed: " + con.pst.hashCode());
                                 result.put("status", "success");
                                 result.put("card_number", card_number);
                                 result.put("card_status", status);
                                 result.put("entry_time", entry_time);
                                 result.put("entry_gate", entry_gate);
                                 result.put("transaction_id", transaction_id);
                                 result.put("penalty_amount", penalty_amount);
                                 logger.info("===============================");
                                 logger.info("RESPONSE: " + result);
                                 return Response.status(Status.OK).entity(result).build();
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               logger.info("CARD NUMBER: " + card_number);
               sql8 = "SELECT * from rfid_penalty";
               con.rss = con.st.executeQuery(sql8);
               con.pst = con.con.prepareStatement(sql8);
               result = new JSONObject();
               if (!con.rss.next()) {
                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  logger.debug("Connection Closed: " + con.pst.hashCode());
                  result.put("status", "no_record_found");
                  return Response.status(Status.OK).entity(result).build();
               } else {
                  do {
                     penalty_amount = con.rss.getInt("amount");
                  } while(con.rss.next());

                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  logger.debug("Connection Closed: " + con.pst.hashCode());
                  result.put("card_number", card_number);
                  result.put("card_status", status);
                  result.put("entry_time", entry_time);
                  result.put("entry_gate", entry_gate);
                  result.put("transaction_id", transaction_id);
                  result.put("penalty_amount", penalty_amount);
                  logger.info("===============================");
                  logger.info("RESPONSE: " + result);
                  return Response.status(Status.OK).entity(result).build();
               }
            }
         }
      } catch (Exception var10) {
         result = new JSONObject();
         logger.info("INVALID RFID CARD!");
         result.put("status", "failed");
         result.put("result", "invalid_rfid_card");
         return Response.status(Status.BAD_REQUEST).entity(result).build();
      }
   }

   @GET
   @Path("cashier")
   @Produces({"application/json"})
   public Object view_cashiers() throws Exception {
      logger.info("Start Viewing ALL Cashiers ");
      connection con = new connection();
      con.connect();
      sql5 = "SELECT DISTINCT b.fullname FROM rfid_transaction_records a INNER JOIN user_details b ON a.user_id = b.user_id";
      con.rss = con.st.executeQuery(sql5);
      con.pst = con.con.prepareStatement(sql5);
      cashier_array = new ArrayList();
      result = new JSONObject();
      if (!con.rss.next()) {
         con.rss.close();
         con.pst.close();
         con.st.close();
         con.close();
         logger.debug("Connection Closed: " + con.pst.hashCode());
         result.put("result", "no_record_found");
         return Response.status(Status.OK).entity(result).build();
      } else {
         byte[] key = skey.getBytes();
         SecretKeySpec originalKey = new SecretKeySpec(key, 0, key.length, "AES");

         do {
            cashier = con.rss.getString("fullname");
            byte[] decrypt = Base64.getDecoder().decode(cashier);
            String fullname_decrypted = decrypt(decrypt, originalKey, iv);
            cashier_array.add(fullname_decrypted);
         } while(con.rss.next());

         con.rss.close();
         con.pst.close();
         con.st.close();
         con.close();
         logger.debug("Connection Closed: " + con.pst.hashCode());
         result.put("cashier", cashier_array);
         logger.info("===============================");
         logger.info("RESPONSE: " + result);
         return Response.status(Status.OK).entity(result).build();
      }
   }

   @POST
   @Path("payment_penalty")
   @Consumes({"application/json"})
   @Produces({"application/json"})
   public Object penalty(PenaltyModel penaltymodel) throws SQLException {
      logger.info("START API PENALTY PAYMENT..");
      result = new JSONObject();

      try {
         connection con = new connection();
         con.connect();
         Date dateNow = new Date(System.currentTimeMillis() + TimeUnit.MINUTES.toMillis(5L));
         Timestamp ts1 = new Timestamp(dateNow.getTime());
         sql = "SELECT vat_percentage FROM settings";
         con.rss = con.st.executeQuery(sql);

         for(con.pst = con.con.prepareStatement(sql); con.rss.next(); vat_percentage = con.rss.getInt("vat_percentage")) {
         }

         double vat_pecentage = (double)vat_percentage;
         double VATable = 0.00;
         double VAT = 0.00;
         double totalAmountDue = (double)penaltymodel.penalty_amount;
         VATable = totalAmountDue / (1.00 + (double)vat_percentage * 0.01D);
         VAT = VATable * (double)vat_percentage * 0.01D;
         logger.info("TIMESTAMP: " + ts1);
         logger.info("==============");
         logger.info("PENALTY TRANSACTION ID: " + penaltymodel.transaction_id);
         sql2 = "SELECT * from rfid_transaction_records where id = " + penaltymodel.transaction_id;
         con.rss = con.st.executeQuery(sql2);

         for(con.pst = con.con.prepareStatement(sql2); con.rss.next(); classification_type_id = con.rss.getInt("rfid_classification_type_id")) {
            entry_time = con.rss.getString("entry_time");
            entry_gate = con.rss.getString("entry_gate");
         }

         sql6 = "INSERT INTO rfid_transaction_records(transaction_type, transaction_id, user_id,rfid_classification_type_id, card_number,entry_time,entry_gate,exit_time,exit_gate,amount,vat_percentage,vat_amount, sub_total, total_amount_due, paid_amount, `change`, print_count, `status`, grace_period, is_x_report_printed,is_z_report_printed, is_latest_data, cloud_transaction_id, date_created) VALUES('penalty', " + penaltymodel.transaction_id + ", " + penaltymodel.user_id + ", " + classification_type_id + " , '" + penaltymodel.card_number + "', '" + entry_time + "', '" + entry_gate + "', NOW(), '" + penaltymodel.exit_gate + "', " + penaltymodel.penalty_amount + ", " + vat_percentage + ", " + df.format(VAT) + ", " + df.format(VATable) + ", " + penaltymodel.penalty_amount + ", " + penaltymodel.paid_amount + ", " + penaltymodel.change + "," + "0, 'overstay-paid', '" + ts1 + "', 0,0, 0, null, now())";
         logger.info("SQL: " + sql6);
         PreparedStatement st = con.con.prepareStatement(sql6, 1);
         int rowCount = con.st.executeUpdate(sql6, 1);
         if (rowCount > 0) {
            logger.info("SUCCESSFULLY INSERTED INTO DATABASE.");
            con.rss = con.st.getGeneratedKeys();
            if (con.rss.next()) {
               last_id = con.rss.getLong(1);
               logger.info("LAST INSERT " + last_id);
            }

            sql7 = "UPDATE rfid_transaction_records SET STATUS = 'overstay-paid', is_latest_data = 0 WHERE id = " + penaltymodel.transaction_id;
            int rowcount3 = con.st.executeUpdate(sql7);
            System.out.println("ROW3: " + rowcount3);
            int total_records;
            if (rowcount3 > 0) {
               logger.info("SUCCESSFULLY UPDATED INTO DATABASE.");
               sql8 = " UPDATE rfid_cards SET status = 'overstay-paid' WHERE rfid_transaction_record_id = " + penaltymodel.transaction_id;
               int rowcount4 = con.st.executeUpdate(sql8);
               logger.info("SQL8: " + sql8);
               System.out.println("ROW4: " + rowcount4);
               if (rowcount4 <= 0) {
                  result.put("status", "failed");
                  sql = "INSERT INTO audit_trails(user_id,rfid_transaction_record_id,action_id,reason,date_created) VALUES(" + penaltymodel.user_id + ", null ,3,'failed to insert to database',NOW())";
                  logger.info("SQL1: " + sql);
                  logger.info("SQL1: " + sql);
                  PreparedStatement st1 = con.con.prepareStatement(sql);
                  int rowCount1 = con.st.executeUpdate(sql);
                  con.rss.close();
                  con.pst.close();
                  con.st.close();
                  con.close();
                  logger.debug("Connection Closed: " + con.pst.hashCode());
                  return Response.status(Status.OK).entity(result).build();
               } else {
                  result.put("status", "success");
                  result.put("transaction_id", last_id);
                  sql = "SELECT user_id from rfid_transaction_records where id = " + penaltymodel.transaction_id;
                  logger.info("AUDIT SQL: " + sql);
                  con.rss = con.st.executeQuery(sql);
                  con.pst = con.con.prepareStatement(sql);
                  if (con.rss.next()) {
                     do {
                        user_id = con.rss.getInt("user_id");
                        logger.info("USER ID: " + user_id);
                     } while(con.rss.next());
                  }

                  sql = "SELECT transaction_record_count, total_transaction_records FROM accu_grand_total";
                  logger.info("Query.. " + sql);
                  con.rss = con.st.executeQuery(sql);
                  con.pst = con.con.prepareStatement(sql);
                  if (!con.rss.next()) {
                     con.rss.close();
                     con.pst.close();
                     con.st.close();
                     con.close();
                     logger.debug("Connection Closed: " + con.pst.hashCode());
                     logger.info("===============================");
                     logger.info("NO LAST TRANSACTION FOUND!");
                     result.put("message", "no_last_transaction_found");
                     result.put("status", "success");
                     logger.info("RESPONSE: " + result);
                     return Response.status(Status.OK).entity(result).build();
                  } else {
                     do {
                        last_transaction = con.rss.getInt("transaction_record_count");
                        total_transaction_records = con.rss.getInt("total_transaction_records");
                     } while(con.rss.next());

                     total_records = total_transaction_records + penaltymodel.paid_amount;
                     sql2 = "UPDATE accu_grand_total SET transaction_record_count = " + last_id + ", total_transaction_records = " + total_records;
                     PreparedStatement st3 = con.con.prepareStatement(sql2);
                     int rowcount5 = con.st.executeUpdate(sql2);
                     logger.info("===============================");
                     logger.info("SQL2: " + sql2);
                     System.out.println("ROW2: " + rowcount5);
                     if (rowcount5 > 0) {
                        logger.info("SUCCESSFULLY UPDATED");
                     }

                     sql = "INSERT INTO audit_trails(user_id,rfid_transaction_record_id,action_id,reason,date_created) VALUES(" + penaltymodel.user_id + "," + penaltymodel.transaction_id + ",3,'success to payment penalty',NOW())";
                     logger.info("AUDIT INSERT SQL: " + sql);
                     PreparedStatement st1 = con.con.prepareStatement(sql);
                     int rowCount1 = con.st.executeUpdate(sql);
                     if (rowCount1 > 0) {
                        logger.info("AUDIT - SUCCESSFULLY INSERTED INTO DATABASE.");
                     }

                     con.rss.close();
                     con.pst.close();
                     con.st.close();
                     con.close();
                     logger.debug("Connection Closed: " + con.pst.hashCode());
                     logger.info("RESPONSE: " + result);
                     return Response.status(Status.OK).entity(result).build();
                  }
               }
            } else {
               result.put("status", "not_successfully_inserted");
               sql = "INSERT INTO audit_trails(user_id,rfid_transaction_record_id,action_id,reason,date_created) VALUES(" + penaltymodel.user_id + ", null ,3,'failed to insert to database',NOW())";
               logger.info("SQL1: " + sql);
               logger.info("SQL1: " + sql);
               PreparedStatement st1 = con.con.prepareStatement(sql);
               total_records = con.st.executeUpdate(sql);
               con.pst.close();
               con.st.close();
               con.close();
               logger.debug("Connection Closed: " + con.pst.hashCode());
               return Response.status(Status.OK).entity(result).build();
            }
         } else {
            con.rss.close();
            con.pst.close();
            con.st.close();
            con.close();
            result.put("status", "not_successfully_inserted");
            return Response.status(Status.OK).entity(result).build();
         }
      } catch (Exception var22) {
         logger.info("RESULT: " + var22.getStackTrace());
         logger.info("RESULT2 " + var22.getMessage());
         result.put("result", var22.getStackTrace());
         result.put("result2", var22.getMessage());
         result.put("status", "bad_request");
         return Response.status(Status.BAD_REQUEST).entity(result).build();
      }
   }

   public static ArrayList<JSONObject> x_reading_report(SecretKey originalKey, String date_start, String date_end) throws Exception {
      connection con = new connection();
      con.connect();
      x_result_data = new ArrayList();
      sql4 = "SELECT a.*, b.fullname FROM x_reading_reports a LEFT JOIN user_details b  ON a.user_id = b.user_id WHERE  DATE(`start_date`) BETWEEN '" + date_start + "' AND '" + date_end + "'";
      logger.info("SQL4: " + sql4);
      con.rss = con.st.executeQuery(sql4);
      con.pst = con.con.prepareStatement(sql4);
      if (!con.rss.next()) {
         con.rss.close();
         con.pst.close();
         con.st.close();
         con.close();
         logger.debug("Connection Closed: " + con.pst.hashCode());
         logger.info("===============================");
         logger.info("result: no_record_found");
         x_result_data.add(null);
         return x_result_data;
      } else {
         do {
            fullname_x = con.rss.getString("b.fullname");
            byte[] decrypt = Base64.getDecoder().decode(fullname_x);
            String fullname_decrypted = decrypt(decrypt, originalKey, iv);
            report_date_x = con.rss.getDate("a.date_created");
            report_time_x = con.rss.getTime("a.date_created");
            or_start_x = con.rss.getInt("a.or_start");
            or_end_x = con.rss.getInt("a.or_end");
            start_fund_x = con.rss.getDouble("a.start_fund");
            end_fund_x = con.rss.getDouble("a.end_fund");
            start_date_x = con.rss.getString("a.start_date");
            end_date_x = con.rss.getString("a.end_date");
            cash_in_drawer_x = con.rss.getDouble("a.cash_in_drawer");
            short_or_over_x = con.rss.getDouble("a.short_or_over");
            print_count_x = con.rss.getInt("a.print_count");
            x_data = new JSONObject();
            x_data.put("report_date", date_12.format(report_date_x));
            x_data.put("report_time", time_12.format(report_time_x));
            DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime startdateTime = LocalDateTime.parse(start_date_x, inputFormatter);
            LocalDateTime enddateTime = LocalDateTime.parse(end_date_x, inputFormatter);
            DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy h:mm a");
            String start_datetime = startdateTime.format(outputFormatter);
            String end_datetime = enddateTime.format(outputFormatter);
            x_data.put("start_date_time", start_datetime);
            x_data.put("end_date_time", end_datetime);
            x_data.put("cashier_name", fullname_decrypted);
            String or_start = String.format("%015d", or_start_x);
            String or_end = String.format("%015d", or_end_x);
            x_data.put("or_start", or_start);
            x_data.put("or_end", or_start);
            String opening_fund = df.format(start_fund_x);
            x_data.put("opening_fund", opening_fund);
            String end_fund = df.format(end_fund_x);
            x_data.put("cash", end_fund);
            x_data.put("total_payments", end_fund);
            String cash_in_drawer = df.format(cash_in_drawer_x);
            x_data.put("cash_in_drawer", cash_in_drawer);
            x_data.put("payment_received", end_fund);
            String short_or_over_str = df.format(short_or_over_x);
            x_data.put("short_or_over", short_or_over_str);
            x_result_data.add(x_data);
         } while(con.rss.next());

         con.rss.close();
         con.pst.close();
         con.st.close();
         con.close();
         logger.debug("Connection Closed: " + con.pst.hashCode());
         return x_result_data;
      }
   }

   public static ArrayList<JSONObject> z_reading_report(SecretKey originalKey, String date_start, String date_end) throws Exception {
      connection con = new connection();
      con.connect();
      z_result_data = new ArrayList();
      sql4 = "SELECT a.*, b.fullname FROM z_reading_reports a LEFT JOIN user_details b  ON a.user_id = b.user_id WHERE  DATE(`start_date`) BETWEEN '" + date_start + "' AND '" + date_end + "'";
      logger.info("SQL4: " + sql4);
      con.rss = con.st.executeQuery(sql4);
      con.pst = con.con.prepareStatement(sql4);
      if (!con.rss.next()) {
         con.rss.close();
         con.pst.close();
         con.st.close();
         con.close();
         logger.debug("Connection Closed: " + con.pst.hashCode());
         logger.info("===============================");
         logger.info("result: no_record_found");
         z_result_data.add(null);
         return z_result_data;
      } else {
         do {
            fullname_z = con.rss.getString("b.fullname");
            byte[] decrypt = Base64.getDecoder().decode(fullname_z);
            String fullname_decrypted = decrypt(decrypt, originalKey, iv);
            report_date_z = con.rss.getDate("date_created");
            report_time_z = con.rss.getTime("date_created");
            start_date_z = con.rss.getString("start_date");
            end_date_z = con.rss.getString("end_date");
            or_start_z = con.rss.getInt("or_start");
            or_end_z = con.rss.getInt("or_end");
            z_counter = con.rss.getInt("z_counter");
            previous_accumualated_sales_z = con.rss.getDouble("previous_accumulated_sales");
            sales_of_the_day_z = con.rss.getDouble("sales_of_the_day");
            present_accumulated_sales_z = con.rss.getDouble("a.present_accumulated_sales");
            vatable_sales_z = con.rss.getDouble("vatable_sales");
            vat_amount_z = con.rss.getDouble("vat_amount");
            gross_amount_z = con.rss.getDouble("gross_amount");
            net_amount_z = con.rss.getDouble("net_amount");
            cash_in_drawer_z = con.rss.getDouble("cash_in_drawer");
            short_or_over_z = con.rss.getDouble("short_or_over");
            z_data = new JSONObject();
            DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime startdateTime = LocalDateTime.parse(start_date_z, inputFormatter);
            LocalDateTime enddateTime = LocalDateTime.parse(end_date_z, inputFormatter);
            DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy h:mm a");
            String start_datetime = startdateTime.format(outputFormatter);
            String end_datetime = enddateTime.format(outputFormatter);
            z_data.put("report_date", date_12.format(report_date_z));
            z_data.put("report_time", time_12.format(report_time_z));
            z_data.put("start_date_time", start_datetime);
            z_data.put("end_date_time", end_datetime);
            z_data.put("cashier_name", fullname_decrypted);
            String or_start = String.format("%015d", or_start_z);
            String or_end = String.format("%015d", or_end_z);
            z_data.put("or_start", or_start);
            z_data.put("or_end", or_end);
            String previous_accumulated_sales = df.format(previous_accumualated_sales_z);
            z_data.put("previous_accumulated_sales", previous_accumulated_sales);
            String sales_of_the_day = df.format(sales_of_the_day_z);
            z_data.put("sales_of_the_day", sales_of_the_day);
            String present_accumulated_sales = df.format(present_accumulated_sales_z);
            z_data.put("present_accumulated_sales", present_accumulated_sales);
            String vatable_sales = df.format(vatable_sales_z);
            z_data.put("vatable_sales", vatable_sales);
            String vat_amount = df.format(vat_amount_z);
            z_data.put("vat_amount", vat_amount);
            String gross_amount = df.format(sales_of_the_day_z);
            z_data.put("gross_amount", gross_amount);
            String net_amount = df.format(sales_of_the_day_z);
            z_data.put("net_amount", net_amount);
            String cash_in_drawer = df.format(cash_in_drawer_z);
            z_data.put("cash_in_drawer", cash_in_drawer);
            String short_or_over = df.format(short_or_over_z);
            z_data.put("short_or_over", short_or_over);
            String payment_received = df.format(sales_of_the_day_z);
            z_data.put("payment_received", payment_received);
            z_data.put("z_counter", z_counter);
            z_result_data.add(z_data);
         } while(con.rss.next());

         con.rss.close();
         con.pst.close();
         con.st.close();
         con.close();
         logger.debug("Connection Closed: " + con.pst.hashCode());
         return z_result_data;
      }
   }

   public static String removeLeadingZeroes(String num) {
      int i = 0;

      for(char[] charArray = num.toCharArray(); i <= charArray.length && charArray[i] == '0'; ++i) {
      }

      return i == 0 ? num : num.substring(i);
   }

   public static byte[] encrypt(String plaintext, SecretKey key, byte[] IV) throws Exception {
      Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
      SecretKeySpec keySpec = new SecretKeySpec(key.getEncoded(), "AES");
      IvParameterSpec ivSpec = new IvParameterSpec(IV);
      cipher.init(1, keySpec, ivSpec);
      byte[] cipherText = cipher.doFinal(plaintext.getBytes("UTF-8"));
      return cipherText;
   }

   public static String decrypt(byte[] cipherText, SecretKey key, byte[] IV) throws Exception {
      Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
      SecretKeySpec keySpec = new SecretKeySpec(key.getEncoded(), "AES");
      IvParameterSpec ivSpec = new IvParameterSpec(IV);
      cipher.init(2, keySpec, ivSpec);
      byte[] decryptedText = cipher.doFinal(cipherText);
      return new String(decryptedText);
   }
}
