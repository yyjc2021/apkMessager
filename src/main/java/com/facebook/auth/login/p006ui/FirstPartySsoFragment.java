package com.facebook.auth.login.p006ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.base.fragment.AbstractNavigableFragment;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.fblibraries.fblogin.SsoSource;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC22356AkH;
import p000X.AbstractC28351Dx;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44815L6u;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.AnonymousClass497;
import p000X.C02P;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C0y7;
import p000X.C125865w9;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C34820Gfu;
import p000X.C45213LZx;
import p000X.C46960MYe;
import p000X.C47915MqQ;
import p000X.C56S;
import p000X.C56X;
import p000X.InterfaceC50503OVu;
import p000X.InterfaceC50576Oar;
import p000X.InterfaceC83863v3;
import p000X.LL8;
import p000X.OWE;

/* loaded from: classes9.dex */
public final class FirstPartySsoFragment extends AuthFragmentBase implements InterfaceC83863v3, InterfaceC50576Oar {
    public C46960MYe A00;
    public InterfaceC50503OVu A01;
    public FbUserSession A02;
    public C02P A03;
    public FirstPartySsoSessionInfo A04;
    public C125865w9 A05;
    public LL8 A06;
    public final AnonymousClass497 A07 = (AnonymousClass497) C272118f.A01(65648);
    public final C0M4 A0A = C271818c.A00(101241);
    public final C0M4 A08 = C271918d.A00(49457);
    public final C0M4 A09 = C271818c.A00(16474);

    public static void A01(FirstPartySsoFragment firstPartySsoFragment) {
        FirstPartySsoSessionInfo firstPartySsoSessionInfo;
        if (((AbstractNavigableFragment) firstPartySsoFragment).A02) {
            return;
        }
        if (firstPartySsoFragment.A07.Ax1() != ViewerContext.A01) {
            C46960MYe c46960MYe = firstPartySsoFragment.A00;
            AnonymousClass066.A00(firstPartySsoFragment.A02);
            c46960MYe.A00();
            firstPartySsoFragment.A1Y(AnonymousClass001.A08("com.facebook.orca.login.AuthStateMachineMonitor.AUTH_COMPLETE"));
            return;
        }
        firstPartySsoFragment.A09.get();
        if (!AbstractC28351Dx.A01 && A03(firstPartySsoFragment, C271918d.A00(100727))) {
            C02P c02p = firstPartySsoFragment.A03;
            C02P c02p2 = C02P.A0Q;
            FirstPartySsoSessionInfo firstPartySsoSessionInfoA02 = (c02p == c02p2 || c02p == C02P.A0j) ? ((C56S) firstPartySsoFragment.A08.get()).A02() : C47915MqQ.A00(firstPartySsoFragment.getContext(), (C47915MqQ) firstPartySsoFragment.A0A.get());
            firstPartySsoFragment.A04 = firstPartySsoSessionInfoA02;
            if (firstPartySsoSessionInfoA02 != null) {
                InterfaceC50503OVu interfaceC50503OVu = firstPartySsoFragment.A01;
                if (interfaceC50503OVu != null) {
                    interfaceC50503OVu.setSsoSessionInfo(firstPartySsoSessionInfoA02);
                }
                Context context = firstPartySsoFragment.getContext();
                C24750yX.A0G(context, 0);
                boolean zExists = C0y7.A00(context, true).exists();
                if (firstPartySsoFragment.A03 == c02p2 && zExists && (firstPartySsoSessionInfo = firstPartySsoFragment.A04) != null) {
                    SsoSource ssoSource = firstPartySsoSessionInfo.A04;
                    if (ssoSource.A01 == 1 && ssoSource.A03.equals(AnonymousClass000.A00(14))) {
                        A02(firstPartySsoFragment, new C34820Gfu(firstPartySsoFragment.getContext(), 2132024909));
                        return;
                    }
                    return;
                }
                return;
            }
        }
        firstPartySsoFragment.A1b();
        throw C0RU.createAndThrow();
    }

    public static void A02(FirstPartySsoFragment firstPartySsoFragment, OWE owe) {
        if (firstPartySsoFragment.A06.A1T()) {
            return;
        }
        firstPartySsoFragment.A07.DDJ();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("accessToken", firstPartySsoFragment.A04.A05);
        firstPartySsoFragment.A06.A1S(owe);
        LL8 ll8 = firstPartySsoFragment.A06;
        FbUserSession fbUserSession = firstPartySsoFragment.A02;
        AnonymousClass066.A00(fbUserSession);
        ll8.A1R(bundleA0G, fbUserSession, "auth_sso");
    }

    public static boolean A03(FirstPartySsoFragment firstPartySsoFragment, C0M4 c0m4) {
        if (!AnonymousClass001.A1U(c0m4.get())) {
            return false;
        }
        C02P c02p = firstPartySsoFragment.A03;
        if (c02p == C02P.A0Q || c02p == C02P.A0j) {
            C56S c56s = (C56S) firstPartySsoFragment.A08.get();
            AnonymousClass066.A00(firstPartySsoFragment.A02);
            return c56s.A02() != null;
        }
        C47915MqQ c47915MqQ = (C47915MqQ) firstPartySsoFragment.A0A.get();
        Context context = firstPartySsoFragment.getContext();
        Iterator it = c47915MqQ.A01.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            ArrayList arrayListA02 = C56X.A02(c47915MqQ.A00, context, new SsoSource(0, strA0h));
            if (!arrayListA02.isEmpty() && arrayListA02.get(0) != null) {
                return true;
            }
            C18960nH.A0O("SSO", "User is not logged into %s, or there was an error retrieving the session.", strA0h);
        }
        return false;
    }

    @Override // com.facebook.auth.login.p006ui.AuthFragmentBase, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A02 = AbstractC44815L6u.A0B(this);
        this.A03 = (C02P) AbstractC93734aB.A11();
        this.A00 = (C46960MYe) C272118f.A01(101240);
        this.A05 = (C125865w9) AbstractC22356AkH.A0l(this, 49309);
        LL8 ll8A08 = AbstractC44811L6q.A08(this, "authenticateOperation");
        this.A06 = ll8A08;
        ll8A08.A00 = new C45213LZx(this, C271918d.A00(100727), 0);
        C18960nH.A0F("FirstPartySsoFragment", "onFragmentCreate");
        A1b();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "login_sso";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(-1111391244);
        super.onActivityCreated(bundle);
        A01(this);
        C0DX.A08(1635220861, iA02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(14290412);
        if (super.A02) {
            C0DX.A08(-294573846, iA02);
            return null;
        }
        View viewA1a = A1a(InterfaceC50576Oar.class);
        this.A01 = (InterfaceC50503OVu) viewA1a;
        C0DX.A08(-980408966, iA02);
        return viewA1a;
    }
}
