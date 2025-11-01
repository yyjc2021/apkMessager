package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.3Jm */
/* loaded from: classes2.dex */
public final class C70143Jm {
    public int A00;
    public int A01;
    public QuickPerformanceLogger A02;

    public static void A00(C70143Jm c70143Jm, Object obj, String str) {
        int i = c70143Jm.A00;
        if (!(i != -1)) {
            C18960nH.A0E("[MP] EvictionPolicyLoggerImpl", "logMarkerAnnotation called before calling logEvictionStart.");
            return;
        }
        QuickPerformanceLogger quickPerformanceLogger = c70143Jm.A02;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerAnnotate(c70143Jm.A01, i, str, AnonymousClass001.A07(obj));
        }
    }

    public void A01(long j, long j2, int i) {
        if (this.A00 == -1) {
            C18960nH.A0E("[MP] EvictionPolicyLoggerImpl", "logEvictionEnd called before calling logEvictionStart.");
            return;
        }
        A00(this, C18N.A0l(i), "num_files_deleted");
        A00(this, Long.valueOf(j), "media_bank_size_before_eviction_bytes");
        A00(this, Long.valueOf(j2), "size_deleted_from_media_bank_bytes");
        QuickPerformanceLogger quickPerformanceLogger = this.A02;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerEnd(this.A01, this.A00, (short) 2);
        }
        this.A00 = -1;
    }

    public void A02(String str) {
        int i = this.A00;
        if (i == -1) {
            C18960nH.A0E("[MP] EvictionPolicyLoggerImpl", "logMarkerPoint called before calling logEvictionStart.");
            return;
        }
        QuickPerformanceLogger quickPerformanceLogger = this.A02;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(this.A01, i, str);
        }
    }
}
