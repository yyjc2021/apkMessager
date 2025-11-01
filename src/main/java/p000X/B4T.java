package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.games.nativetos.kcomponents.GamingLoginNativeToSComponent;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B4T extends C62082rd {
    public static final String __redex_internal_original_name = "GamingLoginNativeToSLithoFragment";
    public MJ1 A00;
    public FbUserSession A01;
    public DialogC37896Hzm A02;
    public E9G A03;
    public E78 A04;
    public LithoView A05;
    public LithoView A06;
    public LithoView A07;
    public LithoView A08;
    public C48215Mw4 A09;
    public boolean A0A;
    public C27614Cyd A0B;
    public final C273418w A0C = AbstractC165607oQ.A0O();

    private final void A01() {
        AbstractC93754aD.A17(this.mView);
        try {
            C0A7 c0a7A0H = AbstractC22353AkE.A0H(this);
            c0a7A0H.A0L(this);
            c0a7A0H.A07();
        } catch (NullPointerException e) {
            C273418w.A06(this.A0C).softReport("fb_gaming_login_native_tos_screen_litho", "GamingLoginNativeToSLithoFragment is already destroyed", e);
        }
    }

    public static final void A02(B4T b4t) {
        try {
            DialogC37896Hzm dialogC37896Hzm = b4t.A02;
            if (dialogC37896Hzm != null) {
                dialogC37896Hzm.dismiss();
            }
            b4t.A02 = null;
        } catch (IllegalArgumentException e) {
            C273418w.A06(b4t.A0C).softReport("fb_gaming_login_native_tos_screen_litho", "QuicksilverStartScreenOverlayActivity is already destroyed, no need to dismiss Progress dialog here", e);
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = C18P.A0L(this);
    }

    public final void A1X() {
        E9G e9g;
        C27614Cyd c27614Cyd = this.A0B;
        String str = "gamingLoginNativeToSContextController";
        if (c27614Cyd != null) {
            String str2 = c27614Cyd.A05;
            String str3 = c27614Cyd.A04;
            EnumC46568MFv enumC46568MFv = c27614Cyd.A01;
            if (enumC46568MFv != null) {
                if (enumC46568MFv == EnumC46568MFv.A02 && str2 != null && str3 != null && (e9g = this.A03) != null) {
                    e9g.CcL(str2, str3);
                }
                E9G e9g2 = this.A03;
                if (e9g2 != null) {
                    e9g2.CKG();
                }
                A01();
                return;
            }
            str = "selectedProfileType";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-750822956);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0264, false);
        C0DX.A08(311841300, iA02);
        return viewA0F;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        FbUserSession fbUserSession;
        EnumC25981CMb enumC25981CMb;
        String str2;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Context context = getContext();
        if (context == null) {
            throw AnonymousClass001.A0O();
        }
        this.A08 = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b0936);
        this.A07 = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b0f44);
        this.A05 = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b0f41);
        this.A06 = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b0f42);
        C27614Cyd c27614Cyd = (C27614Cyd) C28231Dh.A01(context, 82423);
        this.A0B = c27614Cyd;
        if (c27614Cyd == null) {
            str2 = "gamingLoginNativeToSContextController";
        } else {
            c27614Cyd.A07 = AbstractC93734aB.A1C(this);
            LithoView lithoView = this.A08;
            if (lithoView != null) {
                GamingLoginNativeToSComponent gamingLoginNativeToSComponent = null;
                try {
                    fbUserSession = this.A01;
                } catch (NullPointerException e) {
                    e = e;
                    str = "GamingLoginNativeToSLithoFragment isn't destroyed properly in previous session which causes NPE";
                    A01();
                    C273418w.A06(this.A0C).softReport("fb_gaming_login_native_tos_screen_litho", str, e);
                    lithoView.A10(gamingLoginNativeToSComponent);
                    return;
                } catch (Exception e2) {
                    e = e2;
                    if (getActivity() != null) {
                        AbstractC22353AkE.A1B(this);
                    }
                    str = "GamingLoginNativeToSLithoFragment isn't initialized properly due to unknown issue";
                    C273418w.A06(this.A0C).softReport("fb_gaming_login_native_tos_screen_litho", str, e);
                    lithoView.A10(gamingLoginNativeToSComponent);
                    return;
                }
                if (fbUserSession == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                C48215Mw4 c48215Mw4 = this.A09;
                MJ1 mj1 = this.A00;
                boolean z = this.A0A;
                C27483Cvs c27483Cvs = new C27483Cvs(context, this);
                E78 e78 = this.A04;
                GamingLoginNativeToSComponent gamingLoginNativeToSComponent2 = new GamingLoginNativeToSComponent();
                gamingLoginNativeToSComponent2.A04 = fbUserSession;
                gamingLoginNativeToSComponent2.A09 = c48215Mw4;
                gamingLoginNativeToSComponent2.A01 = mj1;
                gamingLoginNativeToSComponent2.A0A = z;
                gamingLoginNativeToSComponent2.A06 = c27483Cvs;
                gamingLoginNativeToSComponent2.A07 = e78;
                gamingLoginNativeToSComponent2.A05 = CallerContext.A0B(AbstractC93734aB.A1G(GamingLoginNativeToSComponent.class).toString());
                gamingLoginNativeToSComponent2.A08 = AbstractC22354AkF.A09();
                if (c48215Mw4 == null || (enumC25981CMb = c48215Mw4.A09) == null) {
                    enumC25981CMb = EnumC25981CMb.PORTRAIT;
                }
                gamingLoginNativeToSComponent2.A00 = enumC25981CMb;
                gamingLoginNativeToSComponent2.A02 = enumC25981CMb == EnumC25981CMb.PORTRAIT ? CNG.PORTRAIT : CNG.LANDSCAPE;
                gamingLoginNativeToSComponent2.A03 = (c48215Mw4 == null || !c48215Mw4.A0u) ? CNH.INSTANT_GAME : CNH.CLOUD_GAME;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                gamingLoginNativeToSComponent = gamingLoginNativeToSComponent2;
                lithoView.A10(gamingLoginNativeToSComponent);
                return;
            }
            str2 = "nativeToSLithoViewContainer";
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }
}
