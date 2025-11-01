package p000X;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Hrj */
/* loaded from: classes8.dex */
public final class C37488Hrj extends LinearLayoutManager {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C39312Imk A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37488Hrj(Context context, C39312Imk c39312Imk, int i, int i2) {
        super(context, i, false);
        this.A01 = c39312Imk;
        this.A00 = i2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public void A1f(C43651vw c43651vw, RecyclerView recyclerView, int i) {
        C51532Ouw c51532Ouw = new C51532Ouw(recyclerView.getContext(), this, 3);
        ((C4O7) c51532Ouw).A00 = i;
        A11(c51532Ouw);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void A21(C43651vw c43651vw, int[] iArr) {
        int height;
        int i = this.A00;
        C39312Imk c39312Imk = this.A01;
        if (i == 0) {
            iArr[0] = c39312Imk.A02.getWidth();
            height = c39312Imk.A02.getWidth();
        } else {
            iArr[0] = c39312Imk.A02.getHeight();
            height = c39312Imk.A02.getHeight();
        }
        iArr[1] = height;
    }
}
