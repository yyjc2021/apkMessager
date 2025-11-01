package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IxS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39945IxS {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39945IxS[] A01;
    public static final EnumC39945IxS A02;
    public static final EnumC39945IxS A03;
    public static final EnumC39945IxS A04;
    public static final EnumC39945IxS A05;
    public static final EnumC39945IxS A06;
    public static final EnumC39945IxS A07;
    public static final EnumC39945IxS A08;
    public final EnumC41571rt backgroundColor;
    public final EnumC41571rt iconColor;
    public final boolean isPrimary;
    public final EnumC41571rt textColor;

    static {
        EnumC39945IxS enumC39945IxS = new EnumC39945IxS(EnumC41571rt.A1H, EnumC41571rt.A1O, EnumC41571rt.A1K, "PRIMARY", 0, true);
        A02 = enumC39945IxS;
        EnumC39945IxS enumC39945IxS2 = new EnumC39945IxS(EnumC41571rt.A1R, EnumC41571rt.A1T, EnumC41571rt.A1S, "PRIMARY_DEEMPHASIZED", 1, true);
        A03 = enumC39945IxS2;
        EnumC39945IxS enumC39945IxS3 = new EnumC39945IxS(EnumC41571rt.A1J, EnumC41571rt.A1Q, EnumC41571rt.A1M, "PRIMARY_ON_MEDIA", 2, true);
        A05 = enumC39945IxS3;
        EnumC39945IxS enumC39945IxS4 = new EnumC39945IxS(EnumC41571rt.A1I, EnumC41571rt.A1P, EnumC41571rt.A1L, "PRIMARY_ON_COLOR", 3, true);
        A04 = enumC39945IxS4;
        EnumC39945IxS enumC39945IxS5 = new EnumC39945IxS(EnumC41571rt.A1m, EnumC41571rt.A1u, EnumC41571rt.A1q, "SECONDARY", 4, false);
        A06 = enumC39945IxS5;
        EnumC39945IxS enumC39945IxS6 = new EnumC39945IxS(EnumC41571rt.A1p, EnumC41571rt.A1w, EnumC41571rt.A1s, "SECONDARY_ON_MEDIA", 5, false);
        A08 = enumC39945IxS6;
        EnumC39945IxS enumC39945IxS7 = new EnumC39945IxS(EnumC41571rt.A1n, EnumC41571rt.A1v, EnumC41571rt.A1r, "SECONDARY_ON_COLOR", 6, false);
        A07 = enumC39945IxS7;
        EnumC39945IxS[] enumC39945IxSArr = {enumC39945IxS, enumC39945IxS2, enumC39945IxS3, enumC39945IxS4, enumC39945IxS5, enumC39945IxS6, enumC39945IxS7};
        A01 = enumC39945IxSArr;
        A00 = AbstractC269016z.A00(enumC39945IxSArr);
    }

    public EnumC39945IxS(EnumC41571rt enumC41571rt, EnumC41571rt enumC41571rt2, EnumC41571rt enumC41571rt3, String str, int i, boolean z) {
        this.backgroundColor = enumC41571rt;
        this.textColor = enumC41571rt2;
        this.iconColor = enumC41571rt3;
        this.isPrimary = z;
    }

    public static EnumC39945IxS valueOf(String str) {
        return (EnumC39945IxS) Enum.valueOf(EnumC39945IxS.class, str);
    }

    public static EnumC39945IxS[] values() {
        return (EnumC39945IxS[]) A01.clone();
    }
}
