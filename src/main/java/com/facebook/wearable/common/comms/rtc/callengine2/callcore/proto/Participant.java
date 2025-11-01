package com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.C51267Ooz;
import p000X.C51291Opd;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class Participant extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final Participant DEFAULT_INSTANCE;
    public static final int HAND_RAISE_FIELD_NUMBER = 11;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int ID_TYPE_FIELD_NUMBER = 7;
    public static final int IS_SELF_FIELD_NUMBER = 4;
    public static final int NAME_FIELD_NUMBER = 2;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int PHONE_NUMBER_FIELD_NUMBER = 5;
    public static final int PROFILE_IMAGE_URL_FIELD_NUMBER = 3;
    public static final int REACTION_FIELD_NUMBER = 10;
    public static final int SECONDARY_ID_FIELD_NUMBER = 8;
    public static final int SECONDARY_ID_TYPE_FIELD_NUMBER = 9;
    public static final int STATE_FIELD_NUMBER = 6;
    public int bitField0_;
    public HandRaise handRaise_;
    public int idType_;
    public boolean isSelf_;
    public Reaction reaction_;
    public int secondaryIdType_;
    public int state_;
    public String id_ = "";
    public String secondaryId_ = "";
    public String name_ = "";
    public String profileImageUrl_ = "";
    public String phoneNumber_ = "";

    static {
        Participant participant = new Participant();
        DEFAULT_INSTANCE = participant;
        AbstractC51181Om7.A08(participant, Participant.class);
    }

    public static C51291Opd newBuilder() {
        return (C51291Opd) DEFAULT_INSTANCE.A0A();
    }

    public static Participant parseFrom(ByteBuffer byteBuffer) {
        return (Participant) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return new C51267Ooz(DEFAULT_INSTANCE, "\u0000\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001\u0208\u0002\u1208\u0002\u0003\u1208\u0003\u0004\u0007\u0005\u1208\u0004\u0006\f\u0007\f\b\u1208\u0000\t\u100c\u0001\n\u1009\u0005\u000b\u1009\u0006", new Object[]{"bitField0_", "id_", "name_", "profileImageUrl_", "isSelf_", "phoneNumber_", "state_", "idType_", "secondaryId_", "secondaryIdType_", "reaction_", "handRaise_"});
            case NEW_MUTABLE_INSTANCE:
                return new Participant();
            case NEW_BUILDER:
                return new C51291Opd();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (Participant.class) {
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
