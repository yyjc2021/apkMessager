package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ix9, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39926Ix9 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39926Ix9[] A01;
    public static final EnumC39926Ix9 A02;
    public static final EnumC39926Ix9 A03;
    public static final EnumC39926Ix9 A04;
    public static final EnumC39926Ix9 A05;
    public static final EnumC39926Ix9 A06;
    public EnumC41571rt outline;
    public EnumC41571rt progress;

    static {
        EnumC39926Ix9 enumC39926Ix9 = new EnumC39926Ix9(EnumC41571rt.A1f, EnumC41571rt.A1e, "NEUTRAL", 0);
        A04 = enumC39926Ix9;
        EnumC39926Ix9 enumC39926Ix92 = new EnumC39926Ix9(EnumC41571rt.A1j, EnumC41571rt.A1i, "ON_MEDIA", 1);
        A05 = enumC39926Ix92;
        EnumC39926Ix9 enumC39926Ix93 = new EnumC39926Ix9(EnumC41571rt.A1b, EnumC41571rt.A1a, "BLUE", 2);
        A02 = enumC39926Ix93;
        EnumC39926Ix9 enumC39926Ix94 = new EnumC39926Ix9(EnumC41571rt.A1d, EnumC41571rt.A1c, "DISABLED", 3);
        A03 = enumC39926Ix94;
        EnumC39926Ix9 enumC39926Ix95 = new EnumC39926Ix9(EnumC41571rt.A1l, EnumC41571rt.A1k, "WARNING", 4);
        A06 = enumC39926Ix95;
        EnumC39926Ix9[] enumC39926Ix9Arr = {enumC39926Ix9, enumC39926Ix92, enumC39926Ix93, enumC39926Ix94, enumC39926Ix95, new EnumC39926Ix9(EnumC41571rt.A1h, EnumC41571rt.A1g, "ON_COLOR", 5)};
        A01 = enumC39926Ix9Arr;
        A00 = AbstractC269016z.A00(enumC39926Ix9Arr);
    }

    public EnumC39926Ix9(EnumC41571rt enumC41571rt, EnumC41571rt enumC41571rt2, String str, int i) {
        this.progress = enumC41571rt;
        this.outline = enumC41571rt2;
    }

    public static EnumC39926Ix9 valueOf(String str) {
        return (EnumC39926Ix9) Enum.valueOf(EnumC39926Ix9.class, str);
    }

    public static EnumC39926Ix9[] values() {
        return (EnumC39926Ix9[]) A01.clone();
    }
}
