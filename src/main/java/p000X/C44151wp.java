package p000X;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: X.1wp */
/* loaded from: classes2.dex */
public final class C44151wp extends LinearLayoutManager {
    @Override // p000X.AbstractC882949k
    public C46R A1M() {
        return ((LinearLayoutManager) this).A01 == 1 ? new C46R(-1, -2) : new C46R(-2, -1);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public boolean A1m() {
        if (((LinearLayoutManager) this).A01 == 0) {
            return false;
        }
        return super.A1m();
    }
}
