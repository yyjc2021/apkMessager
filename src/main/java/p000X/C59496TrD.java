package p000X;

/* renamed from: X.TrD, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59496TrD implements InterfaceC60205UDk {
    public static final C59496TrD A00 = new C59496TrD();
    public static final C58543TMy A02 = C58543TMy.A00("eventTimeMs");
    public static final C58543TMy A01 = C58543TMy.A00("eventCode");
    public static final C58543TMy A03 = C58543TMy.A00("eventUptimeMs");
    public static final C58543TMy A06 = C58543TMy.A00("sourceExtension");
    public static final C58543TMy A05 = C58543TMy.A00("sourceExtensionJsonProto3");
    public static final C58543TMy A07 = C58543TMy.A00("timezoneOffsetSeconds");
    public static final C58543TMy A04 = C58543TMy.A00("networkConnectionInfo");

    @Override // p000X.InterfaceC60119U8w
    public /* bridge */ /* synthetic */ void AQp(Object obj, Object obj2) {
        InterfaceC60135U9z interfaceC60135U9z = (InterfaceC60135U9z) obj2;
        SR7 sr7 = (SR7) ((AbstractC57714Sto) obj);
        interfaceC60135U9z.A5A(A02, sr7.A00);
        interfaceC60135U9z.A5B(A01, sr7.A04);
        interfaceC60135U9z.A5A(A03, sr7.A01);
        interfaceC60135U9z.A5B(A06, sr7.A06);
        interfaceC60135U9z.A5B(A05, sr7.A05);
        interfaceC60135U9z.A5A(A07, sr7.A02);
        interfaceC60135U9z.A5B(A04, sr7.A03);
    }
}
