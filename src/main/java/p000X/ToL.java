package p000X;

/* loaded from: classes11.dex */
public final class ToL implements InterfaceC60205UDk {
    public static final ToL A00 = new ToL();
    public static final C58543TMy A01;
    public static final C58543TMy A02;

    static {
        TWH twhA03 = TWH.A03("startMs");
        EnumC56728STl enumC56728STl = EnumC56728STl.DEFAULT;
        A02 = C59535Trr.A00(twhA03, enumC56728STl, 1);
        A01 = C59535Trr.A00(TWH.A03("endMs"), enumC56728STl, 2);
    }

    @Override // p000X.InterfaceC60119U8w
    public /* bridge */ /* synthetic */ void AQp(Object obj, Object obj2) {
        Sfo sfo = (Sfo) obj;
        InterfaceC60135U9z interfaceC60135U9z = (InterfaceC60135U9z) obj2;
        interfaceC60135U9z.A5A(A02, sfo.A01);
        interfaceC60135U9z.A5A(A01, sfo.A00);
    }
}
