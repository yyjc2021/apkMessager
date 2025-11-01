package com.facebook.zero.activity;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.zero.cms.ZeroCmsUtil;
import p000X.AbstractC08940Hq;
import p000X.AbstractC105624xc;
import p000X.AbstractC10760Rg;
import p000X.AbstractC21730s9;
import p000X.AbstractC272018e;
import p000X.AbstractC29281Ij;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36440HSv;
import p000X.AbstractC42381tc;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C02P;
import p000X.C0CU;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C186188pa;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C39007Ief;
import p000X.C40691qE;
import p000X.C79Y;
import p000X.InterfaceC83863v3;
import p000X.K9N;

/* loaded from: classes8.dex */
public class ZeroIntentInterstitialActivity extends FbFragmentActivity implements InterfaceC83863v3 {
    public Intent A00;
    public FbUserSession A01;
    public C02P A02;
    public C0M4 A03;
    public C79Y A04;
    public String A05;
    public boolean A06;
    public int A07;
    public C186188pa A08;
    public final C0M4 A0A = AbstractC93744aC.A0G();
    public final C0M4 A09 = AbstractC36436HSr.A0b();
    public final C0M4 A0C = AbstractC36439HSu.A0Q();
    public final C0M4 A0B = AbstractC36436HSr.A0Z();

    public static void A1A(ZeroIntentInterstitialActivity zeroIntentInterstitialActivity) {
        Intent intent = zeroIntentInterstitialActivity.A00;
        if (intent != null) {
            Uri data = intent.getData();
            if (C0CU.A06(data) && AbstractC29281Ij.A0A(data.getQueryParameter("no_warn_external"))) {
                Uri.Builder builderBuildUpon = data.buildUpon();
                builderBuildUpon.appendQueryParameter("no_warn_external", ConstantsKt.CAMERA_ID_BACK);
                intent.setData(builderBuildUpon.build());
            }
            intent.putExtra("zero_dialog_shown", true);
            if (zeroIntentInterstitialActivity.A06) {
                try {
                    AbstractC36435HSq.A10(zeroIntentInterstitialActivity.A0C).A00().A0A(zeroIntentInterstitialActivity, intent, zeroIntentInterstitialActivity.A07);
                } catch (ActivityNotFoundException unused) {
                    C18960nH.A0B(ZeroIntentInterstitialActivity.class, "Activity not found for intent: [%s]", intent);
                }
            } else {
                try {
                    AbstractC36435HSq.A10(zeroIntentInterstitialActivity.A0C).A00().A0B(zeroIntentInterstitialActivity, intent);
                } catch (ActivityNotFoundException unused2) {
                    C18960nH.A0B(ZeroIntentInterstitialActivity.class, "Activity not found for intent: [%s]", intent);
                }
                zeroIntentInterstitialActivity.finish();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01e7  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        C0M4 c0m4;
        ZeroCmsUtil zeroCmsUtilA12;
        FbUserSession fbUserSession;
        String string;
        String str;
        String strA0f;
        int i;
        ZeroCmsUtil zeroCmsUtilA122;
        FbUserSession fbUserSession2;
        String strA0f2;
        String str2;
        this.A01 = AbstractC36438HSt.A0Z(this);
        if (bundle != null) {
            bundle.setClassLoader(C18O.A0Q(this));
        }
        super.A31(bundle);
        this.A02 = (C02P) AbstractC93734aB.A11();
        this.A04 = (C79Y) AbstractC272018e.A05(65780);
        this.A03 = AbstractC36436HSr.A0d();
        this.A08 = (C186188pa) AbstractC272018e.A05(135);
        Intent intent = getIntent();
        this.A00 = (Intent) intent.getParcelableExtra("destination_intent");
        String stringExtra = intent.getStringExtra("zero_feature_key_string");
        String strA01 = AbstractC42381tc.A01(stringExtra);
        this.A05 = strA01;
        if (strA01 == "") {
            C18N.A0I(this.A0A).DBI(ZeroIntentInterstitialActivity.class.getSimpleName(), AbstractC10760Rg.A0Z("Error parsing feature key extra: ", stringExtra));
            this.A05 = "url_interstitial";
        }
        Intent intent2 = this.A00;
        if (intent2 == null) {
            C18N.A0I(this.A0A).DBR(ZeroIntentInterstitialActivity.class.toString(), "destination intent was null");
            finish();
            return;
        }
        intent2.setExtrasClassLoader(C18O.A0Q(this));
        this.A06 = intent.getBooleanExtra("start_for_result", false);
        this.A07 = intent.getIntExtra("request_code", 0);
        if (!AbstractC93734aB.A0t(this.A0B).A06(this.A05)) {
            A3F();
            return;
        }
        C79Y c79y = this.A04;
        AnonymousClass066.A00(c79y);
        String str3 = this.A05;
        C0M4 c0m42 = this.A03;
        AnonymousClass066.A00(c0m42);
        if (AbstractC93734aB.A0S(c0m42).A0U()) {
            C02P c02p = this.A02;
            AnonymousClass066.A00(c02p);
            if (c02p == C02P.A0Q && this.A05 == "url_interstitial") {
                c0m4 = this.A09;
                zeroCmsUtilA12 = AbstractC36435HSq.A12(c0m4);
                fbUserSession = this.A01;
                AnonymousClass066.A00(fbUserSession);
                string = getString(2132026137);
                str = "messenger_dialtone_link_upgrade_title";
            } else {
                String str4 = this.A05;
                c0m4 = this.A09;
                zeroCmsUtilA12 = AbstractC36435HSq.A12(c0m4);
                fbUserSession = this.A01;
                AnonymousClass066.A00(fbUserSession);
                if (str4 == "map_interstitial") {
                    string = getString(2132035704);
                    str = "zero_show_map_button_title";
                } else {
                    string = getString(2132035693);
                    str = "zero_generic_extra_data_charges_dialog_title";
                }
            }
        }
        String strA04 = zeroCmsUtilA12.A04(fbUserSession, str, string);
        C0M4 c0m43 = this.A03;
        AnonymousClass066.A00(c0m43);
        if (AbstractC93734aB.A0S(c0m43).A0U()) {
            C02P c02p2 = this.A02;
            AnonymousClass066.A00(c02p2);
            if (c02p2 == C02P.A0Q && this.A05 == "url_interstitial") {
                zeroCmsUtilA122 = AbstractC36435HSq.A12(c0m4);
                fbUserSession2 = this.A01;
                AnonymousClass066.A00(fbUserSession2);
                strA0f2 = getString(2132026136);
                str2 = "messenger_dialtone_link_upgrade_content";
            } else {
                String str5 = this.A05;
                if (str5 == C18M.A00(209) || str5 == "checkin_interstitial") {
                    ZeroCmsUtil zeroCmsUtilA123 = AbstractC36435HSq.A12(c0m4);
                    FbUserSession fbUserSession3 = this.A01;
                    AnonymousClass066.A00(fbUserSession3);
                    strA0f = AbstractC36440HSv.A0f(this, fbUserSession3, zeroCmsUtilA123, "zero_location_services_content", 2132035695);
                } else if (str5 == C18M.A00(613)) {
                    zeroCmsUtilA122 = AbstractC36435HSq.A12(c0m4);
                    fbUserSession2 = this.A01;
                    AnonymousClass066.A00(fbUserSession2);
                    strA0f2 = getString(2132035712);
                    str2 = "zero_voip_call_dialog_content";
                } else if (str5 == "map_interstitial") {
                    zeroCmsUtilA122 = AbstractC36435HSq.A12(c0m4);
                    fbUserSession2 = this.A01;
                    AnonymousClass066.A00(fbUserSession2);
                    strA0f2 = getString(2132035705);
                    str2 = "zero_show_map_dialog_content";
                } else if (str5 == "upload_video_interstitial") {
                    zeroCmsUtilA122 = AbstractC36435HSq.A12(c0m4);
                    fbUserSession2 = this.A01;
                    AnonymousClass066.A00(fbUserSession2);
                    strA0f2 = getString(2132035710);
                    str2 = "zero_upload_video_dialog_content";
                } else {
                    C02P c02p3 = this.A02;
                    AnonymousClass066.A00(c02p3);
                    if (c02p3 == C02P.A0Q) {
                        i = 2132026331;
                    } else {
                        C02P c02p4 = this.A02;
                        AnonymousClass066.A00(c02p4);
                        if (c02p4 == C02P.A0D) {
                            i = 2132022544;
                        } else {
                            C02P c02p5 = this.A02;
                            AnonymousClass066.A00(c02p5);
                            if (c02p5 == C02P.A0X) {
                                i = 2132030067;
                            } else {
                                C02P c02p6 = this.A02;
                                AnonymousClass066.A00(c02p6);
                                if (c02p6 != C02P.A0L) {
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append("Zero-rating isn't supported in the product: ");
                                    C02P c02p7 = this.A02;
                                    AnonymousClass066.A00(c02p7);
                                    throw AnonymousClass001.A0T(AnonymousClass001.A0b(c02p7, sbA0k));
                                }
                                i = 2132023430;
                            }
                        }
                    }
                    String string2 = getString(i);
                    zeroCmsUtilA122 = AbstractC36435HSq.A12(c0m4);
                    fbUserSession2 = this.A01;
                    AnonymousClass066.A00(fbUserSession2);
                    strA0f2 = C18O.A0f(this, string2, 2132035690);
                    str2 = "zero_external_url_dialog_content";
                }
            }
            strA0f = zeroCmsUtilA122.A04(fbUserSession2, str2, strA0f2);
        }
        c79y.A07(new K9N(this), str3, strA04, strA0f);
        if (BH4().A0a(this.A05) == null) {
            C79Y c79y2 = this.A04;
            AnonymousClass066.A00(c79y2);
            c79y2.A09(this, BH4(), this.A00, this.A05);
        }
    }

    public void A3F() {
        C0M4 c0m4 = this.A03;
        if (c0m4 != null && AbstractC36438HSt.A1Z(c0m4)) {
            AnonymousClass066.A00(this.A01);
            if (C18N.A1X(C1CO.A08(), 36310632784266224L)) {
                AbstractC93734aB.A0S(this.A03).A09(C0RG.A0O);
            }
        }
        C40691qE c40691qEA0t = AbstractC93734aB.A0t(this.A0B);
        AnonymousClass066.A00(this.A01);
        c40691qEA0t.A01("url_interstitial");
        if (this.A00.getAction() == null || !this.A00.getAction().equals(AnonymousClass000.A00(23)) || this.A00.getType() == null || !this.A00.getType().startsWith("video/")) {
            A1A(this);
            return;
        }
        C186188pa c186188pa = this.A08;
        AnonymousClass066.A00(c186188pa);
        c186188pa.A0C(this).AHf(new C39007Ief(this, 5), AbstractC105624xc.A00(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}));
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return C18M.A00(2254);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        AbstractC21730s9.A00(this, intent, i2);
        finish();
    }
}
