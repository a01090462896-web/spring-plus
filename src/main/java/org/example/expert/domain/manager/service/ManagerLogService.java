package org.example.expert.domain.manager.service;

import java.time.LocalDateTime;

import org.example.expert.domain.manager.entity.ManagerLog;
import org.example.expert.domain.manager.repository.ManagerLogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ManagerLogService {

	private final ManagerLogRepository managerLogRepository;

	@Transactional(propagation = Propagation.REQUIRES_NEW)
	public void saveLog(Long requestUserId, Long todoId, Long managerUserId) {
		ManagerLog managerLog = new ManagerLog(
			requestUserId,
			todoId,
			managerUserId,
			LocalDateTime.now()
		);

		managerLogRepository.save(managerLog);
	}
}
