package p000X;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;

/* loaded from: classes6.dex */
public final class C6I extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "FlmConsentSettingFragment";
    public ClickableSpan A00;
    public C40295J8q A01;
    public C27089Cog A02;

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A01 = (C40295J8q) AbstractC29061Hl.A06(C18P.A0L(this), 115241);
        this.A02 = new C27089Cog(requireActivity(), this);
        requireContext();
        this.A00 = new C23028Avh(this, 0);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -2094974227);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(723264830, iA05);
        return lithoViewA08;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C40295J8q c40295J8q = this.A01;
        if (c40295J8q == null) {
            C24750yX.A0O("flmEffectConsentController");
            throw C0RU.createAndThrow();
        }
        DGL.A00(this, c40295J8q.A00, new C43769Kkr(this, 42), 2);
    }
}
