package p000X;

import android.widget.Filter;
import com.facebook.orca.R;

/* loaded from: classes8.dex */
public final class K1S implements Filter.FilterListener {
    public final /* synthetic */ C42131JyC A00;

    public K1S(C42131JyC c42131JyC) {
        this.A00 = c42131JyC;
    }

    @Override // android.widget.Filter.FilterListener
    public void onFilterComplete(int i) {
        ((I00) this.A00.A00).A00.requireViewById(R.id._name_removed__res_0x7f0b0f71).setVisibility(i == 0 ? 0 : 8);
    }
}
