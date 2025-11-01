package com.facebook.messaging.graph.contactmanagement;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18N;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C34221GDe;
import p000X.C34245GEo;
import p000X.C34291di;
import p000X.C35123Gkx;
import p000X.C35124Gky;
import p000X.C36453HTn;
import p000X.EnumC28021Bz;
import p000X.F0B;
import p000X.FKL;
import p000X.Fh4;

/* loaded from: classes7.dex */
public final class AllContactsActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public Fh4 A01;

    private final void A1A() {
        if (this.A01 == null) {
            C35124Gky c35124Gky = new C35124Gky(this);
            C35123Gkx c35123Gkx = new C35123Gkx();
            AbstractC272018e.A05(99745);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            this.A01 = C34245GEo.A00(this, BH4(), fbUserSession, c35123Gkx, c35124Gky);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        super.A2d(fragment);
        A1A();
        if (fragment instanceof F0B) {
            ((F0B) fragment).A0C = this.A01;
        } else if (fragment instanceof C34291di) {
            ((C34291di) fragment).A06 = this.A01;
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = AbstractC22361AkM.A0B(this);
        A1A();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        ((C36453HTn) C1C7.A05(fbUserSession, 115244)).A01(this);
        setContentView(C01932._name_removed__res_0x7f1e0060);
        if (bundle == null) {
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            F0B f0b = new F0B();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putBoolean("should_show_title_bar", true);
            bundleA0G.putBoolean("should_show_index_rail", true);
            bundleA0G.putBoolean("should_update_search_bar_visibility", true);
            bundleA0G.putString("thread_nav_trigger", "icon_contact_list");
            bundleA0G.putSerializable("extra_thread_view_source", EnumC28021Bz.A0k);
            f0b.setArguments(bundleA0G);
            c0a7A0F.A0T(f0b, "all_contacts_fragment", R.id._name_removed__res_0x7f0b08fa);
            c0a7A0F.A06();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        Fh4 fh4 = this.A01;
        if (fh4 != null) {
            if (fh4.A04.A02 == FKL.A02) {
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession != null) {
                    fh4.A01(fbUserSession);
                    return;
                }
            } else {
                FbUserSession fbUserSession2 = this.A00;
                if (fbUserSession2 != null) {
                    ((C34221GDe) C1C7.A05(fbUserSession2, 99744)).A01();
                }
            }
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
        super.onBackPressed();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(572746066);
        super.onStart();
        C0DX.A07(2083490026, iA00);
    }
}
