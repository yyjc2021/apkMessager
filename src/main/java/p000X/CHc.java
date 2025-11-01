package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;

/* loaded from: classes6.dex */
public final class CHc extends AbstractC37284HmP {
    public final /* synthetic */ C27836D8t A00;

    public CHc(C27836D8t c27836D8t) {
        this.A00 = c27836D8t;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.A00.A07.size();
    }

    @Override // android.widget.Adapter
    public /* bridge */ /* synthetic */ Object getItem(int i) {
        C2Q6 c2q6 = ((C27598CyK) this.A00.A07.get(i)).A01;
        if (c2q6 != null) {
            return c2q6;
        }
        throw C18N.A0j();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return ((C27598CyK) this.A00.A07.get(i)).A03;
    }

    @Override // p000X.AbstractC37284HmP, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        C24750yX.A0G(viewGroup, 2);
        LithoView lithoViewA0N = view != null ? (LithoView) view : AbstractC22356AkH.A0N(viewGroup.getContext());
        lithoViewA0N.A12(((C27598CyK) this.A00.A07.get(i)).A00());
        return lithoViewA0N;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }
}
