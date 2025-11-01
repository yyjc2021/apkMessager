package p000X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes9.dex */
public final class N3X {
    public Bundle A01;
    public final Map A02 = Collections.synchronizedMap(ECF.A0E(0));
    public int A00 = 0;

    /* JADX WARN: Removed duplicated region for block: B:41:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0006 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(int i, int i2, Intent intent) {
        ConnectionResult connectionResult;
        Iterator itA0u = C18O.A0u(this.A02);
        while (itA0u.hasNext()) {
            M8U m8u = (M8U) ((AbstractC48406N3h) itA0u.next());
            AtomicReference atomicReference = m8u.A01;
            C46813MRd c46813MRd = (C46813MRd) atomicReference.get();
            if (i != 1) {
                if (i == 2) {
                    GoogleApiAvailability googleApiAvailability = m8u.A00;
                    Activity activityAw4 = ((AbstractC48406N3h) m8u).A00.Aw4();
                    C1ZW.A02(activityAw4);
                    int iA00 = AbstractC44810L6p.A00(activityAw4, googleApiAvailability);
                    if (iA00 == 0) {
                        atomicReference.set(null);
                        m8u.A07();
                    } else if (c46813MRd != null && (c46813MRd.A01.A01 != 18 || iA00 != 18)) {
                        connectionResult = c46813MRd.A01;
                    }
                } else if (c46813MRd == null) {
                    connectionResult = c46813MRd.A01;
                }
            } else if (i2 == -1) {
                atomicReference.set(null);
                m8u.A07();
            } else if (i2 == 0) {
                if (c46813MRd != null) {
                    connectionResult = new ConnectionResult(null, c46813MRd.A01.toString(), 1, intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13);
                }
            } else if (c46813MRd == null) {
            }
            int i3 = c46813MRd.A00;
            atomicReference.set(null);
            m8u.A08(connectionResult, i3);
        }
    }

    public final void A01(Bundle bundle) {
        this.A00 = 1;
        this.A01 = bundle;
        Iterator itA12 = AnonymousClass001.A12(this.A02);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            ((AbstractC48406N3h) entryA13.getValue()).A05(bundle != null ? bundle.getBundle(AnonymousClass001.A0j(entryA13)) : null);
        }
    }

    public final void A02(Bundle bundle) {
        if (bundle != null) {
            Iterator itA12 = AnonymousClass001.A12(this.A02);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                Bundle bundleA0G = C18N.A0G();
                C46813MRd c46813MRd = (C46813MRd) ((M8U) ((AbstractC48406N3h) entryA13.getValue())).A01.get();
                if (c46813MRd != null) {
                    bundleA0G.putBoolean("resolving_error", true);
                    bundleA0G.putInt("failed_client_id", c46813MRd.A00);
                    ConnectionResult connectionResult = c46813MRd.A01;
                    bundleA0G.putInt("failed_status", connectionResult.A01);
                    bundleA0G.putParcelable("failed_resolution", connectionResult.A02);
                }
                bundle.putBundle(AnonymousClass001.A0j(entryA13), bundleA0G);
            }
        }
    }

    public final void A03(AbstractC48406N3h abstractC48406N3h, String str) {
        Map map = this.A02;
        if (map.containsKey(str)) {
            throw C18O.A0S("LifecycleCallback with tag ", str, " already added to this fragment.");
        }
        map.put(str, abstractC48406N3h);
        if (this.A00 > 0) {
            new HandlerC35011fB(Looper.getMainLooper()).post(new OEM(abstractC48406N3h, this, str));
        }
    }
}
