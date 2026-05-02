package com.sujal.tickets.repositories;

import com.google.zxing.qrcode.QRCodeWriter;
import com.sujal.tickets.domain.entities.QrCode;
import com.sujal.tickets.domain.entities.Ticket;
import com.sujal.tickets.domain.entities.enums.QrCodeStatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface QrCodeRepository extends JpaRepository<QrCode, UUID> {

    Optional<QrCode> findByTicketIdAndTicketPurchaserId(UUID ticketId, UUID ticketPurchaseId);
    Optional<QrCode> findByIdAndStatus(UUID id, QrCodeStatusEnum status);

}
