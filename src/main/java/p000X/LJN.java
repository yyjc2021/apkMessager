package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.facebook.bugreporter.activity.categorylist.CategoryInfo;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LJN extends BaseAdapter {
    public ImmutableList A00;
    public final Context A01 = (Context) AbstractC272018e.A07(FbInjector.A00(), 66026);
    public final TriState A02;

    public LJN() {
        AbstractC272018e.A00();
        this.A02 = (TriState) AbstractC272018e.A05(66263);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.A00.size();
    }

    @Override // android.widget.Adapter
    public /* bridge */ /* synthetic */ Object getItem(int i) {
        if (i < this.A00.size()) {
            return this.A00.get(i);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.Adapter
    public long getItemId(int i) {
        if (i < this.A00.size()) {
            return ((CategoryInfo) this.A00.get(i)).A00;
        }
        return -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        M2L m2l = (M2L) view;
        if (!(i <= this.A00.size())) {
            throw new OKE("listview index is not valid");
        }
        if (m2l == null) {
            Context context = this.A01;
            TriState triState = this.A02;
            m2l = new M2L(context);
            m2l.setContentView(C01932._name_removed__res_0x7f1e026c);
            m2l.A00 = ECG.A08(m2l, R.id._name_removed__res_0x7f0b0332);
            m2l.A02 = triState;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        CategoryInfo categoryInfo = i < this.A00.size() ? (CategoryInfo) this.A00.get(i) : null;
        m2l.A01 = categoryInfo;
        m2l.A00.setText(TriState.YES.equals(m2l.A02) ? categoryInfo.A01 : categoryInfo.A03);
        return m2l;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }
}
