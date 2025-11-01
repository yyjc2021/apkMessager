package p000X;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class SkX {
    public SparseArray A00;
    public C0Js A01;
    public C12I A02;
    public AtomicInteger A03;

    public ArrayList A00() {
        ArrayList arrayListA0u;
        SparseArray sparseArray = this.A00;
        synchronized (sparseArray) {
            arrayListA0u = AnonymousClass001.A0u(sparseArray.size());
            for (int i = 0; i < sparseArray.size(); i++) {
                C59153TjH c59153TjH = (C59153TjH) sparseArray.valueAt(i);
                long jNow = this.A01.now();
                long j = c59153TjH.A03;
                boolean z = false;
                if (j >= 0 && c59153TjH.A02 + j < jNow) {
                    z = true;
                }
                if (!z) {
                    arrayListA0u.add(c59153TjH);
                }
            }
        }
        return arrayListA0u;
    }

    public void A01(int i) {
        C59153TjH c59153TjH;
        SparseArray sparseArray = this.A00;
        synchronized (sparseArray) {
            c59153TjH = (C59153TjH) sparseArray.get(i);
            if (c59153TjH != null) {
                sparseArray.remove(i);
            }
        }
        if (c59153TjH == null || c59153TjH.A0B == null) {
            return;
        }
        c59153TjH.A0B.cancel(false);
        c59153TjH.A0B = null;
    }
}
