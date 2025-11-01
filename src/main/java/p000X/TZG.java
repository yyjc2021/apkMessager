package p000X;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p002ui.unit.Constraints;
import androidx.compose.runtime.snapshots.Snapshot;
import java.util.PriorityQueue;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TZG implements U7N {
    public final /* synthetic */ LazyListState A00;

    public TZG(LazyListState lazyListState) {
        this.A00 = lazyListState;
    }

    @Override // p000X.U7N
    public U94 Cu3(int i) {
        LazyListState lazyListState = this.A00;
        Snapshot snapshotA02 = TUt.A02();
        Function1 function1A07 = snapshotA02 != null ? snapshotA02.A07() : null;
        Snapshot snapshotA03 = TUt.A03(snapshotA02);
        try {
            U9A u9a = LazyListState.A0O;
            C58709TbL c58709TbL = (C58709TbL) lazyListState.A0I.getValue();
            TUt.A06(snapshotA02, snapshotA03, function1A07);
            TDQ tdq = lazyListState.A0E;
            long j = c58709TbL.A08;
            boolean z = lazyListState.A03;
            C59831TyN c59831TyNA00 = C59831TyN.A00(c58709TbL, 14);
            C57156Sh9 c57156Sh9 = tdq.A03;
            if (c57156Sh9 == null) {
                return TZP.A00;
            }
            TCP tcp = tdq.A05;
            U7R u7r = c57156Sh9.A01;
            boolean z2 = u7r instanceof InterfaceC60163UBt;
            TZQ tzq = new TZQ(c57156Sh9, tcp, z2 ? (InterfaceC60163UBt) u7r : null, c59831TyNA00, i);
            tzq.A05 = new Constraints(j);
            if (z2) {
                InterfaceC60163UBt interfaceC60163UBt = (InterfaceC60163UBt) u7r;
                if (z) {
                    interfaceC60163UBt.Cu2(tzq);
                } else {
                    RunnableC59745Twg runnableC59745Twg = (RunnableC59745Twg) interfaceC60163UBt;
                    PriorityQueue priorityQueue = runnableC59745Twg.A03;
                    C57120Sen c57120Sen = new C57120Sen();
                    c57120Sen.A00 = 0;
                    c57120Sen.A01 = tzq;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    priorityQueue.add(c57120Sen);
                    if (!runnableC59745Twg.A04) {
                        runnableC59745Twg.A04 = true;
                        runnableC59745Twg.A01.post(runnableC59745Twg);
                    }
                }
            } else {
                u7r.Cu2(tzq);
            }
            AbstractC57431SnA.A00("compose:lazy:schedule_prefetch:index", i);
            return tzq;
        } catch (Throwable th) {
            TUt.A06(snapshotA02, snapshotA03, function1A07);
            throw th;
        }
    }
}
