package p000X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Deprecated;

@Deprecated(message = "")
/* renamed from: X.6Yu */
/* loaded from: classes4.dex */
public final class C6Yu {
    public AbstractC44221ww A00;
    public final AbstractC882949k A01;

    public C6Yu(AbstractC882949k abstractC882949k) {
        this.A01 = abstractC882949k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x0033, code lost:
    
        if (0 != r7) goto L116;
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int A00() {
        boolean z;
        int iA01;
        Integer numValueOf;
        AbstractC44221ww abstractC44221ww;
        if (this.A00 == null) {
            throw AnonymousClass001.A0P("setOrientation call must be passed from the LayoutManager");
        }
        AbstractC882949k abstractC882949k = this.A01;
        int iA0V = abstractC882949k.A0V();
        int i = 0;
        RecyclerView recyclerView = abstractC882949k.A07;
        if (recyclerView != null) {
            z = recyclerView.A0U;
        }
        int iA06 = 0;
        if (z && (abstractC44221ww = this.A00) != null) {
            iA06 = abstractC44221ww.A06();
        }
        AbstractC44221ww abstractC44221ww2 = this.A00;
        if (z) {
            if (abstractC44221ww2 != null) {
                iA01 = abstractC44221ww2.A03();
                numValueOf = Integer.valueOf(iA01);
            }
            numValueOf = null;
        } else {
            if (abstractC44221ww2 != null) {
                iA01 = abstractC44221ww2.A01();
                numValueOf = Integer.valueOf(iA01);
            }
            numValueOf = null;
        }
        int i2 = -1;
        if (iA0V > 0) {
            i2 = 1;
            do {
                View viewA0g = abstractC882949k.A0g(i);
                if (viewA0g != null) {
                    AbstractC44221ww abstractC44221ww3 = this.A00;
                    Integer numValueOf2 = abstractC44221ww3 != null ? Integer.valueOf(abstractC44221ww3.A0B(viewA0g)) : null;
                    AbstractC44221ww abstractC44221ww4 = this.A00;
                    Integer numValueOf3 = abstractC44221ww4 != null ? Integer.valueOf(abstractC44221ww4.A08(viewA0g)) : null;
                    if (numValueOf != null && numValueOf2 != null && numValueOf3 != null && numValueOf2.intValue() < numValueOf.intValue() && numValueOf3.intValue() >= iA06) {
                        ViewGroup.LayoutParams layoutParams = viewA0g.getLayoutParams();
                        if (layoutParams != null) {
                            return ((C46R) layoutParams).A00.A03();
                        }
                        C24750yX.A0K(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                        throw C0RU.createAndThrow();
                    }
                }
                i += i2;
            } while (i != iA0V);
            return -1;
        }
    }
}
