package com.oculus.atc;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.C52111PWh;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class SetWifiProperties extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int ACCEPTSOFTAPASSIGNIP_FIELD_NUMBER = 3;
    public static final int COUNTRYCODE_FIELD_NUMBER = 1;
    public static final SetWifiProperties DEFAULT_INSTANCE;
    public static final int ENABLEDHCPNACK_FIELD_NUMBER = 2;
    public static final int ENABLEMCS1011_FIELD_NUMBER = 4;
    public static final int ENABLEMGMTRETRY_FIELD_NUMBER = 5;
    public static final int ENABLEWAKELOCKTIMEOUT_FIELD_NUMBER = 6;
    public static volatile InterfaceC55763Ro7 PARSER;
    public boolean acceptSoftApAssignIp_;
    public String countryCode_ = "";
    public boolean enableDhcpNack_;
    public boolean enableMCS1011_;
    public boolean enableMgmtRetry_;
    public boolean enableWakelockTimeout_;

    static {
        SetWifiProperties setWifiProperties = new SetWifiProperties();
        DEFAULT_INSTANCE = setWifiProperties;
        AbstractC51181Om7.A08(setWifiProperties, SetWifiProperties.class);
    }

    public static C52111PWh newBuilder() {
        return (C52111PWh) DEFAULT_INSTANCE.A0A();
    }

    public static SetWifiProperties parseFrom(ByteBuffer byteBuffer) {
        return (SetWifiProperties) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0208\u0002\u0007\u0003\u0007\u0004\u0007\u0005\u0007\u0006\u0007", new Object[]{"countryCode_", "enableDhcpNack_", "acceptSoftApAssignIp_", "enableMCS1011_", "enableMgmtRetry_", "enableWakelockTimeout_"});
            case NEW_MUTABLE_INSTANCE:
                return new SetWifiProperties();
            case NEW_BUILDER:
                return new C52111PWh();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (SetWifiProperties.class) {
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
