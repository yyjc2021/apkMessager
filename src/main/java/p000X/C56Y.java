package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.56Y, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C56Y {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C56Y[] A01;
    public static final C56Y A02;
    public static final C56Y A03;
    public static final C56Y A04;
    public static final C56Y A05;
    public static final C56Y A06;
    public static final C56Y A07;
    public static final C56Y A08;
    public static final C56Y A09;
    public static final C56Y A0A;
    public static final C56Y A0B;
    public static final C56Y A0C;
    public static final C56Y A0D;
    public static final C56Y A0E;
    public static final C56Y A0F;
    public static final C56Y A0G;
    public static final C56Y A0H;
    public static final C56Y A0I;
    public final String accountManagerType;
    public final String packageName;

    static {
        C56Y c56y = new C56Y("FACEBOOK", 0, "com.facebook.auth.login", "com.facebook.katana");
        A02 = c56y;
        C56Y c56y2 = new C56Y("FACEBOOK_DEBUG", 1, "com.facebook.auth.login", "com.facebook.wakizashi");
        A03 = c56y2;
        C56Y c56y3 = new C56Y("FACEBOOK_LITE", 2, "com.facebook.lite", "com.facebook.lite");
        A05 = c56y3;
        C56Y c56y4 = new C56Y("FACEBOOK_WITH_V2_PROVIDER", 3, "com.facebook.auth.login", "com.facebook.katana");
        A06 = c56y4;
        C56Y c56y5 = new C56Y("FACEBOOK_DEBUG_WITH_V2_PROVIDER", 4, "com.facebook.auth.login", "com.facebook.wakizashi");
        A04 = c56y5;
        C56Y c56y6 = new C56Y("INSTAGRAM", 5, "www.instagram.com", "com.instagram.android");
        A07 = c56y6;
        C56Y c56y7 = new C56Y("INSTAGRAM_LITE", 6, "www.instagram.lite", "com.instagram.lite");
        A08 = c56y7;
        C56Y c56y8 = new C56Y("INSTAGRAM_WITH_LITE_PROVIDER", 7, "www.instagram.com", "com.instagram.android");
        A09 = c56y8;
        C56Y c56y9 = new C56Y("THREADS", 8, "www.instagram.barcelona", "com.instagram.barcelona");
        A0H = c56y9;
        C56Y c56y10 = new C56Y("MLITE", 9, "com.facebook.mlite", "com.facebook.mlite");
        A0C = c56y10;
        C56Y c56y11 = new C56Y("MESSENGER", 10, "com.facebook.messenger", "com.facebook.orca");
        A0A = c56y11;
        C56Y c56y12 = new C56Y("MESSENGER_WITH_LITE_PROVIDER", 11, "com.facebook.messenger", "com.facebook.orca");
        A0B = c56y12;
        C56Y c56y13 = new C56Y("OCULUS", 12, "com.oculus.twilight", "com.oculus.twilight");
        A0G = c56y13;
        C56Y c56y14 = new C56Y("NO_SOURCE", 13, "", "");
        A0F = c56y14;
        C56Y c56y15 = new C56Y("MWA", 14, "com.facebook.stella", "com.facebook.stella");
        A0D = c56y15;
        C56Y c56y16 = new C56Y("MWA_DEBUG", 15, "com.facebook.stella_debug", "com.facebook.stella_debug");
        A0E = c56y16;
        C56Y c56y17 = new C56Y("WHATSAPP", 16, "com.whatsapp", "com.whatsapp");
        A0I = c56y17;
        C56Y[] c56yArr = {c56y, c56y2, c56y3, c56y4, c56y5, c56y6, c56y7, c56y8, c56y9, c56y10, c56y11, c56y12, c56y13, c56y14, c56y15, c56y16, c56y17};
        A01 = c56yArr;
        A00 = AbstractC269016z.A00(c56yArr);
    }

    public C56Y(String str, int i, String str2, String str3) {
        this.accountManagerType = str2;
        this.packageName = str3;
    }

    public static C56Y valueOf(String str) {
        return (C56Y) Enum.valueOf(C56Y.class, str);
    }

    public static C56Y[] values() {
        return (C56Y[]) A01.clone();
    }
}
