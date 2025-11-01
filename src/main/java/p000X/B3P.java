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
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class B3P extends C62082rd {
    public static final String __redex_internal_original_name = "MigInterstitialSheetFragment";
    public MigColorScheme A00;
    public FbUserSession A01;
    public LithoView A02;

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = C18P.A0L(this);
    }

    public C22685Apl A1X() {
        return new C22685Apl(EnumC25966CLm.A03, C28261DSh.A00(this, 1), null, 60);
    }

    public C25014Bp5 A1Y() {
        MigColorScheme migColorSchemeA1Z = A1Z();
        Context contextRequireContext = requireContext();
        A1Z();
        String string = contextRequireContext.getString(2132019391);
        CAZ cazA00 = CAZ.A00(COA.A0p, null);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A5z;
        String string2 = contextRequireContext.getString(2132019385);
        String string3 = contextRequireContext.getString(2132019386);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        return new C25014Bp5(null, CJ9.A02, new BW5(BT7.A00(DFG.A00(this, 0), C18N.A0t(contextRequireContext, 2132019389), contextRequireContext.getString(2132019390), this, 1), cazA00, null, null, string, AbstractC22355AkG.A0w(new BSR(enumC34131dQ, c29v, c29t, string2, string3, null), new BSR(EnumC34131dQ.A27, c29v, c29t, contextRequireContext.getString(2132019387), contextRequireContext.getString(2132019388), null)), true, true), null, migColorSchemeA1Z, false);
    }

    public final MigColorScheme A1Z() {
        MigColorScheme migColorScheme = this.A00;
        return migColorScheme == null ? AbstractC22361AkM.A0V(this) : migColorScheme;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-933528479);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e03cf, false);
        C0DX.A08(683065568, iA02);
        return viewA0F;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-471727213);
        super.onDestroyView();
        this.A02 = null;
        C0DX.A08(2036657580, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C18P.A11(view, A1Z());
        LithoView lithoView = (LithoView) view.findViewById(R.id._name_removed__res_0x7f0b0ca1);
        C0B9.A00(lithoView, DG0.A00);
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        MigColorScheme migColorSchemeA1Z = A1Z();
        C24750yX.A0C(lithoView.A0A);
        C22685Apl c22685AplA1X = A1X();
        C25014Bp5 c25014Bp5A1Y = A1Y();
        C24750yX.A0G(migColorSchemeA1Z, 2);
        C24437Bfm c24437Bfm = new C24437Bfm();
        c24437Bfm.A00 = fbUserSession;
        c24437Bfm.A03 = migColorSchemeA1Z;
        c24437Bfm.A01 = c22685AplA1X;
        c24437Bfm.A02 = c25014Bp5A1Y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A10(c24437Bfm);
        this.A02 = lithoView;
    }
}
