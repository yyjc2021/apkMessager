package com.facebook.presence.model.upi;

import kotlin.enums.EnumEntries;
import kotlinx.serialization.Serializable;
import p000X.AbstractC269016z;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C47R;
import p000X.C55283Rei;

@Serializable
/* loaded from: classes10.dex */
public final class PresenceRequestType extends Enum {
    public static final C0K4 A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ PresenceRequestType[] A02;
    public static final PresenceRequestType A03;
    public static final PresenceRequestType A04;
    public static final Companion Companion;
    public final int value;

    public final class Companion {
        public final C47R serializer() {
            return (C47R) PresenceRequestType.A00.getValue();
        }
    }

    static {
        PresenceRequestType presenceRequestType = new PresenceRequestType("WRITE", 0, 0);
        A04 = presenceRequestType;
        PresenceRequestType presenceRequestType2 = new PresenceRequestType("READ", 1, 1);
        A03 = presenceRequestType2;
        PresenceRequestType[] presenceRequestTypeArr = {presenceRequestType, presenceRequestType2};
        A02 = presenceRequestTypeArr;
        A01 = AbstractC269016z.A00(presenceRequestTypeArr);
        Companion = new Companion();
        A00 = AnonymousClass016.A00(C0RG.A01, C55283Rei.A00);
    }

    public PresenceRequestType(String str, int i, int i2) {
        super(str, i);
        this.value = i2;
    }

    public static PresenceRequestType valueOf(String str) {
        return (PresenceRequestType) Enum.valueOf(PresenceRequestType.class, str);
    }

    public static PresenceRequestType[] values() {
        return (PresenceRequestType[]) A02.clone();
    }
}
