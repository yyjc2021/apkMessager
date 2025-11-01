package com.oculus.applinks;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AbstractC51192OmL;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51191OmJ;
import p000X.C51249OoU;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.InterfaceC56206RyA;
import p000X.PW3;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class LinkAppLinkInfoResponse extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int ADDRESSES_FIELD_NUMBER = 3;
    public static final int BUILDFLAVOR_FIELD_NUMBER = 8;
    public static final LinkAppLinkInfoResponse DEFAULT_INSTANCE;
    public static final int DEVICEIMAGEASSETURI_FIELD_NUMBER = 6;
    public static final int DEVICEMODELNAME_FIELD_NUMBER = 7;
    public static final int DEVICENAME_FIELD_NUMBER = 9;
    public static final int DEVICESERIAL_FIELD_NUMBER = 5;
    public static final int ERROR_FIELD_NUMBER = 2;
    public static final int FIRMWAREVERSION_FIELD_NUMBER = 4;
    public static final int HARDWARETYPE_FIELD_NUMBER = 10;
    public static final int LOGGINGNAME_FIELD_NUMBER = 12;
    public static final int MACADDRESS_FIELD_NUMBER = 11;
    public static final int NONCE_FIELD_NUMBER = 1;
    public static volatile InterfaceC55763Ro7 PARSER;
    public InterfaceC56206RyA addresses_ = C51191OmJ.A02;
    public AbstractC51192OmL buildFlavor_;
    public AbstractC51192OmL deviceImageAssetURI_;
    public AbstractC51192OmL deviceModelName_;
    public AbstractC51192OmL deviceName_;
    public AbstractC51192OmL deviceSerial_;
    public int error_;
    public AbstractC51192OmL firmwareVersion_;
    public AbstractC51192OmL hardwareType_;
    public AbstractC51192OmL loggingName_;
    public AbstractC51192OmL macAddress_;
    public int nonce_;

    static {
        LinkAppLinkInfoResponse linkAppLinkInfoResponse = new LinkAppLinkInfoResponse();
        DEFAULT_INSTANCE = linkAppLinkInfoResponse;
        AbstractC51181Om7.A08(linkAppLinkInfoResponse, LinkAppLinkInfoResponse.class);
    }

    public LinkAppLinkInfoResponse() {
        AbstractC51192OmL abstractC51192OmL = AbstractC51192OmL.A00;
        this.firmwareVersion_ = abstractC51192OmL;
        this.deviceSerial_ = abstractC51192OmL;
        this.deviceImageAssetURI_ = abstractC51192OmL;
        this.deviceModelName_ = abstractC51192OmL;
        this.buildFlavor_ = abstractC51192OmL;
        this.deviceName_ = abstractC51192OmL;
        this.hardwareType_ = abstractC51192OmL;
        this.macAddress_ = abstractC51192OmL;
        this.loggingName_ = abstractC51192OmL;
    }

    public static PW3 newBuilder() {
        return (PW3) DEFAULT_INSTANCE.A0A();
    }

    public static LinkAppLinkInfoResponse parseFrom(ByteBuffer byteBuffer) {
        return (LinkAppLinkInfoResponse) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
    }

    @Override // p000X.AbstractC51181Om7
    public final Object dynamicMethod(PdU pdU, Object obj, Object obj2) {
        InterfaceC55763Ro7 interfaceC55763Ro7A00;
        switch (pdU) {
            case GET_MEMOIZED_IS_INITIALIZED:
                return (byte) 1;
            case SET_MEMOIZED_IS_INITIALIZED:
                return null;
            case BUILD_MESSAGE_INFO:
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\f\u0000\u0000\u0001\f\f\u0000\u0001\u0000\u0001\u000b\u0002\f\u0003\u001b\u0004\n\u0005\n\u0006\n\u0007\n\b\n\t\n\n\n\u000b\n\f\n", new Object[]{"nonce_", "error_", "addresses_", LinkAddress.class, "firmwareVersion_", "deviceSerial_", "deviceImageAssetURI_", "deviceModelName_", "buildFlavor_", "deviceName_", "hardwareType_", "macAddress_", "loggingName_"});
            case NEW_MUTABLE_INSTANCE:
                return new LinkAppLinkInfoResponse();
            case NEW_BUILDER:
                return new PW3();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (LinkAppLinkInfoResponse.class) {
                    interfaceC55763Ro7A00 = PARSER;
                    if (interfaceC55763Ro7A00 == null) {
                        C51185OmD c51185OmD = C51249OoU.A01;
                        interfaceC55763Ro7A00 = AbstractC51180Om6.A00(DEFAULT_INSTANCE);
                        PARSER = interfaceC55763Ro7A00;
                    }
                }
                return interfaceC55763Ro7A00;
            default:
                throw AnonymousClass001.A0p();
        }
    }
}
