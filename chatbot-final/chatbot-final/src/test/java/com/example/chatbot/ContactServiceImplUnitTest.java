package com.example.chatbot;

import com.example.chatbot.model.Contact;
import com.example.chatbot.model.User;
import com.example.chatbot.model.dto.ContactDto;
import com.example.chatbot.repository.ContactRepository;
import com.example.chatbot.service.UserService;
import com.example.chatbot.service.impl.ContactServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class ContactServiceImplUnitTest {

    private ContactRepository contactRepository;
    private UserService userService;
    private ContactServiceImpl contactService;

    private User currentUser;

    @BeforeEach
    void setUp() {
        contactRepository = mock(ContactRepository.class);
        userService = mock(UserService.class);
        contactService = new ContactServiceImpl(contactRepository, userService);
        currentUser = User.builder().id(1L).username("user").build();
        when(userService.getCurrentUser()).thenReturn(currentUser);
    }

    @Test
    void createMyContactShouldSaveWithOwner() {
        ContactDto dto = new ContactDto();
        dto.setFullName("Test User");
        dto.setPhone("70000000000");
        dto.setBirthDate(LocalDate.of(2000, 1, 1));

        when(contactRepository.save(any(Contact.class))).thenAnswer(invocation -> {
            Contact c = invocation.getArgument(0);
            c.setId(10L);
            return c;
        });

        ContactDto created = contactService.createMyContact(dto);
        assertThat(created.getId()).isEqualTo(10L);

        ArgumentCaptor<Contact> captor = ArgumentCaptor.forClass(Contact.class);
        verify(contactRepository).save(captor.capture());
        Contact saved = captor.getValue();
        assertThat(saved.getOwner()).isEqualTo(currentUser);
    }
}
