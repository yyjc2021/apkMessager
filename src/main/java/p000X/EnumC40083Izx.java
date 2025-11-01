package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.Izx */
/* loaded from: classes8.dex */
public final class EnumC40083Izx extends Enum implements InterfaceC44240KtM {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC40083Izx[] A01;
    public static final EnumC40083Izx A02;
    public static final EnumC40083Izx A03;
    public static final EnumC40083Izx A04;
    public static final EnumC40083Izx A05;
    public static final EnumC40083Izx A06;
    public static final EnumC40083Izx A07;
    public static final EnumC40083Izx A08;
    public static final EnumC40083Izx A09;
    public static final EnumC40083Izx A0A;
    public static final EnumC40083Izx A0B;
    public static final EnumC40083Izx A0C;
    public static final EnumC40083Izx A0D;
    public static final EnumC40083Izx A0E;

    /* renamed from: dp */
    public final long f2272dp;

    static {
        EnumC40083Izx enumC40083Izx = new EnumC40083Izx("SIZE_16", 0, AbstractC165617oR.A06());
        A03 = enumC40083Izx;
        EnumC40083Izx enumC40083Izx2 = new EnumC40083Izx("SIZE_20", 1, AbstractC22358AkJ.A08());
        A05 = enumC40083Izx2;
        EnumC40083Izx enumC40083Izx3 = new EnumC40083Izx("SIZE_24", 2, AbstractC165627oS.A0E());
        A06 = enumC40083Izx3;
        EnumC40083Izx enumC40083Izx4 = new EnumC40083Izx("SIZE_28", 3, AbstractC36440HSv.A0C());
        A07 = enumC40083Izx4;
        EnumC40083Izx enumC40083Izx5 = new EnumC40083Izx("SIZE_32", 4, AbstractC165627oS.A0D());
        A08 = enumC40083Izx5;
        EnumC40083Izx enumC40083Izx6 = new EnumC40083Izx("SIZE_40", 5, AbstractC22357AkI.A0A());
        A09 = enumC40083Izx6;
        EnumC40083Izx enumC40083Izx7 = new EnumC40083Izx("SIZE_52", 6, AbstractC36437HSs.A0O());
        A0A = enumC40083Izx7;
        EnumC40083Izx enumC40083Izx8 = new EnumC40083Izx("SIZE_54", 7, Double.doubleToRawLongBits(54.0d));
        A0B = enumC40083Izx8;
        EnumC40083Izx enumC40083Izx9 = new EnumC40083Izx("SIZE_60", 8, Double.doubleToRawLongBits(60.0d));
        A0C = enumC40083Izx9;
        EnumC40083Izx enumC40083Izx10 = new EnumC40083Izx("SIZE_72", 9, Double.doubleToRawLongBits(72.0d));
        A0D = enumC40083Izx10;
        EnumC40083Izx enumC40083Izx11 = new EnumC40083Izx("SIZE_96", 10, Double.doubleToRawLongBits(96.0d));
        A0E = enumC40083Izx11;
        EnumC40083Izx enumC40083Izx12 = new EnumC40083Izx("SIZE_132", 11, Double.doubleToRawLongBits(132.0d));
        A02 = enumC40083Izx12;
        EnumC40083Izx enumC40083Izx13 = new EnumC40083Izx("SIZE_172", 12, Double.doubleToRawLongBits(172.0d));
        A04 = enumC40083Izx13;
        EnumC40083Izx[] enumC40083IzxArr = {enumC40083Izx, enumC40083Izx2, enumC40083Izx3, enumC40083Izx4, enumC40083Izx5, enumC40083Izx6, enumC40083Izx7, enumC40083Izx8, enumC40083Izx9, enumC40083Izx10, enumC40083Izx11, enumC40083Izx12, enumC40083Izx13};
        A01 = enumC40083IzxArr;
        A00 = AbstractC269016z.A00(enumC40083IzxArr);
    }

    public EnumC40083Izx(String str, int i, long j) {
        super(str, i);
        this.f2272dp = j;
    }

    public static EnumC40083Izx valueOf(String str) {
        return (EnumC40083Izx) Enum.valueOf(EnumC40083Izx.class, str);
    }

    public static EnumC40083Izx[] values() {
        return (EnumC40083Izx[]) A01.clone();
    }

    @Override // p000X.InterfaceC44240KtM
    public long DAw() {
        return this.f2272dp;
    }
}
