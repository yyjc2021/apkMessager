package p000X;

/* loaded from: classes11.dex */
public final class ToK implements InterfaceC60205UDk {
    public static final ToK A00 = new ToK();
    public static final C58543TMy A01;
    public static final C58543TMy A02;

    static {
        TWH twhA03 = TWH.A03("currentCacheSizeBytes");
        EnumC56728STl enumC56728STl = EnumC56728STl.DEFAULT;
        A01 = C59535Trr.A00(twhA03, enumC56728STl, 1);
        A02 = C59535Trr.A00(TWH.A03("maxCacheSizeBytes"), enumC56728STl, 2);
    }

    @Override // p000X.InterfaceC60119U8w
    public /* bridge */ /* synthetic */ void AQp(Object obj, Object obj2) {
        Sfn sfn = (Sfn) obj;
        InterfaceC60135U9z interfaceC60135U9z = (InterfaceC60135U9z) obj2;
        interfaceC60135U9z.A5A(A01, sfn.A00);
        interfaceC60135U9z.A5A(A02, sfn.A01);
    }
}
