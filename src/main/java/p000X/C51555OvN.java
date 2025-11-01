package p000X;

import android.graphics.PointF;
import android.view.View;

/* renamed from: X.OvN, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public class C51555OvN extends AbstractC36968HgI {
    public AbstractC44221ww A00;
    public AbstractC44221ww A01;

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int A01(AbstractC44221ww abstractC44221ww, AbstractC882949k abstractC882949k, int i, int i2) {
        float f;
        int[] iArrA05 = A05(i, i2);
        int iA0V = abstractC882949k.A0V();
        if (iA0V != 0) {
            View view = null;
            View view2 = null;
            int i3 = Integer.MAX_VALUE;
            int i4 = Integer.MIN_VALUE;
            for (int i5 = 0; i5 < iA0V; i5++) {
                View viewA0g = abstractC882949k.A0g(i5);
                int iA04 = AbstractC882949k.A04(viewA0g);
                if (iA04 != -1) {
                    if (iA04 < i3) {
                        view = viewA0g;
                        i3 = iA04;
                    }
                    if (iA04 > i4) {
                        view2 = viewA0g;
                        i4 = iA04;
                    }
                }
            }
            if (view == null || view2 == null) {
                f = 1.0f;
            } else {
                int iMax = Math.max(abstractC44221ww.A08(view), abstractC44221ww.A08(view2)) - Math.min(abstractC44221ww.A0B(view), abstractC44221ww.A0B(view2));
                if (iMax != 0) {
                    f = (iMax * 1.0f) / ((i4 - i3) + 1);
                }
            }
        }
        if (f <= 0.0f) {
            return 0;
        }
        int i6 = iArrA05[0];
        int iAbs = Math.abs(i6);
        int i7 = iArrA05[1];
        if (iAbs > Math.abs(i7)) {
            i7 = i6;
        }
        return AbstractC50863Ofy.A03(i7, f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006d  */
    @Override // p000X.AbstractC36968HgI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A06(AbstractC882949k abstractC882949k, int i, int i2) {
        int i3;
        int iA0W;
        View viewA07;
        int iA04;
        int i4;
        PointF pointFAHO;
        int i5;
        int iA01;
        int iA012;
        int i6;
        View viewA072;
        PointF pointFAHO2;
        if (this instanceof C51533Oux) {
            C51533Oux c51533Oux = (C51533Oux) this;
            iA012 = 0;
            C24750yX.A0G(abstractC882949k, 0);
            i3 = -1;
            if ((abstractC882949k instanceof InterfaceC90654Kx) && (iA0W = abstractC882949k.A0W()) != 0 && (viewA072 = c51533Oux.A07(abstractC882949k)) != null && (iA04 = AbstractC882949k.A04(viewA072)) != -1 && (pointFAHO2 = ((InterfaceC90654Kx) abstractC882949k).AHO(iA0W - 1)) != null) {
                i5 = 0;
                if (abstractC882949k.A1n()) {
                    iA01 = C51533Oux.A00(new C2Sl(abstractC882949k), abstractC882949k, c51533Oux, i, 0);
                    int i7 = c51533Oux.A00;
                    if (iA01 > i7) {
                        iA01 = i7;
                    }
                    int i8 = -i7;
                    if (iA01 < i8) {
                        iA01 = i8;
                    }
                    if (pointFAHO2.x < 0.0f) {
                        iA01 = -iA01;
                    }
                } else {
                    iA01 = 0;
                }
                if (abstractC882949k.A1o()) {
                    iA012 = C51533Oux.A00(new C44231wx(abstractC882949k), abstractC882949k, c51533Oux, 0, i2);
                    i6 = (pointFAHO2.y > 0.0f ? 1 : (pointFAHO2.y == 0.0f ? 0 : -1));
                    if (i6 < 0) {
                        iA012 = -iA012;
                    }
                }
                if (abstractC882949k.A1o()) {
                    iA01 = iA012;
                }
                if (iA01 != 0) {
                    int i9 = iA04 + iA01;
                    if (i9 >= 0) {
                        i5 = i9;
                    }
                    return i5 >= iA0W ? i4 : i5;
                }
            }
        } else {
            i3 = -1;
            if ((abstractC882949k instanceof InterfaceC90654Kx) && (iA0W = abstractC882949k.A0W()) != 0 && (viewA07 = A07(abstractC882949k)) != null && (iA04 = AbstractC882949k.A04(viewA07)) != -1 && (pointFAHO = ((InterfaceC90654Kx) abstractC882949k).AHO(iA0W - 1)) != null) {
                i5 = 0;
                if (abstractC882949k.A1n()) {
                    AbstractC44221ww c2Sl = this.A00;
                    if (c2Sl == null || c2Sl.A02 != abstractC882949k) {
                        c2Sl = new C2Sl(abstractC882949k);
                        this.A00 = c2Sl;
                    }
                    iA01 = A01(c2Sl, abstractC882949k, i, 0);
                    if (pointFAHO.x < 0.0f) {
                        iA01 = -iA01;
                    }
                } else {
                    iA01 = 0;
                }
                if (abstractC882949k.A1o()) {
                    AbstractC44221ww c44231wx = this.A01;
                    if (c44231wx == null || c44231wx.A02 != abstractC882949k) {
                        c44231wx = new C44231wx(abstractC882949k);
                        this.A01 = c44231wx;
                    }
                    iA012 = A01(c44231wx, abstractC882949k, 0, i2);
                    i6 = (pointFAHO.y > 0.0f ? 1 : (pointFAHO.y == 0.0f ? 0 : -1));
                    if (i6 < 0) {
                    }
                    if (abstractC882949k.A1o()) {
                    }
                    if (iA01 != 0) {
                    }
                } else {
                    iA012 = 0;
                    if (abstractC882949k.A1o()) {
                    }
                    if (iA01 != 0) {
                    }
                }
            }
        }
        return i3;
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
