package p000X;

import android.content.Intent;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes6.dex */
public final class DW3 implements C4H4 {
    public final /* synthetic */ C120855mo A00;
    public final /* synthetic */ C22485AmP A01;

    public DW3(C120855mo c120855mo, C22485AmP c22485AmP) {
        this.A01 = c22485AmP;
        this.A00 = c120855mo;
    }

    @Override // p000X.C4H4
    public void C0a(AbstractC48312Ay abstractC48312Ay) {
        RecyclerView recyclerViewA00;
        C120855mo c120855mo = this.A00;
        if (c120855mo == null || (recyclerViewA00 = c120855mo.A00()) == null) {
            return;
        }
        recyclerViewA00.suppressLayout(false);
    }

    @Override // p000X.C4H4
    public void C0d(AbstractC48312Ay abstractC48312Ay) {
        RecyclerView recyclerViewA00;
        C120855mo c120855mo = this.A00;
        if (c120855mo == null || (recyclerViewA00 = c120855mo.A00()) == null) {
            return;
        }
        recyclerViewA00.suppressLayout(true);
    }

    @Override // p000X.C4H4
    public void CaY(MotionEvent motionEvent) {
    }

    @Override // p000X.C4H4
    public void onActivityResult(int i, int i2, Intent intent) {
    }
}
