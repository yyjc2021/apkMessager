package p000X;

/* renamed from: X.Tra, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59518Tra implements InterfaceC60205UDk {
    public static final C59518Tra A00 = new C59518Tra();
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
        EnumC56721STe enumC56721STe = EnumC56721STe.DEFAULT;
        A01 = TWH.A04(enumC56721STe, twhA03);
        A02 = TWH.A06(enumC56721STe, "appVersion");
        A03 = TWH.A07(enumC56721STe, "firebaseProjectId");
        A04 = TWH.A08(enumC56721STe, "mlSdkVersion");
        A05 = TWH.A09(enumC56721STe, "tfliteSchemaVersion");
        A06 = TWH.A0A(enumC56721STe, "gcmSenderId");
        A07 = TWH.A0B(enumC56721STe, "apiKey");
        A08 = TWH.A05(enumC56721STe, TWH.A03("languages"), 8);
        A09 = TWH.A05(enumC56721STe, TWH.A03("mlSdkInstanceId"), 9);
        A0A = TWH.A05(enumC56721STe, TWH.A03("isClearcutClient"), 10);
        A0B = TWH.A05(enumC56721STe, TWH.A03("isStandaloneMlkit"), 11);
        A0C = TWH.A05(enumC56721STe, TWH.A03("isJsonLogging"), 12);
        A0D = TWH.A05(enumC56721STe, TWH.A03("buildLevel"), 13);
        A0E = TWH.A05(enumC56721STe, TWH.A03("optionalModuleVersion"), 14);
    }

    @Override // p000X.InterfaceC60119U8w
    public final /* bridge */ /* synthetic */ void AQp(Object obj, Object obj2) {
        C57215Siz c57215Siz = (C57215Siz) obj;
        InterfaceC60135U9z interfaceC60135U9z = (InterfaceC60135U9z) obj2;
        interfaceC60135U9z.A5B(A01, c57215Siz.A06);
        interfaceC60135U9z.A5B(A02, c57215Siz.A07);
        interfaceC60135U9z.A5B(A03, null);
        interfaceC60135U9z.A5B(A04, c57215Siz.A08);
        interfaceC60135U9z.A5B(A05, c57215Siz.A09);
        interfaceC60135U9z.A5B(A06, null);
        interfaceC60135U9z.A5B(A07, null);
        interfaceC60135U9z.A5B(A08, c57215Siz.A00);
        interfaceC60135U9z.A5B(A09, c57215Siz.A0A);
        interfaceC60135U9z.A5B(A0A, c57215Siz.A01);
        interfaceC60135U9z.A5B(A0B, c57215Siz.A02);
        interfaceC60135U9z.A5B(A0C, c57215Siz.A03);
        interfaceC60135U9z.A5B(A0D, c57215Siz.A04);
        interfaceC60135U9z.A5B(A0E, c57215Siz.A05);
    }
}
