package p000X;

/* renamed from: X.Trb, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59519Trb implements InterfaceC60205UDk {
    public static final C59519Trb A00 = new C59519Trb();
    public static final C58543TMy A01;
    public static final C58543TMy A02;
    public static final C58543TMy A03;
    public static final C58543TMy A04;
    public static final C58543TMy A05;
    public static final C58543TMy A06;
    public static final C58543TMy A07;
    public static final C58543TMy A08;
    public static final C58543TMy A09;
    public static final C58543TMy A0A;
    public static final C58543TMy A0B;
    public static final C58543TMy A0C;
    public static final C58543TMy A0D;
    public static final C58543TMy A0E;

    static {
        TWH twhA03 = TWH.A03("appId");
        EnumC56722STf enumC56722STf = EnumC56722STf.DEFAULT;
        A01 = TWH.A0C(enumC56722STf, twhA03);
        A02 = TWH.A0E(enumC56722STf, "appVersion");
        A03 = TWH.A0F(enumC56722STf, "firebaseProjectId");
        A04 = TWH.A0G(enumC56722STf, "mlSdkVersion");
        A05 = TWH.A0H(enumC56722STf, "tfliteSchemaVersion");
        A06 = TWH.A0I(enumC56722STf, "gcmSenderId");
        A07 = TWH.A0J(enumC56722STf, "apiKey");
        A08 = TWH.A0D(enumC56722STf, TWH.A03("languages"), 8);
        A09 = TWH.A0D(enumC56722STf, TWH.A03("mlSdkInstanceId"), 9);
        A0A = TWH.A0D(enumC56722STf, TWH.A03("isClearcutClient"), 10);
        A0B = TWH.A0D(enumC56722STf, TWH.A03("isStandaloneMlkit"), 11);
        A0C = TWH.A0D(enumC56722STf, TWH.A03("isJsonLogging"), 12);
        A0D = TWH.A0D(enumC56722STf, TWH.A03("buildLevel"), 13);
        A0E = TWH.A0D(enumC56722STf, TWH.A03("optionalModuleVersion"), 14);
    }

    @Override // p000X.InterfaceC60119U8w
    public final /* bridge */ /* synthetic */ void AQp(Object obj, Object obj2) {
        C57216Sj0 c57216Sj0 = (C57216Sj0) obj;
        InterfaceC60135U9z interfaceC60135U9z = (InterfaceC60135U9z) obj2;
        interfaceC60135U9z.A5B(A01, c57216Sj0.A06);
        interfaceC60135U9z.A5B(A02, c57216Sj0.A07);
        interfaceC60135U9z.A5B(A03, null);
        interfaceC60135U9z.A5B(A04, c57216Sj0.A08);
        interfaceC60135U9z.A5B(A05, c57216Sj0.A09);
        interfaceC60135U9z.A5B(A06, null);
        interfaceC60135U9z.A5B(A07, null);
        interfaceC60135U9z.A5B(A08, c57216Sj0.A00);
        interfaceC60135U9z.A5B(A09, c57216Sj0.A0A);
        interfaceC60135U9z.A5B(A0A, c57216Sj0.A01);
        interfaceC60135U9z.A5B(A0B, c57216Sj0.A02);
        interfaceC60135U9z.A5B(A0C, c57216Sj0.A03);
        interfaceC60135U9z.A5B(A0D, c57216Sj0.A04);
        interfaceC60135U9z.A5B(A0E, c57216Sj0.A05);
    }
}
