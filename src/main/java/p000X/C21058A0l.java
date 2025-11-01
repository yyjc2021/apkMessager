package p000X;

/* renamed from: X.A0l, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21058A0l {
    public volatile long A02;
    public long A01 = 0;
    public long A00 = 0;

    public static void A00(C21058A0l c21058A0l) {
        if (c21058A0l.A01 == 0) {
            C18960nH.A0E("AnomalyDetector", "Detected Anomaly - all outputs disabled");
            c21058A0l.A02++;
        }
        long j = c21058A0l.A01;
        long j2 = c21058A0l.A00;
        if (j > j2) {
            C18960nH.A0N("AnomalyDetector", "Detected Anomaly - didn't complete all draws to output %d > %d", AbstractC93754aD.A1a(j, j2));
            c21058A0l.A02++;
        }
        c21058A0l.A01 = 0L;
        c21058A0l.A00 = 0L;
    }
}
