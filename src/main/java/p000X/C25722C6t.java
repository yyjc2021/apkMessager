package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;

/* renamed from: X.C6t, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25722C6t extends AbstractC25831CFz implements C4AH {
    public static final String __redex_internal_original_name = "B2PCallConsentStatusFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public long A02 = -1;

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        A1d();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1637756799);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.A02 = requireArguments().getLong("b2p_call_consent_fragment_thread_key");
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C07550Bi c07550BiA00 = AnonymousClass051.A00(AnonymousClass050.defaultInstance);
        c07550BiA00.A0F = false;
        AnonymousClass050 anonymousClass050A00 = c07550BiA00.A00();
        AnonymousClass209 anonymousClass209A0a = AbstractC22354AkF.A0a(lithoViewA08);
        anonymousClass209A0a.A08 = anonymousClass050A00;
        AbstractC22354AkF.A1L(anonymousClass209A0a, lithoViewA08);
        C0DX.A08(-1786757791, iA02);
        return lithoViewA08;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-2121281545);
        super.onDestroyView();
        C0DX.A08(1762691095, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-466015841);
        super.onResume();
        C0DX.A08(-1480505627, iA02);
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) throws NoSuchMethodException, SecurityException {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putLong("b2p_call_consent_fragment_thread_key", this.A02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
    }
}
