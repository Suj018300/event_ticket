package com.sujal.tickets.mapper;

import com.sujal.tickets.domain.CreateEventRequest;
import com.sujal.tickets.domain.CreateTicketTypeRequest;
import com.sujal.tickets.domain.UpdateEventRequest;
import com.sujal.tickets.domain.UpdateTicketTypeRequest;
import com.sujal.tickets.domain.dtos.EventDto.*;
import com.sujal.tickets.domain.dtos.ListEventDto.ListEventResponseDto;
import com.sujal.tickets.domain.dtos.ListEventDto.ListEventTicketTypeResponseDto;
import com.sujal.tickets.domain.dtos.ListEventDto.ListPublishedEventResponseDto;
import com.sujal.tickets.domain.dtos.TicketTypeDto.CreateTicketTypeRequestDto;
import com.sujal.tickets.domain.dtos.TicketTypeDto.UpdateTicketTypeRequestDto;
import com.sujal.tickets.domain.dtos.TicketTypeDto.UpdateTicketTypeResponseDto;
import com.sujal.tickets.domain.entities.Event;
import com.sujal.tickets.domain.entities.TicketType;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;


@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EventMapper {

    CreateTicketTypeRequest fromDto(CreateTicketTypeRequestDto dto);

    CreateEventRequest fromDto(CreateEventRequestDto dto);

    CreateEventResponseDto toDto(Event event);

    ListEventTicketTypeResponseDto toDto(TicketType ticketType);

    ListEventResponseDto toListEventResponseDto(Event event);

    GetEventDetailsTicketTypesResponseDto toGetEventDetailsTicketTypesResponseDto(
            TicketType ticketType);

    GetEventDetailsResponseDto toGetEventDetailsResponseDto(Event event);

    UpdateTicketTypeRequest fromDto(UpdateTicketTypeRequestDto dto);

    UpdateEventRequest fromDto(UpdateEventRequestDto dto);

    UpdateTicketTypeResponseDto toUpdateTicketTypeResponseDto(TicketType ticketType);

    UpdateEventResponseDto toUpdateEventResponseDto(Event event);

    ListPublishedEventResponseDto toListPublishedEventResponseDto(Event event);

    GetPublishedEventDetailsTicketTypesResponseDto toGetPublishedEventDetailsTicketTypesResponseDto(
            TicketType ticketType);

    GetPublishedEventDetailsResponseDto toGetPublishedEventDetailsResponseDto(Event event);
}
