package com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51191OmJ;
import p000X.C51249OoU;
import p000X.C52026PTa;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.InterfaceC56206RyA;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class CallLogEntry extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final CallLogEntry DEFAULT_INSTANCE;
    public static final int IS_VIDEO_FIELD_NUMBER = 3;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int PARTICIPANTS_FIELD_NUMBER = 4;
    public static final int SERVICE_FIELD_NUMBER = 1;
    public static final int THREAD_ID_FIELD_NUMBER = 2;
    public int bitField0_;
    public boolean isVideo_;
    public int service_;
    public String threadId_ = "";
    public InterfaceC56206RyA participants_ = C51191OmJ.A02;

    static {
        CallLogEntry callLogEntry = new CallLogEntry();
        DEFAULT_INSTANCE = callLogEntry;
        AbstractC51181Om7.A08(callLogEntry, CallLogEntry.class);
    }

    public static C52026PTa newBuilder() {
        return (C52026PTa) DEFAULT_INSTANCE.A0A();
    }

    public static CallLogEntry parseFrom(ByteBuffer byteBuffer) {
        return (CallLogEntry) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\f\u0002\u1208\u0000\u0003\u0007\u0004\u001b", new Object[]{"bitField0_", "service_", "threadId_", "isVideo_", "participants_", CallLogEntryParticipant.class});
            case NEW_MUTABLE_INSTANCE:
                return new CallLogEntry();
            case NEW_BUILDER:
                return new C52026PTa();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (CallLogEntry.class) {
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
