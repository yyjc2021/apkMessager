package p000X;

import android.os.Handler;
import com.facebook.proxygen.LigerSamplePolicy;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.QKk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53501QKk {
    public Handler A00;
    public P16 A01;
    public Runnable A02;
    public ConcurrentLinkedQueue A03;
    public AtomicLong A04;
    public AtomicLong A05;
    public AtomicLong A06;
    public AtomicLong A07;
    public AtomicLong A08;

    public static final void A00(C53501QKk c53501QKk) {
        Number number;
        AbstractC82143rW abstractC82143rW = (AbstractC82143rW) c53501QKk.A03.peek();
        long j = LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
        if (abstractC82143rW != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - c53501QKk.A01.A00;
            long jLongValue = 0;
            if ((abstractC82143rW instanceof C91774Qf) || (abstractC82143rW instanceof C81993rC)) {
                Object obj = abstractC82143rW.A04.get("timestamp");
                if ((obj instanceof Long) && (number = (Number) obj) != null) {
                    jLongValue = number.longValue();
                }
            }
            long j2 = jLongValue - jCurrentTimeMillis;
            if (j2 > LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) {
                j = j2;
            }
        }
        c53501QKk.A00.postDelayed(c53501QKk.A02, j);
    }
}
