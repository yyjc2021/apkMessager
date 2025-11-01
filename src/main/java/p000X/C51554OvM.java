package p000X;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.OvM, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51554OvM extends AbstractC36968HgI {
    public AbstractC44221ww A00;
    public AbstractC44221ww A01;
    public AbstractC882949k A02;
    public AbstractC882949k A03;
    public RecyclerView A04;
    public final int A05;
    public final int A06;

    @NeverInline
    public C51554OvM(int i, int i2) {
        this.A05 = i;
        this.A06 = i2;
    }

    @Override // p000X.AbstractC36968HgI
    public C4O7 A02(AbstractC882949k abstractC882949k) {
        C24750yX.A0G(abstractC882949k, 0);
        if (!(abstractC882949k instanceof InterfaceC90654Kx)) {
            return null;
        }
        RecyclerView recyclerView = this.A04;
        if (recyclerView != null) {
            return new C51531Ouv(recyclerView.getContext(), recyclerView, this);
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.AbstractC36968HgI
    public void A04(RecyclerView recyclerView) {
        this.A04 = recyclerView;
        super.A04(recyclerView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC36968HgI
    public int A06(AbstractC882949k abstractC882949k, int i, int i2) {
        AbstractC44221ww c44231wx;
        int iA04;
        int i3;
        PointF pointFAHO;
        int iA0W = abstractC882949k != 0 ? abstractC882949k.A0W() : 0;
        if (iA0W != 0 && abstractC882949k != 0) {
            boolean zA1n = abstractC882949k.A1n();
            if (zA1n) {
                c44231wx = this.A00;
                if (c44231wx == null || this.A02 != abstractC882949k) {
                    c44231wx = new C2Sl(abstractC882949k);
                    this.A00 = c44231wx;
                    this.A02 = abstractC882949k;
                }
            } else {
                c44231wx = this.A01;
                if (c44231wx == null || this.A03 != abstractC882949k) {
                    c44231wx = new C44231wx(abstractC882949k);
                    this.A01 = c44231wx;
                    this.A03 = abstractC882949k;
                }
            }
            int iA0V = abstractC882949k.A0V();
            View view = null;
            if (iA0V != 0) {
                int iA06 = c44231wx.A06();
                int i4 = Integer.MAX_VALUE;
                for (int i5 = 0; i5 < iA0V; i5++) {
                    View viewA0g = abstractC882949k.A0g(i5);
                    int iA0B = c44231wx.A0B(viewA0g);
                    int iAbs = (int) Math.abs(iA0B - iA06);
                    if (iA0B < iA06 && iAbs < i4) {
                        view = viewA0g;
                        i4 = iAbs;
                    }
                }
                if (view != null && (iA04 = AbstractC882949k.A04(view)) != -1) {
                    boolean z = !zA1n ? i2 <= 0 : i <= 0;
                    boolean z2 = (abstractC882949k instanceof InterfaceC90654Kx) && (pointFAHO = ((InterfaceC90654Kx) abstractC882949k).AHO(iA0W + (-1))) != null && (pointFAHO.x < 0.0f || pointFAHO.y < 0.0f);
                    if (z) {
                        if (abstractC882949k instanceof GridLayoutManager) {
                            int i6 = ((GridLayoutManager) abstractC882949k).A02;
                            i3 = z2 ? (iA04 - i6) / this.A05 : (iA04 + i6) * this.A05;
                        } else {
                            int i7 = this.A05;
                            i3 = iA04 + i7;
                            if (z2) {
                                i3 = iA04 - i7;
                            }
                        }
                        iA04 = i3;
                    }
                    int i8 = iA04 >= 0 ? iA04 : 0;
                    return i8 >= iA0W ? iA0W - 1 : i8;
                }
            }
        }
        return -1;
    }

    @Override // p000X.AbstractC36968HgI
    public View A07(AbstractC882949k abstractC882949k) {
        AbstractC44221ww c2Sl;
        C24750yX.A0G(abstractC882949k, 0);
        if (abstractC882949k.A1o()) {
            c2Sl = this.A01;
            if (c2Sl == null || this.A03 != abstractC882949k) {
                c2Sl = new C44231wx(abstractC882949k);
                this.A01 = c2Sl;
                this.A03 = abstractC882949k;
            }
        } else {
            if (!abstractC882949k.A1n()) {
                return null;
            }
            c2Sl = this.A00;
            if (c2Sl == null || this.A02 != abstractC882949k) {
                c2Sl = new C2Sl(abstractC882949k);
                this.A00 = c2Sl;
                this.A02 = abstractC882949k;
            }
        }
        int iA0V = abstractC882949k.A0V();
        View view = null;
        if (iA0V == 0) {
            return null;
        }
        int iA06 = c2Sl.A06();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < iA0V; i2++) {
            View viewA0g = abstractC882949k.A0g(i2);
            int iA0D = AbstractC36435HSq.A0D(c2Sl.A0B(viewA0g), iA06);
            if (iA0D < i) {
                view = viewA0g;
                i = iA0D;
            }
        }
        return view;
    }

    @Override // p000X.AbstractC36968HgI
    public int[] A08(View view, AbstractC882949k abstractC882949k) {
        boolean zA0Q = C24750yX.A0Q(0, abstractC882949k, view);
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        if (abstractC882949k.A1n()) {
            AbstractC44221ww c2Sl = this.A00;
            if (c2Sl == null || this.A02 != abstractC882949k) {
                c2Sl = new C2Sl(abstractC882949k);
                this.A00 = c2Sl;
                this.A02 = abstractC882949k;
            }
            iArrA1Z[0] = (c2Sl.A0B(view) - c2Sl.A06()) - this.A06;
        } else {
            iArrA1Z[0] = 0;
        }
        if (!abstractC882949k.A1o()) {
            iArrA1Z[zA0Q ? 1 : 0] = 0;
            return iArrA1Z;
        }
        AbstractC44221ww c44231wx = this.A01;
        if (c44231wx == null || this.A03 != abstractC882949k) {
            c44231wx = new C44231wx(abstractC882949k);
            this.A01 = c44231wx;
            this.A03 = abstractC882949k;
        }
        iArrA1Z[zA0Q ? 1 : 0] = (c44231wx.A0B(view) - c44231wx.A06()) - this.A06;
        return iArrA1Z;
    }
}
