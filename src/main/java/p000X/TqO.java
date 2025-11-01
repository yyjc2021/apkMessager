package p000X;

/* loaded from: classes11.dex */
public final class TqO implements InterfaceC60205UDk {
    public static final TqO A00 = new TqO();
    public static final C58543TMy A01;
    public static final C58543TMy A02;
    public static final C58543TMy A03;
    public static final C58543TMy A04;

    static {
        TWH twhA03 = TWH.A03("imageFormat");
        EnumC56722STf enumC56722STf = EnumC56722STf.DEFAULT;
        A01 = TWH.A0C(enumC56722STf, twhA03);
        A02 = TWH.A0E(enumC56722STf, "originalImageSize");
        A03 = TWH.A0F(enumC56722STf, "compressedImageSize");
        A04 = TWH.A0G(enumC56722STf, "isOdmlImage");
    }

    @Override // p000X.InterfaceC60119U8w
    public final /* bridge */ /* synthetic */ void AQp(Object obj, Object obj2) {
        SkP skP = (SkP) obj;
        InterfaceC60135U9z interfaceC60135U9z = (InterfaceC60135U9z) obj2;
        interfaceC60135U9z.A5B(A01, skP.A00);
        interfaceC60135U9z.A5B(A02, skP.A01);
        interfaceC60135U9z.A5B(A03, null);
        interfaceC60135U9z.A5B(A04, null);
    }
}
