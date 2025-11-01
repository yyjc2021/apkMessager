package p000X;

import kotlin.enums.EnumEntries;
import redex.C$StoreFenceHelper;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IxZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39952IxZ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39952IxZ[] A01;
    public static final EnumC39952IxZ A02;
    public static final EnumC39952IxZ A03;
    public static final EnumC39952IxZ A04;
    public static final EnumC39952IxZ A05;
    public static final EnumC39952IxZ A06;
    public static final EnumC39952IxZ A07;
    public static final EnumC39952IxZ A08;
    public static final EnumC39952IxZ A09;
    public final long containerSize;
    public final InterfaceC44240KtM mappedSize;
    public final long outerBorderWidth;
    public final int photoSizePx;
    public final long profilePhotoSize;

    static {
        long jA0E = AbstractC165627oS.A0E();
        long jA07 = AbstractC22356AkH.A07();
        EnumC39952IxZ enumC39952IxZ = new EnumC39952IxZ(EnumC40083Izx.A03, "SIZE_24", 0, 16, jA0E, jA0E, jA07);
        A03 = enumC39952IxZ;
        long jA0D = AbstractC165627oS.A0D();
        EnumC39952IxZ enumC39952IxZ2 = new EnumC39952IxZ(EnumC40083Izx.A05, "SIZE_32", 1, 20, jA0D, jA0D, jA07);
        A04 = enumC39952IxZ2;
        long jA0A = AbstractC22357AkI.A0A();
        EnumC39952IxZ enumC39952IxZ3 = new EnumC39952IxZ(EnumC40083Izx.A06, "SIZE_40", 2, 24, jA0A, jA0A, jA07);
        A05 = enumC39952IxZ3;
        long jA0O = AbstractC36437HSs.A0O();
        EnumC39952IxZ enumC39952IxZ4 = new EnumC39952IxZ(EnumC40083Izx.A08, "SIZE_52", 3, 32, jA0O, jA0O, jA07);
        A06 = enumC39952IxZ4;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(60.0d);
        EnumC39952IxZ enumC39952IxZ5 = new EnumC39952IxZ(EnumC40083Izx.A09, "SIZE_60", 4, 40, jDoubleToRawLongBits, jDoubleToRawLongBits, jA07);
        A07 = enumC39952IxZ5;
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(72.0d);
        long jA072 = AbstractC22357AkI.A07();
        K7I k7i = new K7I();
        k7i.A00 = jA072;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        EnumC39952IxZ enumC39952IxZ6 = new EnumC39952IxZ(k7i, "SIZE_72", 5, 48, jDoubleToRawLongBits2, jDoubleToRawLongBits2, jA07);
        A08 = enumC39952IxZ6;
        long jDoubleToRawLongBits3 = Double.doubleToRawLongBits(96.0d);
        long jA0H = AbstractC165627oS.A0H();
        EnumC39952IxZ enumC39952IxZ7 = new EnumC39952IxZ(EnumC40083Izx.A0C, "SIZE_96", 6, 60, jDoubleToRawLongBits3, jDoubleToRawLongBits3, jA0H);
        A09 = enumC39952IxZ7;
        long jDoubleToRawLongBits4 = Double.doubleToRawLongBits(132.0d);
        long jDoubleToRawLongBits5 = Double.doubleToRawLongBits(90.0d);
        K7I k7i2 = new K7I();
        k7i2.A00 = jDoubleToRawLongBits5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        EnumC39952IxZ enumC39952IxZ8 = new EnumC39952IxZ(k7i2, "SIZE_132", 7, 90, jDoubleToRawLongBits4, jDoubleToRawLongBits4, jA0H);
        A02 = enumC39952IxZ8;
        long jDoubleToRawLongBits6 = Double.doubleToRawLongBits(172.0d);
        long jDoubleToRawLongBits7 = Double.doubleToRawLongBits(112.0d);
        K7I k7i3 = new K7I();
        k7i3.A00 = jDoubleToRawLongBits7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        EnumC39952IxZ[] enumC39952IxZArr = {enumC39952IxZ, enumC39952IxZ2, enumC39952IxZ3, enumC39952IxZ4, enumC39952IxZ5, enumC39952IxZ6, enumC39952IxZ7, enumC39952IxZ8, new EnumC39952IxZ(k7i3, "SIZE_172", 8, 112, jDoubleToRawLongBits6, jDoubleToRawLongBits6, jA0H)};
        A01 = enumC39952IxZArr;
        A00 = AbstractC269016z.A00(enumC39952IxZArr);
    }

    public EnumC39952IxZ(InterfaceC44240KtM interfaceC44240KtM, String str, int i, int i2, long j, long j2, long j3) {
        this.profilePhotoSize = j;
        this.photoSizePx = i2;
        this.containerSize = j2;
        this.outerBorderWidth = j3;
        this.mappedSize = interfaceC44240KtM;
    }

    public static EnumC39952IxZ valueOf(String str) {
        return (EnumC39952IxZ) Enum.valueOf(EnumC39952IxZ.class, str);
    }

    public static EnumC39952IxZ[] values() {
        return (EnumC39952IxZ[]) A01.clone();
    }
}
