package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/* renamed from: X.9mh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC204229mh {
    public static final long A00(C4H5 c4h5, String str, String str2) throws ExecutionException, InterruptedException, TimeoutException {
        int iA00;
        if (str == null || (iA00 = str.hashCode()) == 0) {
            iA00 = AbstractC17160jp.A00();
        }
        AnonymousClass813 anonymousClass813 = new AnonymousClass813();
        anonymousClass813.A03("reaction");
        new C29698Dwr(AwakeTimeSinceBootClock.INSTANCE.nowNanos(), 6).invoke(anonymousClass813);
        anonymousClass813.A00 = 1;
        if (str2 == null) {
            str2 = AbstractC147366u7.A00(C0RG.A05);
        }
        anonymousClass813.A04(str2);
        anonymousClass813.A01(iA00);
        c4h5.ARf(new C1513872m(anonymousClass813));
        return iA00;
    }
}
