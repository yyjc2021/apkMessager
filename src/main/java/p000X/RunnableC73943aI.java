package p000X;

/* renamed from: X.3aI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class RunnableC73943aI implements Runnable {
    public static final String __redex_internal_original_name = "GeoApiAnalyticsLoggerProvider$GeoApiAnalyticsLoggerImpl$reportGeoApiInternalUse$1";
    public final /* synthetic */ C59522mu A00;
    public final /* synthetic */ Boolean A01;
    public final /* synthetic */ Long A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;

    public RunnableC73943aI(C59522mu c59522mu, Boolean bool, Long l, String str, String str2, String str3, String str4, String str5) {
        this.A00 = c59522mu;
        this.A07 = str;
        this.A06 = str2;
        this.A03 = str3;
        this.A04 = str4;
        this.A05 = str5;
        this.A01 = bool;
        this.A02 = l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) this.A00.A01.get(), "android_mgeoapi_module_internal_use");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("moduleName", this.A07);
            c62112rgA0A.A7f("methodName", this.A06);
            c62112rgA0A.A7f("callerName", this.A03);
            c62112rgA0A.A7f("locatonProviderAccessType", this.A04);
            c62112rgA0A.A7f("locationProviderType", this.A05);
            c62112rgA0A.A5N("isCacheUsedDirectly", this.A01);
            c62112rgA0A.A6X("locationFreshness", this.A02);
            c62112rgA0A.Beo();
        }
    }
}
