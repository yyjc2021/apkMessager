package p000X;

/* loaded from: classes11.dex */
public final class Tq2 implements InterfaceC60205UDk {
    public static final Tq2 A00 = new Tq2();
    public static final C58543TMy A01;
    public static final C58543TMy A02;
    public static final C58543TMy A03;
    public static final C58543TMy A04;

    static {
        TWH twhA03 = TWH.A03("window");
        EnumC56728STl enumC56728STl = EnumC56728STl.DEFAULT;
        A04 = C59535Trr.A00(twhA03, enumC56728STl, 1);
        A03 = C59535Trr.A00(TWH.A03("logSourceMetrics"), enumC56728STl, 2);
        A02 = C59535Trr.A00(TWH.A03("globalMetrics"), enumC56728STl, 3);
        A01 = C59535Trr.A00(TWH.A03("appNamespace"), enumC56728STl, 4);
    }

    @Override // p000X.InterfaceC60119U8w
    public /* bridge */ /* synthetic */ void AQp(Object obj, Object obj2) {
        TD8 td8 = (TD8) obj;
        InterfaceC60135U9z interfaceC60135U9z = (InterfaceC60135U9z) obj2;
        interfaceC60135U9z.A5B(A04, td8.A01);
        interfaceC60135U9z.A5B(A03, td8.A03);
        interfaceC60135U9z.A5B(A02, td8.A00);
        interfaceC60135U9z.A5B(A01, td8.A02);
    }
}
