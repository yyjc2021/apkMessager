package com.facebook.zero.messenger.free;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01914;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22364AkP;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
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
import p000X.C18O;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C36881iW;
import p000X.C37352Hoa;
import p000X.C40691qE;
import p000X.C43411vV;
import p000X.C62112rg;
import p000X.InterfaceC12540aG;
import p000X.K07;

/* loaded from: classes8.dex */
public final class AutoMessengerNuxActivity extends FbFragmentActivity {
    public TextView A00;
    public final C273418w A02 = AbstractC22354AkF.A0U(this);
    public final C273418w A04 = C273318u.A00(65997);
    public final C40691qE A06 = AbstractC36438HSt.A0o();
    public final InterfaceC12540aG A01 = AbstractC93754aD.A0K();
    public final QuickPerformanceLogger A05 = AbstractC22359AkK.A0m();
    public final AtomicInteger A07 = AbstractC36437HSs.A16();
    public final C273418w A03 = AbstractC165607oQ.A0O();
    public final C37352Hoa A08 = new C37352Hoa(this, 1);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        this.A05.markerEnd(238947189, (short) 2);
        super.A2n();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        int i;
        String string;
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0096);
        ImageView imageView = (ImageView) A2e(R.id._name_removed__res_0x7f0b01aa);
        boolean zA04 = AbstractC41985JtG.A04(this);
        int i2 = C01914.messenger_zero_chat;
        if (zA04) {
            i2 = C01914.messenger_zero_chat_night;
        }
        imageView.setImageResource(i2);
        View viewA2e = A2e(R.id._name_removed__res_0x7f0b01a9);
        if (viewA2e != null) {
            AbstractC22364AkP.A0q(viewA2e, this.A02.A00);
        }
        TextView textViewA0m = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b01a8);
        this.A00 = textViewA0m;
        if (textViewA0m != null) {
            K07.A01(textViewA0m, this, 72);
        }
        TextView textViewA0m2 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b01ab);
        if (textViewA0m2 != null) {
            AbstractC36436HSr.A0z(this, textViewA0m2, 2132018882);
            AbstractC22355AkG.A16(textViewA0m2, AbstractC165627oS.A0o(this.A02));
        }
        TextView textViewA0m3 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b01a1);
        if (textViewA0m3 != null) {
            AbstractC36438HSt.A13(this, textViewA0m3, AbstractC41985JtG.A00((C36881iW) C273418w.A0D(this.A04)), 2132018879);
            AbstractC36439HSu.A1F(textViewA0m3, this.A02.A00);
        }
        TextView textViewA0m4 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b01a4);
        C40691qE c40691qE = this.A06;
        if (c40691qE.A05("semi_auto_messenger_nux_content")) {
            if (c40691qE.A05("free_messenger_paid_photo")) {
                if (textViewA0m4 != null) {
                    i = 2132032837;
                    AbstractC36436HSr.A0z(this, textViewA0m4, i);
                    AbstractC36439HSu.A1F(textViewA0m4, this.A02.A00);
                }
            } else if (textViewA0m4 != null) {
                i = 2132032804;
                AbstractC36436HSr.A0z(this, textViewA0m4, i);
                AbstractC36439HSu.A1F(textViewA0m4, this.A02.A00);
            }
        } else if (textViewA0m4 != null) {
            i = 2132018880;
            AbstractC36436HSr.A0z(this, textViewA0m4, i);
            AbstractC36439HSu.A1F(textViewA0m4, this.A02.A00);
        }
        TextView textViewA0m5 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b01a7);
        if (textViewA0m5 != null) {
            AbstractC36436HSr.A0z(this, textViewA0m5, 2132018881);
            AbstractC36439HSu.A1F(textViewA0m5, this.A02.A00);
        }
        Intent intent = getIntent();
        if (intent != null) {
            String strA01 = AbstractC42381tc.A01(intent.getStringExtra("nux_feature"));
            A2g();
            c40691qE.A01(strA01);
        }
        InterfaceC12540aG interfaceC12540aG = this.A01;
        if (interfaceC12540aG == null) {
            throw AnonymousClass001.A0O();
        }
        C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aG, "iorg_core_flow_messenger_nux");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("carrier_id", ((C36881iW) C273418w.A0D(this.A04)).A09(C36881iW.A02()));
            try {
                string = AnonymousClass001.A15().put("product", "auto_messenger").toString();
            } catch (JSONException unused) {
                string = "";
            }
            c62112rgA0A.A7f("extra", string);
            c62112rgA0A.Beo();
        }
        String stringExtra = getIntent().getStringExtra("extra_feature_qpl_instance_key");
        if (stringExtra != null) {
            try {
                this.A07.set(Integer.parseInt(stringExtra));
            } catch (NumberFormatException e) {
                C273418w.A06(this.A03).softReport("ZeroMessengerOptinActivity", "instance key can't be resolved", e);
                this.A05.markerEnd(238951010, (short) 3);
            }
            this.A05.markerPoint(238951010, this.A07.get(), "start_nux_activity");
        }
        B3B().A06(this.A08, this);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        setTheme(C01942._name_removed__res_0x7f1f04b2);
        Window window = getWindow();
        if (window != null) {
            C0M4 c0m4 = this.A02.A00;
            AbstractC43401vU.A03(window, AbstractC22354AkF.A0i(c0m4).BHB());
            C43411vV.A02(window, AbstractC22354AkF.A0i(c0m4).BHB());
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(-482955661);
        super.onResume();
        this.A05.markerPoint(238951010, this.A07.get(), "nux_is_interactable");
        C0DX.A07(1937088488, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(926090456);
        super.onStart();
        this.A05.markerPoint(238951010, this.A07.get(), "nux_is_shown");
        C0DX.A07(1899787759, iA00);
    }
}
