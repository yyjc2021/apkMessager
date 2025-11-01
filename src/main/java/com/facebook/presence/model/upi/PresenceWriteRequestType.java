package com.facebook.presence.model.upi;

import kotlin.enums.EnumEntries;
import kotlinx.serialization.Serializable;
import p000X.AbstractC269016z;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C47R;
import p000X.C55285Rek;

@Serializable
/* loaded from: classes10.dex */
public final class PresenceWriteRequestType extends Enum {
    public static final C0K4 A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ PresenceWriteRequestType[] A02;
    public static final PresenceWriteRequestType A03;
    public static final PresenceWriteRequestType A04;
    public static final PresenceWriteRequestType A05;
    public static final Companion Companion;
    public final int value;

    public final class Companion {
        public final C47R serializer() {
            return (C47R) PresenceWriteRequestType.A00.getValue();
        }
    }

    static {
        PresenceWriteRequestType presenceWriteRequestType = new PresenceWriteRequestType("CREATE", 0, 0);
        A03 = presenceWriteRequestType;
        PresenceWriteRequestType presenceWriteRequestType2 = new PresenceWriteRequestType("UPDATE", 1, 1);
        A05 = presenceWriteRequestType2;
        PresenceWriteRequestType presenceWriteRequestType3 = new PresenceWriteRequestType("DELETE", 2, 2);
        A04 = presenceWriteRequestType3;
        PresenceWriteRequestType[] presenceWriteRequestTypeArr = {presenceWriteRequestType, presenceWriteRequestType2, presenceWriteRequestType3};
        A02 = presenceWriteRequestTypeArr;
        A01 = AbstractC269016z.A00(presenceWriteRequestTypeArr);
        Companion = new Companion();
        A00 = AnonymousClass016.A00(C0RG.A01, C55285Rek.A00);
    }

    public PresenceWriteRequestType(String str, int i, int i2) {
        super(str, i);
        this.value = i2;
    }

    public static PresenceWriteRequestType valueOf(String str) {
        return (PresenceWriteRequestType) Enum.valueOf(PresenceWriteRequestType.class, str);
    }

    public static PresenceWriteRequestType[] values() {
        return (PresenceWriteRequestType[]) A02.clone();
    }
}
