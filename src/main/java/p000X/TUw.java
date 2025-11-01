package p000X;

import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public abstract class TUw {
    public static final Object A00 = AnonymousClass001.A0S();

    public static final int A00(SnapshotStateList snapshotStateList) {
        AbstractC57288SkM abstractC57288SkM = snapshotStateList.A00;
        C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
        return ((S5Y) TWG.A08(abstractC57288SkM)).A01;
    }

    public static final SnapshotStateList A01(Function1 function1, int i) {
        if (i == 0) {
            return new SnapshotStateList();
        }
        C59925Tzy c59925TzyACo = C56405S4z.A01.ACo();
        for (int i2 = 0; i2 < i; i2++) {
            c59925TzyACo.add(function1.invoke(Integer.valueOf(i2)));
        }
        return new SnapshotStateList(c59925TzyACo.A0Q());
    }

    public static final S5Y A02(SnapshotStateList snapshotStateList) {
        AbstractC57288SkM abstractC57288SkM = snapshotStateList.A00;
        C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.<get-readable>>");
        return (S5Y) TWG.A07(snapshotStateList, abstractC57288SkM);
    }

    public static final void A03(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(AbstractC10760Rg.A0g("index (", ") is out of bound of [0, ", ')', i, i2));
        }
    }

    public static final boolean A04(InterfaceC60213UDv interfaceC60213UDv, S5Y s5y, int i, boolean z) {
        boolean z2;
        synchronized (A00) {
            int i2 = s5y.A00;
            if (i2 == i) {
                s5y.A02 = interfaceC60213UDv;
                z2 = true;
                if (z) {
                    s5y.A01++;
                }
                s5y.A00 = i2 + 1;
            } else {
                z2 = false;
            }
        }
        return z2;
    }

    public static final boolean A05(SnapshotStateList snapshotStateList, Function1 function1) {
        int i;
        InterfaceC60213UDv interfaceC60213UDv;
        Object objInvoke;
        Snapshot snapshotA00;
        boolean zA1E;
        do {
            synchronized (A00) {
                S5Y s5yA0W = AbstractC56226RyZ.A0W(snapshotStateList);
                i = s5yA0W.A00;
                interfaceC60213UDv = s5yA0W.A02;
            }
            C24750yX.A0F(interfaceC60213UDv);
            C59925Tzy c59925TzyACo = interfaceC60213UDv.ACo();
            objInvoke = function1.invoke(c59925TzyACo);
            InterfaceC60213UDv interfaceC60213UDvA0Q = c59925TzyACo.A0Q();
            if (C24750yX.areEqual(interfaceC60213UDvA0Q, interfaceC60213UDv)) {
                break;
            }
            AbstractC57288SkM abstractC57288SkM = snapshotStateList.A00;
            C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (TWG.A08) {
                snapshotA00 = TWG.A00();
                zA1E = AbstractC56226RyZ.A1E(interfaceC60213UDvA0Q, snapshotA00, snapshotStateList, abstractC57288SkM, i);
            }
            TWG.A0G(snapshotA00, snapshotStateList);
        } while (!zA1E);
        return AnonymousClass001.A1U(objInvoke);
    }
}
