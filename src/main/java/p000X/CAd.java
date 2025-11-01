package p000X;

/* loaded from: classes6.dex */
public final class CAd extends B3P {
    public static final String __redex_internal_original_name = "MetaVerifiedBrandedChatNUXInterstitialFragment";
    public C27327Csk A00;

    @Override // p000X.B3P, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1337524402);
        super.onDestroyView();
        C27327Csk c27327Csk = this.A00;
        if (c27327Csk != null && !c27327Csk.A00) {
            AbstractC22359AkK.A1C(c27327Csk.A03.A01);
        }
        C0DX.A08(-414403451, iA02);
    }
}
