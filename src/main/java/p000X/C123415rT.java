package p000X;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.5rT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C123415rT {
    public static C123415rT A08;
    public final C123425rU A07;
    public final Set A06 = new LinkedHashSet();
    public final ArrayList A02 = new ArrayList();
    public final Map A05 = new HashMap();
    public boolean A01 = false;
    public final List A04 = new ArrayList();
    public final List A03 = new ArrayList();
    public boolean A00 = false;

    public C123415rT(C123425rU c123425rU) {
        this.A07 = c123425rU;
    }

    public synchronized void A00(C123445rW c123445rW) {
        if (!c123445rW.A02) {
            throw AnonymousClass001.A0T(AnonymousClass001.A0Z(c123445rW, "Expected added GraphBinding to be active: ", AnonymousClass001.A0k()));
        }
        if (this.A01) {
            this.A03.add(c123445rW);
        } else {
            Set set = this.A06;
            set.add(c123445rW);
            ArrayList arrayList = c123445rW.A05;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                Object obj = arrayList.get(i);
                Map map = this.A05;
                C123545rg c123545rg = (C123545rg) map.get(obj);
                if (c123545rg != null) {
                    c123545rg.A00++;
                } else {
                    C123545rg c123545rg2 = new C123545rg();
                    c123545rg2.A00 = 1;
                    map.put(obj, c123545rg2);
                }
            }
            if (set.size() == 1) {
                C123425rU c123425rU = this.A07;
                if (c123425rU.A01 == null) {
                    throw AnonymousClass001.A0T("Must set a binding graph first.");
                }
                if (c123425rU.A03) {
                    throw AnonymousClass001.A0T("Tried to start but was already running.");
                }
                c123425rU.A03 = true;
                if (!c123425rU.A02) {
                    c123425rU.A05.A01(c123425rU.A04);
                    c123425rU.A02 = true;
                }
            }
            this.A00 = true;
        }
    }

    public synchronized void A01(C123445rW c123445rW) {
        if (this.A01) {
            this.A04.add(c123445rW);
        } else {
            Set set = this.A06;
            if (!set.remove(c123445rW)) {
                throw AnonymousClass001.A0T("Tried to unregister non-existent binding");
            }
            ArrayList arrayList = c123445rW.A05;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                Object obj = arrayList.get(i);
                Map map = this.A05;
                C123545rg c123545rg = (C123545rg) map.get(obj);
                int i2 = c123545rg.A00 - 1;
                c123545rg.A00 = i2;
                if (i2 == 0) {
                    map.remove(obj);
                }
            }
            if (set.isEmpty()) {
                C123425rU c123425rU = this.A07;
                if (!c123425rU.A03) {
                    throw AnonymousClass001.A0T("Tried to stop but wasn't running.");
                }
                c123425rU.A03 = false;
                C123435rV c123435rV = c123425rU.A05;
                C48Z c48z = c123425rU.A04;
                c48z.A02.set(null);
                Choreographer choreographer = c123435rV.A00;
                if (choreographer != null) {
                    Choreographer.FrameCallback choreographerFrameCallbackC56260RzC = c48z.A00;
                    if (choreographerFrameCallbackC56260RzC == null) {
                        choreographerFrameCallbackC56260RzC = new ChoreographerFrameCallbackC56260RzC(c48z, 1);
                        c48z.A00 = choreographerFrameCallbackC56260RzC;
                    }
                    choreographer.removeFrameCallback(choreographerFrameCallbackC56260RzC);
                } else {
                    Handler handler = c123435rV.A01;
                    Runnable s0o = c48z.A01;
                    if (s0o == null) {
                        s0o = new S0O(c48z);
                        c48z.A01 = s0o;
                    }
                    handler.removeCallbacks(s0o);
                }
                c123425rU.A02 = false;
                this.A02.clear();
                if (!this.A05.isEmpty()) {
                    throw AnonymousClass001.A0T("Failed to clean up all nodes");
                }
            }
            this.A00 = true;
        }
    }
}
