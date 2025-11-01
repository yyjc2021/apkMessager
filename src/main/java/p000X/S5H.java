package p000X;

import androidx.compose.runtime.snapshots.Snapshot;

/* loaded from: classes11.dex */
public final class S5H extends S5M {
    public S5M A00;
    public boolean A01;

    @Override // p000X.S5M, androidx.compose.runtime.snapshots.Snapshot
    public void A0A() {
        if (((Snapshot) this).A02) {
            return;
        }
        super.A0A();
        if (this.A01) {
            return;
        }
        this.A01 = true;
        this.A00.A0C();
    }
}
