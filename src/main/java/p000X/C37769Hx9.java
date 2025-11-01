package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;

/* renamed from: X.Hx9 */
/* loaded from: classes8.dex */
public final class C37769Hx9 extends C62082rd {
    public static final String __redex_internal_original_name = "AttachReceiptTitleFragment";
    public LithoView A00;
    public InterfaceC44114KrK A01;
    public BetterTextView A02;
    public MigColorScheme A03;
    public BetterTextView A04;
    public BetterTextView A05;
    public final C273418w A06 = AbstractC22354AkF.A0V(this);

    private final MigColorScheme A01() {
        MigColorScheme migColorSchemeA0Z = this.A03;
        if (migColorSchemeA0Z == null) {
            migColorSchemeA0Z = AbstractC93754aD.A0Z(requireActivity().getApplicationContext(), 66203);
            this.A03 = migColorSchemeA0Z;
        }
        C24750yX.A0F(migColorSchemeA0Z);
        return migColorSchemeA0Z;
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1N(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        C24750yX.A0G(layoutInflater, 0);
        super.A1N(bundle, layoutInflater, view, viewGroup);
        if (view != null) {
            BetterTextView betterTextView = (BetterTextView) view.findViewById(R.id._name_removed__res_0x7f0b03de);
            this.A02 = betterTextView;
            if (betterTextView != null) {
                betterTextView.setTextColor(AbstractC165627oS.A0o(this.A06).AwF());
                BetterTextView betterTextView2 = this.A02;
                C24750yX.A0F(betterTextView2);
                K07.A01(betterTextView2, this, 22);
            }
            LithoView lithoViewA0R = AbstractC22352AkD.A0R(view, R.id._name_removed__res_0x7f0b0817);
            this.A00 = lithoViewA0R;
            if (lithoViewA0R != null) {
                Drawable drawableA03 = AbstractC36438HSt.A0b().A03(AbstractC22353AkE.A08(requireActivity()), SY2.A0f);
                LithoView lithoView = this.A00;
                C24750yX.A0F(lithoView);
                LithoView lithoView2 = this.A00;
                C24750yX.A0F(lithoView2);
                C2GG c2ggA05 = C2GF.A05(lithoView2.A0A);
                c2ggA05.A2T(drawableA03);
                c2ggA05.A2P(-14582545);
                lithoView.A11(AbstractC22352AkD.A0E(c2ggA05));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A01 = (InterfaceC44114KrK) context;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1311316261);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e007e, viewGroup, false);
        C18P.A11(viewInflate, A01());
        BetterTextView betterTextView = (BetterTextView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b1707);
        this.A05 = betterTextView;
        if (betterTextView != null) {
            AbstractC22355AkG.A16(betterTextView, A01());
        }
        BetterTextView betterTextView2 = (BetterTextView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b15d0);
        this.A04 = betterTextView2;
        if (betterTextView2 != null) {
            ECG.A1B(betterTextView2, A01());
        }
        View viewFindViewById = viewInflate.findViewById(R.id._name_removed__res_0x7f0b13f5);
        if (viewFindViewById != null) {
            AbstractC165617oR.A11(viewFindViewById, A01().Aw9());
        }
        C0DX.A08(-191811968, iA02);
        return viewInflate;
    }
}
