package p000X;

import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Adapter;
import com.facebook.systrace.Systrace;

/* loaded from: classes8.dex */
public final class KK4 implements L0B {
    public Adapter A00;

    @Override // p000X.L0B
    public void Cme(C37045Hhe c37045Hhe) {
        C24750yX.A0G(c37045Hhe, 0);
        this.A00.registerDataSetObserver(c37045Hhe);
    }

    @Override // p000X.L0B
    public void DH6(C37045Hhe c37045Hhe) {
        C24750yX.A0G(c37045Hhe, 0);
        this.A00.unregisterDataSetObserver(c37045Hhe);
    }

    @Override // android.widget.Adapter
    public CharSequence[] getAutofillOptions() {
        return this.A00.getAutofillOptions();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.A00.getCount();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.A00.getItem(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return this.A00.getItemId(i);
    }

    @Override // android.widget.Adapter
    public int getItemViewType(int i) {
        return this.A00.getItemViewType(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        C24750yX.A0G(viewGroup, 2);
        if (Systrace.A0F(1L)) {
            AbstractC19600oL.A01(AbstractC10760Rg.A0V("WrappedReboundBaseAdapter.getView(", i));
        }
        try {
            View view2 = this.A00.getView(i, view, viewGroup);
            AbstractC36438HSt.A12();
            C24750yX.A0C(view2);
            return view2;
        } catch (Throwable th) {
            AbstractC36438HSt.A12();
            throw th;
        }
    }

    @Override // android.widget.Adapter
    public int getViewTypeCount() {
        return this.A00.getViewTypeCount();
    }

    @Override // android.widget.Adapter
    public boolean hasStableIds() {
        return this.A00.hasStableIds();
    }

    @Override // android.widget.Adapter
    public boolean isEmpty() {
        return this.A00.isEmpty();
    }

    @Override // android.widget.Adapter
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        C24750yX.A0G(dataSetObserver, 0);
        this.A00.registerDataSetObserver(dataSetObserver);
    }

    @Override // android.widget.Adapter
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        C24750yX.A0G(dataSetObserver, 0);
        this.A00.unregisterDataSetObserver(dataSetObserver);
    }
}
