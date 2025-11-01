package p000X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Hsb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37542Hsb extends C4CK {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;

    public C37542Hsb(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        int iA04 = RecyclerView.A04(view);
        rect.set(iA04 == 0 ? this.A01 : this.A00, 0, iA04 == c43651vw.A00() + (-1) ? this.A01 : this.A00, 0);
    }
}
