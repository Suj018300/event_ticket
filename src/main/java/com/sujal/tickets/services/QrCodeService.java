package com.sujal.tickets.services;

import com.sujal.tickets.domain.entities.QrCode;
import com.sujal.tickets.domain.entities.Ticket;

import java.util.UUID;

public interface QrCodeService {


    QrCode generateQrCode(Ticket ticket);

    byte[] getQrCodeImageForUserAndTicket(UUID userId, UUID ticketId);
}
