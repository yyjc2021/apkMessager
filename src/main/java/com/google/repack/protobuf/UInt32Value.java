package com.google.repack.protobuf;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PV9;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class UInt32Value extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final UInt32Value DEFAULT_INSTANCE;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    public int value_;

    static {
        UInt32Value uInt32Value = new UInt32Value();
        DEFAULT_INSTANCE = uInt32Value;
        AbstractC51181Om7.A08(uInt32Value, UInt32Value.class);
    }

    public static PV9 newBuilder() {
        return (PV9) DEFAULT_INSTANCE.A0A();
    }

    public static UInt32Value parseFrom(ByteBuffer data) {
        return (UInt32Value) AbstractC51181Om7.A04(DEFAULT_INSTANCE, data);
    }

    @Override // p000X.AbstractC51181Om7
    public final Object dynamicMethod(PdU method, Object arg0, Object arg1) {
        InterfaceC55763Ro7 interfaceC55763Ro7A00;
        switch (method) {
            case GET_MEMOIZED_IS_INITIALIZED:
                return (byte) 1;
            case SET_MEMOIZED_IS_INITIALIZED:
                return null;
            case BUILD_MESSAGE_INFO:
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"value_"});
            case NEW_MUTABLE_INSTANCE:
                return new UInt32Value();
            case NEW_BUILDER:
                return new PV9();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (UInt32Value.class) {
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
