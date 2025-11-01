package com.facebook.auth.login.p006ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.Iterator;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22356AkH;
import p000X.AbstractC29281Ij;
import p000X.AbstractC36439HSu;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass066;
import p000X.AnonymousClass497;
import p000X.C09D;
import p000X.C09E;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0NH;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C125865w9;
import p000X.C18N;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C34820Gfu;
import p000X.C46960MYe;
import p000X.InterfaceC50578Oat;
import p000X.InterfaceC83863v3;
import p000X.LL8;
import p000X.LZ3;
import p000X.N1H;
import p000X.OT3;

/* loaded from: classes9.dex */
public final class PasswordCredentialsFragment extends AuthFragmentBase implements InterfaceC83863v3, InterfaceC50578Oat {
    public static final String A0D = PasswordCredentialsFragment.class.toString();
    public int A00;
    public PasswordCredentials A01;
    public C46960MYe A02;
    public FbUserSession A03;
    public LL8 A04;
    public C125865w9 A05;
    public Boolean A06;
    public OT3 A07;
    public final AnonymousClass497 A08 = (AnonymousClass497) C272118f.A01(65648);
    public final C0M4 A0C = AbstractC93744aC.A0G();
    public final C0M4 A09 = C271818c.A00(67732);
    public final C0M4 A0B = AbstractC36439HSu.A0Q();
    public final C0M4 A0A = C271918d.A00(98420);

    public static void A01(PasswordCredentialsFragment passwordCredentialsFragment, Throwable th, int i) {
        if (i != 400 && i != 401 && i != 405 && i != 407 && i != 613) {
            C0NH c0nhA0I = C18N.A0I(passwordCredentialsFragment.A0C);
            C09E c09eA01 = C09D.A01(AbstractC10760Rg.A0V("PasswordCredentialsFragment_", i), AbstractC10760Rg.A0V("login error: ", i));
            c09eA01.A04 = th;
            c09eA01.A00 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
            c0nhA0I.DBH(new C09D(c09eA01));
        }
        LZ3 lz3 = new LZ3(passwordCredentialsFragment.requireContext(), 0);
        lz3.A00 = 0;
        Iterator it = lz3.iterator();
        if (it.hasNext()) {
            AbstractC44815L6u.A1R(it);
            throw C0RU.createAndThrow();
        }
    }

    @Override // com.facebook.auth.login.p006ui.AuthFragmentBase, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A03 = AbstractC44815L6u.A0B(this);
        this.A02 = (C46960MYe) C272118f.A01(101240);
        this.A06 = (Boolean) C272118f.A01(131142);
        this.A05 = (C125865w9) AbstractC22356AkH.A0l(this, 49309);
        LL8 ll8A08 = AbstractC44811L6q.A08(this, "authenticateOperation");
        this.A04 = ll8A08;
        N1H.A00(ll8A08, this, 1);
        if (bundle != null) {
            this.A01 = (PasswordCredentials) bundle.getParcelable("passwordCredentials");
            this.A00 = bundle.getInt("userAuthFailureCount", 0);
        }
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "login_screen";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(-166066797);
        super.onActivityCreated(bundle);
        AbstractC44811L6q.A0z(this.A02.A01, "com.facebook.orca.login.AuthStateMachineMonitor.SHOWING_LOGIN_UI");
        C0DX.A08(147969762, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1 && intent != null) {
            String stringExtra = intent.getStringExtra("account_user_id");
            String stringExtra2 = intent.getStringExtra("account_password");
            if (AbstractC29281Ij.A0D(stringExtra, stringExtra2)) {
                return;
            }
            PasswordCredentials passwordCredentials = new PasswordCredentials(stringExtra, C0RG.A0P, stringExtra2);
            C34820Gfu c34820Gfu = new C34820Gfu(requireContext(), 2132024909);
            if (this.A04.A1T()) {
                return;
            }
            this.A01 = passwordCredentials;
            this.A08.DDJ();
            Bundle bundleA07 = AbstractC44814L6t.A07(passwordCredentials);
            this.A04.A1S(c34820Gfu);
            LL8 ll8 = this.A04;
            FbUserSession fbUserSession = this.A03;
            AnonymousClass066.A00(fbUserSession);
            ll8.A1R(bundleA07, fbUserSession, this.A06.booleanValue() ? "auth_password_work" : "auth_password");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-919208200);
        View viewA1a = A1a(InterfaceC50578Oat.class);
        this.A07 = (OT3) viewA1a;
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            String string = bundle2.getString("orca:authparam:phone");
            if (string != null) {
                this.A07.setUser(string, bundle2.getString("orca:authparam:name", ""), bundle2.getString("orca:authparam:photourl", ""), !bundle2.getBoolean("orca:authparam:require_specific_account", false));
            }
            bundle2.getBoolean("orca:authparam:from_registration", false);
        }
        C0DX.A08(2058443657, iA02);
        return viewA1a;
    }

    @Override // com.facebook.auth.login.p006ui.AuthFragmentBase, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("passwordCredentials", this.A01);
        bundle.putInt("userAuthFailureCount", this.A00);
    }
}
