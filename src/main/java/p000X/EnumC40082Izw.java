package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Izw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC40082Izw implements InterfaceC44089Kqu {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC40082Izw[] A01;
    public static final EnumC40082Izw A02;
    public static final EnumC40082Izw A03;
    public static final EnumC40082Izw A04;
    public static final EnumC40082Izw A05;
    public static final EnumC40082Izw A06;
    public static final EnumC40082Izw A07;
    public final EnumC41571rt containerColor;
    public final EnumC41571rt iconColor;
    public final EnumC41571rt labelColor;

    static {
        EnumC41571rt enumC41571rt = EnumC41571rt.A1U;
        EnumC41571rt enumC41571rt2 = EnumC41571rt.A1m;
        EnumC41571rt enumC41571rt3 = EnumC41571rt.A1X;
        EnumC40082Izw enumC40082Izw = new EnumC40082Izw(enumC41571rt, enumC41571rt2, enumC41571rt3, "DEFAULT", 0);
        A02 = enumC40082Izw;
        EnumC41571rt enumC41571rt4 = EnumC41571rt.A2Q;
        EnumC40082Izw enumC40082Izw2 = new EnumC40082Izw(enumC41571rt4, EnumC41571rt.A2P, enumC41571rt4, "HIGHLIGHTED", 1);
        A03 = enumC40082Izw2;
        EnumC41571rt enumC41571rt5 = EnumC41571rt.A1W;
        EnumC41571rt enumC41571rt6 = EnumC41571rt.A1p;
        EnumC41571rt enumC41571rt7 = EnumC41571rt.A1Z;
        EnumC40082Izw enumC40082Izw3 = new EnumC40082Izw(enumC41571rt5, enumC41571rt6, enumC41571rt7, "MEDIA_OVERLAY", 2);
        A04 = enumC40082Izw3;
        EnumC41571rt enumC41571rt8 = EnumC41571rt.A2S;
        EnumC40082Izw enumC40082Izw4 = new EnumC40082Izw(enumC41571rt, enumC41571rt8, enumC41571rt3, "NO_BACKGROUND", 3);
        A05 = enumC40082Izw4;
        EnumC40082Izw enumC40082Izw5 = new EnumC40082Izw(enumC41571rt5, enumC41571rt8, enumC41571rt7, "NO_BACKGROUND_ON_MEDIA", 4);
        A07 = enumC40082Izw5;
        EnumC40082Izw enumC40082Izw6 = new EnumC40082Izw(EnumC41571rt.A1V, enumC41571rt8, EnumC41571rt.A1Y, "NO_BACKGROUND_ON_COLOR", 5);
        A06 = enumC40082Izw6;
        EnumC40082Izw[] enumC40082IzwArr = {enumC40082Izw, enumC40082Izw2, enumC40082Izw3, enumC40082Izw4, enumC40082Izw5, enumC40082Izw6};
        A01 = enumC40082IzwArr;
        A00 = AbstractC269016z.A00(enumC40082IzwArr);
    }

    public EnumC40082Izw(EnumC41571rt enumC41571rt, EnumC41571rt enumC41571rt2, EnumC41571rt enumC41571rt3, String str, int i) {
        this.iconColor = enumC41571rt;
        this.containerColor = enumC41571rt2;
        this.labelColor = enumC41571rt3;
    }

    public static EnumC40082Izw valueOf(String str) {
        return (EnumC40082Izw) Enum.valueOf(EnumC40082Izw.class, str);
    }

    public static EnumC40082Izw[] values() {
        return (EnumC40082Izw[]) A01.clone();
    }
}
