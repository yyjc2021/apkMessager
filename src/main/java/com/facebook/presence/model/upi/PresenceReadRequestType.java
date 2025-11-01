package com.facebook.presence.model.upi;

import kotlin.enums.EnumEntries;
import kotlinx.serialization.Serializable;
import p000X.AbstractC269016z;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C47R;
import p000X.C55282Reh;

@Serializable
/* loaded from: classes10.dex */
public final class PresenceReadRequestType extends Enum {
    public static final C0K4 A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ PresenceReadRequestType[] A02;
    public static final PresenceReadRequestType A03;
    public static final PresenceReadRequestType A04;
    public static final Companion Companion;
    public final int value;

    public final class Companion {
        public final C47R serializer() {
            return (C47R) PresenceReadRequestType.A00.getValue();
        }
    }

    static {
        PresenceReadRequestType presenceReadRequestType = new PresenceReadRequestType("FULL_FETCH", 0, 0);
        A04 = presenceReadRequestType;
        PresenceReadRequestType presenceReadRequestType2 = new PresenceReadRequestType("ADDITIONAL_CONTACT", 1, 1);
        A03 = presenceReadRequestType2;
        PresenceReadRequestType[] presenceReadRequestTypeArr = {presenceReadRequestType, presenceReadRequestType2};
        A02 = presenceReadRequestTypeArr;
        A01 = AbstractC269016z.A00(presenceReadRequestTypeArr);
        Companion = new Companion();
        A00 = AnonymousClass016.A00(C0RG.A01, C55282Reh.A00);
    }

    public PresenceReadRequestType(String str, int i, int i2) {
        super(str, i);
        this.value = i2;
    }

    public static PresenceReadRequestType valueOf(String str) {
        return (PresenceReadRequestType) Enum.valueOf(PresenceReadRequestType.class, str);
    }

    public static PresenceReadRequestType[] values() {
        return (PresenceReadRequestType[]) A02.clone();
    }
}
