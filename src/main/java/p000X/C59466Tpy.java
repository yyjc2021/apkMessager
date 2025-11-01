package p000X;

/* renamed from: X.Tpy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59466Tpy implements InterfaceC60205UDk {
    public static final C59466Tpy A00 = new C59466Tpy();
    public static final C58543TMy A01;
    public static final C58543TMy A02;
    public static final C58543TMy A03;

    static {
        TWH twhA03 = TWH.A03("languageOption");
        EnumC56722STf enumC56722STf = EnumC56722STf.DEFAULT;
        A01 = TWH.A0D(enumC56722STf, twhA03, 3);
        A02 = TWH.A0G(enumC56722STf, "isUsingLegacyApi");
        A03 = TWH.A0H(enumC56722STf, "sdkVersion");
    }

    @Override // p000X.InterfaceC60119U8w
    public final /* bridge */ /* synthetic */ void AQp(Object obj, Object obj2) {
        InterfaceC60135U9z interfaceC60135U9z = (InterfaceC60135U9z) obj2;
        interfaceC60135U9z.A5B(A01, ((C57286SkK) obj).A00);
        interfaceC60135U9z.A5B(A02, null);
        interfaceC60135U9z.A5B(A03, null);
    }
}
