package com.facebook.zero.internal;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewStub;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.secure.strictmodedi.StrictModeDI;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.AnonymousClass539;
import p000X.C0C4;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C1BN;
import p000X.C1MV;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C34159G9w;
import p000X.C36881iW;
import p000X.C42039JuN;
import p000X.C42131JyC;
import p000X.C55U;
import p000X.C57462ho;
import p000X.ECF;
import p000X.InterfaceC90234Iy;
import p000X.JSE;
import p000X.K07;
import p000X.K0A;
import p000X.KTW;
import p000X.L6W;
import p000X.RunnableC43161Ka5;

/* loaded from: classes8.dex */
public class ZeroE2ETestActivity extends FbFragmentActivity {
    public Handler A00;
    public TextView A01;
    public TextView A02;
    public TextView A03;
    public TextView A04;
    public TextView A05;
    public TextView A06;
    public TextView A07;
    public TextView A08;
    public TextView A09;
    public TextView A0A;
    public FbUserSession A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public TextView A0H;
    public C0M4 A0I;
    public C0M4 A0J;
    public C0M4 A0K;
    public C0M4 A0L;
    public C0M4 A0M;
    public final C0M4 A0N = C271818c.A00(49256);
    public final C0M4 A0O = C271818c.A00(115157);
    public final C0M4 A0P = C271818c.A00(49240);
    public final C0M4 A0Q = C271818c.A00(101335);
    public boolean A0G = false;

    public static void A1A(ZeroE2ETestActivity zeroE2ETestActivity) {
        boolean zA1U = AnonymousClass001.A1U(AbstractC272018e.A05(16675));
        boolean zA1U2 = AnonymousClass001.A1U(AbstractC272018e.A05(114732));
        String str = ((String) AbstractC272018e.A05(98317)).equals("dialtone") ? "FREE" : "PAID";
        String strA04 = C36881iW.A04(zeroE2ETestActivity.A0M);
        String strA0v = AbstractC36438HSt.A0v(zeroE2ETestActivity.A0L);
        boolean zA1W = C18N.A1W(C18N.A0Q(zeroE2ETestActivity.A0I), C18N.A0T(C18O.A0N().A0G));
        String str2 = ((C57462ho) zeroE2ETestActivity.A0K.get()).A00() != null ? "present" : StrictModeDI.empty;
        Context context = (Context) zeroE2ETestActivity.A0C.get();
        C1MV c1mv = (C1MV) zeroE2ETestActivity.A0F.get();
        context.getApplicationContext();
        if (!c1mv.A09.Cv3(1)) {
            C18960nH.A0E("ZeroE2ETestActivity", "Unable to schedule analytics updates!");
        }
        zeroE2ETestActivity.runOnUiThread(new RunnableC43161Ka5(zeroE2ETestActivity, str, strA04, strA0v, str2, zA1U, zA1U2, zA1W));
    }

    public static void A1B(ZeroE2ETestActivity zeroE2ETestActivity, String str) {
        boolean zA00;
        TextView textView = (TextView) zeroE2ETestActivity.findViewById(R.id._name_removed__res_0x7f0b131a);
        TextView textView2 = (TextView) zeroE2ETestActivity.findViewById(R.id._name_removed__res_0x7f0b131b);
        JSE jseCss = ((L6W) zeroE2ETestActivity.A0J.get()).Css(str);
        String str2 = jseCss.A02 ? jseCss.A01 : jseCss.A00;
        try {
            zA00 = ((C34159G9w) zeroE2ETestActivity.A0Q.get()).A00(C0C4.A04(str2));
        } catch (RuntimeException unused) {
            zA00 = false;
        }
        int i = zA00 ? -16711936 : -65536;
        textView.setTextColor(i);
        textView.setText(str2);
        textView2.setText(Boolean.toString(zA00));
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        Resources resources;
        int i;
        super.A31(bundle);
        this.A0B = AbstractC36438HSt.A0Z(this);
        this.A0C = FbInjector.A00;
        this.A0F = C271818c.A00(66303);
        this.A0I = AbstractC93744aC.A0F();
        this.A0M = AbstractC36437HSs.A0g();
        this.A0L = AbstractC22352AkD.A0J(this, 16826);
        this.A0K = C271918d.A00(148496);
        this.A0D = ECF.A0U(this, 65621);
        this.A0J = C271918d.A00(67100);
        this.A0E = ECF.A0U(this, 115187);
        setContentView(C01932._name_removed__res_0x7f1e0825);
        if (findViewById(R.id._name_removed__res_0x7f0b06c1) != null) {
            C0M4 c0m4A0U = this.A0E;
            if (c0m4A0U == null) {
                c0m4A0U = ECF.A0U(this, 115187);
                this.A0E = c0m4A0U;
            }
            C42039JuN c42039JuN = (C42039JuN) c0m4A0U.get();
            ViewStub viewStub = (ViewStub) findViewById(R.id._name_removed__res_0x7f0b06c1);
            synchronized (c42039JuN) {
                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(this, 65552));
                C0M4 c0m4 = c42039JuN.A06;
                boolean zA00 = AnonymousClass539.A00((AnonymousClass539) c0m4.get());
                c42039JuN.A01 = viewStub;
                if (zA00) {
                    resources = getResources();
                    i = C01882._name_removed__res_0x7f190067;
                } else {
                    resources = getResources();
                    i = R.dimen._name_removed__res_0x7f07002e;
                }
                resources.getDimension(i);
                if (((AnonymousClass539) c0m4.get()).A06() || ((AnonymousClass539) c0m4.get()).A05() || ((AnonymousClass539) c0m4.get()).A07()) {
                    getResources().getDimension(C01882._name_removed__res_0x7f190002);
                }
            }
        }
        View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b1673);
        View viewFindViewById2 = findViewById(R.id._name_removed__res_0x7f0b167b);
        View viewFindViewById3 = findViewById(R.id._name_removed__res_0x7f0b167a);
        View viewFindViewById4 = findViewById(R.id._name_removed__res_0x7f0b1671);
        AnonymousClass066.A00(viewFindViewById);
        viewFindViewById.setOnClickListener(new K0A(this, this, 83));
        AnonymousClass066.A00(viewFindViewById2);
        K07.A01(viewFindViewById2, this, 69);
        K07.A01(viewFindViewById3, this, 70);
        K07.A01(viewFindViewById4, this, 71);
        EditText editText = (EditText) findViewById(R.id._name_removed__res_0x7f0b1317);
        A1B(this, AbstractC22356AkH.A0p(editText));
        C42131JyC.A00(editText, this, 17);
        this.A0G = true;
        Handler handler = new Handler();
        this.A00 = handler;
        handler.postDelayed(new KTW(this), 500L);
        C18960nH.A0F("ZeroE2ETestActivity", "triggering ZBD Config Fetch for E2E test");
        C55U c55u = (C55U) this.A0O.get();
        FbUserSession fbUserSession = this.A0B;
        AnonymousClass066.A00(fbUserSession);
        this.A0C.get();
        c55u.A01(fbUserSession);
        this.A05 = (TextView) findViewById(R.id._name_removed__res_0x7f0b167c);
        this.A03 = (TextView) findViewById(R.id._name_removed__res_0x7f0b1672);
        this.A01 = (TextView) findViewById(R.id._name_removed__res_0x7f0b166f);
        this.A02 = (TextView) findViewById(R.id._name_removed__res_0x7f0b1670);
        this.A06 = (TextView) findViewById(R.id._name_removed__res_0x7f0b167e);
        this.A0H = (TextView) findViewById(R.id._name_removed__res_0x7f0b1674);
        this.A04 = (TextView) findViewById(R.id._name_removed__res_0x7f0b1679);
        this.A0A = (TextView) findViewById(R.id._name_removed__res_0x7f0b167d);
        this.A09 = (TextView) findViewById(R.id._name_removed__res_0x7f0b1677);
        this.A08 = (TextView) findViewById(R.id._name_removed__res_0x7f0b1676);
        this.A07 = (TextView) findViewById(R.id._name_removed__res_0x7f0b1675);
        A1A(this);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(1541154266);
        super.onPause();
        this.A0G = false;
        ((C42039JuN) this.A0E.get()).A02.DGl();
        C0DX.A07(122552257, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(244908640);
        super.onResume();
        this.A0G = true;
        Handler handler = new Handler();
        this.A00 = handler;
        handler.postDelayed(new KTW(this), 500L);
        C42039JuN c42039JuN = (C42039JuN) this.A0E.get();
        FbUserSession fbUserSession = this.A0B;
        AnonymousClass066.A00(fbUserSession);
        c42039JuN.A0I(fbUserSession);
        C0DX.A07(218034276, iA00);
    }
}
