package com.meta.wearable.comms.calling.hera.engine.consensus;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AbstractC51192OmL;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.C52096PVs;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class StateSync extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int DATA_FIELD_NUMBER = 3;
    public static final StateSync DEFAULT_INSTANCE;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int RESET_FIELD_NUMBER = 2;
    public static final int SEQUENCE_NUMBER_FIELD_NUMBER = 1;
    public AbstractC51192OmL data_ = AbstractC51192OmL.A00;
    public boolean reset_;
    public int sequenceNumber_;

    static {
        StateSync stateSync = new StateSync();
        DEFAULT_INSTANCE = stateSync;
        AbstractC51181Om7.A08(stateSync, StateSync.class);
    }

    public static C52096PVs newBuilder() {
        return (C52096PVs) DEFAULT_INSTANCE.A0A();
    }

    public static StateSync parseFrom(ByteBuffer byteBuffer) {
        return (StateSync) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\u0007\u0003\n", new Object[]{"sequenceNumber_", "reset_", "data_"});
            case NEW_MUTABLE_INSTANCE:
                return new StateSync();
            case NEW_BUILDER:
                return new C52096PVs();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (StateSync.class) {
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
