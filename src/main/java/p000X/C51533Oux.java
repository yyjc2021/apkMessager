package p000X;

import android.view.View;

/* renamed from: X.Oux */
/* loaded from: classes10.dex */
public final class C51533Oux extends C51555OvN {
    public final int A00;

    public C51533Oux(int i) {
        this.A00 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int A00(AbstractC44221ww abstractC44221ww, AbstractC882949k abstractC882949k, C51533Oux c51533Oux, int i, int i2) {
        float f;
        int iA04;
        int[] iArrA05 = c51533Oux.A05(i, i2);
        int iA0V = abstractC882949k.A0V();
        if (iA0V != 0) {
            View view = null;
            View view2 = null;
            int i3 = Integer.MAX_VALUE;
            int i4 = Integer.MIN_VALUE;
            for (int i5 = 0; i5 < iA0V; i5++) {
                View viewA0g = abstractC882949k.A0g(i5);
                if (viewA0g != null && (iA04 = AbstractC882949k.A04(viewA0g)) != -1) {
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
                int iMax = ((int) Math.max(abstractC44221ww.A08(view), abstractC44221ww.A08(view2))) - ((int) Math.min(abstractC44221ww.A0B(view), abstractC44221ww.A0B(view2)));
                if (iMax != 0) {
                    f = (iMax * 1.0f) / ((i4 - i3) + 1);
                }
            }
        }
        if (f <= 0.0f) {
            return 0;
        }
        int i6 = iArrA05[0];
        double dAbs = Math.abs(i6);
        int i7 = iArrA05[1];
        if (dAbs > Math.abs(i7)) {
            i7 = i6;
        }
        return AbstractC50863Ofy.A03(i7, f);
    }
}
