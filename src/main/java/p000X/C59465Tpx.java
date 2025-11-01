package p000X;

/* renamed from: X.Tpx, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59465Tpx implements InterfaceC60205UDk {
    public static final C59465Tpx A00 = new C59465Tpx();
    public static final C58543TMy A01;
    public static final C58543TMy A02;
    public static final C58543TMy A03;

    static {
        TWH twhA02 = TWH.A02();
        EnumC56722STf enumC56722STf = EnumC56722STf.DEFAULT;
        A01 = TWH.A0C(enumC56722STf, twhA02);
        A02 = TWH.A0E(enumC56722STf, "imageInfo");
        A03 = TWH.A0F(enumC56722STf, "recognizerOptions");
    }

    @Override // p000X.InterfaceC60119U8w
    public final /* bridge */ /* synthetic */ void AQp(Object obj, Object obj2) {
        C57154Sh7 c57154Sh7 = (C57154Sh7) obj;
        InterfaceC60135U9z interfaceC60135U9z = (InterfaceC60135U9z) obj2;
        interfaceC60135U9z.A5B(A01, c57154Sh7.A01);
        interfaceC60135U9z.A5B(A02, c57154Sh7.A00);
        interfaceC60135U9z.A5B(A03, c57154Sh7.A02);
    }
}
