package p000X;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tc4, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58752Tc4 implements U6J {
    public U7V A00;

    public C58752Tc4() {
        this.A00 = C53770Qaj.A09 != null ? A00(this) : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final U7V A00(C58752Tc4 c58752Tc4) {
        ParcelableSnapshotMutableState parcelableSnapshotMutableState;
        C53770Qaj c53770QajA00 = C53770Qaj.A00();
        if (c53770QajA00.A01() == 1) {
            C58617TZq c58617TZq = new C58617TZq();
            c58617TZq.A00 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            parcelableSnapshotMutableState = c58617TZq;
        } else {
            ParcelableSnapshotMutableState parcelableSnapshotMutableStateA03 = AbstractC58634Ta7.A03(C18N.A0g());
            c53770QajA00.A03(new S8L(parcelableSnapshotMutableStateA03, c58752Tc4));
            parcelableSnapshotMutableState = parcelableSnapshotMutableStateA03;
        }
        return parcelableSnapshotMutableState;
    }
}
