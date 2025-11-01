package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.http.HttpResponse;

/* renamed from: X.5F3, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5F3 implements C4LW {
    public final int A00;
    public final long A01;
    public final AtomicBoolean A02 = new AtomicBoolean(false);
    public final AtomicInteger A03 = new AtomicInteger(0);
    public final boolean A04;
    public final FbUserSession A05;
    public final /* synthetic */ C57482hq A06;
    public final /* synthetic */ C57482hq A07;

    public C5F3(FbUserSession fbUserSession, C57482hq c57482hq, int i, long j, boolean z) {
        this.A07 = c57482hq;
        this.A06 = c57482hq;
        this.A04 = z;
        this.A05 = fbUserSession;
        this.A00 = i;
        this.A01 = j;
    }

    private void A00(int i, final long j) {
        int i2;
        boolean z = this.A04;
        final C57482hq c57482hq = this.A06;
        synchronized (c57482hq.A0I) {
            if (!z) {
                if (!c57482hq.A08) {
                    c57482hq.A03 = i;
                    if (i == 200) {
                        i2 = -1;
                    } else {
                        i2 = c57482hq.A00;
                        if (i2 >= 0) {
                        }
                    }
                    C57482hq.A02(c57482hq, i2, i, j);
                }
                return;
            }
            if (!c57482hq.A08) {
                c57482hq.A00 = i;
                int i3 = c57482hq.A03;
                if (i3 >= 0) {
                    C57482hq.A02(c57482hq, i, i3, j);
                } else {
                    AbstractC93764aE.A0i();
                    long jA0B = C18N.A0B(C1CO.A08(), 36592751997355071L);
                    if (jA0B > 0) {
                        c57482hq.A0P.schedule(new Runnable() { // from class: X.3Ye
                            public static final String __redex_internal_original_name = "ZeroTimeoutDetectionController$$ExternalSyntheticLambda0";

                            @Override // java.lang.Runnable
                            public final void run() {
                                C57482hq c57482hq2 = c57482hq;
                                long j2 = j;
                                synchronized (c57482hq2.A0I) {
                                    if (c57482hq2.A03 < 0) {
                                        c57482hq2.A03 = 400;
                                        C57482hq.A02(c57482hq2, c57482hq2.A00, 400, j2);
                                    }
                                }
                            }
                        }, jA0B, TimeUnit.SECONDS);
                    }
                }
            }
        }
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        if (this.A02.get()) {
            return;
        }
        boolean z = this.A04;
        C57482hq c57482hq = this.A06;
        AnonymousClass001.A1J(z ? c57482hq.A0J : c57482hq.A0K, 400);
        if (this.A03.incrementAndGet() >= this.A00) {
            A00(400, this.A01);
            return;
        }
        C57482hq c57482hq2 = this.A07;
        if (z) {
            C57482hq.A03(c57482hq2, this.A01);
        } else {
            C57482hq.A01(c57482hq2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004a A[Catch: all -> 0x0050, TryCatch #0 {, blocks: (B:10:0x0026, B:12:0x002c, B:14:0x0036, B:16:0x003c, B:17:0x003e, B:20:0x004e, B:18:0x0047, B:19:0x004a), top: B:25:0x0026 }] */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        int statusCode;
        HttpResponse httpResponse = (HttpResponse) obj;
        if (this.A02.get()) {
            ((C5F2) this.A07.A0D.get()).A02(this.A01, "zbd_cancelled");
            return;
        }
        synchronized (this.A07.A0I) {
            if (httpResponse != null) {
                if (httpResponse.getStatusLine() == null || (statusCode = httpResponse.getStatusLine().getStatusCode()) >= 400) {
                    onFailure(null);
                } else {
                    boolean z = this.A04;
                    C57482hq c57482hq = this.A06;
                    AnonymousClass001.A1J(z ? c57482hq.A0J : c57482hq.A0K, statusCode);
                    A00(statusCode, this.A01);
                }
            }
        }
    }
}
