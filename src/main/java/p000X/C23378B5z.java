package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.inbox.jewel.data.JewelDataProvider;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.B5z, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23378B5z extends C62082rd implements C4EI, C4IY {
    public static final String __redex_internal_original_name = "JewelFragment";
    public FbUserSession A00;
    public JewelDataProvider A01;
    public C4CP A02;
    public C33931d2 A03;
    public MigColorScheme A04;
    public C40461pg A05;
    public C41681s6 A06;
    public LithoView A07;
    public C35101fK A08;
    public final C35101fK A09 = AbstractC35081fI.A00(this, C35101fK.A0A);

    @NeverInline
    public C23378B5z() {
    }

    public static final void A01(C23378B5z c23378B5z) {
        String str;
        LithoView lithoView = c23378B5z.A07;
        if (lithoView != null) {
            C41681s6 c41681s6 = c23378B5z.A06;
            if (c41681s6 == null) {
                str = "componentContext";
            } else {
                C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
                c93934aXA05.A2S(2132024519);
                MigColorScheme migColorScheme = c23378B5z.A04;
                if (migColorScheme != null) {
                    AbstractC22357AkI.A1M(migColorScheme, c93934aXA05, false);
                    C28261DSh.A03(c93934aXA05, c23378B5z, 157);
                    AbstractC22355AkG.A1M(lithoView, c93934aXA05);
                    return;
                }
                str = "colorScheme";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        Fragment fragmentA0a;
        this.A06 = AbstractC22357AkI.A0I(this);
        this.A00 = C18P.A0L(this);
        this.A04 = AbstractC22361AkM.A0V(this);
        this.A05 = (C40461pg) C272118f.A01(65982);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        this.A01 = (JewelDataProvider) C1C7.A05(fbUserSession, 82326);
        Fragment fragmentA0a2 = this.mFragmentManager.A0a(C18M.A00(1515));
        C35101fK c35101fKA00 = null;
        if (fragmentA0a2 != null && (fragmentA0a = fragmentA0a2.getChildFragmentManager().A0a("INBOX")) != null) {
            c35101fKA00 = AbstractC35081fI.A00((C62082rd) fragmentA0a, new DN0(this, 3));
        }
        this.A08 = c35101fKA00;
    }

    @Override // p000X.C4IY
    public DrawerFolderKey Akf() {
        return new FolderNameDrawerFolderKey(EnumC28011By.A0S);
    }

    @Override // p000X.C4EI
    public void Czm(C4CP c4cp) {
        C24750yX.A0G(c4cp, 0);
        this.A02 = c4cp;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        super.onAttachFragment(fragment);
        C35101fK.A00(fragment, this.A09);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(633844503);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0239, viewGroup, false);
        C0DX.A08(-476236018, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1582906838);
        super.onDestroyView();
        this.A07 = null;
        C0DX.A08(-661490406, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onDetach() {
        int iA02 = C0DX.A02(-443545826);
        super.onDetach();
        C35101fK c35101fK = this.A08;
        if (c35101fK != null) {
            c35101fK.A02();
        }
        C0DX.A08(-649062632, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null && bundle2.getBoolean(C18M.A00(578))) {
            LithoView lithoViewA0J = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b0c13);
            this.A07 = lithoViewA0J;
            if (lithoViewA0J != null) {
                MigColorScheme migColorScheme = this.A04;
                if (migColorScheme == null) {
                    str = "colorScheme";
                } else {
                    C18P.A11(lithoViewA0J, migColorScheme);
                    A01(this);
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        AbstractC93754aD.A17(view.findViewById(R.id._name_removed__res_0x7f0b0c13));
        Context contextA0B = AbstractC93734aB.A0B(view);
        C40461pg c40461pg = this.A05;
        if (c40461pg == null) {
            str = "migColorSchemeFragmentSubscription";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        c40461pg.A01(this, new DSR(contextA0B, this));
        B4V b4v = new B4V();
        b4v.A0C = this.A03;
        b4v.A07 = new C27620Cyl(this);
        C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
        c0a7A0L.A0P(b4v, R.id._name_removed__res_0x7f0b0c12);
        c0a7A0L.A08();
    }
}
