package p000X;

/* renamed from: X.Tpb, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59443Tpb implements InterfaceC60205UDk {
    public static final C59443Tpb A00 = new C59443Tpb();
    public static final C58543TMy A01;
    public static final C58543TMy A02;
    public static final C58543TMy A03;

    static {
        TWH twhA01 = TWH.A01();
        EnumC56722STf enumC56722STf = EnumC56722STf.DEFAULT;
        A01 = TWH.A0C(enumC56722STf, twhA01);
        A02 = TWH.A0E(enumC56722STf, "eventCount");
        A03 = TWH.A0F(enumC56722STf, "inferenceDurationStats");
    }

    @Override // p000X.InterfaceC60119U8w
    public final /* bridge */ /* synthetic */ void AQp(Object obj, Object obj2) {
        C57153Sh6 c57153Sh6 = (C57153Sh6) obj;
        InterfaceC60135U9z interfaceC60135U9z = (InterfaceC60135U9z) obj2;
        interfaceC60135U9z.A5B(A01, c57153Sh6.A00);
        interfaceC60135U9z.A5B(A02, c57153Sh6.A02);
        interfaceC60135U9z.A5B(A03, c57153Sh6.A01);
    }
}
