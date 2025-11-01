package p000X;

import android.database.DataSetObserver;

/* renamed from: X.HhZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37040HhZ extends DataSetObserver {
    public final /* synthetic */ K24 A00;

    public C37040HhZ(K24 k24) {
        this.A00 = k24;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        K24 k24 = this.A00;
        if (k24.A09.isShowing()) {
            k24.D9M();
        }
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        this.A00.dismiss();
    }
}
