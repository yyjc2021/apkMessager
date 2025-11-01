package p000X;

import com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment;
import com.facebook.messaging.media.mediatraydialogfragment.MediaTrayDialogFragment;

/* loaded from: classes8.dex */
public final class KCI implements InterfaceC44523Ky5 {
    public final /* synthetic */ MediaTrayDialogFragment A00;

    public KCI(MediaTrayDialogFragment mediaTrayDialogFragment) {
        this.A00 = mediaTrayDialogFragment;
    }

    @Override // p000X.InterfaceC44523Ky5
    public void A8K() {
        this.A00.A10();
    }

    @Override // p000X.InterfaceC44523Ky5
    public boolean ADQ() {
        return true;
    }

    @Override // p000X.InterfaceC44523Ky5
    public boolean BVS() {
        if (((ExpandableBottomSheetDialogFragment) this.A00).A00 != null) {
            return !AnonymousClass001.A1P(r3.getLayoutParams().height, r3.A02 - r3.A03);
        }
        C24750yX.A0O("container");
        throw C0RU.createAndThrow();
    }
}
