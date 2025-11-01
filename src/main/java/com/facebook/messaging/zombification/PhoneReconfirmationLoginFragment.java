package com.facebook.messaging.zombification;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.base.fragment.AbstractNavigableFragment;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.litho.LithoView;
import com.facebook.messaging.phoneconfirmation.protocol.PhoneNumberParam;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36439HSu;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44814L6t;
import p000X.C0C4;
import p000X.C0CO;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C125865w9;
import p000X.C18O;
import p000X.C272118f;
import p000X.C46960MYe;
import p000X.C48778Naq;
import p000X.C93914aV;
import p000X.C93934aX;
import p000X.ECF;
import p000X.InterfaceC83863v3;
import p000X.LFS;
import p000X.LL8;
import p000X.NGg;
import p000X.ViewOnClickListenerC48818NbV;

/* loaded from: classes9.dex */
public final class PhoneReconfirmationLoginFragment extends AbstractNavigableFragment implements InterfaceC83863v3, CallerContextable {
    public Button A00;
    public Button A01;
    public EditText A02;
    public TextView A03;
    public TextView A04;
    public C46960MYe A05;
    public FbDraweeView A06;
    public LL8 A07;
    public PhoneNumberParam A08;
    public NGg A09;
    public C125865w9 A0A;
    public User A0B;
    public String A0C;
    public boolean A0D;
    public TextView A0E;
    public final C0M4 A0G = AbstractC36439HSu.A0Q();
    public final C0M4 A0F = AbstractC44814L6t.A0J(this);

    public static void A01(PhoneReconfirmationLoginFragment phoneReconfirmationLoginFragment) {
        phoneReconfirmationLoginFragment.A09.A03("phone_reconfirmation_fb_login_screen", "phone_reconfirmation_forgot_password_click_event");
        AbstractC44811L6q.A0t((Intent) AbstractC272018e.A05(101243), phoneReconfirmationLoginFragment, AbstractC36435HSq.A10(phoneReconfirmationLoginFragment.A0G).A02());
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A09 = (NGg) AbstractC272018e.A05(132384);
        this.A05 = (C46960MYe) C272118f.A01(101240);
        this.A0A = (C125865w9) AbstractC22356AkH.A0l(this, 49309);
        setHasOptionsMenu(true);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "phone_reconfirmation_fb_login_screen";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(-399047731);
        super.onActivityCreated(bundle);
        AbstractC44811L6q.A0z(this.A05.A01, "com.facebook.orca.login.AuthStateMachineMonitor.SHOWING_LOGIN_UI");
        C0DX.A08(830962112, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(2041748140);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e063a);
        C0DX.A08(1976175888, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            return A1Z();
        }
        return false;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        User user = this.A0B;
        boolean z = this.A0D;
        PhoneNumberParam phoneNumberParam = this.A08;
        String str = this.A0C;
        bundle.putParcelable("matched_facebook_user", user);
        bundle.putBoolean("should_allow_account_reactivation_key", z);
        if (phoneNumberParam != null) {
            bundle.putParcelable("phone_number", phoneNumberParam);
        }
        if (str != null) {
            bundle.putString("confirmation_code", str);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(4:6|(1:8)|9|(1:11))|12|(4:18|(1:20)|23|(2:25|26)(2:27|28))(1:16)|17|30|21|22|23|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0142  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        FbDraweeView fbDraweeView;
        String strA06;
        boolean z;
        super.onViewCreated(view, bundle);
        C18O.A0C().A05(this);
        this.A09.A02("phone_reconfirmation_fb_login_screen");
        if (bundle != null || (bundle = this.mArguments) != null) {
            this.A0B = (User) bundle.getParcelable("matched_facebook_user");
            this.A0D = bundle.getBoolean("should_allow_account_reactivation_key");
            if (bundle.containsKey("phone_number")) {
                this.A08 = (PhoneNumberParam) bundle.getParcelable("phone_number");
            }
            if (bundle.containsKey("confirmation_code")) {
                this.A0C = bundle.getString("confirmation_code");
            }
        }
        C0CO.A02(this.A0B);
        this.A06 = (FbDraweeView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b121f);
        this.A0E = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b1129);
        this.A04 = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b0f3e);
        this.A02 = (EditText) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b10b6);
        this.A00 = (Button) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b05a8);
        this.A03 = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b08e4);
        this.A01 = (Button) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0f7c);
        this.A0E.setText(AbstractC22356AkH.A0q(this, AbstractC22360AkL.A0q(requireContext()), 2132030431));
        LithoView lithoViewA0J = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b0ca0);
        C93934aX c93934aXA05 = C93914aV.A05(lithoViewA0J.A0A);
        c93934aXA05.A2c(false);
        c93934aXA05.A2T(ECF.A0v(this.A0F));
        c93934aXA05.A2S(2132024903);
        LFS.A00(c93934aXA05, this, 11);
        AbstractC22355AkG.A1M(lithoViewA0J, c93934aXA05);
        this.A04.setText(this.A0B.A0a.A00());
        PicSquare picSquareA04 = this.A0B.A04();
        if (picSquareA04 == null || picSquareA04.A00(this.A06.getWidth()) == null) {
            if (this.A0B.A06() != null) {
                fbDraweeView = this.A06;
                strA06 = this.A0B.A06();
            }
            C48778Naq.A00(this.A02, this, 16);
            ViewOnClickListenerC48818NbV.A01(this.A00, this, 111);
            ViewOnClickListenerC48818NbV.A01(this.A03, this, 112);
            z = this.A0D;
            Button button = this.A01;
            if (z) {
                button.setVisibility(8);
                return;
            } else {
                button.setVisibility(0);
                ViewOnClickListenerC48818NbV.A01(this.A01, this, 113);
                return;
            }
        }
        fbDraweeView = this.A06;
        strA06 = picSquareA04.A00(fbDraweeView.getWidth()).url;
        Uri uriA04 = null;
        uriA04 = C0C4.A04(strA06);
        fbDraweeView.A08(uriA04, CallerContext.A06(PhoneReconfirmationLoginFragment.class));
        C48778Naq.A00(this.A02, this, 16);
        ViewOnClickListenerC48818NbV.A01(this.A00, this, 111);
        ViewOnClickListenerC48818NbV.A01(this.A03, this, 112);
        z = this.A0D;
        Button button2 = this.A01;
        if (z) {
        }
    }
}
