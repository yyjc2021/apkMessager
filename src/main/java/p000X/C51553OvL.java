package p000X;

import android.graphics.PointF;
import android.view.View;

/* renamed from: X.OvL */
/* loaded from: classes10.dex */
public class C51553OvL extends AbstractC36968HgI {
    public AbstractC44221ww A00;
    public AbstractC44221ww A01;

    @Override // p000X.AbstractC36968HgI
    public C4O7 A02(AbstractC882949k abstractC882949k) {
        if (abstractC882949k instanceof InterfaceC90654Kx) {
            return new C51532Ouw(super.A00.getContext(), this, 0);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:88:0x003c A[PHI: r4 r6
      0x003c: PHI (r4v6 int) = (r4v1 int), (r4v7 int) binds: [B:84:0x0034, B:87:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x003c: PHI (r6v7 android.view.View) = (r6v1 android.view.View), (r6v8 android.view.View) binds: [B:84:0x0034, B:87:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC36968HgI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A06(AbstractC882949k abstractC882949k, int i, int i2) {
        AbstractC44221ww c2Sl;
        PointF pointFAHO;
        int iA0W = abstractC882949k.A0W();
        if (iA0W != 0) {
            if (abstractC882949k.A1o()) {
                c2Sl = this.A01;
                if (c2Sl == null || c2Sl.A02 != abstractC882949k) {
                    c2Sl = new C44231wx(abstractC882949k);
                    this.A01 = c2Sl;
                }
            } else if (abstractC882949k.A1n()) {
                c2Sl = this.A00;
                if (c2Sl == null || c2Sl.A02 != abstractC882949k) {
                    c2Sl = new C2Sl(abstractC882949k);
                    this.A00 = c2Sl;
                }
            }
            int iA0V = abstractC882949k.A0V();
            View view = null;
            View view2 = null;
            int i3 = Integer.MIN_VALUE;
            int i4 = Integer.MAX_VALUE;
            for (int i5 = 0; i5 < iA0V; i5++) {
                View viewA0g = abstractC882949k.A0g(i5);
                if (viewA0g != null) {
                    int iA06 = AbstractC50865Og0.A06(viewA0g, c2Sl);
                    if (iA06 <= 0) {
                        if (iA06 > i3) {
                            view2 = viewA0g;
                            i3 = iA06;
                        }
                        if (iA06 >= 0) {
                        }
                    } else if (iA06 < i4) {
                        view = viewA0g;
                        i4 = iA06;
                    }
                }
            }
            boolean z = true;
            if (!abstractC882949k.A1n() ? i2 <= 0 : i <= 0) {
                z = false;
            }
            if (z) {
                if (view != null) {
                    return AbstractC882949k.A04(view);
                }
                view = view2;
            } else if (view2 != null) {
                return AbstractC882949k.A04(view2);
            }
            if (view != null) {
                int iA04 = AbstractC882949k.A04(view);
                int iA0W2 = abstractC882949k.A0W();
                boolean z2 = false;
                if ((abstractC882949k instanceof InterfaceC90654Kx) && (pointFAHO = ((InterfaceC90654Kx) abstractC882949k).AHO(iA0W2 - 1)) != null && (pointFAHO.x < 0.0f || pointFAHO.y < 0.0f)) {
                    z2 = true;
                }
                int i6 = iA04 + (z2 == z ? -1 : 1);
                if (i6 < 0 || i6 >= iA0W) {
                    return -1;
                }
                return i6;
            }
        }
        return -1;
    }

    @Override // p000X.AbstractC36968HgI
    public View A07(AbstractC882949k abstractC882949k) {
        AbstractC44221ww c2Sl;
        if (abstractC882949k.A1o()) {
            c2Sl = this.A01;
            if (c2Sl == null || c2Sl.A02 != abstractC882949k) {
                c2Sl = new C44231wx(abstractC882949k);
                this.A01 = c2Sl;
            }
        } else {
            if (!abstractC882949k.A1n()) {
                return null;
            }
            c2Sl = this.A00;
            if (c2Sl == null || c2Sl.A02 != abstractC882949k) {
                c2Sl = new C2Sl(abstractC882949k);
                this.A00 = c2Sl;
            }
        }
        int iA0V = abstractC882949k.A0V();
        View view = null;
        if (iA0V == 0) {
            return null;
        }
        int iA06 = c2Sl.A06() + (c2Sl.A07() / 2);
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < iA0V; i2++) {
            View viewA0g = abstractC882949k.A0g(i2);
            int iA0D = AbstractC36435HSq.A0D(c2Sl.A0B(viewA0g) + (c2Sl.A09(viewA0g) / 2), iA06);
            if (iA0D < i) {
                view = viewA0g;
                i = iA0D;
            }
        }
        return view;
    }

    @Override // p000X.AbstractC36968HgI
    public int[] A08(View view, AbstractC882949k abstractC882949k) {
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        if (abstractC882949k.A1n()) {
            AbstractC44221ww c2Sl = this.A00;
            if (c2Sl == null || c2Sl.A02 != abstractC882949k) {
                c2Sl = new C2Sl(abstractC882949k);
                this.A00 = c2Sl;
            }
            iArrA1Z[0] = AbstractC50865Og0.A06(view, c2Sl);
        } else {
            iArrA1Z[0] = 0;
        }
        if (!abstractC882949k.A1o()) {
            iArrA1Z[1] = 0;
            return iArrA1Z;
        }
        AbstractC44221ww c44231wx = this.A01;
        if (c44231wx == null || c44231wx.A02 != abstractC882949k) {
            c44231wx = new C44231wx(abstractC882949k);
            this.A01 = c44231wx;
        }
        iArrA1Z[1] = AbstractC50865Og0.A06(view, c44231wx);
        return iArrA1Z;
    }
}
