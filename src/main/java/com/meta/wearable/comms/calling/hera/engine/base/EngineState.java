package com.meta.wearable.comms.calling.hera.engine.base;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51191OmJ;
import p000X.C51216OnJ;
import p000X.C51249OoU;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.InterfaceC56206RyA;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class EngineState extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final EngineState DEFAULT_INSTANCE;
    public static final int METADATA_FIELD_NUMBER = 2;
    public static final int MODULE_STATES_FIELD_NUMBER = 1;
    public static volatile InterfaceC55763Ro7 PARSER;
    public int bitField0_;
    public Metadata metadata_;
    public InterfaceC56206RyA moduleStates_ = C51191OmJ.A02;

    static {
        EngineState engineState = new EngineState();
        DEFAULT_INSTANCE = engineState;
        AbstractC51181Om7.A08(engineState, EngineState.class);
    }

    public static C51216OnJ newBuilder() {
        return (C51216OnJ) DEFAULT_INSTANCE.A0A();
    }

    public static EngineState parseFrom(ByteBuffer byteBuffer) {
        return (EngineState) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u1009\u0000", new Object[]{"bitField0_", "moduleStates_", Any.class, "metadata_"});
            case NEW_MUTABLE_INSTANCE:
                return new EngineState();
            case NEW_BUILDER:
                return new C51216OnJ();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (EngineState.class) {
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
