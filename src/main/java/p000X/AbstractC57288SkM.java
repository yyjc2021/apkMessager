package p000X;

/* renamed from: X.SkM, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57288SkM {
    public long A00;
    public AbstractC57288SkM A01;

    public AbstractC57288SkM A00(long j) {
        if (this instanceof S5Y) {
            InterfaceC60213UDv interfaceC60213UDv = ((S5Y) this).A02;
            S5Y s5y = new S5Y();
            ((AbstractC57288SkM) s5y).A00 = j;
            s5y.A02 = interfaceC60213UDv;
            return s5y;
        }
        if (this instanceof S5X) {
            long jA04 = TWG.A00().A04();
            Object obj = ((S5X) this).A00;
            S5X s5x = new S5X();
            ((AbstractC57288SkM) s5x).A00 = jA04;
            s5x.A00 = obj;
            return s5x;
        }
        if (this instanceof S5W) {
            long j2 = ((S5W) this).A00;
            S5W s5w = new S5W();
            ((AbstractC57288SkM) s5w).A00 = j;
            s5w.A00 = j2;
            return s5w;
        }
        if (this instanceof S5V) {
            int i = ((S5V) this).A00;
            S5V s5v = new S5V();
            ((AbstractC57288SkM) s5v).A00 = j;
            s5v.A00 = i;
            return s5v;
        }
        if (this instanceof S5U) {
            float f = ((S5U) this).A00;
            S5U s5u = new S5U();
            ((AbstractC57288SkM) s5u).A00 = j;
            s5u.A00 = f;
            return s5u;
        }
        S5Z s5z = new S5Z();
        ((AbstractC57288SkM) s5z).A00 = j;
        C56375S3u c56375S3u = AbstractC57734SuI.A00;
        C24750yX.A0K(c56375S3u, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
        s5z.A03 = c56375S3u;
        s5z.A04 = S5Z.A05;
        return s5z;
    }

    public void A01(AbstractC57288SkM abstractC57288SkM) {
        if (this instanceof S5X) {
            C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
            ((S5X) this).A00 = ((S5X) abstractC57288SkM).A00;
            return;
        }
        if (this instanceof S5Y) {
            S5Y s5y = (S5Y) this;
            synchronized (TUw.A00) {
                C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.StateListStateRecord>");
                S5Y s5y2 = (S5Y) abstractC57288SkM;
                s5y.A02 = s5y2.A02;
                s5y.A00 = s5y2.A00;
                s5y.A01 = s5y2.A01;
            }
            return;
        }
        if (this instanceof S5W) {
            C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
            ((S5W) this).A00 = ((S5W) abstractC57288SkM).A00;
            return;
        }
        if (this instanceof S5V) {
            C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
            ((S5V) this).A00 = ((S5V) abstractC57288SkM).A00;
        } else if (this instanceof S5U) {
            C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
            ((S5U) this).A00 = ((S5U) abstractC57288SkM).A00;
        } else {
            S5Z s5z = (S5Z) this;
            C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
            S5Z s5z2 = (S5Z) abstractC57288SkM;
            s5z.A03 = s5z2.A03;
            s5z.A04 = s5z2.A04;
            s5z.A00 = s5z2.A00;
        }
    }
}
