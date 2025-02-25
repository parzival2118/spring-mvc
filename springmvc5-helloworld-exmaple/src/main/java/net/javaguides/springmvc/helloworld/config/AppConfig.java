package net.javaguides.springmvc.helloworld.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.view.InternalResourceViewResolver;
import org.springframework.web.servlet.view.JstlView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import javax.persistence.EntityManagerFactory;
import javax.sql.DataSource;
import java.util.Properties;
/**
 * @author Ramesh Fadatare
 */

@Configuration
@EnableWebMvc
@EnableTransactionManagement
@PropertySource("classpath:database.properties") // Optional: Externalize DB config
@ComponentScan(basePackages = { "net.javaguides.springmvc.helloworld" })
@EnableJpaRepositories(basePackages = "net.javaguides.springmvc.helloworld.dao")
//@EnableJpaAuditing(auditorAwareRef = "auditorAware")
public class AppConfig {
//	@Bean
//	public AuditorAwareImpl auditorAware(){
//		return new AuditorAwareImpl();
//	}
	@Bean
	public InternalResourceViewResolver resolver() {
		InternalResourceViewResolver resolver = new InternalResourceViewResolver();
		resolver.setViewClass(JstlView.class);
		resolver.setPrefix("/WEB-INF/views/");
		resolver.setSuffix(".jsp");
		return resolver;
	}

	@Autowired
	private Environment env;

	// HikariCP DataSource Configuration
	@Bean
	public DataSource dataSource() {
		DriverManagerDataSource dataSource = new DriverManagerDataSource();
		dataSource.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		dataSource.setUrl("jdbc:sqlserver://localhost:1433;databaseName=Customer_SD");
		dataSource.setUsername("sa");
		dataSource.setPassword("mos123");
		return dataSource;
	}

	// JPA EntityManagerFactory Configuration
	@Bean
	public LocalContainerEntityManagerFactoryBean entityManagerFactory() {
		LocalContainerEntityManagerFactoryBean emf = new LocalContainerEntityManagerFactoryBean();
		emf.setDataSource(dataSource());
		emf.setPackagesToScan("net.javaguides.springmvc.helloworld.model");
		emf.setJpaVendorAdapter(new HibernateJpaVendorAdapter());

		Properties jpaProperties = new Properties();
		jpaProperties.put("hibernate.dialect", "org.hibernate.dialect.SQLServerDialect");
		jpaProperties.put("hibernate.hbm2ddl.auto", "update"); // Use "validate" or "none" for production
		jpaProperties.put("hibernate.show_sql", "true"); // Enables SQL logging
		emf.setJpaProperties(jpaProperties);

		return emf;
	}

	// Transaction Manager
	@Bean
	public JpaTransactionManager transactionManager(EntityManagerFactory entityManagerFactory) {
		JpaTransactionManager transactionManager = new JpaTransactionManager();
		transactionManager.setEntityManagerFactory(entityManagerFactory);
		return transactionManager;
	}

}