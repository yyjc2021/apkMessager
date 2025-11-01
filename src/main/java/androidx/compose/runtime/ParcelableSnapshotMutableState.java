package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.snapshots.Snapshot;
import p000X.AbstractC57288SkM;
import p000X.AbstractC58634Ta7;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C58576TWg;
import p000X.C58614TZn;
import p000X.C58615TZo;
import p000X.C58616TZp;
import p000X.InterfaceC60166UBw;
import p000X.S5G;
import p000X.S5X;
import p000X.TWG;
import p000X.U7U;

/* loaded from: classes11.dex */
public final class ParcelableSnapshotMutableState extends AbstractC58634Ta7 implements Parcelable, InterfaceC60166UBw {
    public static final Parcelable.Creator CREATOR = new C58576TWg();
    public S5X A00;
    public final U7U A01;

    public ParcelableSnapshotMutableState(U7U u7u, Object obj) {
        this.A01 = u7u;
        Snapshot snapshotA00 = TWG.A00();
        long jA04 = snapshotA00.A04();
        S5X s5x = new S5X();
        ((AbstractC57288SkM) s5x).A00 = jA04;
        s5x.A00 = obj;
        if (!(snapshotA00 instanceof S5G)) {
            S5X s5x2 = new S5X();
            ((AbstractC57288SkM) s5x2).A00 = 1L;
            s5x2.A00 = obj;
            s5x.A01 = s5x2;
        }
        this.A00 = s5x;
    }

    @Override // p000X.UA8
    public AbstractC57288SkM Aox() {
        return this.A00;
    }

    @Override // p000X.InterfaceC60166UBw
    public U7U B6W() {
        return this.A01;
    }

    @Override // p000X.UA8
    public void Civ(AbstractC57288SkM abstractC57288SkM) {
        C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.A00 = (S5X) abstractC57288SkM;
    }

    @Override // androidx.compose.runtime.MutableState
    public void D60(Object obj) {
        Snapshot snapshotA00;
        S5X s5x = (S5X) TWG.A08(this.A00);
        if (this.A01.AS5(s5x.A00, obj)) {
            return;
        }
        S5X s5x2 = this.A00;
        synchronized (TWG.A08) {
            snapshotA00 = TWG.A00();
            ((S5X) TWG.A03(snapshotA00, this, s5x2, s5x)).A00 = obj;
        }
        TWG.A0G(snapshotA00, this);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // androidx.compose.runtime.MutableState, p000X.U7V
    public Object getValue() {
        return ((S5X) TWG.A07(this, this.A00)).A00;
    }

    public String toString() {
        S5X s5x = (S5X) TWG.A08(this.A00);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MutableState(value=");
        sbA0k.append(s5x.A00);
        sbA0k.append(")@");
        return AbstractC93734aB.A1A(sbA0k, hashCode());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeValue(getValue());
        U7U u7u = this.A01;
        C58614TZn c58614TZn = C58614TZn.A00;
        C24750yX.A0K(c58614TZn, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.neverEqualPolicy>");
        if (C24750yX.areEqual(u7u, c58614TZn)) {
            i2 = 0;
        } else {
            C58616TZp c58616TZp = C58616TZp.A00;
            C24750yX.A0K(c58616TZp, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
            if (C24750yX.areEqual(u7u, c58616TZp)) {
                i2 = 1;
            } else {
                C58615TZo c58615TZo = C58615TZo.A00;
                C24750yX.A0K(c58615TZo, AnonymousClass000.A00(30));
                if (!C24750yX.areEqual(u7u, c58615TZo)) {
                    throw AnonymousClass001.A0P("Only known types of MutableState's SnapshotMutationPolicy are supported");
                }
                i2 = 2;
            }
        }
        parcel.writeInt(i2);
    }
}
