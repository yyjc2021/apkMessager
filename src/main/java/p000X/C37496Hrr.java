package p000X;

import android.content.Context;
import android.view.ViewGroup;
import com.facebook.fig.listitem.FigListItem;
import java.util.List;

/* renamed from: X.Hrr */
/* loaded from: classes8.dex */
public final class C37496Hrr extends C4K7 {
    public Context A00;
    public List A01;

    @Override // p000X.C4K7
    public void Bro(C44C c44c, int i) {
        MJG mjg = (MJG) this.A01.get(i);
        FigListItem figListItem = (FigListItem) c44c.A0I;
        K0A.A02(figListItem, mjg, this, 54);
        figListItem.A0O(mjg.name);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        FigListItem figListItem = new FigListItem(this.A00, 1);
        C37245Hlf c37245Hlf = new C37245Hlf(-1, -2);
        c37245Hlf.A00 = -1;
        figListItem.setLayoutParams(c37245Hlf);
        return new EPC(figListItem);
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A01.size();
    }
}
