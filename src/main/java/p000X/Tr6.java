package p000X;

/* loaded from: classes11.dex */
public final class Tr6 implements InterfaceC60205UDk {
    public static final Tr6 A00 = new Tr6();
    public static final C58543TMy A01;
    public static final C58543TMy A02;
    public static final C58543TMy A03;
    public static final C58543TMy A04;
    public static final C58543TMy A05;
    public static final C58543TMy A06;

    static {
        TWH twhA03 = TWH.A03("maxMs");
        EnumC56722STf enumC56722STf = EnumC56722STf.DEFAULT;
        A01 = TWH.A0C(enumC56722STf, twhA03);
        A02 = TWH.A0E(enumC56722STf, "minMs");
        A03 = TWH.A0F(enumC56722STf, "avgMs");
        A04 = TWH.A0G(enumC56722STf, "firstQuartileMs");
        A05 = TWH.A0H(enumC56722STf, "medianMs");
        A06 = TWH.A0I(enumC56722STf, "thirdQuartileMs");
    }

    @Override // p000X.InterfaceC60119U8w
    public final /* bridge */ /* synthetic */ void AQp(Object obj, Object obj2) {
        C57181SiB c57181SiB = (C57181SiB) obj;
        InterfaceC60135U9z interfaceC60135U9z = (InterfaceC60135U9z) obj2;
        interfaceC60135U9z.A5B(A01, c57181SiB.A00);
        interfaceC60135U9z.A5B(A02, c57181SiB.A01);
        interfaceC60135U9z.A5B(A03, c57181SiB.A02);
        interfaceC60135U9z.A5B(A04, c57181SiB.A03);
        interfaceC60135U9z.A5B(A05, c57181SiB.A04);
        interfaceC60135U9z.A5B(A06, c57181SiB.A05);
    }
}
