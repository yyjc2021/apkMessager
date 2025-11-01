package p000X;

import android.database.DataSetObserver;

/* renamed from: X.Hhb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37042Hhb extends DataSetObserver {
    public final /* synthetic */ AbstractC37626Htz A00;

    public C37042Hhb(AbstractC37626Htz abstractC37626Htz) {
        this.A00 = abstractC37626Htz;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        AbstractC37626Htz abstractC37626Htz = this.A00;
        super/*X.0X5*/.A06();
        abstractC37626Htz.A00.notifyChanged();
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        this.A00.A00.notifyInvalidated();
    }
}
