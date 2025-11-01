package p000X;

import com.facebook.rsys.cowatch.gen.CowatchPlayerApi;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class JXC {
    public int A00;
    public long A01;
    public C0M4 A02;
    public C0M4 A03;
    public C40676JNt A04;
    public Runnable A05;
    public ScheduledFuture A06;
    public boolean A07;

    public static final void A00(JXC jxc, int i, long j) {
        L6Q l6q;
        boolean zBbl;
        String str;
        if (jxc.A07) {
            jxc.A00 = i;
            jxc.A01 = C18P.A0E(jxc.A02);
            return;
        }
        C39156IhY c39156IhY = jxc.A04.A00;
        if (c39156IhY.isAttachedToWindow() && ((l6q = ((AbstractC36482HUz) c39156IhY).A08) != null || ((AbstractC36482HUz) c39156IhY).A09 != null)) {
            AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) c39156IhY).A09;
            if (anonymousClass899 == null || (str = ((AbstractC36482HUz) c39156IhY).A0A) == null) {
                if (l6q != null) {
                    zBbl = l6q.Bbl();
                }
                long j2 = i;
                ((CowatchPlayerApi) C273418w.A0D(c39156IhY.A02)).updateMediaPosition(j2, j2 - c39156IhY.A00);
            } else {
                zBbl = anonymousClass899.A0D(C39156IhY.A0C, str);
            }
            if (zBbl && j > 0) {
                i = C39156IhY.A00(c39156IhY);
            }
            long j22 = i;
            ((CowatchPlayerApi) C273418w.A0D(c39156IhY.A02)).updateMediaPosition(j22, j22 - c39156IhY.A00);
        }
        jxc.A07 = true;
        jxc.A06 = ((ScheduledExecutorService) jxc.A03.get()).schedule(jxc.A05, 1000L, TimeUnit.MILLISECONDS);
    }

    public final synchronized void A01() {
        this.A00 = -1;
        this.A01 = -1L;
        this.A07 = false;
        ScheduledFuture scheduledFuture = this.A06;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.A06 = null;
    }
}
