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
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B49 extends C62082rd {
    public static final C27409CuW A06 = new C27409CuW();
    public static final String __redex_internal_original_name = "DisappearingMessageNuxFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public LithoView A02;
    public CTS A03;
    public final C273418w A04 = C273318u.A00(82122);
    public final C273418w A05 = AbstractC22354AkF.A0V(this);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
        C273418w.A0G(this.A04);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        Context contextRequireContext = requireContext();
        CTS cts = new CTS();
        cts.A01 = fbUserSession;
        cts.A00 = contextRequireContext;
        cts.A02 = C273318u.A01(contextRequireContext, 68481);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = cts;
        DN0.A00(this, 6);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1443697907);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e01ab, false);
        C0DX.A08(-2108135268, iA02);
        return viewA0F;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = new C112925Rc(view);
        LithoView lithoViewA0J = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b06d7);
        this.A02 = lithoViewA0J;
        if (lithoViewA0J != null) {
            lithoViewA0J.setImportantForAccessibility(2);
        }
        LithoView lithoView = this.A02;
        if (lithoView != null) {
            C26u c26uA00 = C26D.A00(AbstractC22352AkD.A0O(lithoView));
            c26uA00.A0K();
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                C0M4 c0m4 = this.A05.A00;
                MigColorScheme migColorSchemeA0i = AbstractC22354AkF.A0i(c0m4);
                CTS cts = this.A03;
                if (cts != null) {
                    String strA0t = C18N.A0t(cts.A00, 2132021689);
                    CTS cts2 = this.A03;
                    if (cts2 != null) {
                        FbUserSession fbUserSession2 = this.A00;
                        if (fbUserSession2 != null) {
                            C273418w.A0G(cts2.A02);
                            String strA0t2 = C18N.A0t(cts2.A00, C113375Tn.A03(fbUserSession2) ? 2132021687 : 2132021688);
                            C273418w.A0G(cts2.A02);
                            C0MK c0mk = new C0MK(strA0t2, C18N.A0t(cts2.A00, C113375Tn.A03(fbUserSession2) ? 2132021685 : 2132021686), EnumC34131dQ.A7J);
                            String strA0t3 = C18N.A0t(cts2.A00, 2132021693);
                            C273418w.A0G(cts2.A02);
                            C0MK c0mk2 = new C0MK(strA0t3, C18N.A0t(cts2.A00, C113375Tn.A03(fbUserSession2) ? 2132021691 : 2132021692), EnumC34131dQ.A4k);
                            C273418w.A0G(cts2.A02);
                            String strA0t4 = C18N.A0t(cts2.A00, C113375Tn.A03(cts2.A01) ? 2132021696 : 2132021697);
                            C273418w.A0G(cts2.A02);
                            List listA1H = AbstractC16250gj.A1H(c0mk, c0mk2, new C0MK(strA0t4, C18N.A0t(cts2.A00, C113375Tn.A03(fbUserSession2) ? 2132021694 : 2132021695), EnumC34131dQ.A6m));
                            CTS cts3 = this.A03;
                            if (cts3 != null) {
                                if (this.A00 != null) {
                                    String strA0t5 = C18N.A0t(cts3.A00, 2132021690);
                                    MigColorScheme migColorSchemeA0i2 = AbstractC22354AkF.A0i(c0m4);
                                    C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
                                    AbstractC22353AkE.A1O(c33291beA0Z, C01903.messenger_disappearing_messages_interstitial);
                                    int iA03 = AbstractC22362AkN.A03(c33291beA0Z, migColorSchemeA0i2, C01903.messenger_disappearing_messages_interstitial_dark);
                                    C22387Akn c22387Akn = new C22387Akn(this, 30);
                                    C24750yX.A0G(migColorSchemeA0i, 2);
                                    C24736Bkb c24736Bkb = new C24736Bkb();
                                    c24736Bkb.A02 = fbUserSession;
                                    c24736Bkb.A03 = migColorSchemeA0i;
                                    c24736Bkb.A05 = strA0t;
                                    c24736Bkb.A06 = listA1H;
                                    c24736Bkb.A00 = 2132021684;
                                    c24736Bkb.A04 = strA0t5;
                                    c24736Bkb.A01 = iA03;
                                    c24736Bkb.A07 = c22387Akn;
                                    lithoView.A10(AbstractC165617oR.A0G(c26uA00, c24736Bkb));
                                    return;
                                }
                            }
                        }
                        C24750yX.A0O("fbUserSession");
                    }
                }
                C24750yX.A0O("disappearingMessageNuxContentCreator");
            } else {
                C24750yX.A0O("fbUserSession");
            }
            throw C0RU.createAndThrow();
        }
    }
}
