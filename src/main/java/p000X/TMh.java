package p000X;

import android.content.Context;
import com.facebook.tigon.TigonErrorException;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.apache.http.HttpResponse;

/* loaded from: classes11.dex */
public final class TMh {
    public static final C0M4 A0A = C271818c.A00(132696);
    public final int A03;
    public final int A04;
    public final Context A05;
    public final SU4 A08;
    public final String A09;
    public final CopyOnWriteArrayList A02 = new CopyOnWriteArrayList();
    public ListenableFuture A00 = null;
    public int A01 = 0;
    public final C0M4 A06 = C271818c.A00(16414);
    public final C0M4 A07 = C271818c.A00(16427);

    public TMh(Context context, SU4 su4, String str, int i, int i2) {
        this.A09 = str;
        this.A04 = i;
        this.A08 = su4;
        this.A03 = i2;
        this.A05 = context;
    }

    public void A00() {
        ListenableFuture listenableFutureA08 = C1E6.A08(((C57412hj) A0A.get()).A00(this.A09), (ScheduledExecutorService) this.A07.get(), TimeUnit.SECONDS, this.A04);
        this.A00 = listenableFutureA08;
        this.A01++;
        C1E6.A0C(this.A06, new C4LW() { // from class: X.3V7
            @Override // p000X.C4LW
            public void onFailure(Throwable th) {
                Integer num;
                int iA00;
                TMh tMh = this.A00;
                if (th instanceof TimeoutException) {
                    num = C0RG.A01;
                } else {
                    Throwable cause = th;
                    while ((cause instanceof IOException) && !(cause instanceof TigonErrorException)) {
                        cause = cause.getCause();
                    }
                    if (cause != null) {
                        th = cause;
                    }
                    if (th instanceof TigonErrorException) {
                        String str = ((TigonErrorException) th).tigonError.analyticsDetail;
                        iA00 = 408;
                        if (!str.startsWith("ingress timeout") && (str.endsWith("SSL error") || str.endsWith("(Network is unreachable)") || (!str.contains("SSL connect timed out") && (str.contains("StreamUnacknowledged") || !str.contains("connect timed out"))))) {
                            iA00 = 0;
                        }
                        tMh.A01(iA00);
                    }
                    num = C0RG.A0Y;
                }
                iA00 = AbstractC57707Sth.A00(num);
                tMh.A01(iA00);
            }

            @Override // p000X.C4LW
            public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                HttpResponse httpResponse = (HttpResponse) obj;
                this.A00.A01((httpResponse == null || httpResponse.getStatusLine() == null) ? AbstractC57707Sth.A00(C0RG.A01) : httpResponse.getStatusLine().getStatusCode());
            }
        }, listenableFutureA08);
    }

    public void A01(int i) {
        AbstractC93744aC.A17(this.A05);
        if (i != AbstractC57707Sth.A00(C0RG.A00) && this.A01 < this.A03) {
            A00();
            return;
        }
        SU4 su4 = this.A08;
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            ((InterfaceC60106U8g) it.next()).Ccq(su4, i);
        }
    }
}
