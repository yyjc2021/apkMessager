package p000X;

import android.os.SystemClock;
import android.util.LruCache;

/* renamed from: X.5dc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C116405dc extends C7TT {
    public long A00 = -1;
    public final LruCache A01;
    public final int A02;

    public C116405dc(final C116395db c116395db, final int i, int i2) {
        this.A01 = new LruCache(i) { // from class: X.5dd
            @Override // android.util.LruCache
            public /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
                C118845ii c118845ii = (C118845ii) obj2;
                long j = c118845ii.A0y;
                AbstractC116665e2.A02("entryRemoved, playerId=%d", Long.valueOf(j));
                c116395db.A02(z ? "player_release_evicted" : "player_release_not_evicted", j);
                this.A00.A0D(c118845ii, z);
            }
        };
        this.A02 = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0052, code lost:
    
        if (r10.A1W == false) goto L32;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0015. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0025 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0018 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0D(C118845ii c118845ii, boolean z) {
        int i;
        Integer num;
        boolean z2;
        int i2;
        if (z && (i = this.A02) > 0) {
            Integer[] numArrA00 = C0RG.A00(4);
            int length = numArrA00.length;
            int i3 = 0;
            while (true) {
                if (i3 < length) {
                    num = numArrA00[i3];
                    switch (num.intValue()) {
                        case 1:
                            i2 = 1;
                            if (i2 == i) {
                                break;
                            } else {
                                i3++;
                            }
                        case 2:
                            i2 = 2;
                            if (i2 == i) {
                            }
                            break;
                        case 3:
                            i2 = 3;
                            if (i2 == i) {
                            }
                            break;
                        default:
                            i3++;
                    }
                } else {
                    num = C0RG.A00;
                }
            }
            if (C0RG.A01 == num) {
                z2 = c118845ii.A1Q;
                if (z2) {
                    long j = c118845ii.A0y;
                    if (j != 0) {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        long j2 = this.A00;
                        if (j2 <= 0 || jElapsedRealtime - j2 >= 1000) {
                            this.A00 = jElapsedRealtime;
                            this.A01.put(Long.valueOf(j), c118845ii);
                            return;
                        }
                        return;
                    }
                }
            } else if (C0RG.A0C == num) {
                z2 = c118845ii.A1W;
                if (z2) {
                }
            } else if (C0RG.A0N == num) {
            }
        }
        c118845ii.A0m(z);
    }

    @Override // p000X.C7TT
    public String toString() {
        LruCache lruCache = this.A01;
        return (lruCache == null || lruCache.toString() == null) ? "Invalid HeroPlayerPoolLruCache" : lruCache.toString();
    }
}
