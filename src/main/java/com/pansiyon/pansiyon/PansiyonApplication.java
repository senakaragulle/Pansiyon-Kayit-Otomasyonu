package com.pansiyon.pansiyon;

import com.pansiyon.pansiyon.model.Kullanici;
import com.pansiyon.pansiyon.model.Oda;
import com.pansiyon.pansiyon.repository.OdaRepository;
import com.pansiyon.pansiyon.service.KullaniciService;
import com.pansiyon.pansiyon.service.OdaService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PansiyonApplication {

	public static void main(String[] args) {
		SpringApplication.run(PansiyonApplication.class, args);
	}

	@Bean
	public CommandLineRunner run(KullaniciService kullaniciService, OdaRepository odaRepository) {
		return args -> {

			if (kullaniciService.count() == 0) {
				Kullanici admin = new Kullanici();
				admin.setKullaniciAdi("admin");
				admin.setSifre("123456");
				kullaniciService.kaydet(admin);

				System.out.println("--------------------------------------");
				System.out.println("GÜVENLİK: Sistem admini (admin/123456) BCrypt ile oluşturuldu!");
			}

			if (odaRepository.count() == 0) {
				for (int i = 1; i <= 20; i++) {
					Oda yeniOda = new Oda();
					yeniOda.setOdaNo("Oda " + i);
					yeniOda.setDurum("BOS");

					if(i<=10){
						yeniOda.setTip("TEK");}
					else{
						yeniOda.setTip("CİFT");
					}
					odaRepository.save(yeniOda);
				}
				System.out.println("10 Tek , 10 Çift oda tanımlandı!");
			}

			System.out.println(" http://localhost:8080/login adresine gidebilirsin.");
		};
	}
}
