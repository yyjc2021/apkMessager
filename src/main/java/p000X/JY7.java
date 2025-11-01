package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* loaded from: classes8.dex */
public final class JY7 {
    public static final C40845JUx A05 = new C40845JUx();
    public int A00;
    public int A01;
    public C273418w A02;
    public QuickPerformanceLogger A03;
    public String A04;

    public final void A00(String str, String str2) {
        this.A03.markerAnnotate(this.A01, this.A00, str, str2);
    }

    public final void A01(String str, String str2, String str3, String str4) {
        C24750yX.A0I(str, str2);
        QuickPerformanceLogger quickPerformanceLogger = this.A03;
        int i = this.A01;
        int i2 = this.A00;
        quickPerformanceLogger.markerAnnotate(i, i2, "carrier_id", str);
        quickPerformanceLogger.markerAnnotate(i, i2, AbstractC93724aA.A00(131), str2);
        quickPerformanceLogger.markerAnnotate(i, i2, "eligibility_hash", str3);
        quickPerformanceLogger.markerAnnotate(i, i2, C18M.A00(544), str4);
    }
}
