package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ix1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39918Ix1 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39918Ix1[] A01;
    public static final EnumC39918Ix1 A02;
    public static final EnumC39918Ix1 A03;
    public static final EnumC39918Ix1 A04;
    public static final EnumC39918Ix1 A05;
    public final EnumC41571rt containerColor;
    public final EnumC41571rt iconColor;

    static {
        EnumC41571rt enumC41571rt = EnumC41571rt.A1U;
        EnumC39918Ix1 enumC39918Ix1 = new EnumC39918Ix1(enumC41571rt, EnumC41571rt.A1m, "DEFAULT", 0);
        A02 = enumC39918Ix1;
        EnumC39918Ix1 enumC39918Ix12 = new EnumC39918Ix1(enumC41571rt, EnumC41571rt.A2S, "TRANSPARENT", 1);
        A05 = enumC39918Ix12;
        EnumC39918Ix1 enumC39918Ix13 = new EnumC39918Ix1(EnumC41571rt.A2Q, EnumC41571rt.A2P, "HIGHLIGHTED", 2);
        A03 = enumC39918Ix13;
        EnumC39918Ix1 enumC39918Ix14 = new EnumC39918Ix1(EnumC41571rt.A1W, EnumC41571rt.A15, "MEDIA_OVERLAY", 3);
        A04 = enumC39918Ix14;
        EnumC39918Ix1[] enumC39918Ix1Arr = {enumC39918Ix1, enumC39918Ix12, enumC39918Ix13, enumC39918Ix14};
        A01 = enumC39918Ix1Arr;
        A00 = AbstractC269016z.A00(enumC39918Ix1Arr);
    }

    public EnumC39918Ix1(EnumC41571rt enumC41571rt, EnumC41571rt enumC41571rt2, String str, int i) {
        this.iconColor = enumC41571rt;
        this.containerColor = enumC41571rt2;
    }

    public static EnumC39918Ix1 valueOf(String str) {
        return (EnumC39918Ix1) Enum.valueOf(EnumC39918Ix1.class, str);
    }

    public static EnumC39918Ix1[] values() {
        return (EnumC39918Ix1[]) A01.clone();
    }
}
