package p000X;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DFO implements View.OnLayoutChangeListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ LinearLayoutManager A01;
    public final /* synthetic */ C144786pO A02;

    @NeverInline
    public DFO(LinearLayoutManager linearLayoutManager, C144786pO c144786pO, int i) {
        this.A02 = c144786pO;
        this.A00 = i;
        this.A01 = linearLayoutManager;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i4 - i2;
        C144786pO c144786pO = this.A02;
        BSh bSh = c144786pO.A00;
        if (bSh == null) {
            throw C18N.A0j();
        }
        int i10 = i9 - bSh.A01;
        RecyclerView recyclerViewA02 = c144786pO.A04.A02();
        if (recyclerViewA02 != null) {
            recyclerViewA02.post(new RunnableC28883DiK(this.A01, bSh, c144786pO, this.A00, i10));
        }
    }
}
