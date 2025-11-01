package p000X;

import androidx.compose.runtime.snapshots.Snapshot;

/* loaded from: classes11.dex */
public final class S5G extends S5M {
    @Override // p000X.S5M, androidx.compose.runtime.snapshots.Snapshot
    public void A0A() {
        synchronized (TWG.A08) {
            int i = ((Snapshot) this).A00;
            if (i >= 0) {
                TWG.A0E(i);
                ((Snapshot) this).A00 = -1;
            }
        }
    }
}
