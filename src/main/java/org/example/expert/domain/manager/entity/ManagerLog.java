package org.example.expert.domain.manager.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "log")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ManagerLog {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	// 존재하지 않는 유저나 할 일에 대한 등록 요청도 기록할 수 있도록 ID만 저장
	private Long requestUserId;
	private Long todoId;
	private Long managerUserId;
	private LocalDateTime createdAt;

	public ManagerLog(Long requestUserId, Long todoId, Long managerUserId, LocalDateTime createdAt) {
		this.requestUserId = requestUserId;
		this.todoId = todoId;
		this.managerUserId = managerUserId;
		this.createdAt = createdAt;
	}
}
