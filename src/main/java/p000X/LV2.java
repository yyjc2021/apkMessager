package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.autofill.AutofillManager;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.browser.lite.bridge.BrowserLiteJSBridgeProxy;
import com.facebook.browser.lite.extensions.autofill.base.AutofillOptOutCallbackHandler;
import com.facebook.browser.lite.extensions.autofill.base.jsbridge.AutofillSharedJSBridgeProxy;
import com.facebook.browser.lite.extensions.autofill.base.jsbridge.AutofillSharedJSBridgeProxy.AutofillJSBridgeCallback;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.facebook.browser.lite.ipc.BrowserLiteCallback;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.proxygen.LigerHttpResponseHandler;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LV2 extends NH4 implements InterfaceC50584Ob0, InterfaceC50583Oaz, InterfaceC50582Oay, ORS {
    public NG9 A00;

    public static final String A00(Integer num, String str) {
        switch (AbstractC36436HSr.A0E(num, 0)) {
            case 0:
                return "//connect.facebook.net/en_US/iab.autofill.payment.enhanced.v2.js";
            case 1:
                return "//connect.facebook.net/en_US/iab.autofill.enhanced.js";
            case 2:
                return "//connect.facebook.net/en_US/contact.iab.autofill.qrt.js";
            case 3:
                return "http://connect.facebook.net/en_US/iab.autofill.beta.enhanced.js";
            default:
                return AbstractC93744aC.A0v("http://connect.%s.od.facebook.net/en_US/iab.autofill.enhanced.js", AbstractC44811L6q.A1a(str, 1));
        }
    }

    public static final void A01(NG9 ng9) {
        BSQ bsq;
        C48213Mw2 c48213Mw2 = ng9.A07;
        C46103LqF c46103LqF = c48213Mw2.A04;
        if (c46103LqF.A0A.isEmpty() || (bsq = c48213Mw2.A02.A01) == null) {
            return;
        }
        Map mapA01 = AbstractC48419N4h.A01(bsq);
        Set set = c46103LqF.A0A;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : set) {
            if (NMz.A0G.contains(obj)) {
                arrayListA0t.add(obj);
            }
        }
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(arrayListA0t));
        for (Object obj2 : arrayListA0t) {
            Object obj3 = c48213Mw2.A02.A08.get(obj2);
            String strA0c = AnonymousClass001.A0c(obj2, mapA01);
            boolean z = c48213Mw2.A0A.A0B;
            linkedHashMapA0s.put(obj2, (z || !(strA0c == null || strA0c.length() == 0)) ? !z ? "non_empty" : !C24750yX.areEqual(obj3, strA0c) ? "has_changes" : "no_changes" : LigerHttpResponseHandler.DEFAULT_REASON);
        }
        NHE.A00(new C46101LqC(null, null, null, null, null, null, null, null, null, null, linkedHashMapA0s, false), NQJ.A00(c48213Mw2, ng9.A0D), ng9, null, c48213Mw2.A0A.A0B ? "EDIT_FIELD_END" : "FILL_FIELD_END");
    }

    public static final void A02(NG9 ng9) {
        C24750yX.A0G(ng9, 0);
        C48213Mw2 c48213Mw2 = ng9.A07;
        Integer num = C0RG.A00;
        EnumC99524kr enumC99524kr = EnumC99524kr.A03;
        Integer num2 = C0RG.A01;
        if (NNm.A03(c48213Mw2, new BTK(enumC99524kr, num, num2)) && !A07(c48213Mw2, new BTK(enumC99524kr, num, num2))) {
            AbstractC48723NNk.A02(ng9, new BTK(enumC99524kr, num, num2), null);
        }
        EnumC99524kr enumC99524kr2 = EnumC99524kr.A06;
        if (!NNm.A03(c48213Mw2, new BTK(enumC99524kr2, num, num2)) || A07(c48213Mw2, new BTK(enumC99524kr2, num, num2))) {
            return;
        }
        AbstractC48723NNk.A02(ng9, new BTK(enumC99524kr2, num, num2), null);
    }

    private void A03(LVK lvk) {
        NG9 ng9 = this.A00;
        C24750yX.A0G(ng9.A0D, 0);
        C48400N2s c48400N2s = ng9.A09;
        Integer numA00 = c48400N2s.A00(772803659, 0);
        String strA03 = NQ1.A03(LVK.A01(lvk));
        String strA032 = NQ1.A03(lvk.A0H());
        if (TextUtils.isEmpty(strA03) || TextUtils.isEmpty(strA032)) {
            return;
        }
        C48213Mw2 c48213Mw2 = ng9.A07;
        BTQ btq = c48213Mw2.A0I;
        Set set = (Set) btq.A00;
        if (set.contains(strA03) || set.contains(strA032)) {
            return;
        }
        c48213Mw2.A08.A05 = false;
        Intent intent = this.mIntent;
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("BrowserLiteIntent.EXTRA_AUTOFILL_DEBUG_KEY", false) : false;
        Map map = (Map) btq.A01;
        Boolean bool = (Boolean) map.get(strA032);
        if (bool != null) {
            if (booleanExtra) {
                AbstractC165607oQ.A1G(ng9.A00, AbstractC10760Rg.A1D("Autofill Opt Out: ", bool.booleanValue()), 0);
            }
            if (!bool.booleanValue()) {
                A08(lvk);
            }
        } else {
            Context context = ng9.A00;
            Boolean boolValueOf = Boolean.valueOf(booleanExtra);
            C50217OHc c50217OHc = new C50217OHc(this, 0);
            AutofillOptOutCallbackHandler autofillOptOutCallbackHandler = new AutofillOptOutCallbackHandler();
            int iA03 = C0DX.A03(980996722);
            autofillOptOutCallbackHandler.A00 = context;
            autofillOptOutCallbackHandler.A03 = c50217OHc;
            autofillOptOutCallbackHandler.A04 = boolValueOf.booleanValue();
            autofillOptOutCallbackHandler.A01 = lvk;
            autofillOptOutCallbackHandler.A02 = map;
            C0DX.A09(-1768149233, iA03);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            BrowserLiteCallback browserLiteCallback = NOT.A00().A04;
            if (browserLiteCallback != null) {
                try {
                    browserLiteCallback.Bqa(autofillOptOutCallbackHandler, strA032);
                } catch (RemoteException e) {
                    C18960nH.A0J("BrowserLiteCallbacker", "Error in onAutofillOptOutCall", e);
                }
            }
        }
        c48400N2s.A01(numA00, 772803659);
    }

    public static final boolean A04(C48213Mw2 c48213Mw2, EnumC99524kr enumC99524kr) {
        C46100LqB c46100LqB;
        BTS btsA0Z = AbstractC44812L6r.A0Z(c48213Mw2.A0G, enumC99524kr);
        return (btsA0Z == null || (c46100LqB = (C46100LqB) btsA0Z.A00) == null || c46100LqB.A00 == null) ? false : true;
    }

    public static final boolean A05(C48213Mw2 c48213Mw2, EnumC99524kr enumC99524kr) {
        C46100LqB c46100LqB;
        BSQ bsq;
        BTS btsA0Z = AbstractC44812L6r.A0Z(c48213Mw2.A0G, enumC99524kr);
        if (btsA0Z == null || (c46100LqB = (C46100LqB) btsA0Z.A00) == null || (bsq = c46100LqB.A01) == null) {
            return false;
        }
        return NQ7.A07(NQ7.A00(null, bsq));
    }

    public static final boolean A06(C48213Mw2 c48213Mw2, EnumC99524kr enumC99524kr) {
        BTS btsA0Z = AbstractC44812L6r.A0Z(c48213Mw2.A0G, enumC99524kr);
        return (btsA0Z != null ? btsA0Z.A01 : null) == C0RG.A01;
    }

    public static final boolean A07(C48213Mw2 c48213Mw2, BTK btk) {
        List listA0y;
        C24750yX.A0G(c48213Mw2, 0);
        String str = c48213Mw2.A0O.A01;
        if (str == null || (listA0y = AbstractC44810L6p.A0y(str, (Map) c48213Mw2.A0H.A01)) == null) {
            return false;
        }
        return listA0y.contains(new BTS(btk, C0RG.A0C));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A08(LVK lvk) {
        String str;
        C49065Nfv c49065Nfv;
        if (this.mIntent != null) {
            NG9 ng9 = this.A00;
            C46094Lq3 c46094Lq3 = ng9.A07.A00;
            boolean z = c46094Lq3.A04;
            if (ng9.A00 == null) {
                c46094Lq3.A04 = true;
                Integer num = C18N.A1X(ng9.A0D.A00, 36311727997914820L) ? C0RG.A00 : C0RG.A01;
                C99454kk c99454kk = ng9.A0C.A04;
                String strA00 = AbstractC99654l4.A00(c99454kk.A00, c99454kk.A08, "");
                if (AbstractC36437HSs.A1b(AnonymousClass001.A1O(TextUtils.isEmpty(strA00) ? 1 : 0))) {
                    num = strA00.equalsIgnoreCase("beta") ? C0RG.A0N : C0RG.A0Y;
                }
                C24750yX.A0G(num, 0);
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("(function(d, s, id){    var sdkURL = \"%s\";    var js, fjs = d.getElementsByTagName(s)[0];    if (d.getElementById(id)) {return;}    js = d.createElement(s); js.id = id;    js.src = sdkURL;    fjs.parentNode.insertBefore(js, fjs);}(document, 'script', 'instagram-autofill-sdk'));", A00(num, strA00));
                C24750yX.A0C(strLocaleSafe);
                LVK.A02(null, lvk, strLocaleSafe);
                return;
            }
            if (z) {
                return;
            }
            c46094Lq3.A04 = true;
            C99454kk c99454kk2 = ng9.A0C.A04;
            String strA002 = "";
            String strA003 = AbstractC99654l4.A00(c99454kk2.A00, c99454kk2.A08, "");
            if (AbstractC36437HSs.A1b(AnonymousClass001.A1O(TextUtils.isEmpty(strA003) ? 1 : 0))) {
                strA002 = A00(strA003.equalsIgnoreCase("beta") ? C0RG.A0N : C0RG.A0Y, strA003);
            }
            Context applicationContext = (this.mContext == null || !C18N.A1X(ng9.A0D.A00, 36311728007024420L)) ? this.mContext : this.mContext.getApplicationContext();
            if (applicationContext != null) {
                C99424kh c99424kh = ng9.A0D;
                if (AbstractC44810L6p.A1T(c99424kh, AbstractC99644l3.A0P)) {
                    str = "autofill_test_android";
                    C49066Nfw c49066Nfw = new C49066Nfw();
                    c49066Nfw.A00 = applicationContext;
                    c49066Nfw.A01 = new NGe();
                    c49065Nfv = c49066Nfw;
                } else {
                    str = "autofill_contact_enhanced";
                    C49065Nfv c49065Nfv2 = new C49065Nfv();
                    c49065Nfv2.A00 = applicationContext;
                    c49065Nfv2.A01 = new NGe();
                    c49065Nfv = c49065Nfv2;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                MYA myaA00 = AbstractC47015Mai.A00(applicationContext);
                if (strA002.length() != 0) {
                    C18N.A1O(str, false, myaA00.A03);
                    C29051Hk c29051Hk = AbstractC47556MkM.A01;
                    NKz nKz = new NKz();
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    C03R c03rA17 = C18N.A17(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, ConstantsKt.CAMERA_ID_FRONT);
                    C03R c03rA172 = C18N.A17("url", strA002);
                    Object obj = myaA00.A07.get(str);
                    if (obj == null) {
                        obj = "x";
                    }
                    linkedHashMapA10.put(str, C05A.A07(c03rA17, c03rA172, C18N.A17("file_name", obj)));
                    Context context = myaA00.A00;
                    C49043NfZ c49043NfZ = new C49043NfZ(myaA00);
                    C24750yX.A0G(context, 1);
                    new LWU(0, context, new C49044Nfa(c49043NfZ), nKz, linkedHashMapA10).A01(new Void[0]);
                }
                MYA myaA002 = AbstractC47015Mai.A00(applicationContext);
                C49041NfX c49041NfX = new C49041NfX();
                if (C18N.A1X(c99424kh.A00, 36311728007089957L)) {
                    c49041NfX.A02 = AbstractC93734aB.A1C(lvk);
                } else {
                    c49041NfX.A01 = lvk;
                }
                c49041NfX.A00 = c49065Nfv;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                myaA002.A00(c49041NfX, str);
            }
        }
    }

    @Override // p000X.NH4, p000X.OW1
    public void destroy() {
        NG9 ng9 = this.A00;
        Iterator itA0v = C18O.A0v(ng9.A0R);
        while (itA0v.hasNext()) {
            LVK lvk = (LVK) itA0v.next();
            lvk.A0J = null;
            if (ng9.A0R.get(lvk) != null && AbstractC44811L6q.A1W(ng9.A0D, AbstractC99644l3.A0Q)) {
                ConcurrentHashMap concurrentHashMap = AbstractC47014Mah.A00().A04;
                concurrentHashMap.remove("initializeCallbackHandler");
                concurrentHashMap.remove("notifyAutofillFocusoutEventV2");
                concurrentHashMap.remove("autofillAppliedStatusesV2");
                concurrentHashMap.remove("formSubmitted");
                concurrentHashMap.remove("proactivePromptsContactAutofillCallback");
                concurrentHashMap.remove("requestAutoFill");
                concurrentHashMap.remove("selectedContactFieldTag");
                concurrentHashMap.remove("saveAutofillData");
            }
        }
        ng9.A0R = AnonymousClass001.A0w();
        super.destroy();
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public void doUpdateVisitedHistory(LVK lvk, String str, boolean z) {
        BSQ bsq;
        C46103LqF c46103LqF;
        Map map;
        BTP btp = new BTP(EnumC46581MGk.A0B, C0RG.A01);
        NG9 ng9 = this.A00;
        N4Z.A00(ng9, btp);
        C48213Mw2 c48213Mw2 = ng9.A07;
        c48213Mw2.A02.A0A = false;
        C99424kh c99424kh = ng9.A0D;
        if (c99424kh.A02(true)) {
            if (C18N.A1X(c99424kh.A00, 36311727993917092L) && (map = (c46103LqF = c48213Mw2.A04).A07) != null && !map.isEmpty()) {
                C46081Lpi c46081Lpi = c48213Mw2.A03;
                String str2 = c46081Lpi.A03;
                C24750yX.A0G(str2, 0);
                String strA0e = C18O.A0e();
                Number number = (Number) c48213Mw2.A0C.A00;
                String str3 = number != null ? 1 - number.intValue() != 0 ? "1234" : "5678" : null;
                String str4 = this.mWebViewController != null ? c48213Mw2.A0O.A01 : null;
                String strA03 = NQ1.A03(c48213Mw2.A0O.A01);
                String str5 = NQJ.A00(c48213Mw2, c99424kh).value;
                String str6 = c46081Lpi.A02;
                if (!map.isEmpty()) {
                    ArrayList arrayListA0v = AnonymousClass001.A0v(map.values());
                    if (!arrayListA0v.isEmpty()) {
                        Bundle bundleA0G = ng9.A01;
                        if (bundleA0G == null) {
                            bundleA0G = C18N.A0G();
                            bundleA0G.putString("autofill_iab_session_id", str2);
                            bundleA0G.putString("ad_id", str6);
                            bundleA0G.putString("current_url", str4);
                            bundleA0G.putString("origin_host", strA03);
                            bundleA0G.putString("autofill_form_id", strA0e);
                            bundleA0G.putString("autofill_mobile_app_id", str3);
                            bundleA0G.putString("autofill_type", str5);
                            ArrayList<? extends Parcelable> arrayListA0t = AnonymousClass001.A0t();
                            Iterator it = arrayListA0v.iterator();
                            while (it.hasNext()) {
                                arrayListA0t.add(((N16) it.next()).A00());
                            }
                            bundleA0G.putParcelableArrayList("autofill_field_detection_bundle_data_list", arrayListA0t);
                        } else {
                            Bundle bundleA0G2 = C18N.A0G();
                            bundleA0G2.putString("autofill_iab_session_id", str2);
                            bundleA0G2.putString("ad_id", str6);
                            bundleA0G2.putString("current_url", str4);
                            bundleA0G2.putString("origin_host", strA03);
                            bundleA0G2.putString("autofill_form_id", strA0e);
                            bundleA0G2.putString("autofill_mobile_app_id", str3);
                            bundleA0G2.putString("autofill_type", str5);
                            ArrayList<? extends Parcelable> arrayListA0t2 = AnonymousClass001.A0t();
                            Iterator it2 = arrayListA0v.iterator();
                            while (it2.hasNext()) {
                                arrayListA0t2.add(((N16) it2.next()).A00());
                            }
                            bundleA0G2.putParcelableArrayList("autofill_field_detection_bundle_data_list", arrayListA0t2);
                            bundleA0G.putAll(bundleA0G2);
                        }
                        NOT notA00 = NOT.A00();
                        HashMap mapA0w = AnonymousClass001.A0w();
                        mapA0w.put("action", "BrowserLiteIntent.IAB_AUTOFILL_CROWDSOURCING_PREDICTIONS");
                        NOT.A01(new LUL(bundleA0G, notA00, mapA0w, 2), notA00);
                    }
                }
                c46103LqF.A07 = null;
            }
            NNj.A03(ng9, btp);
            BTN btnA00 = N4T.A00(null, ng9, btp);
            if (!btnA00.A01) {
                NNj.A04(ng9, btp, btnA00.A01(C0RG.A00));
            }
            C48213Mw2 c48213Mw22 = ng9.A07;
            C46100LqB c46100LqB = c48213Mw22.A01;
            if (c46100LqB != null && (bsq = c46100LqB.A01) != null && c48213Mw22.A02.A05 != null) {
                N4P.A00(ng9, bsq, NQ7.A00(null, bsq), "ALL_NAVIGATION");
                c48213Mw22.A01 = null;
            }
            ((Map) c48213Mw2.A0H.A01).clear();
        }
    }

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void newWebViewCreated(LVK lvk) throws Exception {
        NG9 ng9 = this.A00;
        C99424kh c99424kh = ng9.A0D;
        C28471Ev c28471Ev = AbstractC99644l3.A0Q;
        String str = AbstractC44810L6p.A1T(c99424kh, c28471Ev) ? "_AutofillMessageHandler" : "_AutofillExtensions";
        Intent intent = this.mIntent;
        C48243Mxl c48243Mxl = ng9.A06;
        AutofillSharedJSBridgeProxy autofillSharedJSBridgeProxy = new AutofillSharedJSBridgeProxy();
        ((BrowserLiteJSBridgeProxy) autofillSharedJSBridgeProxy).A03 = str;
        autofillSharedJSBridgeProxy.A05 = "";
        synchronized (autofillSharedJSBridgeProxy) {
            ((BrowserLiteJSBridgeProxy) autofillSharedJSBridgeProxy).A01 = lvk;
            if (lvk != null) {
                ((BrowserLiteJSBridgeProxy) autofillSharedJSBridgeProxy).A02 = lvk.A0H();
            }
        }
        autofillSharedJSBridgeProxy.A04 = autofillSharedJSBridgeProxy.new AutofillJSBridgeCallback();
        autofillSharedJSBridgeProxy.A01 = intent;
        autofillSharedJSBridgeProxy.A02 = c48243Mxl;
        autofillSharedJSBridgeProxy.A03 = ng9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (AbstractC44810L6p.A1T(c99424kh, c28471Ev)) {
            NLg nLgA00 = AbstractC47014Mah.A00();
            nLgA00.A01(new C49040NfW(autofillSharedJSBridgeProxy, 1), "initializeCallbackHandler");
            nLgA00.A01(new C49040NfW(autofillSharedJSBridgeProxy, 2), "notifyAutofillFocusoutEventV2");
            nLgA00.A01(new C49040NfW(autofillSharedJSBridgeProxy, 3), "autofillAppliedStatusesV2");
            nLgA00.A01(new C49040NfW(autofillSharedJSBridgeProxy, 4), "formSubmitted");
            nLgA00.A01(new C49040NfW(autofillSharedJSBridgeProxy, 5), "proactivePromptsContactAutofillCallback");
            nLgA00.A01(new C49040NfW(autofillSharedJSBridgeProxy, 6), "requestAutoFill");
            nLgA00.A01(new C49040NfW(autofillSharedJSBridgeProxy, 7), "selectedContactFieldTag");
            nLgA00.A01(new C49040NfW(autofillSharedJSBridgeProxy, 8), "saveAutofillData");
        }
        String str2 = ((BrowserLiteJSBridgeProxy) autofillSharedJSBridgeProxy).A03;
        if (str2 == null) {
            C24750yX.A0O("name");
            throw C0RU.createAndThrow();
        }
        lvk.A0Q(autofillSharedJSBridgeProxy, str2);
        NG9 ng92 = this.A00;
        C99454kk c99454kk = ng92.A0C.A04;
        String strA00 = AbstractC99654l4.A00(c99454kk.A00, c99454kk.A08, "");
        if (AbstractC36437HSs.A1b(AnonymousClass001.A1O(TextUtils.isEmpty(strA00) ? 1 : 0))) {
            Context context = ng92.A00;
            if (context != null) {
                AbstractC165607oQ.A1G(context, AbstractC10760Rg.A0Z("Internal Autofill JS OD Override: ", strA00), 0);
            }
            if (!strA00.equalsIgnoreCase("beta")) {
                lvk.A04().setCacheMode(2);
            }
        }
        NG9 ng93 = this.A00;
        ng93.A0M = lvk;
        lvk.A0J = new C49128NhB(this);
        if (ng93.A0D.A02(true)) {
            new OKX(lvk.A03(), this).start();
        }
        try {
            Class.forName("com.google.common.cache.LocalCache$Segment");
        } catch (ClassNotFoundException e) {
            C18960nH.A0I("AutofillControllerBase", "Unable to find com.google.common.cache.LocalCache$Segment class", e);
        }
        NG9 ng94 = this.A00;
        HashMap map = new HashMap(ng94.A0R);
        map.put(lvk, autofillSharedJSBridgeProxy);
        ng94.A0R = map;
        NG9 ng95 = this.A00;
        if (AbstractC44811L6q.A1W(ng95.A0D, AbstractC99644l3.A0G)) {
            new LWT(new C47662Mm8(this), ng95.A0C, 1).A01(new Void[0]);
        }
        if (this.mRootView != null) {
            NG9 ng96 = this.A00;
            if (ng96.A02() != null) {
                MOM mom = ng96.A0E;
                View view = this.mRootView;
                Context contextA03 = lvk.A03();
                ng96.A02();
                C24750yX.A0G(view, 0);
                new C50279OKa(contextA03, view, ng96, mom).start();
                View view2 = this.mRootView;
                Context contextA032 = lvk.A03();
                ng96.A02();
                C24750yX.A0G(view2, 0);
                new OKZ(contextA032, view2, ng96, mom).start();
            }
        }
        ng93.A0C.A00(new C45158LUa(ng93, 1));
        new OKU(this).start();
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onBrowserClose() {
        NG9 ng9 = this.A00;
        A02(ng9);
        if (ng9.A0D.A02(true)) {
            A01(ng9);
            C46100LqB c46100LqB = ng9.A07.A02;
            BSQ bsq = c46100LqB.A01;
            if (bsq != null && c46100LqB.A05 != null) {
                N4P.A00(ng9, bsq, NQ7.A00(null, bsq), "IAB_CLOSE");
            }
            C48400N2s c48400N2s = ng9.A09;
            if (AbstractC44810L6p.A1T(c48400N2s.A00, AbstractC99644l3.A05)) {
                c48400N2s.A01.endAllInstancesOfMarker(772805755, (short) 615);
            }
        }
    }

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void onDomLoaded(LVK lvk) {
        A03(lvk);
        this.A00.A07.A0O.A01 = lvk.A0H();
    }

    @Override // p000X.NH4, p000X.OW1
    public void onExtensionCreated(Context context, Intent intent, View view, InterfaceC50561OYr interfaceC50561OYr, InterfaceC50550OYb interfaceC50550OYb, OZ4 oz4) {
        if (interfaceC50550OYb instanceof LifecycleOwner) {
            this.A00.A03 = (LifecycleOwner) interfaceC50550OYb;
        }
        NG9 ng9 = this.A00;
        ng9.A02 = view;
        ng9.A0K = interfaceC50561OYr;
        ng9.A0L = interfaceC50550OYb;
        super.onExtensionCreated(context, intent, view, interfaceC50561OYr, interfaceC50550OYb, oz4);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00b7  */
    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onHandleNewIntentInBackground(String str, Intent intent) {
        C46100LqB c46100LqB;
        ContactValuesModel contactValuesModel;
        C46100LqB c46100LqB2;
        if (str.equals("ACTION_PROMPT_IAB_AUTOFILL_ON_EXIT_BROWSER")) {
            NG9 ng9 = this.A00;
            C48213Mw2 c48213Mw2 = ng9.A07;
            C99424kh c99424kh = ng9.A0D;
            boolean zA0Q = C24750yX.A0Q(0, c48213Mw2, c99424kh);
            if (AbstractC48726NNo.A02(c48213Mw2, c99424kh, false) || AbstractC48726NNo.A03(c48213Mw2, c99424kh, false)) {
                C48213Mw2 c48213Mw22 = ng9.A07;
                C24750yX.A0G(c48213Mw22, 0);
                if (!((Map) c48213Mw22.A0G.A00).isEmpty()) {
                    EnumC99524kr enumC99524kr = EnumC99524kr.A04;
                    EnumC99524kr enumC99524kr2 = enumC99524kr;
                    if (!A06(c48213Mw22, enumC99524kr) || !A05(c48213Mw22, enumC99524kr) || !A04(c48213Mw22, enumC99524kr)) {
                        EnumC99524kr enumC99524kr3 = EnumC99524kr.A03;
                        if (A06(c48213Mw22, enumC99524kr3)) {
                            EnumC99524kr enumC99524kr4 = EnumC99524kr.A06;
                            if (!A06(c48213Mw22, enumC99524kr4) || !A05(c48213Mw22, enumC99524kr4) || !A04(c48213Mw22, enumC99524kr3)) {
                                enumC99524kr2 = EnumC99524kr.A06;
                                if (!A06(c48213Mw22, enumC99524kr2) || !A05(c48213Mw22, enumC99524kr2)) {
                                    if (A06(c48213Mw22, enumC99524kr3) && A04(c48213Mw22, enumC99524kr3)) {
                                        enumC99524kr2 = enumC99524kr3;
                                    }
                                }
                            }
                        }
                    }
                    c48213Mw22.A03.A07 = zA0Q;
                    NMU.A00(c48213Mw22);
                    C22571Anq c22571Anq = c48213Mw22.A0G;
                    BTS btsA0Z = AbstractC44812L6r.A0Z(c22571Anq, enumC99524kr);
                    ContactEntryModel contactEntryModelA0L = ((btsA0Z == null && (btsA0Z = (BTS) ((Map) c22571Anq.A00).get(EnumC99524kr.A03)) == null) || (c46100LqB = (C46100LqB) btsA0Z.A00) == null || (contactValuesModel = c46100LqB.A00) == null) ? null : AbstractC44812L6r.A0L(contactValuesModel);
                    if (contactEntryModelA0L == null || (enumC99524kr2 != EnumC99524kr.A03 && enumC99524kr2 != enumC99524kr)) {
                        contactEntryModelA0L = null;
                    }
                    int iOrdinal = enumC99524kr2.ordinal();
                    if (iOrdinal == 3 || iOrdinal == zA0Q) {
                        C22571Anq c22571Anq2 = c48213Mw22.A0G;
                        BTS btsA0Z2 = AbstractC44812L6r.A0Z(c22571Anq2, enumC99524kr);
                        if ((btsA0Z2 != null || (btsA0Z2 = (BTS) ((Map) c22571Anq2.A00).get(EnumC99524kr.A06)) != null) && (c46100LqB2 = (C46100LqB) btsA0Z2.A00) != null) {
                            c48213Mw22.A02 = c46100LqB2;
                        }
                        BTP btp = new BTP(EnumC46581MGk.A06, C0RG.A01);
                        NNj.A03(ng9, btp);
                        BTN btnA00 = N4T.A00(contactEntryModelA0L, ng9, btp);
                        boolean z = btnA00.A01;
                        if (!z) {
                            NNj.A04(ng9, btp, btnA00.A01(C0RG.A00));
                        }
                        return z;
                    }
                    if (iOrdinal == 0) {
                        BTP btp2 = new BTP(EnumC46581MGk.A06, C0RG.A00);
                        NNj.A03(ng9, btp2);
                        if (contactEntryModelA0L != null) {
                            N4T.A01(contactEntryModelA0L, ng9, btp2);
                            return zA0Q;
                        }
                    } else if (iOrdinal != 2) {
                        throw C18N.A16();
                    }
                }
                NHE.A00(new C46101LqC(null, null, null, null, null, null, null, null, null, null, C05A.A0E(), false), NQJ.A00(ng9.A07, ng9.A0D), ng9, null, "NUX_PERSONALIZATION_CACHE_MISSED");
                return false;
            }
            C24750yX.A0G(this.A00, 0);
        } else if (str.equals("ACTION_IAB_AUTOFILL_OPTOUT_FETCHED")) {
            String stringExtra = intent.getStringExtra("BrowserLiteIntent.EXTRA_AUTOFILL_OPTOUT_INFO_BUNDLE_DOMAIN_KEY");
            boolean booleanExtra = intent.getBooleanExtra("BrowserLiteIntent.EXTRA_AUTOFILL_OPTOUT_INFO_BUNDLE_IS_OPTOUT_KEY", true);
            if (!TextUtils.isEmpty(stringExtra)) {
                C18N.A1O(stringExtra, booleanExtra, (Map) this.A00.A07.A0I.A01);
                return false;
            }
        }
        return false;
    }

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void onLoadExternalUrl(LVK lvk, String str) {
        NG9 ng9 = this.A00;
        if (ng9.A03() != null) {
            ng9.A03().A0G(str);
        }
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public void onPageFinished(LVK lvk, String str) {
        A03(lvk);
    }

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void onPageInteractive(LVK lvk, long j) {
        A03(lvk);
        this.A00.A07.A0O.A00 = SystemClock.elapsedRealtime();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0103 A[PHI: r12
      0x0103: PHI (r12v6 X.MGB) = (r12v1 X.MGB), (r12v10 X.MGB) binds: [B:53:0x0100, B:49:0x00f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0112  */
    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onPageStart(String str) {
        Map mapA0E;
        String strFlattenToShortString;
        int iOrdinal;
        MGM mgm;
        NG9 ng9 = this.A00;
        A02(ng9);
        C48213Mw2 c48213Mw2 = ng9.A07;
        C46114Lqg c46114Lqg = c48213Mw2.A0O;
        c46114Lqg.A01 = str;
        EnumC46581MGk enumC46581MGk = EnumC46581MGk.A07;
        Integer num = C0RG.A01;
        BTP btp = new BTP(enumC46581MGk, num);
        N4Z.A00(ng9, btp);
        NNj.A03(ng9, btp);
        c48213Mw2.A00.A04 = false;
        InterfaceC50550OYb interfaceC50550OYb = ng9.A0L;
        if (interfaceC50550OYb != null) {
            c46114Lqg.A01 = ((LLK) interfaceC50550OYb).A0l;
        }
        Integer num2 = C0RG.A00;
        C46102LqD c46102LqD = c48213Mw2.A0A;
        if (!num2.equals(c46102LqD.A04)) {
            AbstractC48422N4k.A00(ng9, N4O.A00(ng9, "USAGE_PAYMENT_FORM_COMPLETION", null));
            c46102LqD.A04 = num2;
        }
        BTN btnA00 = N4T.A00(AbstractC48421N4j.A00(ng9), ng9, btp);
        if (!btnA00.A01 && !btnA00.A01(num2).equals(num)) {
            NNj.A04(ng9, btp, btnA00.A01(num2));
        }
        C48213Mw2 c48213Mw22 = ng9.A07;
        C46100LqB c46100LqB = c48213Mw22.A02;
        if (c46100LqB.A01 != null && c46100LqB.A05 != null) {
            NHE.A00(new C46101LqC(null, null, null, null, null, null, null, NQ1.A03(c48213Mw22.A0O.A01), null, null, C05A.A0E(), false), NQJ.A00(c48213Mw22, ng9.A0D), ng9, null, "AUTOFILL_PAGE_NAVIGATION");
        }
        A01(ng9);
        C48213Mw2 c48213Mw23 = ng9.A07;
        List<MGB> list = (List) c48213Mw23.A0J.A02;
        C24750yX.A0G(list, 0);
        LinkedList linkedListA11 = C18N.A11();
        MGB mgb = null;
        MGB mgb2 = null;
        MGB mgb3 = null;
        for (MGB mgb4 : list) {
            if (mgb != null) {
                mgb3 = mgb;
            }
            if (mgb2 != null) {
                mgb = mgb2;
            } else {
                if (mgb == null) {
                    if (mgb4 != null) {
                        iOrdinal = mgb4.ordinal();
                        if (iOrdinal != 2) {
                            mgm = MGM.A05;
                        } else if (iOrdinal == 0) {
                            mgm = MGM.A06;
                        }
                        if (!linkedListA11.isEmpty() && mgm == MGM.A02 && linkedListA11.peekLast() == MGM.A04) {
                            linkedListA11.pollLast();
                        }
                        linkedListA11.add(mgm);
                    }
                }
                mgb2 = mgb4;
            }
            if (mgb3 == null || mgb4 != MGB.A02 || mgb != MGB.A03 || mgb3 != MGB.A04) {
                if (mgb4 == MGB.A03 && mgb == MGB.A04) {
                    mgm = MGM.A04;
                    if (!linkedListA11.isEmpty()) {
                    }
                    linkedListA11.add(mgm);
                } else {
                    if (mgb4 == MGB.A02) {
                        if (mgb == MGB.A04) {
                            mgm = MGM.A02;
                        }
                        if (!linkedListA11.isEmpty()) {
                            linkedListA11.pollLast();
                        }
                        linkedListA11.add(mgm);
                    }
                    iOrdinal = mgb4.ordinal();
                    if (iOrdinal != 2) {
                    }
                    if (!linkedListA11.isEmpty()) {
                    }
                    linkedListA11.add(mgm);
                }
            }
            mgb2 = mgb4;
        }
        Context context = ng9.A00;
        C46104LqI c46104LqI = (C46104LqI) c48213Mw23.A0J.A01;
        if (context == null || c46104LqI.A00.isEmpty()) {
            mapA0E = C05A.A0E();
        } else {
            List list2 = c46104LqI.A00;
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            for (Object obj : list2) {
                ((List) AbstractC22361AkM.A0n(((BT2) obj).A01, linkedHashMapA10)).add(obj);
            }
            ArrayList arrayListA11 = ECH.A11(linkedHashMapA10);
            Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
            while (itA10.hasNext()) {
                Iterator it = ((Iterable) C18P.A0g(itA10)).iterator();
                if (!it.hasNext()) {
                    throw AnonymousClass001.A14();
                }
                Object next = it.next();
                if (it.hasNext()) {
                    int size = ((List) ((BT2) next).A02).size();
                    do {
                        Object next2 = it.next();
                        int size2 = ((List) ((BT2) next2).A02).size();
                        if (size < size2) {
                            next = next2;
                            size = size2;
                        }
                    } while (it.hasNext());
                }
                arrayListA11.add(next);
            }
            List<BT2> list3 = new C46104LqI(arrayListA11, c46104LqI.A01).A00;
            ArrayList arrayListA1R = AnonymousClass177.A1R(list3);
            for (BT2 bt2 : list3) {
                bt2.A02.toString();
                AbstractC22356AkH.A1V("DETECTION_TIMESTAMP", String.valueOf(bt2.A00), arrayListA1R);
            }
            ComponentName autofillServiceComponentName = ((AutofillManager) context.getSystemService(AutofillManager.class)).getAutofillServiceComponentName();
            if (autofillServiceComponentName == null || (strFlattenToShortString = autofillServiceComponentName.flattenToShortString()) == null) {
                strFlattenToShortString = "";
            }
            mapA0E = AbstractC93754aD.A0y("DETECTIONS", arrayListA1R.toString(), C18N.A17("SERVICE_NAME", strFlattenToShortString));
        }
        Iterator it2 = linkedListA11.iterator();
        while (it2.hasNext()) {
            String strName = ((MGM) it2.next()).name();
            C48213Mw2 c48213Mw24 = ng9.A07;
            NHE.A01(new C46101LqC(null, null, null, null, null, null, null, null, null, null, mapA0E, false), ng9, null, strName, c48213Mw24.A02.A0A ? EnumC99524kr.A05.value : NQJ.A00(c48213Mw24, ng9.A0D).value);
        }
        c48213Mw2.A0J = new BTQ((C46104LqI) null, (List) null, (Map) null, (DefaultConstructorMarker) null, 7, 2);
        C48213Mw2 c48213Mw25 = this.A00.A07;
        AbstractC48416N4e.A01(c48213Mw25);
        C46100LqB c46100LqB2 = c48213Mw25.A02;
        c46100LqB2.A04 = null;
        C46097Lq7 c46097Lq7 = c48213Mw25.A08;
        c46097Lq7.A05 = false;
        c46097Lq7.A06 = false;
        C46102LqD c46102LqD2 = c48213Mw25.A0A;
        c46102LqD2.A0B = false;
        c46102LqD2.A0A = false;
        c46100LqB2.A05 = null;
        c48213Mw25.A03.A04 = AnonymousClass001.A0x();
        c48213Mw25.A0O.A02 = false;
        c46102LqD2.A09 = false;
        C46098Lq8 c46098Lq8 = c48213Mw25.A09;
        c46098Lq8.A02 = AnonymousClass001.A0w();
        c46102LqD2.A08 = AnonymousClass001.A0w();
        if (!c46098Lq8.A03) {
            c48213Mw25.A04.A0F = AnonymousClass001.A0x();
        }
        List listA0y = AbstractC44810L6p.A0y(str, (Map) c48213Mw2.A0H.A01);
        if (listA0y != null) {
            listA0y.clear();
        }
        C46100LqB c46100LqB3 = c48213Mw2.A02;
        String strA0e = C18O.A0e();
        C24750yX.A0G(strA0e, 0);
        c46100LqB3.A06 = strA0e;
        c46114Lqg.A00 = SystemClock.elapsedRealtime();
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onPause(boolean z) {
        C46100LqB c46100LqB;
        BSQ bsq;
        NG9 ng9 = this.A00;
        if (!ng9.A0D.A02(true) || (bsq = (c46100LqB = ng9.A07.A02).A01) == null || c46100LqB.A05 == null) {
            return;
        }
        N4P.A00(ng9, bsq, NQ7.A00(null, bsq), "IAB_PAUSE");
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onSoftKeyboardOrOrientationChanged(boolean z, boolean z2, boolean z3, boolean z4, int i) {
        AnonymousClass001.A09().postDelayed(new ODA(this, z, z2), C18N.A0A(C1DO.A0A, this.A00.A0D.A00, 36593202979407134L));
    }

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void onTouchEvent(View view, MotionEvent motionEvent) {
        NG9 ng9 = this.A00;
        C24750yX.A0G(ng9.A0D, 0);
        NJ8.A01(EnumC46581MGk.A0C, ng9, motionEvent.getAction());
    }

    @Override // p000X.NH4
    public void setFragmentController(InterfaceC50561OYr interfaceC50561OYr) {
        this.A00.A0K = interfaceC50561OYr;
        this.mFragmentController = interfaceC50561OYr;
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public void shouldOverrideUrlLoading(LVK lvk, String str, Boolean bool, Boolean bool2) {
        NG9 ng9 = this.A00;
        if (ng9.A03() != null) {
            ng9.A03().A0G(str);
        }
    }

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void webViewPopped(LVK lvk) {
        NG9 ng9 = this.A00;
        HashMap map = new HashMap(ng9.A0R);
        map.remove(lvk);
        ng9.A0R = map;
    }
}
