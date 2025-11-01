package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.bloks.messenger.bottomsheet.MSGBloksBottomSheetFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;

/* renamed from: X.NfQ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49034NfQ implements InterfaceC50506OVx {
    public C0X0 A00;

    @Override // p000X.InterfaceC50506OVx
    public void AOj() {
        Fragment fragment;
        C0X0 c0x0 = this.A00;
        Object objA0W = AbstractC44813L6s.A0W(c0x0);
        if (!(objA0W instanceof BaseMigBottomSheetDialogFragment) || (fragment = (Fragment) objA0W) == null) {
            return;
        }
        C0A7 c0a7A0F = ECF.A0F(c0x0);
        c0a7A0F.A0L(fragment);
        c0a7A0F.A07();
    }

    @Override // p000X.InterfaceC50506OVx
    public void D9T(MSGBloksBottomSheetFragment mSGBloksBottomSheetFragment) {
        C0X0 c0x0 = this.A00;
        if (C0A8.A01(c0x0)) {
            mSGBloksBottomSheetFragment.A0x(c0x0, "MSG_BLOKS_BOTTOM_SHEET");
        }
    }
}
