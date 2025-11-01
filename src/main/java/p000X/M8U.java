package p000X;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class M8U extends AbstractC48406N3h implements DialogInterface.OnCancelListener {
    public final GoogleApiAvailability A00;
    public final AtomicReference A01;
    public final Handler A02;
    public volatile boolean A03;

    public M8U(GoogleApiAvailability googleApiAvailability, OYH oyh) {
        super.A00 = oyh;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = new AtomicReference(null);
        this.A02 = new HandlerC33701cV(Looper.getMainLooper());
        this.A00 = googleApiAvailability;
    }

    @Override // p000X.AbstractC48406N3h
    public void A03() {
        this.A03 = true;
    }

    @Override // p000X.AbstractC48406N3h
    public void A04() {
        this.A03 = false;
    }

    public void A07() {
        C46490M8e c46490M8e = (C46490M8e) this;
        for (int i = 0; i < c46490M8e.A00.size(); i++) {
            O2H o2hA00 = C46490M8e.A00(c46490M8e, i);
            if (o2hA00 != null) {
                o2hA00.A01.A07();
            }
        }
    }

    public void A08(ConnectionResult connectionResult, int i) {
        C46490M8e c46490M8e = (C46490M8e) this;
        Log.w("AutoManageHelper", "Unresolved error while connecting client. Stopping auto-manage.");
        if (i < 0) {
            Log.wtf("AutoManageHelper", "AutoManageLifecycleHelper received onErrorResolutionFailed callback but no failing client ID is set", new Exception());
            return;
        }
        SparseArray sparseArray = c46490M8e.A00;
        O2H o2h = (O2H) sparseArray.get(i);
        if (o2h != null) {
            O2H o2h2 = (O2H) sparseArray.get(i);
            sparseArray.remove(i);
            if (o2h2 != null) {
                L7H l7h = o2h2.A01;
                l7h.A0A(o2h2);
                l7h.A08();
            }
            o2h.A00.Bxa(connectionResult);
        }
    }

    public final void A09(ConnectionResult connectionResult, int i) {
        AtomicReference atomicReference;
        C46813MRd c46813MRd = new C46813MRd();
        C1ZW.A02(connectionResult);
        c46813MRd.A01 = connectionResult;
        c46813MRd.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        do {
            atomicReference = this.A01;
            if (C1GT.A00(atomicReference, null, c46813MRd)) {
                this.A02.post(new OCZ(c46813MRd, this));
                return;
            }
        } while (atomicReference.get() == null);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        ConnectionResult connectionResult = new ConnectionResult(13, null);
        AtomicReference atomicReference = this.A01;
        C46813MRd c46813MRd = (C46813MRd) atomicReference.get();
        int i = c46813MRd == null ? -1 : c46813MRd.A00;
        atomicReference.set(null);
        A08(connectionResult, i);
    }
}
