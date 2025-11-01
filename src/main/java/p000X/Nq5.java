package p000X;

import androidx.fragment.app.FragmentActivity;

/* loaded from: classes9.dex */
public final class Nq5 implements L0J {
    public static final String __redex_internal_original_name = "QuicksilverFragment$onFragmentCreate$2$onGameInfoFetchResult$1";
    public final /* synthetic */ LT8 A00;
    public final /* synthetic */ N3O A01;

    public Nq5(LT8 lt8, N3O n3o) {
        this.A00 = lt8;
        this.A01 = n3o;
    }

    @Override // p000X.L0J
    public void Bt5() {
        LT8 lt8 = this.A00;
        NP2 np2 = lt8.A08;
        if (np2 != null) {
            np2.A0A(EnumC46668MKu.A07);
        }
        FragmentActivity activity = lt8.getActivity();
        if (activity != null) {
            activity.finish();
        }
        ((C79Y) C273418w.A0D(lt8.A1C)).A00.remove("instant_games_interstitial");
    }

    @Override // p000X.L0J
    public void BxF(Object obj) {
        LT8 lt8 = this.A00;
        NP2 np2 = lt8.A08;
        if (np2 != null) {
            np2.A0A(EnumC46668MKu.A08);
        }
        C48215Mw4 c48215Mw4 = this.A01.A01;
        LT8.A0B(lt8, c48215Mw4 != null ? c48215Mw4.A0f : null);
        ((C79Y) C273418w.A0D(lt8.A1C)).A00.remove("instant_games_interstitial");
    }
}
