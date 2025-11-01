package com.facebook.businessintegrity.gdpr.consents;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import p000X.AbstractC08940Hq;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC272018e;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC41541rq;
import p000X.AbstractC49542Gf;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass066;
import p000X.C02P;
import p000X.C06D;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0FA;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C18N;
import p000X.C1BN;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1OB;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C28231Dh;
import p000X.C29931Lm;
import p000X.C33644Ft8;
import p000X.C37773HxD;
import p000X.C37820Hy2;
import p000X.C3JE;
import p000X.C40206J4u;
import p000X.C40369JBm;
import p000X.C40978Ja8;
import p000X.C41927Jrs;
import p000X.C42354K4i;
import p000X.C45I;
import p000X.C47P;
import p000X.C4FJ;
import p000X.C4GG;
import p000X.C58462jc;
import p000X.C64352vo;
import p000X.C84793wt;
import p000X.EXi;
import p000X.JKL;
import p000X.NQ3;

/* loaded from: classes8.dex */
public class GDPRConsentsActivity extends FbFragmentActivity {
    public static final ImmutableList A0K = ImmutableList.m420of((Object) "gdpr_consent_flow_next", (Object) "gdpr_consent_flow_close", (Object) "gdpr_consent_flow_checkup", (Object) "gdpr_checkup_next", (Object) "gdpr_checkup_close", (Object) "gdpr_checkup_back", (Object) "gdpr_checkup_accept", (Object) "gdpr_logout", (Object) "gdpr_consent_open_settings", (Object) "gdpr_consent_locale_change");
    public static final ImmutableList A0L = ImmutableList.m412of((Object) "cg_block", (Object) "messenger_block");
    public FbUserSession A01;
    public C40978Ja8 A02;
    public C4FJ A03;
    public C0M4 A04;
    public C0M4 A05;
    public EXi A06;
    public String A07;
    public C40369JBm A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public final C0M4 A0I = AbstractC93744aC.A0G();
    public final C0M4 A0J = C271818c.A00(101175);
    public int A08 = 0;
    public boolean A0H = false;
    public boolean A0G = false;
    public C0A7 A09 = null;
    public long A00 = 0;
    public boolean A0E = false;
    public boolean A0F = false;
    public String A0D = null;

    public static C0A7 A1A(GDPRConsentsActivity gDPRConsentsActivity, Integer num) {
        int i;
        int i2;
        C0A7 c0a7A0F = AbstractC22357AkI.A0F(gDPRConsentsActivity);
        C06D.A02(gDPRConsentsActivity.A0A);
        C1BN.A0A();
        if (C18N.A1X(C1CO.A08(), 2342156781608050266L)) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                i = R.anim._name_removed__res_0x7f010085;
                i2 = R.anim._name_removed__res_0x7f010088;
            } else if (iIntValue == 1) {
                i = R.anim._name_removed__res_0x7f010083;
                i2 = R.anim._name_removed__res_0x7f010086;
            }
            c0a7A0F.A0F(i, i2, i, i2);
        }
        return c0a7A0F;
    }

    private void A1B() {
        String str;
        if (this.A0F || ((str = this.A0D) != null && A0L.contains(str))) {
            if (this.A0H) {
                C06D.A02(this.A0A);
                if (AbstractC93734aB.A11() == C02P.A0Q) {
                    return;
                }
            }
            C0M4 c0m4 = this.A0C;
            C06D.A02(c0m4);
            C33644Ft8 c33644Ft8 = (C33644Ft8) c0m4.get();
            AbstractC272018e.A05(98563);
            C1BN.A0A();
            if (C18N.A1X(C1CO.A08(), 36313772394815071L)) {
                return;
            }
            c33644Ft8.A00 = true;
        }
    }

    public static void A1C(GDPRConsentsActivity gDPRConsentsActivity) {
        if (!gDPRConsentsActivity.A0E) {
            gDPRConsentsActivity.A1B();
        }
        gDPRConsentsActivity.finish();
        int i = gDPRConsentsActivity.A08;
        if (i == 2 || i == 8) {
            gDPRConsentsActivity.overridePendingTransition(R.anim._name_removed__res_0x7f010083, R.anim._name_removed__res_0x7f010086);
        }
    }

    public static void A1D(GDPRConsentsActivity gDPRConsentsActivity) {
        gDPRConsentsActivity.A0H = true;
        C06D.A02(gDPRConsentsActivity.A0A);
        AbstractC36438HSt.A1J(gDPRConsentsActivity);
        C41927Jrs.A02(gDPRConsentsActivity.A07, "error_closed");
        AbstractC165607oQ.A1G(gDPRConsentsActivity.getBaseContext(), gDPRConsentsActivity.getString(2132023058), 1);
        gDPRConsentsActivity.finish();
    }

    public static void A1E(GDPRConsentsActivity gDPRConsentsActivity) {
        Fragment fragmentA00;
        C40978Ja8 c40978Ja8 = gDPRConsentsActivity.A02;
        C06D.A02(c40978Ja8);
        if (c40978Ja8.A00 == -1 || (fragmentA00 = C40978Ja8.A00(gDPRConsentsActivity)) == null) {
            return;
        }
        C40978Ja8 c40978Ja82 = gDPRConsentsActivity.A02;
        C06D.A02(c40978Ja82);
        int i = c40978Ja82.A00;
        if (i != -1) {
            c40978Ja82.A00 = i - 1;
        }
        C40978Ja8 c40978Ja83 = gDPRConsentsActivity.A02;
        C06D.A02(c40978Ja83);
        C0A7 c0a7A1A = A1A(gDPRConsentsActivity, c40978Ja83.A00 != -1 ? C0RG.A00 : C0RG.A01);
        c0a7A1A.A0K(fragmentA00);
        c0a7A1A.A06();
        Fragment fragmentA002 = C40978Ja8.A00(gDPRConsentsActivity);
        if (fragmentA002 != null) {
            ((C37773HxD) fragmentA002).A1X();
        }
        AbstractC49542Gf.A03(gDPRConsentsActivity.getWindow().getDecorView());
    }

    public static boolean A1F(GDPRConsentsActivity gDPRConsentsActivity, long j) {
        C40978Ja8 c40978Ja8 = gDPRConsentsActivity.A02;
        C06D.A02(c40978Ja8);
        if (!c40978Ja8.A04()) {
            return false;
        }
        gDPRConsentsActivity.getWindow().setFlags(16, 16);
        C40978Ja8 c40978Ja82 = gDPRConsentsActivity.A02;
        C06D.A02(c40978Ja82);
        AnonymousClass066.A00(gDPRConsentsActivity.A01);
        C58462jc c58462jcA01 = c40978Ja82.A01();
        if (c58462jcA01 == null) {
            return false;
        }
        C40978Ja8 c40978Ja83 = gDPRConsentsActivity.A02;
        C06D.A02(c40978Ja83);
        String strA02 = c40978Ja83.A02();
        C37773HxD c37773HxD = new C37773HxD();
        Bundle bundleA0G = C18N.A0G();
        NQ3.A07(bundleA0G, c58462jcA01, "consent_nt_data");
        c37773HxD.setArguments(bundleA0G);
        c37773HxD.A04 = strA02;
        c37773HxD.A00 = j;
        C40978Ja8 c40978Ja84 = gDPRConsentsActivity.A02;
        C06D.A02(c40978Ja84);
        Integer num = c40978Ja84.A01 == 0 ? C0RG.A0C : C0RG.A00;
        Integer num2 = C0RG.A0C;
        if (num == num2) {
            c37773HxD.A05 = true;
        }
        C40978Ja8 c40978Ja85 = gDPRConsentsActivity.A02;
        C06D.A02(c40978Ja85);
        if (c40978Ja85.A01 != 0) {
            num2 = C0RG.A00;
        }
        C0A7 c0a7A1A = A1A(gDPRConsentsActivity, num2);
        Fragment fragmentA0a = gDPRConsentsActivity.BH4().A0a("gdpr_loading");
        if (fragmentA0a != null && fragmentA0a.isVisible()) {
            c0a7A1A.A0L(fragmentA0a);
        }
        c0a7A1A.A0S(c37773HxD, c37773HxD.A04, R.id._name_removed__res_0x7f0b0939);
        c0a7A1A.A0X(null);
        if (gDPRConsentsActivity.A0G) {
            c0a7A1A.A06();
        } else {
            gDPRConsentsActivity.A09 = c0a7A1A;
        }
        AbstractC49542Gf.A03(gDPRConsentsActivity.getWindow().getDecorView());
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        if (this.A0E) {
            C40978Ja8 c40978Ja8 = this.A02;
            C06D.A02(c40978Ja8);
            if (!c40978Ja8.A04()) {
                A1B();
            }
        }
        C40978Ja8 c40978Ja82 = this.A02;
        C06D.A02(c40978Ja82);
        c40978Ja82.A08 = null;
        ((C40206J4u) c40978Ja82.A05.get()).A03.clear();
        C45I c45i = c40978Ja82.A02;
        if (c45i != null) {
            c45i.dispose();
            c40978Ja82.A02 = null;
        }
        super.A2n();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A01 = AbstractC36438HSt.A0Z(this);
        setContentView(C01932._name_removed__res_0x7f1e0265);
        C0M4 c0m4 = this.A04;
        C06D.A02(c0m4);
        c0m4.get();
        C41927Jrs.A02(this.A07, "loading_data");
        C0X0 c0x0BH4 = BH4();
        if (c0x0BH4.A0T() > 0) {
            C0X0.A0S(c0x0BH4, null, -1, 1);
        }
        C37773HxD c37773HxD = new C37773HxD();
        c37773HxD.setArguments(C18N.A0G());
        c37773HxD.A04 = "gdpr_loading";
        C0A7 c0a7 = new C0A7(c0x0BH4);
        c0a7.A0S(c37773HxD, c37773HxD.A04, R.id._name_removed__res_0x7f0b0939);
        c0a7.A06();
        C40978Ja8 c40978Ja8 = this.A02;
        C06D.A02(c40978Ja8);
        FbUserSession fbUserSession = this.A01;
        String str = this.A07;
        JKL jkl = new JKL(this);
        C64352vo c64352voA00 = C64352vo.A00(7);
        if (str != null) {
            c64352voA00.A08("extra_data", str);
        }
        C84793wt c84793wtA0e = AbstractC36438HSt.A0e(c64352voA00);
        c84793wtA0e.A0F(false);
        c40978Ja8.A02 = new C37820Hy2(jkl, c40978Ja8, 0);
        C1OB c1ob = (C1OB) C1C7.A03(c40978Ja8.A07, fbUserSession, 16586);
        AbstractC93734aB.A1N(c84793wtA0e, 186211502595907L);
        AbstractC36439HSu.A0b(c40978Ja8.A06).A04(c40978Ja8.A02, c1ob.A03(c84793wtA0e), "gdpr_consent_flow_fetch");
        this.A03 = new C42354K4i(this, 0);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        super.A32(bundle);
        this.A00 = System.nanoTime();
        FbUserSession fbUserSessionA0Z = AbstractC36438HSt.A0Z(this);
        this.A02 = (C40978Ja8) AbstractC272018e.A07(this, 115292);
        this.A0A = (C40369JBm) AbstractC272018e.A05(98563);
        this.A05 = C271818c.A00(67075);
        this.A04 = C271918d.A00(115293);
        this.A06 = (EXi) C28231Dh.A01(this, 100793);
        this.A0B = AbstractC93734aB.A0L(fbUserSessionA0Z, 82109);
        this.A0C = new C29931Lm(fbUserSessionA0Z, 100742);
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        if (bundleA0B != null) {
            String string = bundleA0B.getString("extra_data", null);
            if (string != null) {
                try {
                    this.A07 = URLDecoder.decode(string, "UTF-8");
                } catch (UnsupportedEncodingException unused) {
                    this.A07 = null;
                }
            } else {
                this.A07 = null;
            }
            C06D.A02(this.A0A);
            AbstractC93764aE.A0h();
            boolean zA1X = C18N.A1X(C1CO.A08(), 36313772394683997L);
            this.A0F = zA1X;
            if (!zA1X && this.A07 != null) {
                try {
                    this.A0D = C0FA.A0J(((C47P) AbstractC272018e.A05(98420)).A0F(this.A07).A0G("entry_product"), "");
                } catch (IOException unused2) {
                }
            }
            try {
                this.A08 = Integer.parseInt(bundleA0B.getString(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, ConstantsKt.CAMERA_ID_FRONT));
            } catch (NumberFormatException unused3) {
            }
            if (this.A08 == 2) {
                C06D.A02(this.A0A);
                overridePendingTransition(R.anim._name_removed__res_0x7f010083, R.anim._name_removed__res_0x7f010086);
            }
            C06D.A02(this.A0A);
            C1BN.A0A();
            this.A0E = C18N.A1X(C1CO.A08(), 36313772394618460L);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        if (!this.A0H) {
            A1E(this);
            return;
        }
        C40978Ja8 c40978Ja8 = this.A02;
        C06D.A02(c40978Ja8);
        C45I c45i = c40978Ja8.A02;
        if (c45i != null) {
            c45i.dispose();
            c40978Ja8.A02 = null;
        }
        super.onBackPressed();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(-1213567924);
        this.A0G = false;
        C40978Ja8 c40978Ja8 = this.A02;
        C06D.A02(c40978Ja8);
        if (c40978Ja8.A04()) {
            C0M4 c0m4 = this.A0B;
            C06D.A02(c0m4);
            C3JE c3je = (C3JE) c0m4.get();
            AnonymousClass066.A00(this.A01);
            c3je.A00(false, C0RG.A01);
        }
        super.onPause();
        if (this.A03 != null) {
            C4GG it = A0K.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                EXi eXi = this.A06;
                C06D.A02(eXi);
                eXi.A01(next, this.A03);
            }
        }
        C0DX.A07(-1282384453, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        C0A7 c0a7 = this.A09;
        if (c0a7 != null) {
            c0a7.A06();
            this.A09 = null;
        }
        this.A0G = true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(-1044764888);
        super.onResume();
        C0M4 c0m4 = this.A0B;
        C06D.A02(c0m4);
        C3JE c3je = (C3JE) c0m4.get();
        AnonymousClass066.A00(this.A01);
        c3je.A00(true, C0RG.A01);
        C0M4 c0m42 = this.A0C;
        C06D.A02(c0m42);
        if (((C33644Ft8) c0m42.get()).A00) {
            A1C(this);
        }
        if (this.A03 != null) {
            C4GG it = A0K.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                EXi eXi = this.A06;
                C06D.A02(eXi);
                eXi.A00(next, this.A03);
            }
        }
        C0DX.A07(796156658, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        this.A0G = false;
        super.onSaveInstanceState(bundle);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            C06D.A02(this.A0A);
            getWindow().getDecorView().setSystemUiVisibility(5894);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.content.ContextWrapper, android.content.Context
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void startActivity(Intent intent) {
        int intExtra;
        int intExtra2;
        super.startActivity(intent);
        int i = 0;
        try {
            intExtra = intent.getIntExtra("enter_animation_override_id", AbstractC41541rq.A00(this, C0RG.A00));
        } catch (NullPointerException unused) {
            intExtra = 0;
        }
        try {
            intExtra2 = intent.getIntExtra("exit_animation_override_id", AbstractC41541rq.A00(this, C0RG.A01));
        } catch (NullPointerException unused2) {
            intExtra2 = 0;
            if ((intent.getFlags() & 65536) == 0) {
            }
            overridePendingTransition(i, intExtra2);
        }
        if ((intent.getFlags() & 65536) == 0) {
            intExtra2 = 0;
        } else {
            i = intExtra;
        }
        overridePendingTransition(i, intExtra2);
    }
}
