package jsy.jpa.service;

import java.util.List;
import java.util.Map;

import jsy.jpa.model.Publisher;
import jsy.jpa.repository.PublisherSessionRepository;

public class PublisherService {
	PublisherSessionRepository pb = new PublisherSessionRepository();
	
	public Publisher selectPublisherByPrimaryKey(Long publisherId) {
		return pb.selectPublisherByPrimaryKey(publisherId);
	}
	
	public Integer insertPublisher(Publisher publisher) {
		return pb.insertPublisher(publisher);
	}
}
