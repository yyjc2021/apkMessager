package p000X;

import androidx.compose.runtime.snapshots.Snapshot;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class S5J extends Snapshot {
    public Snapshot A00;
    public Function1 A01;

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void A0A() {
        if (this.A02) {
            return;
        }
        long jA04 = A04();
        Snapshot snapshot = this.A00;
        if (jA04 != snapshot.A04()) {
            A0F();
        }
        snapshot.A0C();
        super.A0A();
    }
}
