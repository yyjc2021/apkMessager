package p000X;

import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TRp {
    public Object A00;
    public boolean A01;
    public final C58618TZr A02;
    public final InterfaceC60167UBx A03;
    public final InterfaceC60167UBx A04;

    public TRp(int i, int i2) {
        this.A03 = new ParcelableSnapshotMutableIntState(i);
        this.A04 = new ParcelableSnapshotMutableIntState(i2);
        C58618TZr c58618TZr = new C58618TZr();
        c58618TZr.A02 = 30;
        c58618TZr.A00 = 100;
        int i3 = (i / 30) * 30;
        c58618TZr.A03 = AbstractC58634Ta7.A03(AbstractC066207a.A09(Math.max(i3 - 100, 0), i3 + 30 + 100));
        c58618TZr.A01 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c58618TZr;
    }

    public static final void A00(TRp tRp, int i, int i2) {
        if (i < 0.0f) {
            throw AnonymousClass001.A0L(AbstractC36439HSu.A0r("Index should be non-negative (", i));
        }
        tRp.A03.D0D(i);
        tRp.A02.A00(i);
        tRp.A04.D0D(i2);
    }

    public TRp() {
        this(0, 0);
    }
}
