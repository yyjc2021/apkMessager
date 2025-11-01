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

/* renamed from: X.Hx0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37760Hx0 extends C62082rd {
    public static final String __redex_internal_original_name = "PhotoPickerTitleFragment";
    public FbUserSession A00;
    public LithoView A01;
    public InterfaceC44116KrM A02;
    public BetterTextView A03;
    public BetterTextView A04;

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1N(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        C24750yX.A0G(layoutInflater, 0);
        super.A1N(bundle, layoutInflater, view, viewGroup);
        if (view != null) {
            C273418w c273418wA0V = AbstractC22354AkF.A0V(this);
            this.A01 = AbstractC22352AkD.A0R(view, R.id._name_removed__res_0x7f0b0480);
            this.A04 = (BetterTextView) view.findViewById(R.id._name_removed__res_0x7f0b1149);
            this.A03 = (BetterTextView) view.findViewById(R.id._name_removed__res_0x7f0b1143);
            C0M4 c0m4 = c273418wA0V.A00;
            Object obj = c0m4.get();
            C24750yX.A0C(obj);
            MigColorScheme migColorScheme = (MigColorScheme) obj;
            LithoView lithoView = this.A01;
            if (lithoView != null) {
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                K07 k07 = new K07(this, 25);
                C24750yX.A0G(migColorScheme, 2);
                C38431ILc c38431ILc = new C38431ILc();
                c38431ILc.A01 = fbUserSession;
                c38431ILc.A02 = migColorScheme;
                c38431ILc.A00 = k07;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A11(c38431ILc);
            }
            Object obj2 = c0m4.get();
            C24750yX.A0C(obj2);
            MigColorScheme migColorScheme2 = (MigColorScheme) obj2;
            BetterTextView betterTextView = this.A03;
            if (betterTextView == null || this.A01 == null) {
                return;
            }
            K07.A01(betterTextView, this, 26);
            BetterTextView betterTextView2 = this.A03;
            if (betterTextView2 != null) {
                AbstractC22355AkG.A16(betterTextView2, migColorScheme2);
            }
            BetterTextView betterTextView3 = this.A04;
            if (betterTextView3 != null) {
                AbstractC22355AkG.A16(betterTextView3, migColorScheme2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A00 = C18P.A0L(this);
        this.A02 = (InterfaceC44116KrM) context;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1927217714);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0641, viewGroup, false);
        C0DX.A08(259262570, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1515984093);
        super.onDestroyView();
        this.A01 = null;
        this.A04 = null;
        this.A03 = null;
        C0DX.A08(1300298395, iA02);
    }
}
