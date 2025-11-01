package p000X;

import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;

/* renamed from: X.Ta7 */
/* loaded from: classes11.dex */
public abstract class AbstractC58634Ta7 implements UA8 {
    public final C59904Tzd A00 = new C59904Tzd(0);

    public static ParcelableSnapshotMutableState A02(U7U u7u, Object obj, String str) {
        C24750yX.A0K(u7u, str);
        return new ParcelableSnapshotMutableState(u7u, obj);
    }

    public static ParcelableSnapshotMutableState A03(Object obj) {
        C58616TZp c58616TZp = C58616TZp.A00;
        C24750yX.A0K(c58616TZp, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
        return new ParcelableSnapshotMutableState(c58616TZp, obj);
    }

    public final void A04(int i) {
        C59904Tzd c59904Tzd;
        int i2;
        do {
            c59904Tzd = this.A00;
            i2 = c59904Tzd.get();
            if ((i2 & i) != 0) {
                return;
            }
        } while (!c59904Tzd.compareAndSet(i2, i2 | i));
    }

    @Override // p000X.UA8
    public /* synthetic */ AbstractC57288SkM Bk5(AbstractC57288SkM abstractC57288SkM, AbstractC57288SkM abstractC57288SkM2, AbstractC57288SkM abstractC57288SkM3) {
        int i;
        if (this instanceof ParcelableSnapshotMutableState) {
            C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
            C24750yX.A0K(abstractC57288SkM2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
            C24750yX.A0K(abstractC57288SkM3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
            if (((ParcelableSnapshotMutableState) this).A01.AS5(((S5X) abstractC57288SkM2).A00, ((S5X) abstractC57288SkM3).A00)) {
                return abstractC57288SkM2;
            }
        } else {
            if (this instanceof ParcelableSnapshotMutableLongState) {
                C24750yX.A0K(abstractC57288SkM2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
                C24750yX.A0K(abstractC57288SkM3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
                i = (((S5W) abstractC57288SkM2).A00 > ((S5W) abstractC57288SkM3).A00 ? 1 : (((S5W) abstractC57288SkM2).A00 == ((S5W) abstractC57288SkM3).A00 ? 0 : -1));
            } else if (this instanceof ParcelableSnapshotMutableIntState) {
                C24750yX.A0K(abstractC57288SkM2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
                C24750yX.A0K(abstractC57288SkM3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
                if (((S5V) abstractC57288SkM2).A00 == ((S5V) abstractC57288SkM3).A00) {
                    return abstractC57288SkM2;
                }
            } else if (this instanceof ParcelableSnapshotMutableFloatState) {
                C24750yX.A0K(abstractC57288SkM2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
                C24750yX.A0K(abstractC57288SkM3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
                i = (((S5U) abstractC57288SkM2).A00 > ((S5U) abstractC57288SkM3).A00 ? 1 : (((S5U) abstractC57288SkM2).A00 == ((S5U) abstractC57288SkM3).A00 ? 0 : -1));
            }
            if (i == 0) {
                return abstractC57288SkM2;
            }
        }
        return null;
    }
}
