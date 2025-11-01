package p000X;

import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.facebook.systrace.Systrace;
import com.instagram.common.p124ui.widget.reboundviewpager.ReboundViewPager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.HmP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC37284HmP extends BaseAdapter implements L0B {
    public final CopyOnWriteArrayList A00 = new CopyOnWriteArrayList();

    public void A01() {
        super.notifyDataSetChanged();
        Iterator it = this.A00.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            ReboundViewPager reboundViewPager = ((C37045Hhe) it.next()).A00;
            if (Systrace.A0F(1L)) {
                AbstractC19600oL.A01("ReboundViewPagerDataSetObserver.onItemsAddedOrRemoved");
            }
            try {
                ReboundViewPager.A0A(reboundViewPager, false, false);
                int i = reboundViewPager.A06;
                if (i < reboundViewPager.A08) {
                    reboundViewPager.A08 = i;
                }
            } finally {
                AbstractC36438HSt.A12();
            }
        }
    }

    @Override // p000X.L0B
    public void Cme(C37045Hhe c37045Hhe) {
        C24750yX.A0G(c37045Hhe, 0);
        this.A00.addIfAbsent(c37045Hhe);
    }

    @Override // p000X.L0B
    public void DH6(C37045Hhe c37045Hhe) {
        C24750yX.A0G(c37045Hhe, 0);
        this.A00.remove(c37045Hhe);
    }

    @Override // android.widget.Adapter
    public abstract View getView(int i, View view, ViewGroup viewGroup);

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        Iterator it = this.A00.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            ((DataSetObserver) it.next()).onChanged();
        }
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        Iterator it = this.A00.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            ((DataSetObserver) it.next()).onInvalidated();
        }
    }
}
