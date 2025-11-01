package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes7.dex */
public final class GRW {
    public final FbUserSession A00;
    public final QuickPerformanceLogger A01;
    public final long A02;
    public final /* synthetic */ C34153G9q A03;

    public GRW(FbUserSession fbUserSession, C34153G9q c34153G9q, QuickPerformanceLogger quickPerformanceLogger, long j) {
        C24750yX.A0G(quickPerformanceLogger, 3);
        this.A03 = c34153G9q;
        this.A00 = fbUserSession;
        this.A01 = quickPerformanceLogger;
        this.A02 = j;
    }

    public static final void A00(GRW grw, Integer num) {
        String str;
        QuickPerformanceLogger quickPerformanceLogger = grw.A01;
        switch (num.intValue()) {
            case 0:
                str = "CONTENT_REQUEST_START";
                break;
            case 1:
                str = "CONTENT_REQUEST_END";
                break;
            case 2:
                str = "GQL_REQUEST_START";
                break;
            case 3:
                str = "GQL_REQUEST_END";
                break;
            case 4:
                str = "GQL_REQUEST_FAILED";
                break;
            default:
                str = "EXIT_FRX_SCREEN";
                break;
        }
        quickPerformanceLogger.markerPoint(320997463, str);
    }

    public static final void A01(GRW grw, short s) {
        grw.A01.markerEnd(320997463, s);
        C34153G9q c34153G9q = grw.A03;
        long j = grw.A02;
        Map map = c34153G9q.A01;
        synchronized (map) {
            map.remove(Long.valueOf(j));
        }
    }

    public static final boolean A02(GRW grw) {
        C34153G9q c34153G9q = grw.A03;
        long j = grw.A02;
        Map map = c34153G9q.A01;
        synchronized (map) {
            WeakReference weakReference = (WeakReference) map.get(Long.valueOf(j));
            if (weakReference == null) {
                return false;
            }
            return C24750yX.areEqual(weakReference.get(), grw);
        }
    }

    public void A03() {
        synchronized (this) {
            if (A02(this)) {
                A00(this, C0RG.A0Y);
                A01(this, (short) 3);
            }
        }
    }
}
