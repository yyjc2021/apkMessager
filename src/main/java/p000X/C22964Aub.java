package p000X;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.messaging.sharedalbum.bottomsheet.SharedAlbumBottomSheetFragment;
import com.facebook.messaging.sharedalbum.repository.RepositoryHelperKt;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;

/* renamed from: X.Aub */
/* loaded from: classes6.dex */
public final class C22964Aub extends AbstractC89334Eq {

    /* renamed from: $t */
    public final int f1030$t;
    public boolean A00;
    public final Object A01;

    public C22964Aub(AbstractC36968HgI abstractC36968HgI) {
        this.f1030$t = 0;
        this.A01 = abstractC36968HgI;
        this.A00 = false;
    }

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        Cy5 cy5;
        switch (this.f1030$t) {
            case 0:
                if (i == 0 && this.A00) {
                    this.A00 = false;
                    ((AbstractC36968HgI) this.A01).A03();
                    return;
                }
                return;
            case 1:
                C24750yX.A0G(recyclerView, 0);
                if (this.A00) {
                    C25429BwT.A0I.A06(recyclerView, i);
                }
                AbstractC89334Eq abstractC89334Eq = (AbstractC89334Eq) this.A01;
                if (abstractC89334Eq != null) {
                    abstractC89334Eq.A06(recyclerView, i);
                    return;
                }
                return;
            case 2:
                C24750yX.A0G(recyclerView, 0);
                if (!recyclerView.canScrollVertically(1) && i == 0 && this.A00) {
                    SharedAlbumBottomSheetFragment sharedAlbumBottomSheetFragment = ((C24548BhZ) this.A01).A02.A00;
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    cy5 = sharedAlbumBottomSheetFragment.A02;
                    break;
                } else {
                    return;
                }
                break;
            case 3:
                C24750yX.A0G(recyclerView, 0);
                if (!recyclerView.canScrollVertically(1) && i == 0 && this.A00) {
                    cy5 = ((C24423BfY) this.A01).A01.A00.A05;
                    break;
                } else {
                    return;
                }
                break;
            default:
                return;
        }
        if (cy5 == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        CW8 cw8 = cy5.A01;
        RepositoryHelperKt.A07(cw8.A07, (C112715Pz) C273418w.A0D(cw8.A04), new C22538AnI(40, cw8.A06, cw8));
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        if (this.f1030$t == 0) {
            if (i == 0 && i2 == 0) {
                return;
            }
            this.A00 = true;
        }
    }

    public C22964Aub(int i, Object obj, boolean z) {
        this.f1030$t = i;
        this.A00 = z;
        this.A01 = obj;
    }
}
