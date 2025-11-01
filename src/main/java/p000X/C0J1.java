package p000X;

import android.app.usage.NetworkStats;
import android.app.usage.NetworkStatsManager;
import android.content.Context;
import android.os.RemoteException;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0J1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0J1 {
    public final NetworkStats.Bucket A00;
    public final NetworkStatsManager A01;

    public static void A00(C0J1 c0j1, long[] jArr, int i, int i2) throws RemoteException, SecurityException {
        try {
            NetworkStats networkStatsQuerySummary = c0j1.A01.querySummary(i, null, Long.MIN_VALUE, Long.MAX_VALUE);
            while (true) {
                AnonymousClass066.A00(networkStatsQuerySummary);
                if (!networkStatsQuerySummary.hasNextBucket()) {
                    networkStatsQuerySummary.close();
                    return;
                }
                NetworkStats.Bucket bucket = c0j1.A00;
                networkStatsQuerySummary.getNextBucket(bucket);
                int i3 = 4;
                if (bucket.getState() == 2) {
                    i3 = 0;
                }
                int i4 = i2 | i3;
                jArr[i4] = jArr[i4] + bucket.getRxBytes();
                int i5 = i3 | i2 | 1;
                jArr[i5] = jArr[i5] + bucket.getTxBytes();
            }
        } catch (IllegalStateException | SecurityException e) {
            AbstractC09940Nm.A00("NetworkStatsManagerBytesCollector", "NetworkStatsManager throws exception: ", e);
        }
    }

    @NeverInline
    public C0J1(Context context) {
        this.A00 = new NetworkStats.Bucket();
        this.A01 = (NetworkStatsManager) context.getSystemService(NetworkStatsManager.class);
    }

    public C0J1() {
    }
}
