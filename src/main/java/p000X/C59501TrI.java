package p000X;

/* renamed from: X.TrI, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59501TrI implements InterfaceC60205UDk {
    public static final C59501TrI A00 = new C59501TrI();
    public static final C58543TMy A01;
    public static final C58543TMy A02;
    public static final C58543TMy A03;
    public static final C58543TMy A04;
    public static final C58543TMy A05;
    public static final C58543TMy A06;
    public static final C58543TMy A07;

    static {
        TWH twhA03 = TWH.A03("durationMs");
        EnumC56721STe enumC56721STe = EnumC56721STe.DEFAULT;
        A01 = TWH.A04(enumC56721STe, twhA03);
        A02 = TWH.A06(enumC56721STe, "imageSource");
        A03 = TWH.A07(enumC56721STe, "imageFormat");
        A04 = TWH.A08(enumC56721STe, "imageByteSize");
        A05 = TWH.A09(enumC56721STe, "imageWidth");
        A06 = TWH.A0A(enumC56721STe, "imageHeight");
        A07 = TWH.A0B(enumC56721STe, "rotationDegrees");
    }

    @Override // p000X.InterfaceC60119U8w
    public final /* bridge */ /* synthetic */ void AQp(Object obj, Object obj2) {
        C57193SiP c57193SiP = (C57193SiP) obj;
        InterfaceC60135U9z interfaceC60135U9z = (InterfaceC60135U9z) obj2;
        interfaceC60135U9z.A5B(A01, c57193SiP.A06);
        interfaceC60135U9z.A5B(A02, c57193SiP.A01);
        interfaceC60135U9z.A5B(A03, c57193SiP.A00);
        interfaceC60135U9z.A5B(A04, c57193SiP.A02);
        interfaceC60135U9z.A5B(A05, c57193SiP.A03);
        interfaceC60135U9z.A5B(A06, c57193SiP.A04);
        interfaceC60135U9z.A5B(A07, c57193SiP.A05);
    }
}
