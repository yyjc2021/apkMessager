package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.fbpay.platforms.messenger.config.FBPayMessengerConfig;
import com.facebook.iabadscontext.IABAdsContext;
import com.facebook.iabadscontext.IABBwPayPalExtension;
import com.facebook.iabadscontext.PaypalData;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.LUz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45181LUz extends NH4 implements InterfaceC50584Ob0, InterfaceC50583Oaz, InterfaceC50582Oay {
    public Intent A00;
    public Intent A01;
    public InterfaceC90234Iy A02;
    public NGH A03;
    public InterfaceC50561OYr A04;
    public IABAdsContext A05;
    public IABAdsContext A06;
    public C0K4 A07;
    public Function1 A08;
    public InterfaceC880948m A09;

    public static final String A00(C45181LUz c45181LUz) {
        IABAdsContext iABAdsContextA03;
        IABBwPayPalExtension iABBwPayPalExtension;
        PaypalData paypalData;
        String str;
        if (AbstractC22359AkK.A1Y(c45181LUz.A04()) && (iABAdsContextA03 = c45181LUz.A03()) != null && (iABBwPayPalExtension = iABAdsContextA03.A05) != null && (paypalData = iABBwPayPalExtension.A00) != null && (str = paypalData.A00) != null) {
            return str;
        }
        C1BN.A0A();
        return C18O.A0k(C1CO.A08(), 36887567140521723L);
    }

    public static final String A01(String str) {
        C24750yX.A0G(str, 0);
        if (AbstractC22352AkD.A0y("^http(s)?:\\/\\/(www\\.)?\\w+(\\.\\w+)+$").A08(str)) {
            return str;
        }
        if (AbstractC22352AkD.A0y("^(www\\.)?\\w+(\\.\\w+)+$").A08(str)) {
            return AbstractC10760Rg.A0Z("https://", str);
        }
        if (str.equals("*")) {
            return "*";
        }
        return null;
    }

    private final void A02(Context context, String str) {
        FragmentActivity activity;
        String strA00 = AbstractC47069Mbn.A00(str);
        if (strA00 != null) {
            String str2 = A06().contains(strA00) ? strA00 : "https://www.paypal.com";
            InterfaceC50561OYr interfaceC50561OYr = this.mFragmentController;
            if (interfaceC50561OYr == null || (activity = interfaceC50561OYr.getActivity()) == null) {
                return;
            }
            AbstractC42681u7.A02(null, AbstractC43031uk.A00(), new C43321KdO(this, context, str2, strA00, null, 1), LifecycleOwnerKt.getLifecycleScope(activity), 2);
        }
    }

    private final IABAdsContext A03() {
        int i = Build.VERSION.SDK_INT;
        Intent intent = this.A00;
        IabCommonTrait iabCommonTrait = (IabCommonTrait) (i >= 33 ? intent.getParcelableExtra("EXTRA_IAB_CONTEXT", IabCommonTrait.class) : intent.getParcelableExtra("EXTRA_IAB_CONTEXT"));
        return (iabCommonTrait == null || !(iabCommonTrait instanceof IABAdsContext)) ? this.A05 : (IABAdsContext) iabCommonTrait;
    }

    private final Boolean A04() {
        IABBwPayPalExtension iABBwPayPalExtension;
        List list;
        IABAdsContext iABAdsContextA03 = A03();
        if (iABAdsContextA03 == null || (iABBwPayPalExtension = iABAdsContextA03.A05) == null || (list = iABBwPayPalExtension.A03) == null) {
            return null;
        }
        return Boolean.valueOf(list.contains("mfa_enabled_checkout"));
    }

    private Set A05() {
        ArrayList arrayListA0t;
        IABAdsContext iABAdsContextA03;
        IABBwPayPalExtension iABBwPayPalExtension;
        PaypalData paypalData;
        List list;
        if (!AbstractC22359AkK.A1Y(A04()) || (iABAdsContextA03 = A03()) == null || (iABBwPayPalExtension = iABAdsContextA03.A05) == null || (paypalData = iABBwPayPalExtension.A00) == null || (list = paypalData.A01) == null) {
            FbUserSession fbUserSession = C19p.A07;
            List listA0w = C18O.A0w(C18O.A0k(AbstractC76803hP.A0B(this.A02), 36887567140325114L), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
            arrayListA0t = AnonymousClass001.A0t();
            Iterator it = listA0w.iterator();
            while (it.hasNext()) {
                String strA01 = A01(AnonymousClass001.A0h(it));
                if (strA01 != null) {
                    arrayListA0t.add(strA01);
                }
            }
        } else {
            arrayListA0t = AnonymousClass001.A0t();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String strA012 = A01(AnonymousClass001.A0h(it2));
                if (strA012 != null) {
                    arrayListA0t.add(strA012);
                }
            }
        }
        return AbstractC12100Xa.A0x(arrayListA0t);
    }

    public Set A06() {
        FbUserSession fbUserSession = C19p.A07;
        List listA0w = C18O.A0w(C18O.A0k(AbstractC76803hP.A0B(this.A02), 36887567140652796L), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = listA0w.iterator();
        while (it.hasNext()) {
            String strA01 = A01(AnonymousClass001.A0h(it));
            if (strA01 != null) {
                arrayListA0t.add(strA01);
            }
        }
        return AbstractC12100Xa.A0x(arrayListA0t);
    }

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void newWebViewCreated(LVK lvk) {
        NGH ngh;
        C24750yX.A0G(lvk, 0);
        if (!C95914eP.A0C().A01) {
            ((FBPayMessengerConfig) C272118f.A01(132011)).A01();
        }
        Set setA05 = A05();
        OMU omu = new OMU(this, 0);
        M1G m1gA05 = lvk.A05();
        M1G m1g = m1gA05 instanceof WebView ? m1gA05 : null;
        C45172LUp c45172LUp = new C45172LUp();
        ((NGH) c45172LUp).A00 = m1g;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c45172LUp.A01 = setA05;
        c45172LUp.A02 = omu;
        c45172LUp.A00 = lvk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c45172LUp;
        c45172LUp.A01();
        FbUserSession fbUserSession = C19p.A07;
        if (C18N.A1X(AbstractC76803hP.A0B(this.A02), 36324617187972871L) && (ngh = this.A03) != null) {
            boolean zA1X = C18N.A1X(AbstractC76803hP.A0B(this.A02), 36324617187055356L);
            C1BN.A06(this.A02);
            boolean zA1X2 = C18N.A1X(C1CO.A03(), 72340619498165882L);
            WebView webView = ngh.A00;
            if (webView != null) {
                if (zA1X) {
                    Context contextA0B = AbstractC93734aB.A0B(webView);
                    C49057Nfn c49057Nfn = new C49057Nfn();
                    c49057Nfn.A00 = contextA0B;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    NGH.A00(c49057Nfn, ngh);
                }
                Context contextA0B2 = AbstractC93734aB.A0B(webView);
                C49058Nfo c49058Nfo = new C49058Nfo();
                c49058Nfo.A00 = contextA0B2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                NGH.A00(c49058Nfo, ngh);
                if (zA1X2) {
                    C49059Nfp c49059Nfp = new C49059Nfp();
                    c49059Nfp.A00 = contextA0B2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    NGH.A00(c49059Nfp, ngh);
                }
            }
        }
        if (C18N.A1X(AbstractC76803hP.A0B(this.A02), 2342167626400880381L)) {
            A02(lvk.A03(), lvk.A0H());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x015d A[PHI: r1 r2 r5 r6
      0x015d: PHI (r1v10 X.MuJ) = (r1v7 X.MuJ), (r1v16 X.MuJ) binds: [B:66:0x01e6, B:45:0x015b] A[DONT_GENERATE, DONT_INLINE]
      0x015d: PHI (r2v5 X.LOX) = (r2v3 X.LOX), (r2v8 X.LOX) binds: [B:66:0x01e6, B:45:0x015b] A[DONT_GENERATE, DONT_INLINE]
      0x015d: PHI (r5v3 X.2fO) = (r5v1 X.2fO), (r5v4 X.2fO) binds: [B:66:0x01e6, B:45:0x015b] A[DONT_GENERATE, DONT_INLINE]
      0x015d: PHI (r6v5 java.lang.String) = (r6v1 java.lang.String), (r6v6 java.lang.String) binds: [B:66:0x01e6, B:45:0x015b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0195  */
    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDomLoaded(LVK lvk) {
        boolean zA1X;
        C56332fO c56332fOA0I;
        LOX lox;
        C48131MuJ c48131MuJ;
        String str;
        String str2;
        NGH ngh;
        String strA00;
        IABBwPayPalExtension iABBwPayPalExtension;
        C24750yX.A0G(lvk, 0);
        String strA002 = AbstractC47069Mbn.A00(lvk.A0H());
        IABAdsContext iABAdsContext = this.A05;
        String str3 = (iABAdsContext == null || (iABBwPayPalExtension = iABAdsContext.A05) == null) ? null : iABBwPayPalExtension.A02;
        NKm nKm = (NKm) this.A07.getValue();
        String str4 = nKm.A02;
        N6V.A01(str4);
        EnumC56835SXy enumC56835SXy = EnumC56835SXy.A0M;
        N6V.A00(enumC56835SXy);
        C1NF c1nf = (C1NF) nKm.A00;
        C1OD c1od = C1OD.A02;
        C56332fO c56332fOA0I2 = ECF.A0I(C1NF.A00(c1nf, c1od, "client_load_mfaavailability_init"), 33);
        if (C0JZ.A00(c56332fOA0I2)) {
            c56332fOA0I2.A0C("session_id", str4);
            c56332fOA0I2.A08(enumC56835SXy, "product_type");
            c56332fOA0I2.A08(MKL.ANDROID, "platform");
            c56332fOA0I2.A0B("actual_event_time", AnonymousClass002.A06());
            LOX lox2 = new LOX();
            AbstractC44815L6u.A1A(lox2);
            AbstractC44810L6p.A1B(lox2, "mfa");
            C48131MuJ c48131MuJ2 = nKm.A01;
            String str5 = c48131MuJ2.A01;
            if (str5 == null) {
                str5 = "";
            }
            lox2.A07("iab_session_id", str5);
            String str6 = strA002;
            if (strA002 == null && (str6 = c48131MuJ2.A02) == null) {
                str6 = "";
            }
            lox2.A07("security_origin", str6);
            String str7 = c48131MuJ2.A03;
            if (str7 == null) {
                str7 = "";
            }
            lox2.A07("tracking_token", str7);
            lox2.A07("test_variant", str3 != null ? str3 : "");
            Long l = c48131MuJ2.A00;
            if (l != null) {
                lox2.A06("ad_id", l);
            }
            c56332fOA0I2.A09(lox2, "event_payload");
            c56332fOA0I2.Beo();
        }
        String strA0H = lvk.A0H();
        Boolean boolA04 = A04();
        if (boolA04 != null) {
            zA1X = boolA04.booleanValue();
        } else {
            FbUserSession fbUserSession = C19p.A07;
            zA1X = C18N.A1X(AbstractC76803hP.A0B(this.A02), 36324617188038408L);
        }
        if (zA1X) {
            Set setA05 = A05();
            if (setA05.contains("*") || ((strA00 = AbstractC47069Mbn.A00(strA0H)) != null && setA05.contains(strA00))) {
                FbUserSession fbUserSession2 = C19p.A07;
                if (!C18N.A1X(AbstractC76803hP.A0B(this.A02), 36324617187972871L) && (ngh = this.A03) != null) {
                    boolean zA1X2 = C18N.A1X(AbstractC76803hP.A0B(this.A02), 36324617187055356L);
                    C1BN.A06(this.A02);
                    ngh.A03(zA1X2, C18N.A1X(C1CO.A03(), 72340619498165882L));
                }
                NKm nKm2 = (NKm) this.A07.getValue();
                String str8 = nKm2.A02;
                N6V.A01(str8);
                N6V.A00(enumC56835SXy);
                c56332fOA0I = ECF.A0I(AbstractC93734aB.A0K(c1od, nKm2.A00, "client_load_mfaavailability_success"), 34);
                if (!C0JZ.A00(c56332fOA0I)) {
                    return;
                }
                c56332fOA0I.A0C("session_id", str8);
                c56332fOA0I.A08(enumC56835SXy, "product_type");
                c56332fOA0I.A08(MKL.ANDROID, "platform");
                c56332fOA0I.A0B("actual_event_time", AnonymousClass002.A06());
                lox = new LOX();
                AbstractC44815L6u.A1A(lox);
                AbstractC44810L6p.A1B(lox, "mfa");
                c48131MuJ = nKm2.A01;
                str = c48131MuJ.A01;
                str2 = "";
                if (str == null) {
                    str = str2;
                }
            } else {
                NKm nKm3 = (NKm) this.A07.getValue();
                String str9 = nKm3.A02;
                N6V.A01(str9);
                N6V.A00(enumC56835SXy);
                c56332fOA0I = ECF.A0I(AbstractC93734aB.A0K(c1od, nKm3.A00, "client_load_mfaavailability_fail"), 32);
                if (!C0JZ.A00(c56332fOA0I)) {
                    return;
                }
                c56332fOA0I.A0C("session_id", str9);
                c56332fOA0I.A08(enumC56835SXy, "product_type");
                c56332fOA0I.A08(MKL.ANDROID, "platform");
                c56332fOA0I.A0B("actual_event_time", AnonymousClass002.A06());
                lox = new LOX();
                AbstractC44815L6u.A1A(lox);
                AbstractC44810L6p.A1B(lox, "mfa");
                c48131MuJ = nKm3.A01;
                str = c48131MuJ.A01;
                str2 = "";
                if (str == null) {
                }
            }
        }
        lox.A07("iab_session_id", str);
        if (strA002 == null && (strA002 = c48131MuJ.A02) == null) {
            strA002 = str2;
        }
        lox.A07("security_origin", strA002);
        String str10 = c48131MuJ.A03;
        if (str10 == null) {
            str10 = str2;
        }
        lox.A07("tracking_token", str10);
        if (str3 != null) {
            str2 = str3;
        }
        lox.A07("test_variant", str2);
        Long l2 = c48131MuJ.A00;
        if (l2 != null) {
            lox.A06("ad_id", l2);
        }
        c56332fOA0I.A09(lox, "event_payload");
        c56332fOA0I.Beo();
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public void onPageStart(String str) {
        C24750yX.A0G(str, 0);
        Context context = this.mContext;
        if (context != null) {
            A02(context, str);
        }
    }
}
