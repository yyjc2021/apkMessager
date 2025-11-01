package p000X;

import androidx.fragment.app.FragmentActivity;

/* renamed from: X.Dbv */
/* loaded from: classes6.dex */
public final class C28505Dbv implements InterfaceC30143EAd {
    public final /* synthetic */ B4Z A00;

    public C28505Dbv(B4Z b4z) {
        this.A00 = b4z;
    }

    @Override // p000X.InterfaceC30143EAd
    public void CKt() {
        B4Z b4z = this.A00;
        int i = B4Z.A06;
        FragmentActivity activity = b4z.getActivity();
        if (activity != null) {
            activity.runOnUiThread(new RunnableC28624Ddz(b4z));
        }
    }

    @Override // p000X.InterfaceC30143EAd
    public void CKu() {
    }

    @Override // p000X.InterfaceC30143EAd
    public void CL1(CKN ckn) {
        B4Z b4z = this.A00;
        int i = B4Z.A06;
        AbstractC22363AkO.A0f(b4z.A04).A01(ckn);
    }

    @Override // p000X.InterfaceC30143EAd
    public void CL5(Integer num) {
        B4Z b4z = this.A00;
        int i = B4Z.A06;
        AbstractC22363AkO.A0f(b4z.A04).A02(num);
    }
}
