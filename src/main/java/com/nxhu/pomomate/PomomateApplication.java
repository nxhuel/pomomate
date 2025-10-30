package com.nxhu.pomomate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import lombok.RequiredArgsConstructor;

@SpringBootApplication
@RequiredArgsConstructor
public class PomomateApplication {
	
//	private final RoomRepository roomRepository;
//	
//	@Autowired
//	private PasswordEncoder passwordEncoder;

	public static void main(String[] args) {
		SpringApplication.run(PomomateApplication.class, args);
	}

//	@Override
//	public void run(String... args) throws Exception {
//		List<RoomEntity> roomEntities = Arrays.asList(
//				new RoomEntity(null, "Medicina - Anatomia", "Estudiamos anatomía humana juntos, con pomodoros de 25min", "Medicina", true, null),
//				new RoomEntity(null, "Programación Full Stack", "Desarrollo web con React y Node.js", "Tecnologia", true, null),
//				new RoomEntity(null, "Derecho Penal", "Preparación para examen de derecho penal", "Derecho", false, passwordEncoder.encode("ABCD"))
//				);
//		
//		roomRepository.saveAll(roomEntities);
//		
//	}

}
