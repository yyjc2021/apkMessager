package p000X;

import android.app.Dialog;
import android.view.View;
import com.facebook.messaging.aibot.aidialog.dialogs.AiBotBottomSheetDialogFragment;
import com.facebook.messaging.sharedalbum.bottomsheet.SharedAlbumBottomSheetFragment;
import com.facebook.messaging.sharedalbum.repository.RepositoryHelperKt;
import com.facebook.messaging.sharedalbum.viewstate.SharedAlbumsViewState;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;

/* renamed from: X.Au0 */
/* loaded from: classes6.dex */
public final class C22928Au0 extends AbstractC40277J7w {

    /* renamed from: $t */
    public final int f1026$t;
    public final Object A00;

    public C22928Au0(Object obj, int i) {
        this.f1026$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC40277J7w
    public void A01(View view, float f) {
        if (this.f1026$t == 0) {
            AiBotBottomSheetDialogFragment aiBotBottomSheetDialogFragment = (AiBotBottomSheetDialogFragment) this.A00;
            C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
            C27098Cop c27098Cop = aiBotBottomSheetDialogFragment.A03;
            if (c27098Cop != null) {
                c27098Cop.A00.D60(Float.valueOf(f));
            }
        }
    }

    @Override // p000X.AbstractC40277J7w
    public void A02(View view, int i) {
        switch (this.f1026$t) {
            case 0:
                if (i == 1) {
                    AiBotBottomSheetDialogFragment aiBotBottomSheetDialogFragment = (AiBotBottomSheetDialogFragment) this.A00;
                    C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                    View view2 = aiBotBottomSheetDialogFragment.mView;
                    if (view2 != null) {
                        AbstractC22363AkO.A10(view2);
                        return;
                    }
                    return;
                }
                return;
            case 1:
            case 2:
            case 3:
            default:
                if (i == 1) {
                    ((BaseMigBottomSheetDialogFragment) this.A00).A1V().A0B(3);
                    return;
                }
                return;
            case 4:
                if (i == 3) {
                    SharedAlbumBottomSheetFragment sharedAlbumBottomSheetFragment = (SharedAlbumBottomSheetFragment) this.A00;
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    SharedAlbumsViewState sharedAlbumsViewState = sharedAlbumBottomSheetFragment.A03;
                    if ((sharedAlbumsViewState != null ? sharedAlbumsViewState.A00 : null) == C0RG.A00) {
                        Cy5 cy5 = sharedAlbumBottomSheetFragment.A02;
                        if (cy5 == null) {
                            AbstractC165607oQ.A1C();
                            throw C0RU.createAndThrow();
                        }
                        CW8 cw8 = cy5.A01;
                        RepositoryHelperKt.A07(cw8.A07, (C112715Pz) C273418w.A0D(cw8.A04), new C22538AnI(40, cw8.A06, cw8));
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (i == 5) {
                    ((Dialog) this.A00).cancel();
                    return;
                }
                return;
        }
    }
}
