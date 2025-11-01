package p000X;

/* renamed from: X.TrE, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59497TrE implements InterfaceC60205UDk {
    public static final C59497TrE A00 = new C59497TrE();
    public static final C58543TMy A06 = C58543TMy.A00("requestTimeMs");
    public static final C58543TMy A07 = C58543TMy.A00("requestUptimeMs");
    public static final C58543TMy A01 = C58543TMy.A00("clientInfo");
    public static final C58543TMy A04 = C58543TMy.A00("logSource");
    public static final C58543TMy A03 = C58543TMy.A00("logSourceName");
    public static final C58543TMy A02 = C58543TMy.A00("logEvent");
    public static final C58543TMy A05 = C58543TMy.A00("qosTier");

    @Override // p000X.InterfaceC60119U8w
    public /* bridge */ /* synthetic */ void AQp(Object obj, Object obj2) {
        InterfaceC60135U9z interfaceC60135U9z = (InterfaceC60135U9z) obj2;
        SR8 sr8 = (SR8) ((AbstractC57715Stp) obj);
        interfaceC60135U9z.A5A(A06, sr8.A00);
        interfaceC60135U9z.A5A(A07, sr8.A01);
        interfaceC60135U9z.A5B(A01, sr8.A02);
        interfaceC60135U9z.A5B(A04, sr8.A04);
        interfaceC60135U9z.A5B(A03, sr8.A05);
        interfaceC60135U9z.A5B(A02, sr8.A06);
        interfaceC60135U9z.A5B(A05, sr8.A03);
    }
}
