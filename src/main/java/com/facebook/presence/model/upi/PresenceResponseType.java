package com.facebook.presence.model.upi;

import kotlin.enums.EnumEntries;
import kotlinx.serialization.Serializable;
import p000X.AbstractC269016z;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C47R;
import p000X.C55284Rej;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable
/* loaded from: classes10.dex */
public final class PresenceResponseType {
    public static final C0K4 A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ PresenceResponseType[] A02;
    public static final PresenceResponseType A03;
    public static final PresenceResponseType A04;
    public static final PresenceResponseType A05;
    public static final PresenceResponseType A06;
    public static final PresenceResponseType A07;
    public static final Companion Companion;
    public final int value;

    public final class Companion {
        public final C47R serializer() {
            return (C47R) PresenceResponseType.A00.getValue();
        }
    }

    static {
        PresenceResponseType presenceResponseType = new PresenceResponseType("FULL_FETCH_RES", 0, 0);
        A04 = presenceResponseType;
        PresenceResponseType presenceResponseType2 = new PresenceResponseType("POLLING_RES", 1, 1);
        A05 = presenceResponseType2;
        PresenceResponseType presenceResponseType3 = new PresenceResponseType("ADHOC_FETCH_RES", 2, 2);
        A03 = presenceResponseType3;
        PresenceResponseType presenceResponseType4 = new PresenceResponseType("RTPU_RES", 3, 3);
        A06 = presenceResponseType4;
        PresenceResponseType presenceResponseType5 = new PresenceResponseType("UNKNOWN_RES", 4, 4);
        A07 = presenceResponseType5;
        PresenceResponseType[] presenceResponseTypeArr = {presenceResponseType, presenceResponseType2, presenceResponseType3, presenceResponseType4, presenceResponseType5};
        A02 = presenceResponseTypeArr;
        A01 = AbstractC269016z.A00(presenceResponseTypeArr);
        Companion = new Companion();
        A00 = AnonymousClass016.A00(C0RG.A01, C55284Rej.A00);
    }

    public PresenceResponseType(String str, int i, int i2) {
        this.value = i2;
    }

    public static PresenceResponseType valueOf(String str) {
        return (PresenceResponseType) Enum.valueOf(PresenceResponseType.class, str);
    }

    public static PresenceResponseType[] values() {
        return (PresenceResponseType[]) A02.clone();
    }
}
