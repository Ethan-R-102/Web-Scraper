import Data.Product;
import org.jsoup.*;
import org.jsoup.nodes.*;
import org.jsoup.select.*;

import javax.print.Doc;
import java.util.ArrayList;
import java.util.List;

public class Scraper {

    Document doc;

    public void scrape() {
        try {
            doc = Jsoup
                    .connect("https://www.scrapingcourse.com/ecommerce/")
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/58.0.3029.110 Safari/537.3")
                    .header("Accept-Language", "*")
                    .get();
            Elements titles = doc.select(".titleColumn");
            for (Element title : titles) {
                String movieTitle = title.text();
                System.out.println(movieTitle);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }


    Elements productElements = doc.select("li.product");

    List<Product> products = new ArrayList<>();

   for(Element productElement : productElements){
       Product product = new Product();

         product.setUrl(productElement.select("a").attr("href"));
         product.setName(productElement.select("h2").text());
         product.setImage(productElement.selectFirst("img").attr("src"));
         product.setPrice(productElement.selectFirst("span").text());
         products.add(product);
   }
   products.toString();
        System.out.println(products);
        System.out.println(products.size());
}
}