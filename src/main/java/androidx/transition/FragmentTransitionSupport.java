package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import p000X.AbstractC36435HSq;
import p000X.AbstractC59561TsQ;
import p000X.C0TX;
import p000X.C0TY;
import p000X.C0XI;
import p000X.C56343S1r;
import p000X.C56458S8j;
import p000X.C56459S8k;
import p000X.C56460S8l;
import p000X.C58774TcS;
import p000X.C58775TcT;
import p000X.InterfaceC60143UAl;
import p000X.S8u;

/* loaded from: classes11.dex */
public class FragmentTransitionSupport extends C0XI {
    @Override // p000X.C0XI
    public Object A03(ViewGroup viewGroup, Object obj) {
        return C56343S1r.A01(viewGroup, (AbstractC59561TsQ) obj);
    }

    @Override // p000X.C0XI
    public void A04(C0TY c0ty, Object obj, final Runnable runnable, final Runnable runnable2) {
        final AbstractC59561TsQ abstractC59561TsQ = (AbstractC59561TsQ) obj;
        c0ty.A01(new C0TX() { // from class: X.TcD
            @Override // p000X.C0TX
            public final void onCancel() {
                Runnable runnable3 = runnable;
                AbstractC59561TsQ abstractC59561TsQ2 = abstractC59561TsQ;
                Runnable runnable4 = runnable2;
                if (runnable3 != null) {
                    runnable3.run();
                } else {
                    abstractC59561TsQ2.A0H();
                    runnable4.run();
                }
            }
        });
        abstractC59561TsQ.A0c(new C58774TcS(this, runnable2));
    }

    @Override // p000X.C0XI
    public void A05(Object obj) {
        ((InterfaceC60143UAl) obj).A8L();
    }

    @Override // p000X.C0XI
    public void A06(Object obj, float f) {
        InterfaceC60143UAl interfaceC60143UAl = (InterfaceC60143UAl) obj;
        if (interfaceC60143UAl.BaO()) {
            long durationMillis = interfaceC60143UAl.getDurationMillis();
            long j = (long) (f * durationMillis);
            if (j == 0) {
                j = 1;
            }
            if (j == durationMillis) {
                j = durationMillis - 1;
            }
            interfaceC60143UAl.Cxz(j);
        }
    }

    @Override // p000X.C0XI
    public void A07(Runnable runnable, Object obj) {
        ((InterfaceC60143UAl) obj).A8M(runnable);
    }

    @Override // p000X.C0XI
    public Object A08(Object obj) {
        if (obj != null) {
            return ((AbstractC59561TsQ) obj).clone();
        }
        return null;
    }

    @Override // p000X.C0XI
    public Object A09(Object obj) {
        if (obj == null) {
            return null;
        }
        C56460S8l c56460S8l = new C56460S8l();
        c56460S8l.A0o((AbstractC59561TsQ) obj);
        return c56460S8l;
    }

    @Override // p000X.C0XI
    public Object A0A(Object obj, Object obj2) {
        C56460S8l c56460S8l = new C56460S8l();
        if (obj != null) {
            c56460S8l.A0o((AbstractC59561TsQ) obj);
        }
        c56460S8l.A0o((AbstractC59561TsQ) obj2);
        return c56460S8l;
    }

    @Override // p000X.C0XI
    public Object A0B(Object obj, Object obj2, Object obj3) {
        AbstractC59561TsQ abstractC59561TsQ = (AbstractC59561TsQ) obj;
        AbstractC59561TsQ abstractC59561TsQ2 = (AbstractC59561TsQ) obj2;
        AbstractC59561TsQ abstractC59561TsQ3 = (AbstractC59561TsQ) obj3;
        if (abstractC59561TsQ == null) {
            abstractC59561TsQ = null;
            if (abstractC59561TsQ2 != null) {
                abstractC59561TsQ = abstractC59561TsQ2;
            }
        } else if (abstractC59561TsQ2 != null) {
            C56460S8l c56460S8l = new C56460S8l();
            c56460S8l.A0o(abstractC59561TsQ);
            abstractC59561TsQ = c56460S8l;
            c56460S8l.A0o(abstractC59561TsQ2);
            c56460S8l.A03 = false;
        }
        if (abstractC59561TsQ3 == null) {
            return abstractC59561TsQ;
        }
        C56460S8l c56460S8l2 = new C56460S8l();
        if (abstractC59561TsQ != null) {
            c56460S8l2.A0o(abstractC59561TsQ);
        }
        c56460S8l2.A0o(abstractC59561TsQ3);
        return c56460S8l2;
    }

    @Override // p000X.C0XI
    public void A0C(Rect rect, Object obj) {
        ((AbstractC59561TsQ) obj).A0b(new C56459S8k(rect, this));
    }

    @Override // p000X.C0XI
    public void A0D(View view, Object obj) {
        ((AbstractC59561TsQ) obj).A0S(view);
    }

    @Override // p000X.C0XI
    public void A0E(View view, Object obj) {
        if (view != null) {
            Rect rectA0Y = AbstractC36435HSq.A0Y();
            C0XI.A00(view, rectA0Y);
            ((AbstractC59561TsQ) obj).A0b(new C56458S8j(rectA0Y, this));
        }
    }

    @Override // p000X.C0XI
    public void A0F(View view, Object obj, ArrayList arrayList) {
        ((AbstractC59561TsQ) obj).A0c(new C58775TcT(view, this, arrayList));
    }

    @Override // p000X.C0XI
    public void A0G(View view, Object obj, ArrayList arrayList) {
        AbstractC59561TsQ abstractC59561TsQ = (AbstractC59561TsQ) obj;
        ArrayList arrayList2 = abstractC59561TsQ.A0K;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C0XI.A01((View) arrayList.get(i), arrayList2);
        }
        arrayList2.add(view);
        arrayList.add(view);
        A0K(abstractC59561TsQ, arrayList);
    }

    @Override // p000X.C0XI
    public void A0H(ViewGroup viewGroup, Object obj) {
        C56343S1r.A03(viewGroup, (AbstractC59561TsQ) obj);
    }

    @Override // p000X.C0XI
    public void A0I(C0TY c0ty, Object obj, Runnable runnable) {
        A04(c0ty, obj, null, runnable);
    }

    @Override // p000X.C0XI
    public void A0J(Object obj, Object obj2, Object obj3, ArrayList arrayList, ArrayList arrayList2) {
        ((AbstractC59561TsQ) obj).A0c(new S8u(this, obj2, obj3, arrayList, arrayList2));
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0027  */
    @Override // p000X.C0XI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0K(Object obj, ArrayList arrayList) {
        Object obj2;
        AbstractC59561TsQ abstractC59561TsQ = (AbstractC59561TsQ) obj;
        if (abstractC59561TsQ != null) {
            int i = 0;
            if (abstractC59561TsQ instanceof C56460S8l) {
                C56460S8l c56460S8l = (C56460S8l) abstractC59561TsQ;
                int size = c56460S8l.A02.size();
                while (i < size) {
                    if (i >= 0) {
                        ArrayList arrayList2 = c56460S8l.A02;
                        obj2 = i < arrayList2.size() ? arrayList2.get(i) : null;
                    }
                    A0K(obj2, arrayList);
                    i++;
                }
                return;
            }
            ArrayList arrayList3 = abstractC59561TsQ.A0J;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                ArrayList arrayList4 = abstractC59561TsQ.A0K;
                if (arrayList4 == null || arrayList4.isEmpty()) {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        abstractC59561TsQ.A0S((View) arrayList.get(i));
                        i++;
                    }
                }
            }
        }
    }

    @Override // p000X.C0XI
    public void A0L(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        AbstractC59561TsQ abstractC59561TsQ = (AbstractC59561TsQ) obj;
        if (abstractC59561TsQ != null) {
            ArrayList arrayList3 = abstractC59561TsQ.A0K;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            A0P(abstractC59561TsQ, arrayList, arrayList2);
        }
    }

    @Override // p000X.C0XI
    public boolean A0M() {
        return true;
    }

    @Override // p000X.C0XI
    public boolean A0N(Object obj) {
        return obj instanceof AbstractC59561TsQ;
    }

    @Override // p000X.C0XI
    public boolean A0O(Object obj) {
        return ((AbstractC59561TsQ) obj).A0j();
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0P(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        Object obj2;
        AbstractC59561TsQ abstractC59561TsQ = (AbstractC59561TsQ) obj;
        int i = 0;
        if (abstractC59561TsQ instanceof C56460S8l) {
            C56460S8l c56460S8l = (C56460S8l) abstractC59561TsQ;
            int size = c56460S8l.A02.size();
            while (i < size) {
                if (i >= 0) {
                    ArrayList arrayList3 = c56460S8l.A02;
                    obj2 = i < arrayList3.size() ? arrayList3.get(i) : null;
                }
                A0P(obj2, arrayList, arrayList2);
                i++;
            }
            return;
        }
        ArrayList arrayList4 = abstractC59561TsQ.A0J;
        if (arrayList4 != null && !arrayList4.isEmpty()) {
            return;
        }
        ArrayList arrayList5 = abstractC59561TsQ.A0K;
        if (arrayList5.size() != arrayList.size() || !arrayList5.containsAll(arrayList)) {
            return;
        }
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            while (i < size2) {
                abstractC59561TsQ.A0S((View) arrayList2.get(i));
                i++;
            }
        }
        int size3 = arrayList.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                return;
            } else {
                abstractC59561TsQ.A0U((View) arrayList.get(size3));
            }
        }
    }
}
