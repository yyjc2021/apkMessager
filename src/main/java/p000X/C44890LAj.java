package p000X;

import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.LAj */
/* loaded from: classes9.dex */
public final class C44890LAj {
    public final OT2 A00;
    public final InterfaceC163457kU A01;
    public final OZS A02;
    public final C94794cD A03;
    public final QuickPerformanceLogger A04;

    public C44890LAj(QuickPerformanceLogger quickPerformanceLogger) {
        C44891LAk c44891LAk = new C44891LAk();
        this.A04 = quickPerformanceLogger;
        this.A02 = c44891LAk;
        this.A03 = C94794cD.A05.A00();
        this.A01 = new C44893LAm();
        this.A00 = C44892LAl.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C140016gu A00(C44890LAj c44890LAj, int i, int i2, long j) {
        boolean z;
        boolean z2;
        QuickPerformanceLogger quickPerformanceLogger;
        long j2 = j;
        OT2 ot2 = c44890LAj.A00;
        long jNow = ot2.now();
        OZS ozs = c44890LAj.A02;
        long jA01 = C4KQ.A01(jNow, ozs.BKW(), ozs.BKW());
        if (jA01 != -1) {
            j2 = jA01;
            z = false;
        } else {
            if (jNow - j > LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) {
                j2 = jNow - LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
                z = true;
                z2 = true;
                quickPerformanceLogger = c44890LAj.A04;
                if (quickPerformanceLogger != null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                C94794cD c94794cD = c44890LAj.A03;
                C140016gu c140016gu = new C140016gu(ot2, c44890LAj.A01, c94794cD, quickPerformanceLogger, null, ozs.BKV(), i, i2, jNow, j2, true);
                c140016gu.Bib("using_backup_start_time", z);
                c140016gu.Bib("using_capped_backup_start_time", z2);
                c94794cD.A02(c140016gu);
                return c140016gu;
            }
            z = true;
        }
        z2 = false;
        quickPerformanceLogger = c44890LAj.A04;
        if (quickPerformanceLogger != null) {
        }
    }
}
