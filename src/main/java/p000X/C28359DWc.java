package p000X;

import android.view.View;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;

/* renamed from: X.DWc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28359DWc implements InterfaceC30097E8j {
    public final /* synthetic */ C23341B4m A00;

    public C28359DWc(C23341B4m c23341B4m) {
        this.A00 = c23341B4m;
    }

    @Override // p000X.InterfaceC30097E8j
    public void BdB(C0X0 c0x0, String str, boolean z) {
        View view = this.A00.mView;
        if (view != null) {
            AbstractC22363AkO.A10(view);
        }
        C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
        AbstractC26259CaU.A00(c0x0, str, z, false);
    }
}
