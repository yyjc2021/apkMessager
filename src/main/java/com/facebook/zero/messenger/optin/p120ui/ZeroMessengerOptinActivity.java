package com.facebook.zero.messenger.optin.p120ui;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$drawable.C01914;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22364AkP;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC41985JtG;
import p000X.AbstractC42381tc;
import p000X.AbstractC43401vU;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C36881iW;
import p000X.C37352Hoa;
import p000X.C40691qE;
import p000X.C43411vV;
import p000X.C62112rg;
import p000X.InterfaceC12540aG;
import p000X.ViewOnClickListenerC42239Jzw;

/* loaded from: classes8.dex */
public final class ZeroMessengerOptinActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public final C273418w A03 = AbstractC22354AkF.A0U(this);
    public final C273418w A06 = C273318u.A00(65997);
    public final C273418w A02 = C273318u.A00(115150);
    public final C40691qE A07 = AbstractC36438HSt.A0o();
    public final C273418w A01 = C273518x.A00(32773);
    public final C273418w A04 = AbstractC165607oQ.A0L();
    public final AtomicInteger A08 = AbstractC36437HSs.A16();
    public final C273418w A05 = AbstractC165607oQ.A0O();
    public final C37352Hoa A09 = new C37352Hoa(this, 2);

    /* JADX WARN: Removed duplicated region for block: B:102:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0151 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x012f  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        String strA0f;
        String string;
        int i;
        View viewA2e;
        TextView textViewA0m;
        String stringExtra;
        String string2;
        super.A31(bundle);
        this.A00 = AbstractC22361AkM.A0B(this);
        setTheme(C01942._name_removed__res_0x7f1f04b2);
        setContentView(C01932._name_removed__res_0x7f1e042c);
        String strA01 = AbstractC42381tc.A01(getIntent().getStringExtra("extra_feature"));
        C0M4 c0m4 = this.A06.A00;
        String strA00 = AbstractC41985JtG.A00((C36881iW) c0m4.get());
        View viewA2e2 = A2e(R.id._name_removed__res_0x7f0b0ff7);
        C0M4 c0m42 = this.A03.A00;
        AbstractC22364AkP.A0q(viewA2e2, c0m42);
        ImageView imageView = (ImageView) A2e(R.id._name_removed__res_0x7f0b09c3);
        boolean zA04 = AbstractC41985JtG.A04(this);
        int i2 = C01914.messenger_zero_chat;
        if (zA04) {
            i2 = C01914.messenger_zero_chat_night;
        }
        imageView.setImageResource(i2);
        AbstractC22355AkG.A16(AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b1007), AbstractC22354AkF.A0i(c0m42));
        TextView textViewA0m2 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b0e3f);
        TextView textViewA0m3 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b0e40);
        if (strA00.length() == 0) {
            finish();
        }
        if (strA01.equals(C18M.A00(190))) {
            strA0f = C18O.A0f(this, strA00, 2132022865);
            i = 2132022866;
        } else {
            if (!strA01.equals(C18M.A00(242))) {
                strA0f = "";
                string = "";
                if (strA0f.length() > 0 || string.length() <= 0) {
                    finish();
                } else {
                    if (textViewA0m2 != null) {
                        textViewA0m2.setText(strA0f);
                    }
                    textViewA0m3.setText(string);
                }
                AbstractC36439HSu.A1F(textViewA0m2, c0m42);
                AbstractC36439HSu.A1F(textViewA0m3, c0m42);
                AppCompatImageView appCompatImageView = (AppCompatImageView) A2e(R.id._name_removed__res_0x7f0b0964);
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) A2e(R.id._name_removed__res_0x7f0b0209);
                AbstractC41985JtG.A02(appCompatImageView, this);
                AbstractC41985JtG.A02(appCompatImageView2, this);
                TextView textViewA0m4 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b166d);
                AbstractC36439HSu.A1F(textViewA0m4, c0m42);
                AbstractC41985JtG.A01(AbstractC22353AkE.A08(this), textViewA0m4, AbstractC22354AkF.A0i(c0m42));
                viewA2e = A2e(R.id._name_removed__res_0x7f0b18d4);
                if (viewA2e != null) {
                    boolean zA042 = AbstractC41985JtG.A04(this);
                    int i3 = C01903.button_primary_normal;
                    if (zA042) {
                        i3 = C01903.button_primary_normal_dark;
                    }
                    viewA2e.setBackground(getDrawable(i3));
                    viewA2e.setOnClickListener(new ViewOnClickListenerC42239Jzw(this, strA00, strA01, 1));
                }
                textViewA0m = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b18d7);
                if (textViewA0m != null) {
                    textViewA0m.setTextColor(AbstractC22354AkF.A0i(c0m42).B7L());
                    textViewA0m.setOnClickListener(new ViewOnClickListenerC42239Jzw(this, strA00, strA01, 2));
                }
                stringExtra = getIntent().getStringExtra("extra_feature_qpl_instance_key");
                if (stringExtra != null) {
                    try {
                        this.A08.set(Integer.parseInt(stringExtra));
                    } catch (NumberFormatException e) {
                        C273418w.A06(this.A05).softReport("ZeroMessengerOptinActivity", "instance key can't be resolved", e);
                        C273418w.A0C(this.A04).markerEnd(238958692, (short) 3);
                    }
                    C273418w.A0C(this.A04).markerPoint(238958692, this.A08.get(), "start_nux_activity");
                }
                AbstractC41985JtG.A03(C273418w.A0C(this.A04), strA00, strA01, 238958692, this.A08.get());
                B3B().A06(this.A09, this);
                if (this.A00 != null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
                if (interfaceC12540aGA0K == null) {
                    throw AnonymousClass001.A0O();
                }
                C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aGA0K, "iorg_core_flow_messenger_nux");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("carrier_id", ((C36881iW) c0m4.get()).A09(C36881iW.A02()));
                    try {
                        string2 = AnonymousClass001.A15().put("product", strA01).toString();
                    } catch (JSONException unused) {
                        string2 = "";
                    }
                    c62112rgA0A.A7f("extra", string2);
                    c62112rgA0A.Beo();
                    return;
                }
                return;
            }
            strA0f = C18O.A0f(this, strA00, 2132032811);
            i = 2132032812;
        }
        string = getString(i);
        if (strA0f.length() > 0) {
            finish();
        }
        AbstractC36439HSu.A1F(textViewA0m2, c0m42);
        AbstractC36439HSu.A1F(textViewA0m3, c0m42);
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) A2e(R.id._name_removed__res_0x7f0b0964);
        AppCompatImageView appCompatImageView22 = (AppCompatImageView) A2e(R.id._name_removed__res_0x7f0b0209);
        AbstractC41985JtG.A02(appCompatImageView3, this);
        AbstractC41985JtG.A02(appCompatImageView22, this);
        TextView textViewA0m42 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b166d);
        AbstractC36439HSu.A1F(textViewA0m42, c0m42);
        AbstractC41985JtG.A01(AbstractC22353AkE.A08(this), textViewA0m42, AbstractC22354AkF.A0i(c0m42));
        viewA2e = A2e(R.id._name_removed__res_0x7f0b18d4);
        if (viewA2e != null) {
        }
        textViewA0m = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b18d7);
        if (textViewA0m != null) {
        }
        stringExtra = getIntent().getStringExtra("extra_feature_qpl_instance_key");
        if (stringExtra != null) {
        }
        AbstractC41985JtG.A03(C273418w.A0C(this.A04), strA00, strA01, 238958692, this.A08.get());
        B3B().A06(this.A09, this);
        if (this.A00 != null) {
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        setTheme(C01942._name_removed__res_0x7f1f04b2);
        Window window = getWindow();
        if (window != null) {
            C0M4 c0m4 = this.A03.A00;
            AbstractC43401vU.A03(window, AbstractC22354AkF.A0i(c0m4).BHB());
            C43411vV.A02(window, AbstractC22354AkF.A0i(c0m4).BHB());
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(-756206139);
        super.onResume();
        C273418w.A0C(this.A04).markerPoint(238958692, this.A08.get(), "nux_is_interactable");
        C0DX.A07(750067684, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(148466271);
        super.onStart();
        C273418w.A0C(this.A04).markerPoint(238958692, this.A08.get(), "nux_is_shown");
        C0DX.A07(-1383143516, iA00);
    }
}
