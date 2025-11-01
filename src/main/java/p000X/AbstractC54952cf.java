package p000X;

import android.view.View;

/* renamed from: X.2cf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC54952cf {
    public static int A00(View view, View view2, AbstractC44221ww abstractC44221ww, AbstractC882949k abstractC882949k, C43651vw c43651vw, boolean z) {
        if (abstractC882949k.A0V() == 0 || c43651vw.A00() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(AbstractC882949k.A04(view) - AbstractC882949k.A04(view2)) + 1;
        }
        return Math.min(abstractC44221ww.A07(), abstractC44221ww.A08(view2) - abstractC44221ww.A0B(view));
    }

    public static int A01(View view, View view2, AbstractC44221ww abstractC44221ww, AbstractC882949k abstractC882949k, C43651vw c43651vw, boolean z) {
        int iA00;
        if (abstractC882949k.A0V() == 0 || (iA00 = c43651vw.A00()) == 0 || view == null || view2 == null) {
            return 0;
        }
        return z ? (int) (((abstractC44221ww.A08(view2) - abstractC44221ww.A0B(view)) / (Math.abs(AbstractC882949k.A04(view) - AbstractC882949k.A04(view2)) + 1)) * c43651vw.A00()) : iA00;
    }

    public static int A02(View view, View view2, AbstractC44221ww abstractC44221ww, AbstractC882949k abstractC882949k, C43651vw c43651vw, boolean z, boolean z2) {
        int iMax = 0;
        if (abstractC882949k.A0V() != 0 && c43651vw.A00() != 0 && view != null && view2 != null) {
            iMax = z2 ? Math.max(0, (c43651vw.A00() - Math.max(AbstractC882949k.A04(view), AbstractC882949k.A04(view2))) - 1) : Math.max(0, Math.min(AbstractC882949k.A04(view), AbstractC882949k.A04(view2)));
            if (z) {
                return Math.round((iMax * (Math.abs(abstractC44221ww.A08(view2) - abstractC44221ww.A0B(view)) / (Math.abs(AbstractC882949k.A04(view) - AbstractC882949k.A04(view2)) + 1))) + (abstractC44221ww.A06() - abstractC44221ww.A0B(view)));
            }
        }
        return iMax;
    }
}
