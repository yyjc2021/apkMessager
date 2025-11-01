package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hx8, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37768Hx8 extends C62082rd {
    public static final String __redex_internal_original_name = "BuyerShippingTitleFragment";
    public FbUserSession A00;
    public LithoView A01;
    public InterfaceC44316Kub A02;
    public BetterTextView A03;
    public String A04;

    public static final void A01(MigColorScheme migColorScheme, C37768Hx8 c37768Hx8) {
        BetterTextView betterTextView = c37768Hx8.A03;
        if (betterTextView != null) {
            betterTextView.setEnabled(true);
            BetterTextView betterTextView2 = c37768Hx8.A03;
            C24750yX.A0F(betterTextView2);
            betterTextView2.setTextColor(migColorScheme.B7L());
        }
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1N(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        C24750yX.A0G(layoutInflater, 0);
        super.A1N(bundle, layoutInflater, view, viewGroup);
        if (view != null) {
            MigColorScheme migColorSchemeA0W = AbstractC36439HSu.A0W(view);
            this.A01 = AbstractC22352AkD.A0R(view, R.id._name_removed__res_0x7f0b0480);
            this.A03 = (BetterTextView) view.findViewById(R.id._name_removed__res_0x7f0b0551);
            LithoView lithoView = this.A01;
            if (lithoView != null) {
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession == null) {
                    throw AnonymousClass001.A0O();
                }
                K07 k07 = new K07(this, 29);
                C24750yX.A0G(migColorSchemeA0W, 2);
                C38432ILd c38432ILd = new C38432ILd();
                c38432ILd.A01 = fbUserSession;
                c38432ILd.A02 = migColorSchemeA0W;
                c38432ILd.A00 = k07;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A11(c38432ILd);
            }
            BetterTextView betterTextView = this.A03;
            if (betterTextView != null) {
                AbstractC36435HSq.A1S(betterTextView);
                BetterTextView betterTextView2 = this.A03;
                C24750yX.A0F(betterTextView2);
                K0A.A02(betterTextView2, this, migColorSchemeA0W, 57);
                A01(migColorSchemeA0W, this);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A00 = C18P.A0L(this);
        this.A02 = (InterfaceC44316Kub) context;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1001182788);
        C24750yX.A0G(layoutInflater, 0);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A04 = bundle2.getString("invoice_id");
        }
        if (this.A04 != null) {
            View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e00eb, viewGroup, false);
            C0DX.A08(1930501651, iA02);
            return viewInflate;
        }
        IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
        C0DX.A08(-128025055, iA02);
        throw illegalStateExceptionA0O;
    }
}
