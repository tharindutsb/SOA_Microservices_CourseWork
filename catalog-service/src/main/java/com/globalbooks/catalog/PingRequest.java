package com.globalbooks.catalog;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "pingRequest")
@XmlRootElement(name = "pingRequest")
public class PingRequest {
    // Empty request for ping operation
    public PingRequest() {
    }
}
