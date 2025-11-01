package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.56b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC1081956b {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC1081956b[] A01;
    public static final EnumC1081956b A02;
    public static final EnumC1081956b A03;
    public static final EnumC1081956b A04;
    public static final EnumC1081956b A05;
    public static final EnumC1081956b A06;
    public static final EnumC1081956b A07;
    public static final EnumC1081956b A08;
    public static final EnumC1081956b A09;
    public static final EnumC1081956b A0A;
    public static final EnumC1081956b A0B;
    public static final EnumC1081956b A0C;
    public static final EnumC1081956b A0D;
    public static final EnumC1081956b A0E;
    public static final EnumC1081956b A0F;
    public static final EnumC1081956b A0G;
    public static final EnumC1081956b A0H;
    public static final EnumC1081956b A0I;
    public final String accountManagerType;
    public final String packageName;
    public final String prefPrefix;

    static {
        EnumC1081956b enumC1081956b = new EnumC1081956b("FACEBOOK", "facebook/", 0, "com.facebook.auth.login", "com.facebook.katana");
        A03 = enumC1081956b;
        EnumC1081956b enumC1081956b2 = new EnumC1081956b("FACEBOOK_DEBUG", "facebook/", 1, "com.facebook.auth.login", "com.facebook.wakizashi");
        A04 = enumC1081956b2;
        EnumC1081956b enumC1081956b3 = new EnumC1081956b("FACEBOOK_LITE", "fblite/", 2, "com.facebook.lite", "com.facebook.lite");
        A06 = enumC1081956b3;
        EnumC1081956b enumC1081956b4 = new EnumC1081956b("FACEBOOK_WITH_V2_PROVIDER", "facebook/", 3, "com.facebook.auth.login", "com.facebook.katana");
        A07 = enumC1081956b4;
        EnumC1081956b enumC1081956b5 = new EnumC1081956b("FACEBOOK_DEBUG_WITH_V2_PROVIDER", "facebook/", 4, "com.facebook.auth.login", "com.facebook.wakizashi");
        A05 = enumC1081956b5;
        EnumC1081956b enumC1081956b6 = new EnumC1081956b("INSTAGRAM", "instagram/", 5, "www.instagram.com", "com.instagram.android");
        A09 = enumC1081956b6;
        EnumC1081956b enumC1081956b7 = new EnumC1081956b("INSTAGRAM_WITH_LITE_PROVIDER", "instagram/", 6, "www.instagram.com", "com.instagram.android");
        A0A = enumC1081956b7;
        EnumC1081956b enumC1081956b8 = new EnumC1081956b("IGLITE", "iglite/", 7, "www.instagram.lite", "com.instagram.lite");
        A08 = enumC1081956b8;
        EnumC1081956b enumC1081956b9 = new EnumC1081956b("BARCELONA", "barcelona/", 8, "www.instagram.barcelona", "com.instagram.barcelona");
        A02 = enumC1081956b9;
        EnumC1081956b enumC1081956b10 = new EnumC1081956b("MLITE", "mlite/", 9, "com.facebook.mlite", "com.facebook.mlite");
        A0D = enumC1081956b10;
        EnumC1081956b enumC1081956b11 = new EnumC1081956b("MESSENGER", "messenger/", 10, "com.facebook.messenger", "com.facebook.orca");
        A0B = enumC1081956b11;
        EnumC1081956b enumC1081956b12 = new EnumC1081956b("MESSENGER_WITH_LITE_PROVIDER", "messenger/", 11, "com.facebook.messenger", "com.facebook.orca");
        A0C = enumC1081956b12;
        EnumC1081956b enumC1081956b13 = new EnumC1081956b("OCULUS", "oculus/", 12, "com.oculus.twilight", "com.oculus.twilight");
        A0G = enumC1081956b13;
        EnumC1081956b enumC1081956b14 = new EnumC1081956b("MWA", "stella/", 13, "com.facebook.stella", "com.facebook.stella");
        A0E = enumC1081956b14;
        EnumC1081956b enumC1081956b15 = new EnumC1081956b("MWA_DEBUG", "stella/", 14, "com.facebook.stella_debug", "com.facebook.stella_debug");
        A0F = enumC1081956b15;
        EnumC1081956b enumC1081956b16 = new EnumC1081956b("WHATSAPP", "whatsapp/", 15, "com.whatsapp", "com.whatsapp");
        A0I = enumC1081956b16;
        EnumC1081956b enumC1081956b17 = new EnumC1081956b(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, "unknown/", 16, XplatRemoteAsset.UNKNOWN, XplatRemoteAsset.UNKNOWN);
        A0H = enumC1081956b17;
        EnumC1081956b[] enumC1081956bArr = {enumC1081956b, enumC1081956b2, enumC1081956b3, enumC1081956b4, enumC1081956b5, enumC1081956b6, enumC1081956b7, enumC1081956b8, enumC1081956b9, enumC1081956b10, enumC1081956b11, enumC1081956b12, enumC1081956b13, enumC1081956b14, enumC1081956b15, enumC1081956b16, enumC1081956b17};
        A01 = enumC1081956bArr;
        A00 = AbstractC269016z.A00(enumC1081956bArr);
    }

    public EnumC1081956b(String str, String str2, int i, String str3, String str4) {
        this.prefPrefix = str2;
        this.accountManagerType = str3;
        this.packageName = str4;
    }

    public static EnumC1081956b valueOf(String str) {
        return (EnumC1081956b) Enum.valueOf(EnumC1081956b.class, str);
    }

    public static EnumC1081956b[] values() {
        return (EnumC1081956b[]) A01.clone();
    }
}
