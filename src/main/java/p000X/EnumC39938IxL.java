package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IxL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39938IxL {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39938IxL[] A01;
    public static final EnumC39938IxL A02;
    public static final EnumC39938IxL A03;
    public static final EnumC39938IxL A04;
    public static final EnumC39938IxL A05;
    public final EnumC41571rt barColor;
    public final EnumC41571rt containerColor;
    public final EnumC41571rt trackColor;

    static {
        EnumC41571rt enumC41571rt = EnumC41571rt.A1b;
        EnumC41571rt enumC41571rt2 = EnumC41571rt.A1e;
        EnumC41571rt enumC41571rt3 = EnumC41571rt.A29;
        EnumC39938IxL enumC39938IxL = new EnumC39938IxL(enumC41571rt, enumC41571rt2, enumC41571rt3, "PRIMARY", 0);
        A04 = enumC39938IxL;
        EnumC39938IxL enumC39938IxL2 = new EnumC39938IxL(EnumC41571rt.A1x, enumC41571rt2, enumC41571rt3, "SECONDARY", 1);
        A05 = enumC39938IxL2;
        EnumC41571rt enumC41571rt4 = EnumC41571rt.A1j;
        EnumC41571rt enumC41571rt5 = EnumC41571rt.A1i;
        EnumC41571rt enumC41571rt6 = EnumC41571rt.A06;
        EnumC39938IxL enumC39938IxL3 = new EnumC39938IxL(enumC41571rt4, enumC41571rt5, enumC41571rt6, "ON_MEDIA", 2);
        A03 = enumC39938IxL3;
        EnumC39938IxL enumC39938IxL4 = new EnumC39938IxL(EnumC41571rt.A1h, EnumC41571rt.A1g, enumC41571rt6, "ON_COLOR", 3);
        A02 = enumC39938IxL4;
        EnumC39938IxL[] enumC39938IxLArr = {enumC39938IxL, enumC39938IxL2, enumC39938IxL3, enumC39938IxL4};
        A01 = enumC39938IxLArr;
        A00 = AbstractC269016z.A00(enumC39938IxLArr);
    }

    public EnumC39938IxL(EnumC41571rt enumC41571rt, EnumC41571rt enumC41571rt2, EnumC41571rt enumC41571rt3, String str, int i) {
        this.barColor = enumC41571rt;
        this.trackColor = enumC41571rt2;
        this.containerColor = enumC41571rt3;
    }

    public static EnumC39938IxL valueOf(String str) {
        return (EnumC39938IxL) Enum.valueOf(EnumC39938IxL.class, str);
    }

    public static EnumC39938IxL[] values() {
        return (EnumC39938IxL[]) A01.clone();
    }
}
