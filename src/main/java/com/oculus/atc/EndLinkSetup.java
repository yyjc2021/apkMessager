package com.oculus.atc;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AbstractC51192OmL;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.OLC;
import p000X.PWM;
import p000X.PdU;
import p000X.QCQ;

/* loaded from: classes10.dex */
public final class EndLinkSetup extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final EndLinkSetup DEFAULT_INSTANCE;
    public static final int LINK_UUID_FIELD_NUMBER = 3;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int STATE_FIELD_NUMBER = 1;
    public static final int USER_DATA_FIELD_NUMBER = 4;
    public static final int UUID_FIELD_NUMBER = 2;
    public AbstractC51192OmL linkUuid_;
    public int state_;
    public OLC userData_ = OLC.A00;
    public AbstractC51192OmL uuid_;

    static {
        EndLinkSetup endLinkSetup = new EndLinkSetup();
        DEFAULT_INSTANCE = endLinkSetup;
        AbstractC51181Om7.A08(endLinkSetup, EndLinkSetup.class);
    }

    public EndLinkSetup() {
        AbstractC51192OmL abstractC51192OmL = AbstractC51192OmL.A00;
        this.uuid_ = abstractC51192OmL;
        this.linkUuid_ = abstractC51192OmL;
    }

    public static PWM newBuilder() {
        return (PWM) DEFAULT_INSTANCE.A0A();
    }

    public static EndLinkSetup parseFrom(ByteBuffer byteBuffer) {
        return (EndLinkSetup) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0001\u0000\u0000\u0001\f\u0002\n\u0003\n\u00042", new Object[]{"state_", "uuid_", "linkUuid_", "userData_", QCQ.A00});
            case NEW_MUTABLE_INSTANCE:
                return new EndLinkSetup();
            case NEW_BUILDER:
                return new PWM();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (EndLinkSetup.class) {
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
