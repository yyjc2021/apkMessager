package com.google.repack.protobuf;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PV2;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class Mixin extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final Mixin DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int ROOT_FIELD_NUMBER = 2;
    public String name_ = "";
    public String root_ = "";

    static {
        Mixin mixin = new Mixin();
        DEFAULT_INSTANCE = mixin;
        AbstractC51181Om7.A08(mixin, Mixin.class);
    }

    public static PV2 newBuilder() {
        return (PV2) DEFAULT_INSTANCE.A0A();
    }

    public static Mixin parseFrom(ByteBuffer data) {
        return (Mixin) AbstractC51181Om7.A04(DEFAULT_INSTANCE, data);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0208\u0002\u0208", new Object[]{"name_", "root_"});
            case NEW_MUTABLE_INSTANCE:
                return new Mixin();
            case NEW_BUILDER:
                return new PV2();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (Mixin.class) {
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
