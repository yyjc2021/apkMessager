package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.snapshots.Snapshot;
import p000X.AbstractC10760Rg;
import p000X.AbstractC57288SkM;
import p000X.AbstractC58634Ta7;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C48760NRu;
import p000X.C58616TZp;
import p000X.InterfaceC60166UBw;
import p000X.InterfaceC60167UBx;
import p000X.S5G;
import p000X.S5V;
import p000X.TWG;
import p000X.U7U;

/* loaded from: classes11.dex */
public final class ParcelableSnapshotMutableIntState extends AbstractC58634Ta7 implements InterfaceC60167UBx, Parcelable, InterfaceC60166UBw {
    public static final Parcelable.Creator CREATOR = new C48760NRu(14);
    public S5V A00;

    public ParcelableSnapshotMutableIntState(int i) {
        Snapshot snapshotA00 = TWG.A00();
        long jA04 = snapshotA00.A04();
        S5V s5v = new S5V();
        ((AbstractC57288SkM) s5v).A00 = jA04;
        s5v.A00 = i;
        if (!(snapshotA00 instanceof S5G)) {
            S5V s5v2 = new S5V();
            ((AbstractC57288SkM) s5v2).A00 = 1L;
            s5v2.A00 = i;
            s5v.A01 = s5v2;
        }
        this.A00 = s5v;
    }

    @Override // p000X.UA8
    public AbstractC57288SkM Aox() {
        return this.A00;
    }

    @Override // p000X.InterfaceC60167UBx
    public int Atu() {
        return ((S5V) TWG.A07(this, this.A00)).A00;
    }

    @Override // p000X.InterfaceC60166UBw
    public U7U B6W() {
        C58616TZp c58616TZp = C58616TZp.A00;
        C24750yX.A0K(c58616TZp, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
        return c58616TZp;
    }

    @Override // p000X.UA8
    public void Civ(AbstractC57288SkM abstractC57288SkM) {
        C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.A00 = (S5V) abstractC57288SkM;
    }

    @Override // p000X.InterfaceC60167UBx
    public void D0D(int i) {
        Snapshot snapshotA00;
        S5V s5v = (S5V) TWG.A08(this.A00);
        if (s5v.A00 != i) {
            S5V s5v2 = this.A00;
            synchronized (TWG.A08) {
                snapshotA00 = TWG.A00();
                ((S5V) TWG.A03(snapshotA00, this, s5v2, s5v)).A00 = i;
            }
            TWG.A0G(snapshotA00, this);
        }
    }

    @Override // androidx.compose.runtime.MutableState
    public /* bridge */ /* synthetic */ void D60(Object obj) {
        D0D(AnonymousClass001.A01(obj));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // androidx.compose.runtime.MutableState, p000X.U7V
    public /* bridge */ /* synthetic */ Object getValue() {
        return Integer.valueOf(Atu());
    }

    public String toString() {
        return AbstractC10760Rg.A0C(((S5V) TWG.A08(this.A00)).A00, hashCode(), "MutableIntState(value=", ")@");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(Atu());
    }
}
