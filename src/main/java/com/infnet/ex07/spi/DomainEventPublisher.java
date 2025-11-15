package com.infnet.ex07.spi;

public interface  DomainEventPublisher {
    void publish(Object event);
}
