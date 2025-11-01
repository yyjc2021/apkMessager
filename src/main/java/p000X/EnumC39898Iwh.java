package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iwh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39898Iwh {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39898Iwh[] A01;
    public static final EnumC39898Iwh A02;
    public static final EnumC39898Iwh A03;
    public static final EnumC39898Iwh A04;
    public static final EnumC39898Iwh A05;
    public static final EnumC39898Iwh A06;
    public static final EnumC39898Iwh A07;
    public static final EnumC39898Iwh A08;
    public final EnumC41571rt iconColor;

    static {
        EnumC39898Iwh enumC39898Iwh = new EnumC39898Iwh(EnumC41571rt.A1U, "PRIMARY", 0);
        A03 = enumC39898Iwh;
        EnumC39898Iwh enumC39898Iwh2 = new EnumC39898Iwh(EnumC41571rt.A1x, "SECONDARY", 1);
        A06 = enumC39898Iwh2;
        EnumC39898Iwh enumC39898Iwh3 = new EnumC39898Iwh(EnumC41571rt.A1W, "PRIMARY_ON_MEDIA", 2);
        A05 = enumC39898Iwh3;
        EnumC39898Iwh enumC39898Iwh4 = new EnumC39898Iwh(EnumC41571rt.A1z, "SECONDARY_ON_MEDIA", 3);
        A08 = enumC39898Iwh4;
        EnumC39898Iwh enumC39898Iwh5 = new EnumC39898Iwh(EnumC41571rt.A1V, "PRIMARY_ON_COLOR", 4);
        A04 = enumC39898Iwh5;
        EnumC39898Iwh enumC39898Iwh6 = new EnumC39898Iwh(EnumC41571rt.A1y, "SECONDARY_ON_COLOR", 5);
        A07 = enumC39898Iwh6;
        EnumC39898Iwh enumC39898Iwh7 = new EnumC39898Iwh(EnumC41571rt.A01, "HIGHLIGHTED", 6);
        A02 = enumC39898Iwh7;
        EnumC39898Iwh[] enumC39898IwhArr = {enumC39898Iwh, enumC39898Iwh2, enumC39898Iwh3, enumC39898Iwh4, enumC39898Iwh5, enumC39898Iwh6, enumC39898Iwh7};
        A01 = enumC39898IwhArr;
        A00 = AbstractC269016z.A00(enumC39898IwhArr);
    }

    public EnumC39898Iwh(EnumC41571rt enumC41571rt, String str, int i) {
        this.iconColor = enumC41571rt;
    }

    public static EnumC39898Iwh valueOf(String str) {
        return (EnumC39898Iwh) Enum.valueOf(EnumC39898Iwh.class, str);
    }

    public static EnumC39898Iwh[] values() {
        return (EnumC39898Iwh[]) A01.clone();
    }
}
