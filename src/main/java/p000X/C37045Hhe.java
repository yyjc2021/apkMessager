package p000X;

import android.database.DataSetObserver;
import com.facebook.systrace.Systrace;
import com.instagram.common.p124ui.widget.reboundviewpager.ReboundViewPager;

/* renamed from: X.Hhe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37045Hhe extends DataSetObserver {
    public final /* synthetic */ ReboundViewPager A00;

    public C37045Hhe(ReboundViewPager reboundViewPager) {
        this.A00 = reboundViewPager;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        ReboundViewPager reboundViewPager = this.A00;
        if (Systrace.A0F(1L)) {
            AbstractC19600oL.A01("ReboundViewPagerDataSetObserver.onChanged");
        }
        try {
            ReboundViewPager.A0A(reboundViewPager, true, false);
            reboundViewPager.A08 = reboundViewPager.A06;
            if (Systrace.A0F(1L)) {
                AbstractC19600oL.A00();
            }
        } catch (Throwable th) {
            AbstractC36438HSt.A12();
            throw th;
        }
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        ReboundViewPager reboundViewPager = this.A00;
        if (Systrace.A0F(1L)) {
            AbstractC19600oL.A01("ReboundViewPagerDataSetObserver.onInvalidated");
        }
        try {
            ReboundViewPager.A0A(reboundViewPager, true, false);
            reboundViewPager.A08 = reboundViewPager.A06;
            if (Systrace.A0F(1L)) {
                AbstractC19600oL.A00();
            }
        } catch (Throwable th) {
            AbstractC36438HSt.A12();
            throw th;
        }
    }

    public C37045Hhe() {
    }
}
