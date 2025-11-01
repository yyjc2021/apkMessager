package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.snapshots.Snapshot;
import p000X.AbstractC57288SkM;
import p000X.AbstractC58634Ta7;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C48760NRu;
import p000X.C58616TZp;
import p000X.InterfaceC60166UBw;
import p000X.L0E;
import p000X.S5G;
import p000X.S5U;
import p000X.TWG;
import p000X.U7U;

/* loaded from: classes11.dex */
public final class ParcelableSnapshotMutableFloatState extends AbstractC58634Ta7 implements L0E, Parcelable, InterfaceC60166UBw {
    public static final Parcelable.Creator CREATOR = new C48760NRu(13);
    public S5U A00;

    public ParcelableSnapshotMutableFloatState(float f) {
        Snapshot snapshotA00 = TWG.A00();
        long jA04 = snapshotA00.A04();
        S5U s5u = new S5U();
        ((AbstractC57288SkM) s5u).A00 = jA04;
        s5u.A00 = f;
        if (!(snapshotA00 instanceof S5G)) {
            S5U s5u2 = new S5U();
            ((AbstractC57288SkM) s5u2).A00 = 1L;
            s5u2.A00 = f;
            s5u.A01 = s5u2;
        }
        this.A00 = s5u;
    }

    @Override // p000X.UA8
    public AbstractC57288SkM Aox() {
        return this.A00;
    }

    @Override // p000X.L0E
    public float Ap9() {
        return ((S5U) TWG.A07(this, this.A00)).A00;
    }

    @Override // p000X.InterfaceC60166UBw
    public U7U B6W() {
        C58616TZp c58616TZp = C58616TZp.A00;
        C24750yX.A0K(c58616TZp, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
        return c58616TZp;
    }

    @Override // p000X.UA8
    public void Civ(AbstractC57288SkM abstractC57288SkM) {
        C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.A00 = (S5U) abstractC57288SkM;
    }

    @Override // p000X.L0E
    public void Cz8(float f) {
        Snapshot snapshotA00;
        S5U s5u = (S5U) TWG.A08(this.A00);
        if (s5u.A00 != f) {
            S5U s5u2 = this.A00;
            synchronized (TWG.A08) {
                snapshotA00 = TWG.A00();
                ((S5U) TWG.A03(snapshotA00, this, s5u2, s5u)).A00 = f;
            }
            TWG.A0G(snapshotA00, this);
        }
    }

    @Override // androidx.compose.runtime.MutableState
    public /* bridge */ /* synthetic */ void D60(Object obj) {
        Cz8(C18N.A00(obj));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // androidx.compose.runtime.MutableState, p000X.U7V
    public /* bridge */ /* synthetic */ Object getValue() {
        return Float.valueOf(Ap9());
    }

    public String toString() {
        S5U s5u = (S5U) TWG.A08(this.A00);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MutableFloatState(value=");
        sbA0k.append(s5u.A00);
        sbA0k.append(")@");
        return AbstractC93734aB.A1A(sbA0k, hashCode());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(Ap9());
    }
}
