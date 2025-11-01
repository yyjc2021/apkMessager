package p000X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Hse */
/* loaded from: classes8.dex */
public final class C37545Hse extends C4CK {

    /* renamed from: $t */
    public final int f2218$t;
    public final int A00;
    public final int A01;
    public final Object A02;

    public C37545Hse(Object obj, int i, int i2, int i3) {
        this.f2218$t = i3;
        this.A02 = obj;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        if (this.f2218$t != 0) {
            rect.set(RecyclerView.A04(view) != 0 ? this.A00 : this.A01, 0, 0, 0);
        } else {
            int iA04 = RecyclerView.A04(view);
            rect.set(iA04 == 0 ? this.A01 : this.A00, 0, iA04 == c43651vw.A00() + (-1) ? this.A01 : this.A00, 0);
        }
    }
}
