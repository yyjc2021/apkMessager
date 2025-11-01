package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Hri, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37487Hri extends LinearLayoutManager {
    public final /* synthetic */ KAE A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37487Hri(Context context, KAE kae) {
        super(context);
        this.A00 = kae;
    }

    @Override // p000X.AbstractC882949k
    public boolean A13(Rect rect, View view, RecyclerView recyclerView, boolean z) {
        return false;
    }

    @Override // p000X.AbstractC882949k
    public boolean A14(Rect rect, View view, RecyclerView recyclerView, boolean z, boolean z2) {
        return false;
    }
}
