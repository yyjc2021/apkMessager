package p000X;

import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbpay.platforms.messenger.config.FBPayMessengerConfig;
import com.facebook.iabadscontext.DisclaimerBodyUrlRanges;
import com.facebook.iabadscontext.DisclaimerText;
import com.facebook.iabadscontext.IABAdsContext;
import com.facebook.iabadscontext.IABAdsMetaCheckoutDataExtension;
import com.facebook.iabadscontext.IABAdsMetaCheckoutPaymentsSDKDataExtension;
import com.facebook.iabadscontext.IgPromoAdsExtension;
import com.facebook.iabadscontext.ShopsExtensionData;
import com.facebook.orca.R;
import com.facebookpay.logging.LoggingContext;
import com.facebookpay.logging.LoggingPolicy;
import java.io.IOException;
import java.lang.Thread;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LVA extends NH4 implements Thread.UncaughtExceptionHandler, InterfaceC50584Ob0, InterfaceC50583Oaz, InterfaceC50582Oay {
    public static final List A09 = AbstractC16250gj.A1H("facebookpay", "fbpay", "ecp", "expresscheckout", "offsite");
    public C47902MqC A02;
    public C46942MXj A03;
    public M32 A05;
    public String A06;
    public Thread.UncaughtExceptionHandler A07;
    public C0K4 A08;
    public IABAdsContext A04 = null;
    public Observer A00 = LBf.A00(this, 2);
    public Observer A01 = LBf.A00(this, 3);

    public LVA() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final String A00(String str) {
        if (str != null) {
            AnonymousClass154 anonymousClass154 = new AnonymousClass154();
            Uri uriA01 = C0C4.A01(anonymousClass154, str);
            if (uriA01 == null) {
                return null;
            }
            if (NQ1.A07(uriA01)) {
                uriA01 = NQ1.A00(uriA01, anonymousClass154);
            }
            Uri.Builder builder = new Uri.Builder();
            builder.scheme(uriA01.getScheme());
            builder.authority(uriA01.getAuthority());
            String strA0U = AbstractC44811L6q.A0U(builder);
            if (strA0U != null) {
                return strA0U;
            }
        }
        return str;
    }

    public static final void A01() {
        if (C95914eP.A0C().A01) {
            return;
        }
        ((FBPayMessengerConfig) C272118f.A01(132011)).A01();
    }

    public static final void A02(LVA lva) {
        if (lva.A08 != null) {
            NH4.A08(lva);
            throw AnonymousClass001.A0R("isProductConfigInitialized");
        }
    }

    public static final void A03(LVA lva) {
        if (lva.A05 == null || lva.A08 == null) {
            return;
        }
        NH4.A08(lva);
        throw AnonymousClass001.A0R("isAvailabilityRequestAvailableForOrigin");
    }

    private final void A04(Throwable th) throws IOException, NumberFormatException {
        Intent intent;
        String strA00 = AbstractC22810u3.A00(th);
        C18960nH.A0Q("BaseOffsiteFbPaySDKController", th, strA00);
        InterfaceC50561OYr interfaceC50561OYr = this.mFragmentController;
        if (interfaceC50561OYr == null || (intent = interfaceC50561OYr.getIntent()) == null || !intent.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_LOGGING_ENABLED", true)) {
            return;
        }
        List list = A09;
        if ((list instanceof Collection) && list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC18130li.A0V(strA00, AnonymousClass001.A0h(it), true)) {
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                LinkedHashMap linkedHashMapA102 = C18N.A10();
                Locale locale = Locale.ROOT;
                C24750yX.A0D(locale);
                linkedHashMapA102.put(AbstractC93734aB.A1B(locale, "ERROR_MESSAGE"), strA00);
                linkedHashMapA10.put("EVENT_EXTRA", linkedHashMapA102);
                if (this.A08 != null) {
                    NH4.A08(this);
                    throw AnonymousClass001.A0R("getOffsiteCheckoutSessionId");
                }
                String strA01 = AbstractC104534v3.A01();
                if (this.A08 != null) {
                    NH4.A08(this);
                    throw AnonymousClass001.A0R("isProductConfigInitialized");
                }
                long j = Long.parseLong("-1");
                LoggingPolicy loggingPolicy = AbstractC47522Mjk.A00;
                C18170lm c18170lm = C18170lm.A00;
                C24750yX.A0G(c18170lm, 4);
                LoggingContext loggingContext = new LoggingContext();
                loggingContext.A02 = strA01;
                loggingContext.A00 = j;
                loggingContext.A01 = loggingPolicy;
                loggingContext.A03 = c18170lm;
                loggingContext.A04 = c18170lm;
                loggingContext.A05 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                linkedHashMapA10.put("logging_context", loggingContext);
                if (this.A08 != null) {
                    NH4.A08(this);
                    throw AnonymousClass001.A0R("maybeLogProductId");
                }
                C24750yX.A0G(C0RG.A0N, 0);
                C95914eP.A08().A06.Beu("CLIENT_LOAD_OFFSITEPAYMENTREQUEST_FAIL", linkedHashMapA10);
                return;
            }
        }
    }

    @Override // p000X.NH4, p000X.OW1
    public void destroy() {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.A07;
        if (uncaughtExceptionHandler != null) {
            Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
            this.A07 = null;
        }
        super.destroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01f1 A[Catch: all -> 0x0231, TryCatch #0 {all -> 0x0231, blocks: (B:61:0x0013, B:63:0x0017, B:65:0x0024, B:67:0x0037, B:69:0x0040, B:70:0x00b9, B:72:0x00dc, B:74:0x00e2, B:75:0x00ea, B:79:0x0108, B:81:0x0111, B:82:0x0117, B:95:0x0146, B:96:0x014c, B:98:0x015c, B:99:0x016d, B:101:0x019f, B:102:0x01a4, B:83:0x011a, B:85:0x0121, B:90:0x0130, B:93:0x013b, B:108:0x0226, B:109:0x022b, B:110:0x022f, B:103:0x01ed, B:105:0x01f1, B:107:0x0220), top: B:115:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0220 A[Catch: all -> 0x0231, TryCatch #0 {all -> 0x0231, blocks: (B:61:0x0013, B:63:0x0017, B:65:0x0024, B:67:0x0037, B:69:0x0040, B:70:0x00b9, B:72:0x00dc, B:74:0x00e2, B:75:0x00ea, B:79:0x0108, B:81:0x0111, B:82:0x0117, B:95:0x0146, B:96:0x014c, B:98:0x015c, B:99:0x016d, B:101:0x019f, B:102:0x01a4, B:83:0x011a, B:85:0x0121, B:90:0x0130, B:93:0x013b, B:108:0x0226, B:109:0x022b, B:110:0x022f, B:103:0x01ed, B:105:0x01f1, B:107:0x0220), top: B:115:0x0013 }] */
    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void newWebViewCreated(LVK lvk) throws IOException, NumberFormatException {
        C47902MqC c47902MqC;
        IABAdsContext iABAdsContext;
        IABAdsMetaCheckoutPaymentsSDKDataExtension iABAdsMetaCheckoutPaymentsSDKDataExtension;
        String string;
        O1P o1p;
        C24750yX.A0G(lvk, 0);
        this.A07 = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
        try {
            InterfaceC50561OYr interfaceC50561OYr = this.mFragmentController;
            if (interfaceC50561OYr != null) {
                this.A02 = new C47902MqC(this, interfaceC50561OYr);
                if (interfaceC50561OYr.getActivity() != null) {
                    A01();
                    C03b c03bA01 = AnonymousClass016.A01(C50367OOd.A01(interfaceC50561OYr, 44));
                    this.A08 = c03bA01;
                    C47902MqC c47902MqC2 = this.A02;
                    if (c47902MqC2 != null) {
                        C24750yX.A0K(c03bA01, "null cannot be cast to non-null type kotlin.Lazy<com.facebook.facebookpay.offsite.inappwebviewer.FbIAWCheckoutHandler>");
                        IABAdsContext iABAdsContext2 = this.A04;
                        if (iABAdsContext2 != null) {
                            Integer num = iABAdsContext2.A0E;
                            List list = iABAdsContext2.A0Q;
                            String str = iABAdsContext2.A0K;
                            Integer num2 = iABAdsContext2.A0D;
                            Integer num3 = iABAdsContext2.A0H;
                            Integer num4 = iABAdsContext2.A0I;
                            Integer num5 = iABAdsContext2.A0F;
                            String str2 = iABAdsContext2.A0O;
                            List list2 = iABAdsContext2.A0P;
                            Map map = iABAdsContext2.A0R;
                            String str3 = iABAdsContext2.A0J;
                            String str4 = iABAdsContext2.A0L;
                            IABAdsMetaCheckoutDataExtension iABAdsMetaCheckoutDataExtension = iABAdsContext2.A02;
                            IgPromoAdsExtension igPromoAdsExtension = iABAdsContext2.A0A;
                            ShopsExtensionData shopsExtensionData = iABAdsContext2.A0B;
                            iABAdsContext = new IABAdsContext(iABAdsContext2.A00, null, iABAdsMetaCheckoutDataExtension, iABAdsContext2.A03, null, iABAdsContext2.A04, null, iABAdsContext2.A05, iABAdsContext2.A06, iABAdsContext2.A07, iABAdsContext2.A08, iABAdsContext2.A09, igPromoAdsExtension, shopsExtensionData, null, num, num2, num3, num4, num5, str, str2, str3, str4, iABAdsContext2.A0M, null, list, list2, map, iABAdsContext2.A0S, iABAdsContext2.A0T);
                        } else {
                            iABAdsContext = null;
                        }
                        C47912MqN c47912MqN = new C47912MqN(interfaceC50561OYr, iABAdsContext);
                        FragmentActivity activity = interfaceC50561OYr.getActivity();
                        M31 m31 = new M31();
                        ((O1R) m31).A00 = activity;
                        ((O1R) m31).A02 = c47902MqC2;
                        m31.A05 = c03bA01;
                        ((O1R) m31).A03 = c47912MqN;
                        InterfaceC50561OYr interfaceC50561OYr2 = c47912MqN.A00;
                        FragmentActivity activity2 = interfaceC50561OYr2.getActivity();
                        IABAdsContext iABAdsContext3 = c47912MqN.A01;
                        DisclaimerText disclaimerText = null;
                        if (iABAdsContext3 != null) {
                            iABAdsMetaCheckoutPaymentsSDKDataExtension = iABAdsContext3.A03;
                            Map map2 = iABAdsContext3.A0R;
                            if (map2 != null) {
                                disclaimerText = (DisclaimerText) map2.get(MJC.A0B);
                            }
                        } else {
                            iABAdsMetaCheckoutPaymentsSDKDataExtension = null;
                        }
                        M30 m30 = new M30();
                        m30.A01 = iABAdsMetaCheckoutPaymentsSDKDataExtension;
                        C273418w c273418wA0Q = AbstractC93754aD.A0Q(65552);
                        FbUserSession fbUserSession = C19p.A07;
                        FbUserSession fbUserSessionA04 = C273418w.A04(c273418wA0Q);
                        m30.A00 = fbUserSessionA04;
                        if (disclaimerText != null) {
                            O1Q o1q = new O1Q();
                            List list3 = disclaimerText.A01;
                            o1q.A00 = list3 != null ? (DisclaimerBodyUrlRanges) AbstractC12100Xa.A0V(list3) : null;
                            o1p = o1q;
                        } else {
                            O1P o1p2 = new O1P();
                            String string2 = activity2 != null ? activity2.getString(R.string._name_removed__res_0x7f1400ea) : null;
                            if (string2 == null) {
                                string2 = "";
                            }
                            if (activity2 == null || (string = activity2.getString(R.string._name_removed__res_0x7f1400e9)) == null) {
                                string = "";
                            }
                            C24750yX.A0C(AbstractC10760Rg.A0b(string2, string, ' '));
                            o1p = o1p2;
                        }
                        if (activity2 != null) {
                            activity2.getString(R.string._name_removed__res_0x7f1400eb);
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        O1P o1p3 = o1p;
                        C24750yX.A0G(fbUserSessionA04, 1);
                        C46467M2z c46467M2z = new C46467M2z();
                        if (activity2 != null) {
                            JA4 ja4A01 = C95914eP.A01();
                            C24750yX.A0F(ja4A01);
                            ((MPV) c46467M2z).A00 = new LHL(activity2, ja4A01);
                            ja4A01.A01(activity2);
                        }
                        c46467M2z.A02 = interfaceC50561OYr2;
                        c46467M2z.A00 = activity2;
                        c46467M2z.A04 = o1p3;
                        c46467M2z.A01 = fbUserSessionA04;
                        c46467M2z.A03 = interfaceC50561OYr2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        m30.A02 = c46467M2z;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        ((O1R) m31).A04 = m30;
                        ((O1R) m31).A01 = new MutableLiveData();
                        m31.A06 = C50368OOe.A01(m31, 5);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        ((M32) m31).A01 = interfaceC50561OYr;
                        ((M32) m31).A04 = c03bA01;
                        ((M32) m31).A02 = c47912MqN;
                        ((M32) m31).A03 = iABAdsContext;
                        Intent intent = interfaceC50561OYr.getIntent();
                        if (intent != null) {
                            intent.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID");
                        }
                        ((M32) m31).A00 = LBf.A00(c47902MqC2, 19);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        m31.A00 = interfaceC50561OYr;
                        m31.A01 = C273518x.A00(132011);
                        m31.A04 = C50366OOc.A00(m31, 5);
                        m31.A03 = C50366OOc.A00(m31, 4);
                        m31.A02 = C50366OOc.A00(m31, 3);
                        ((FBPayMessengerConfig) C273418w.A0D(m31.A01)).A01();
                        FragmentActivity activity3 = interfaceC50561OYr.getActivity();
                        C24750yX.A0F(activity3);
                        AbstractC93754aD.A1E(C273318u.A01(activity3, 65552));
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A05 = m31;
                        c47902MqC = this.A02;
                        if (c47902MqC == null) {
                            C46942MXj c46942MXj = new C46942MXj();
                            c46942MXj.A02 = c47902MqC;
                            c46942MXj.A04 = C18N.A10();
                            c46942MXj.A00 = new C49037NfT();
                            c46942MXj.A01 = new C49039NfV(c46942MXj, 1);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c46942MXj.A03 = AbstractC93734aB.A1C(lvk);
                            lvk.A0Q(c46942MXj, "fbpayIAWBridge");
                            this.A03 = c46942MXj;
                            return;
                        }
                        C24750yX.A0O("messageHandlerCallback");
                    } else {
                        C24750yX.A0O("messageHandlerCallback");
                    }
                } else {
                    c47902MqC = this.A02;
                    if (c47902MqC == null) {
                    }
                }
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th) {
            A04(th);
        }
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
    }

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void onDomLoaded(LVK lvk) {
        C24750yX.A0G(lvk, 0);
        A01();
        A02(this);
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public boolean onHandleBackButtonPress() {
        M32 m32 = this.A05;
        if (m32 == null) {
            return false;
        }
        m32.A00();
        return false;
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public void onPageFinished(LVK lvk, String str) {
        C24750yX.A0I(lvk, str);
        A02(this);
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public void onPageStart(String str) {
        C24750yX.A0G(str, 0);
        A01();
        if (!C24750yX.areEqual(this.A06, str)) {
            if (!C24750yX.areEqual(A00(this.A06), A00(str))) {
                if (this.A08 != null) {
                    NH4.A08(this);
                    throw AnonymousClass001.A0R("isProductConfigInitialized");
                }
                InterfaceC50561OYr interfaceC50561OYr = this.mFragmentController;
                if (interfaceC50561OYr != null && C18N.A1X(NOo.A00(), 36314554078994978L)) {
                    FragmentActivity activity = interfaceC50561OYr.getActivity();
                    if (activity != null) {
                        activity.runOnUiThread(new RunnableC50036OAa(this, interfaceC50561OYr));
                    }
                    FragmentActivity activity2 = interfaceC50561OYr.getActivity();
                    if (activity2 != null) {
                        LifecycleOwnerKt.getLifecycleScope(activity2);
                        C95914eP.A0F(C95914eP.A0C());
                        C06D.A03(null, "FBPayCoroutines Factory is not provided!");
                        throw C0RU.createAndThrow();
                    }
                }
            }
            this.A06 = str;
            M32 m32 = this.A05;
            if (m32 != null) {
                m32.A00();
            }
        }
        if (this.A08 != null) {
            NH4.A08(this);
            throw AnonymousClass001.A0R("getLaunchIsAvailable");
        }
        A03(this);
        if (this.A08 != null) {
            NH4.A08(this);
            throw AnonymousClass001.A0R("isProductConfigInitialized");
        }
        A02(this);
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public void onUrlMayChange(String str) {
        A01();
        if (!C18N.A1X(NOo.A00(), 36322731696606554L) || str == null) {
            return;
        }
        if (this.A08 != null) {
            NH4.A08(this);
            throw AnonymousClass001.A0R("getLaunchIsAvailable");
        }
        A03(this);
        if (this.A08 != null) {
            NH4.A08(this);
            throw AnonymousClass001.A0R("isProductConfigInitialized");
        }
        A02(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) throws IOException, NumberFormatException {
        C24750yX.A0I(thread, th);
        A04(th);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.A07;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void webViewPopped(LVK lvk) {
        C24750yX.A0G(lvk, 0);
    }
}
