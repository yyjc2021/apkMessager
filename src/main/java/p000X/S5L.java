package p000X;

import androidx.compose.runtime.snapshots.Snapshot;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class S5L extends Snapshot {
    public Function1 A00;
    public final long A01;
    public final Snapshot A02;
    public final boolean A03;
    public final Snapshot A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S5L(Snapshot snapshot, Function1 function1, boolean z, boolean z2) {
        super(C59569Tsc.A04, 0L);
        C58531TMa c58531TMa = TWG.A05;
        this.A02 = snapshot;
        this.A03 = z;
        this.A05 = z2;
        Function1 function1A07 = snapshot.A07();
        this.A00 = TWG.A0C(function1, function1A07 == null ? TWG.A06.A07 : function1A07, z);
        this.A01 = Thread.currentThread().getId();
        this.A04 = this;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void A0A() {
        Snapshot snapshot;
        super.A02 = true;
        if (!this.A05 || (snapshot = this.A02) == null) {
            return;
        }
        snapshot.A0A();
    }
}
