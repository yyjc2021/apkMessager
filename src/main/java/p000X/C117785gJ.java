package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* renamed from: X.5gJ */
/* loaded from: classes4.dex */
public final class C117785gJ {
    public long A01;
    public Future A02;
    public final C273418w A06 = C273318u.A00(65552);
    public final C273418w A04 = AbstractC93734aB.A0d();
    public final Set A08 = C273318u.A08(C18N.A0D(), 334);
    public final C117795gK A07 = (C117795gK) C272118f.A01(99663);
    public final C273418w A05 = C273518x.A00(99662);
    public final C273418w A03 = C273318u.A00(99664);
    public final C48J A09 = (C48J) AbstractC272018e.A05(16442);
    public int A00 = -1;
    public volatile TriState A0B = TriState.UNSET;
    public final Callable A0A = new CallableC44824L7g(this, 3);

    public synchronized void A00(FbUserSession fbUserSession, int i) {
        C24750yX.A0G(fbUserSession, 0);
        this.A03.A00.get();
        long jNow = ((InterfaceC17960lN) this.A04.A00.get()).now();
        if (i != this.A00 || jNow - this.A01 >= LocationComponentOptions.STALE_STATE_DELAY_MS) {
            Future future = this.A02;
            if (future != null) {
                future.cancel(true);
            }
            this.A00 = i;
            this.A01 = jNow;
            this.A02 = this.A09.submit(this.A0A);
        }
    }
}
