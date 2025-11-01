package p000X;

import androidx.compose.runtime.snapshots.Snapshot;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class S5I extends S5M {
    public Function1 A00;
    public Function1 A01;
    public final long A02;
    public final S5M A03;
    public final boolean A04;
    public final boolean A05;

    /* JADX WARN: Removed duplicated region for block: B:8:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public S5I(S5M s5m, Function1 function1, Function1 function12, boolean z, boolean z2) {
        Function1 function13;
        Function1 c59830TyM = function12;
        C59569Tsc c59569Tsc = C59569Tsc.A04;
        if (s5m == null) {
            function13 = TWG.A06.A07;
        } else {
            function13 = s5m instanceof S5I ? ((S5I) s5m).A00 : s5m.A07;
            if (function13 == null) {
            }
        }
        Function1 function1A0C = TWG.A0C(function1, function13, z);
        Function1 function1A08 = (s5m == null || (function1A08 = s5m.A08()) == null) ? TWG.A06.A08() : function1A08;
        if (function12 == null) {
            c59830TyM = function1A08;
        } else if (function1A08 != null && function12 != function1A08) {
            c59830TyM = new C59830TyM(function12, function1A08, 20);
        }
        super(c59569Tsc, function1A0C, c59830TyM, 0L);
        this.A03 = s5m;
        this.A04 = z;
        this.A05 = z2;
        this.A00 = this.A07;
        this.A01 = this.A08;
        this.A02 = Thread.currentThread().getId();
    }

    @Override // p000X.S5M, androidx.compose.runtime.snapshots.Snapshot
    public void A0A() {
        S5M s5m;
        ((Snapshot) this).A02 = true;
        if (!this.A05 || (s5m = this.A03) == null) {
            return;
        }
        s5m.A0A();
    }
}
