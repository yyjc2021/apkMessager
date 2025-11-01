package p000X;

import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.Lock;

/* renamed from: X.O2p, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49888O2p implements C4ES {
    public C33511cA A00;
    public WeakReference A01;
    public boolean A02;

    @Override // p000X.C4ES
    public final void CPU(ConnectionResult connectionResult) {
        C49882O2j c49882O2j = (C49882O2j) this.A01.get();
        if (c49882O2j != null) {
            C1ZW.A09(C18O.A1W(Looper.myLooper(), c49882O2j.A05.A05.A03), "onReportServiceBinding must be called on the GoogleApiClient handler thread");
            Lock lock = c49882O2j.A0C;
            lock.lock();
            try {
                if (C49882O2j.A07(c49882O2j, 0)) {
                    if (connectionResult.A01 != 0) {
                        C49882O2j.A01(connectionResult, this.A00, c49882O2j, this.A02);
                    }
                    if (C49882O2j.A06(c49882O2j)) {
                        C49882O2j.A04(c49882O2j);
                    }
                }
            } finally {
                lock.unlock();
            }
        }
    }
}
