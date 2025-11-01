package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iwn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39904Iwn {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39904Iwn[] A01;
    public static final EnumC39904Iwn A02;
    public static final EnumC39904Iwn A03;
    public static final EnumC39904Iwn A04;
    public static final EnumC39904Iwn A05;
    public static final EnumC39904Iwn A06;
    public static final EnumC39904Iwn A07;
    public static final EnumC39904Iwn A08;
    public static final EnumC39904Iwn A09;
    public final String serverName;

    static {
        EnumC39904Iwn enumC39904Iwn = new EnumC39904Iwn("STYLES", 0, "styles");
        A08 = enumC39904Iwn;
        EnumC39904Iwn enumC39904Iwn2 = new EnumC39904Iwn("IDEAS", 1, "ideas");
        A05 = enumC39904Iwn2;
        EnumC39904Iwn enumC39904Iwn3 = new EnumC39904Iwn("FEATURED", 2, "featured");
        A04 = enumC39904Iwn3;
        EnumC39904Iwn enumC39904Iwn4 = new EnumC39904Iwn("MOODS", 3, "moods");
        A07 = enumC39904Iwn4;
        EnumC39904Iwn enumC39904Iwn5 = new EnumC39904Iwn("LIGHTING", 4, "lighting");
        A06 = enumC39904Iwn5;
        EnumC39904Iwn enumC39904Iwn6 = new EnumC39904Iwn("COLORS", 5, "colors");
        A03 = enumC39904Iwn6;
        EnumC39904Iwn enumC39904Iwn7 = new EnumC39904Iwn("BACKDROPS", 6, "backdrop_suggestions");
        A02 = enumC39904Iwn7;
        EnumC39904Iwn enumC39904Iwn8 = new EnumC39904Iwn(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 7, XplatRemoteAsset.UNKNOWN);
        A09 = enumC39904Iwn8;
        EnumC39904Iwn[] enumC39904IwnArr = {enumC39904Iwn, enumC39904Iwn2, enumC39904Iwn3, enumC39904Iwn4, enumC39904Iwn5, enumC39904Iwn6, enumC39904Iwn7, enumC39904Iwn8};
        A01 = enumC39904IwnArr;
        A00 = AbstractC269016z.A00(enumC39904IwnArr);
    }

    public EnumC39904Iwn(String str, int i, String str2) {
        this.serverName = str2;
    }

    public static EnumC39904Iwn valueOf(String str) {
        return (EnumC39904Iwn) Enum.valueOf(EnumC39904Iwn.class, str);
    }

    public static EnumC39904Iwn[] values() {
        return (EnumC39904Iwn[]) A01.clone();
    }
}
