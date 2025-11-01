package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.Iwg */
/* loaded from: classes8.dex */
public final class EnumC39897Iwg extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39897Iwg[] A01;
    public static final EnumC39897Iwg A02;
    public static final EnumC39897Iwg A03;
    public static final EnumC39897Iwg A04;
    public static final EnumC39897Iwg A05;
    public static final EnumC39897Iwg A06;
    public static final EnumC39897Iwg A07;
    public final EnumC41571rt overlayColor;

    static {
        EnumC39897Iwg enumC39897Iwg = new EnumC39897Iwg(EnumC41571rt.A0v, "MEDIA", 0);
        A05 = enumC39897Iwg;
        EnumC39897Iwg enumC39897Iwg2 = new EnumC39897Iwg(EnumC41571rt.A11, "NON_MEDIA", 1);
        A06 = enumC39897Iwg2;
        EnumC39897Iwg enumC39897Iwg3 = new EnumC39897Iwg(EnumC41571rt.A12, "NON_MEDIA_ON_MEDIA", 2);
        A07 = enumC39897Iwg3;
        EnumC39897Iwg enumC39897Iwg4 = new EnumC39897Iwg(EnumC41571rt.A0n, "HIGH_CONTRAST", 3);
        A04 = enumC39897Iwg4;
        EnumC39897Iwg enumC39897Iwg5 = new EnumC39897Iwg(null, "COLOR", 4);
        A03 = enumC39897Iwg5;
        EnumC39897Iwg enumC39897Iwg6 = new EnumC39897Iwg(null, "AREA_PRESSED", 5);
        A02 = enumC39897Iwg6;
        EnumC39897Iwg[] enumC39897IwgArr = {enumC39897Iwg, enumC39897Iwg2, enumC39897Iwg3, enumC39897Iwg4, enumC39897Iwg5, enumC39897Iwg6};
        A01 = enumC39897IwgArr;
        A00 = AbstractC269016z.A00(enumC39897IwgArr);
    }

    public EnumC39897Iwg(EnumC41571rt enumC41571rt, String str, int i) {
        super(str, i);
        this.overlayColor = enumC41571rt;
    }

    public static EnumC39897Iwg valueOf(String str) {
        return (EnumC39897Iwg) Enum.valueOf(EnumC39897Iwg.class, str);
    }

    public static EnumC39897Iwg[] values() {
        return (EnumC39897Iwg[]) A01.clone();
    }
}
