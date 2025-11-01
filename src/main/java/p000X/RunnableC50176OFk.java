package p000X;

import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.OFk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50176OFk implements Runnable {
    public static final String __redex_internal_original_name = "MeasurementManagerUtil$registerAdClickSource$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ NMA A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ NFQ A03;
    public final /* synthetic */ C94204az A04;
    public final /* synthetic */ Long A05;

    public RunnableC50176OFk(NMA nma, FbUserSession fbUserSession, NFQ nfq, C94204az c94204az, Long l, long j) {
        this.A03 = nfq;
        this.A02 = fbUserSession;
        this.A01 = nma;
        this.A04 = c94204az;
        this.A00 = j;
        this.A05 = l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            NFQ nfq = this.A03;
            NMA nma = this.A01;
            C3LS c3ls = C3LS.A01;
            if (c3ls == null) {
                c3ls = new C3LS();
                C3LS.A01 = c3ls;
            }
            String strA01 = c3ls.A01(nma.A03());
            MotionEvent motionEvent = (MotionEvent) this.A04.A00.takeFirst();
            if (motionEvent == null || strA01 == null) {
                AbstractC93744aC.A0O(nfq.A03).flowEndFail(this.A00, "EVENT_FETCH_FAILED", null);
                return;
            }
            UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(nfq.A03);
            long j = this.A00;
            userFlowLoggerA0O.flowMarkPoint(j, "CLIENT_SIDE_REGISTER");
            NFQ.A00(motionEvent, nfq, this.A05, strA01, j);
        } catch (Exception e) {
            AbstractC93744aC.A0O(this.A03.A03).flowEndFail(this.A00, "CLICK_REGISTRATION_EXCEPTION", e.getMessage());
        }
    }
}
