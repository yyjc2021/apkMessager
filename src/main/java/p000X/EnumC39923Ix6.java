package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.Ix6 */
/* loaded from: classes8.dex */
public final class EnumC39923Ix6 extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39923Ix6[] A01;
    public static final EnumC39923Ix6 A02;
    public static final EnumC39923Ix6 A03;
    public static final EnumC39923Ix6 A04;
    public static final EnumC39923Ix6 A05;
    public final int degrees;
    public final int surface;

    static {
        EnumC39923Ix6 enumC39923Ix6 = new EnumC39923Ix6("ANGLE_0", 0, 0, 0);
        A02 = enumC39923Ix6;
        EnumC39923Ix6 enumC39923Ix62 = new EnumC39923Ix6("ANGLE_90", 1, 90, 3);
        A05 = enumC39923Ix62;
        EnumC39923Ix6 enumC39923Ix63 = new EnumC39923Ix6("ANGLE_180", 2, 180, 2);
        A03 = enumC39923Ix63;
        EnumC39923Ix6 enumC39923Ix64 = new EnumC39923Ix6("ANGLE_270", 3, 270, 1);
        A04 = enumC39923Ix64;
        EnumC39923Ix6[] enumC39923Ix6Arr = {enumC39923Ix6, enumC39923Ix62, enumC39923Ix63, enumC39923Ix64};
        A01 = enumC39923Ix6Arr;
        A00 = AbstractC269016z.A00(enumC39923Ix6Arr);
    }

    public EnumC39923Ix6(String str, int i, int i2, int i3) {
        super(str, i);
        this.degrees = i2;
        this.surface = i3;
    }

    public static EnumC39923Ix6 valueOf(String str) {
        return (EnumC39923Ix6) Enum.valueOf(EnumC39923Ix6.class, str);
    }

    public static EnumC39923Ix6[] values() {
        return (EnumC39923Ix6[]) A01.clone();
    }
}
