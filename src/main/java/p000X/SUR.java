package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SUR {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ SUR[] A01;
    public static final SUR A02;
    public static final SUR A03;
    public static final SUR A04;
    public static final SUR A05;
    public static final SUR A06;
    public static final SUR A07;
    public static final SUR A08;
    public static final SUR A09;
    public static final SUR A0A;

    static {
        SUR sur = new SUR("ALREADY_REGISTERED", 0);
        A02 = sur;
        SUR sur2 = new SUR("ISLAND_PUB_RSA_KEY_INVALID", 1);
        A06 = sur2;
        SUR sur3 = new SUR("ISLAND_PUB_ED25519_KEY_INVALID", 2);
        A05 = sur3;
        SUR sur4 = new SUR("ISLAND_OPAQUE_PUB_KEY_INVALID", 3);
        A04 = sur4;
        SUR sur5 = new SUR("NETWORK_PROVIDER_ERROR", 4);
        A07 = sur5;
        SUR sur6 = new SUR("VESTA_CLIENT_ERROR", 5);
        A09 = sur6;
        SUR sur7 = new SUR("VESTA_SERVER_ERROR", 6);
        A0A = sur7;
        SUR sur8 = new SUR("NO_OTA_BUNDLE_AVAILABLE", 7);
        A08 = sur8;
        SUR sur9 = new SUR("EMPTY_OTA_BUNDLE_FIELD", 8);
        A03 = sur9;
        SUR[] surArr = {sur, sur2, sur3, sur4, sur5, sur6, sur7, sur8, sur9};
        A01 = surArr;
        A00 = AbstractC269016z.A00(surArr);
    }

    public SUR(String str, int i) {
    }

    public static SUR valueOf(String str) {
        return (SUR) Enum.valueOf(SUR.class, str);
    }

    public static SUR[] values() {
        return (SUR[]) A01.clone();
    }
}
