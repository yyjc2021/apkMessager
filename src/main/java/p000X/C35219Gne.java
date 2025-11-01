package p000X;

import androidx.fragment.app.FragmentActivity;

/* renamed from: X.Gne */
/* loaded from: classes7.dex */
public final class C35219Gne implements HPH {
    public final /* synthetic */ F4K A00;

    public C35219Gne(F4K f4k) {
        this.A00 = f4k;
    }

    @Override // p000X.HPH
    public void C4r() {
        F4K f4k = this.A00;
        AbstractC22355AkG.A1V(ECH.A0e(f4k.A0D), AbstractC22354AkF.A0x(f4k, 2132019149));
    }

    @Override // p000X.HPH
    public void onSuccess() {
        F4K f4k = this.A00;
        AbstractC22355AkG.A1V(ECH.A0e(f4k.A0D), AbstractC22354AkF.A0x(f4k, 2132019152));
        FragmentActivity activity = f4k.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}
