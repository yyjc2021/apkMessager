package p000X;

import android.database.DataSetObserver;

/* renamed from: X.Hha, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37041Hha extends DataSetObserver {
    public final /* synthetic */ AbstractC37283HmO A00;

    public C37041Hha(AbstractC37283HmO abstractC37283HmO) {
        this.A00 = abstractC37283HmO;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        AbstractC37283HmO abstractC37283HmO = this.A00;
        abstractC37283HmO.A06 = true;
        AbstractC17590kg.A00(abstractC37283HmO, -1597326437);
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        AbstractC37283HmO abstractC37283HmO = this.A00;
        abstractC37283HmO.A06 = false;
        AbstractC17590kg.A01(abstractC37283HmO, -1287184389);
    }
}
