package p000X;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.snapshots.Snapshot;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.TyD */
/* loaded from: classes11.dex */
public final class C59821TyD implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f3434$t;
    public final int A00;
    public final Object A01;

    public C59821TyD(int i, int i2, Object obj) {
        this.f3434$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        if (this.f3434$t != 0) {
            return Boolean.valueOf(((List) obj).addAll(this.A00, (Collection) this.A01));
        }
        LazyListState lazyListState = (LazyListState) this.A01;
        int i = this.A00;
        InterfaceC60061U5v interfaceC60061U5v = (InterfaceC60061U5v) obj;
        U9A u9a = LazyListState.A0O;
        InterfaceC60055U5p interfaceC60055U5p = lazyListState.A08;
        Snapshot snapshotA02 = TUt.A02();
        TUt.A06(snapshotA02, TUt.A03(snapshotA02), snapshotA02 != null ? snapshotA02.A07() : null);
        TZH tzh = (TZH) interfaceC60055U5p;
        TZS tzs = (TZS) interfaceC60061U5v;
        int i2 = tzs.A00;
        if (i2 == -1) {
            i2 = tzh.A02;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i + i3;
            TDQ tdq = tzs.A02;
            C57156Sh9 c57156Sh9 = tdq.A03;
            if (c57156Sh9 != null) {
                List list = tzs.A01;
                TCP tcp = tdq.A05;
                U7R u7r = c57156Sh9.A01;
                list.add(new TZQ(c57156Sh9, tcp, u7r instanceof InterfaceC60163UBt ? (InterfaceC60163UBt) u7r : null, null, i4));
            }
        }
        return C0Es.A00;
    }
}
