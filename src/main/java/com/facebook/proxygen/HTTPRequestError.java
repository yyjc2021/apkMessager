package com.facebook.proxygen;

import p000X.C18Q;

/* loaded from: classes2.dex */
public class HTTPRequestError {
    public ProxygenError mErrCode;
    public String mErrMsg;
    public HTTPRequestStage mErrStage;

    public enum HTTPRequestStage {
        ProcessRequest,
        DNSResolution,
        TCPConnection,
        TLSSetup,
        SendRequest,
        RecvResponse,
        Unknown,
        ZeroRttSent,
        WaitingRequest,
        RecvRequest,
        SendResponse,
        Max
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public final class ProxygenError {
        public static final ProxygenError None = C18Q.A0D("None", 0);
        public static final ProxygenError Message = C18Q.A0D("Message", 1);
        public static final ProxygenError Connect = C18Q.A0D("Connect", 2);
        public static final ProxygenError ConnectTimeout = C18Q.A0D("ConnectTimeout", 3);
        public static final ProxygenError Read = C18Q.A0D("Read", 4);
        public static final ProxygenError Write = C18Q.A0D("Write", 5);
        public static final ProxygenError Timeout = C18Q.A0D("Timeout", 6);
        public static final ProxygenError Handshake = C18Q.A0D("Handshake", 7);
        public static final ProxygenError NoServer = C18Q.A0D("NoServer", 8);
        public static final ProxygenError MaxRedirects = C18Q.A0D("MaxRedirects", 9);
        public static final ProxygenError InvalidRedirect = C18Q.A0D("InvalidRedirect", 10);
        public static final ProxygenError ResponseAction = C18Q.A0D("ResponseAction", 11);
        public static final ProxygenError MaxConnects = C18Q.A0D("MaxConnects", 12);
        public static final ProxygenError Dropped = C18Q.A0D("Dropped", 13);
        public static final ProxygenError Connection = C18Q.A0D("Connection", 14);
        public static final ProxygenError ConnectionReset = C18Q.A0D("ConnectionReset", 15);
        public static final ProxygenError ParseHeader = C18Q.A0D("ParseHeader", 16);
        public static final ProxygenError ParseBody = C18Q.A0D("ParseBody", 17);
        public static final ProxygenError EOF = C18Q.A0D("EOF", 18);
        public static final ProxygenError ClientRenegotiation = C18Q.A0D("ClientRenegotiation", 19);
        public static final ProxygenError Unknown = C18Q.A0D("Unknown", 20);
        public static final ProxygenError BadDecompress = C18Q.A0D("BadDecompress", 21);
        public static final ProxygenError SSL = C18Q.A0D("SSL", 22);
        public static final ProxygenError StreamAbort = C18Q.A0D("StreamAbort", 23);
        public static final ProxygenError StreamUnacknowledged = C18Q.A0D("StreamUnacknowledged", 24);
        public static final ProxygenError WriteTimeout = C18Q.A0D("WriteTimeout", 25);
        public static final ProxygenError AddressPrivate = C18Q.A0D("AddressPrivate", 26);
        public static final ProxygenError HeaderContentValidation = C18Q.A0D("HeaderContentValidation", 27);
        public static final ProxygenError DNSResolutionErr = C18Q.A0D("DNSResolutionErr", 28);
        public static final ProxygenError DNSNoResults = C18Q.A0D("DNSNoResults", 29);
        public static final ProxygenError MalformedInput = C18Q.A0D("MalformedInput", 30);
        public static final ProxygenError UnsupportedExpectation = C18Q.A0D("UnsupportedExpectation", 31);
        public static final ProxygenError MethodNotSupported = C18Q.A0D("MethodNotSupported", 32);
        public static final ProxygenError UnsupportedScheme = C18Q.A0D("UnsupportedScheme", 33);
        public static final ProxygenError Shutdown = C18Q.A0D("Shutdown", 34);
        public static final ProxygenError IngressStateTransition = C18Q.A0D("IngressStateTransition", 35);
        public static final ProxygenError ClientSilent = C18Q.A0D("ClientSilent", 36);
        public static final ProxygenError Canceled = C18Q.A0D("Canceled", 37);
        public static final ProxygenError ParseResponse = C18Q.A0D("ParseResponse", 38);
        public static final ProxygenError ConnRefused = C18Q.A0D("ConnRefused", 39);
        public static final ProxygenError DNSOtherServer = C18Q.A0D("DNSOtherServer", 40);
        public static final ProxygenError DNSOtherClient = C18Q.A0D("DNSOtherClient", 41);
        public static final ProxygenError DNSOtherCancelled = C18Q.A0D("DNSOtherCancelled", 42);
        public static final ProxygenError DNSshutdown = C18Q.A0D("DNSshutdown", 43);
        public static final ProxygenError DNSgetaddrinfo = C18Q.A0D("DNSgetaddrinfo", 44);
        public static final ProxygenError DNSthreadpool = C18Q.A0D("DNSthreadpool", 45);
        public static final ProxygenError DNSunimplemented = C18Q.A0D("DNSunimplemented", 46);
        public static final ProxygenError Network = C18Q.A0D("Network", 47);
        public static final ProxygenError Configuration = C18Q.A0D("Configuration", 48);
        public static final ProxygenError EarlyDataRejected = C18Q.A0D("EarlyDataRejected", 49);
        public static final ProxygenError EarlyDataFailed = C18Q.A0D("EarlyDataFailed", 50);
        public static final ProxygenError AuthRequired = C18Q.A0D("AuthRequired", 51);
        public static final ProxygenError Unauthorized = C18Q.A0D("Unauthorized", 52);
        public static final ProxygenError EgressEOMSeenOnParentStream = C18Q.A0D("EgressEOMSeenOnParentStream", 53);
        public static final ProxygenError TransportIsDraining = C18Q.A0D("TransportIsDraining", 54);
        public static final ProxygenError ParentStreamNotExist = C18Q.A0D("ParentStreamNotExist", 55);
        public static final ProxygenError CreatingStream = C18Q.A0D("CreatingStream", 56);
        public static final ProxygenError PushNotSupported = C18Q.A0D("PushNotSupported", 57);
        public static final ProxygenError MaxConcurrentOutgoingStreamLimitReached = C18Q.A0D("MaxConcurrentOutgoingStreamLimitReached", 58);
        public static final ProxygenError BadSocket = C18Q.A0D("BadSocket", 59);
        public static final ProxygenError DuplicatedStreamId = C18Q.A0D("DuplicatedStreamId", 60);
        public static final ProxygenError ClientTransactionGone = C18Q.A0D("ClientTransactionGone", 61);
        public static final ProxygenError NetworkSwitch = C18Q.A0D("NetworkSwitch", 62);
        public static final ProxygenError Forbidden = C18Q.A0D("Forbidden", 63);
        public static final ProxygenError InternalError = C18Q.A0D("InternalError", 64);
        public static final ProxygenError Max = C18Q.A0D("Max", 65);
        public static final /* synthetic */ ProxygenError[] $VALUES = $values();

        public static /* synthetic */ ProxygenError[] $values() {
            ProxygenError[] proxygenErrorArr = new ProxygenError[66];
            System.arraycopy(new ProxygenError[]{None, Message, Connect, ConnectTimeout, Read, Write, Timeout, Handshake, NoServer, MaxRedirects, InvalidRedirect, ResponseAction, MaxConnects, Dropped, Connection, ConnectionReset, ParseHeader, ParseBody, EOF, ClientRenegotiation, Unknown, BadDecompress, SSL, StreamAbort, StreamUnacknowledged, WriteTimeout, AddressPrivate}, 0, proxygenErrorArr, 0, 27);
            System.arraycopy(new ProxygenError[]{HeaderContentValidation, DNSResolutionErr, DNSNoResults, MalformedInput, UnsupportedExpectation, MethodNotSupported, UnsupportedScheme, Shutdown, IngressStateTransition, ClientSilent, Canceled, ParseResponse, ConnRefused, DNSOtherServer, DNSOtherClient, DNSOtherCancelled, DNSshutdown, DNSgetaddrinfo, DNSthreadpool, DNSunimplemented, Network, Configuration, EarlyDataRejected, EarlyDataFailed, AuthRequired, Unauthorized, EgressEOMSeenOnParentStream}, 0, proxygenErrorArr, 27, 27);
            System.arraycopy(new ProxygenError[]{TransportIsDraining, ParentStreamNotExist, CreatingStream, PushNotSupported, MaxConcurrentOutgoingStreamLimitReached, BadSocket, DuplicatedStreamId, ClientTransactionGone, NetworkSwitch, Forbidden, InternalError, Max}, 0, proxygenErrorArr, 54, 12);
            return proxygenErrorArr;
        }

        public ProxygenError(String str, int i) {
        }

        public static ProxygenError valueOf(String str) {
            return (ProxygenError) Enum.valueOf(ProxygenError.class, str);
        }

        public static ProxygenError[] values() {
            return (ProxygenError[]) $VALUES.clone();
        }
    }

    public HTTPRequestError(String str, HTTPRequestStage hTTPRequestStage, ProxygenError proxygenError) {
        this.mErrMsg = str;
        this.mErrStage = hTTPRequestStage;
        this.mErrCode = proxygenError;
    }

    public ProxygenError getErrCode() {
        return this.mErrCode;
    }

    public String getErrMsg() {
        return this.mErrMsg;
    }

    public HTTPRequestStage getErrStage() {
        return this.mErrStage;
    }
}
