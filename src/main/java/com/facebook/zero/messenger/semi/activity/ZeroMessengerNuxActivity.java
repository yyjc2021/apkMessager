package com.facebook.zero.messenger.semi.activity;

import android.os.Bundle;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.base.Preconditions;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC42381tc;
import p000X.AbstractC90794Lp;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C1O2;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2A6;
import p000X.C36881iW;
import p000X.C37352Hoa;
import p000X.C40691qE;
import p000X.C62112rg;
import p000X.InterfaceC12540aG;
import p000X.K07;

/* loaded from: classes8.dex */
public final class ZeroMessengerNuxActivity extends FbFragmentActivity {
    public TextView A00;
    public TextView A01;
    public TextView A02;
    public TextView A03;
    public TextView A04;
    public TextView A05;
    public TextView A06;
    public TextView A07;
    public InterfaceC12540aG A08;
    public FbUserSession A09;
    public AbstractC90794Lp A0A;
    public C36881iW A0B;
    public final C40691qE A0F = AbstractC36438HSt.A0o();
    public final C273418w A0C = C273518x.A00(16758);
    public final QuickPerformanceLogger A0E = AbstractC22359AkK.A0m();
    public final AtomicInteger A0G = AbstractC36437HSs.A16();
    public final C273418w A0D = AbstractC165607oQ.A0O();
    public final C37352Hoa A0H = new C37352Hoa(this, 3);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        this.A0E.markerEnd(238949807, (short) 2);
        super.A2n();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0166  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        String string;
        super.A31(bundle);
        this.A09 = AbstractC22361AkM.A0B(this);
        this.A0B = (C36881iW) AbstractC272018e.A05(65997);
        this.A0A = (AbstractC90794Lp) C272118f.A01(98397);
        this.A08 = AbstractC93754aD.A0K();
        setTheme(C01942._name_removed__res_0x7f1f04b2);
        setContentView(C01932._name_removed__res_0x7f1e0828);
        String strA01 = AbstractC42381tc.A01(getIntent().getStringExtra("extra_feature"));
        String stringExtra = getIntent().getStringExtra("extra_feature_qpl_instance_key");
        if (stringExtra != null) {
            try {
                this.A0G.set(Integer.parseInt(stringExtra));
            } catch (NumberFormatException e) {
                C273418w.A06(this.A0D).softReport("ZeroMessengerNuxActivity", "instance key can't be resolved", e);
                this.A0E.markerEnd(238947887, (short) 3);
            }
            this.A0E.markerPoint(238947887, this.A0G.get(), "start_nux_activity");
        }
        this.A03 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b08b5);
        this.A04 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b1435);
        this.A00 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b08b4);
        this.A01 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b1431);
        this.A02 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b1434);
        this.A05 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b18d0);
        this.A07 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b18d1);
        this.A06 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b1432);
        C2A6 c2a6 = (C2A6) C273418w.A0D(this.A0C);
        if (this.A09 != null) {
            boolean zA01 = c2a6.A01();
            int iA0D = AbstractC36437HSs.A0D(this.A02);
            TextView textView4 = this.A01;
            if (textView4 != null) {
                textView4.setVisibility(iA0D);
            }
            if (strA01.equals(C18M.A00(189))) {
                textView = this.A05;
            } else {
                if (strA01.equals("semi_free_messenger_nux")) {
                    TextView textView5 = this.A05;
                    if (textView5 != null) {
                        textView5.setVisibility(iA0D);
                    }
                    if (!this.A0F.A05("free_messenger_paid_photo")) {
                        TextView textView6 = this.A02;
                        if (textView6 != null) {
                            textView6.setVisibility(0);
                        }
                        textView = this.A01;
                    }
                }
                if (zA01) {
                    TextView textView7 = this.A06;
                    if (textView7 != null) {
                        textView7.setVisibility(iA0D);
                    }
                } else {
                    TextView textView8 = this.A07;
                    if (textView8 != null) {
                        textView8.setVisibility(iA0D);
                    }
                    TextView textView9 = this.A02;
                    if (textView9 != null) {
                        textView9.setVisibility(0);
                    }
                    TextView textView10 = this.A06;
                    if (textView10 != null) {
                        textView10.setVisibility(0);
                    }
                }
                C36881iW c36881iW = this.A0B;
                Preconditions.checkNotNull(c36881iW);
                String strA0G = c36881iW.A0G(C1O2.NORMAL, getString(2132021636));
                C24750yX.A0C(strA0G);
                String strA14 = AbstractC165627oS.A14(this, strA0G, 2132032828);
                textView2 = this.A03;
                if (textView2 != null) {
                    textView2.setText(strA14);
                }
                textView3 = this.A00;
                if (textView3 != null) {
                    K07.A01(textView3, this, 77);
                }
                C40691qE c40691qE = this.A0F;
                if (this.A09 != null) {
                    c40691qE.A01(strA01);
                    B3B().A06(this.A0H, this);
                    InterfaceC12540aG interfaceC12540aG = this.A08;
                    if (interfaceC12540aG == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aG, "iorg_core_flow_messenger_nux");
                    if (c62112rgA0A.isSampled()) {
                        AbstractC90794Lp abstractC90794Lp = this.A0A;
                        Preconditions.checkNotNull(abstractC90794Lp);
                        c62112rgA0A.A7f("carrier_id", abstractC90794Lp.A0E());
                        try {
                            string = AnonymousClass001.A15().put("product", c40691qE.A05("semi_free_messenger_nux") ? "semi-free messenger" : "free messenger").toString();
                        } catch (JSONException unused) {
                            string = "";
                        }
                        c62112rgA0A.A7f("extra", string);
                        c62112rgA0A.Beo();
                        return;
                    }
                    return;
                }
            }
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (zA01) {
            }
            C36881iW c36881iW2 = this.A0B;
            Preconditions.checkNotNull(c36881iW2);
            String strA0G2 = c36881iW2.A0G(C1O2.NORMAL, getString(2132021636));
            C24750yX.A0C(strA0G2);
            String strA142 = AbstractC165627oS.A14(this, strA0G2, 2132032828);
            textView2 = this.A03;
            if (textView2 != null) {
            }
            textView3 = this.A00;
            if (textView3 != null) {
            }
            C40691qE c40691qE2 = this.A0F;
            if (this.A09 != null) {
            }
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(1607482788);
        super.onResume();
        this.A0E.markerPoint(238947887, this.A0G.get(), "nux_is_interactable");
        C0DX.A07(-1289465585, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(1866120339);
        super.onStart();
        this.A0E.markerPoint(238947887, this.A0G.get(), "nux_is_shown");
        C0DX.A07(-1925981933, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        if (i == 20) {
            this.A0E.markerPoint(238947887, this.A0G.get(), "nux_ui_hidden");
        }
    }
}
