package com.facebook.messaging.browser;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import com.facebook.android.instantexperiences.autofill.model.AddressAutofillData;
import com.facebook.android.instantexperiences.autofill.model.BrowserExtensionsAutofillData;
import com.facebook.android.instantexperiences.autofill.model.EmailAutofillData;
import com.facebook.android.instantexperiences.autofill.model.NameAutofillData;
import com.facebook.android.instantexperiences.autofill.model.TelephoneAutofillData;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.browser.lite.ipc.AutofillContactDataCallback;
import com.facebook.browser.lite.ipc.AutofillOptOutCallback;
import com.facebook.browser.lite.ipc.AutofillScriptCallback;
import com.facebook.browser.lite.ipc.BrowserLiteCallback;
import com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCall;
import com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCallback;
import com.facebook.browser.lite.ipc.IsUrlSavedCallback;
import com.facebook.browser.lite.ipc.MoreInfoCallback;
import com.facebook.browserextensions.ipc.GetUserIDJSBridgeCall;
import com.facebook.browserextensions.ipc.HasCapabilityJSBridgeCall;
import com.facebook.browserextensions.ipc.ProcessPaymentJSBridgeCall;
import com.facebook.browserextensions.ipc.RequestAuthorizedCredentialsJSBridgeCall;
import com.facebook.browserextensions.ipc.RequestCloseBrowserJSBridgeCall;
import com.facebook.browserextensions.ipc.RequestCredentialsJSBridgeCall;
import com.facebook.browserextensions.ipc.commerce.PurchaseCompleteJSBridgeCall;
import com.facebook.browserextensions.ipc.commerce.ResetCartJSBridgeCall;
import com.facebook.browserextensions.ipc.commerce.UpdateCartJSBridgeCall;
import com.facebook.browserextensions.ipc.messengerplatform.GetContextJSBridgeCall;
import com.facebook.browserextensions.ipc.messengerplatform.GetEnvironmentJSBridgeCall;
import com.facebook.browserextensions.ipc.messengerplatform.GetSupportedFeaturesJSBridgeCall;
import com.facebook.browserextensions.ipc.messengerplatform.GetVersionJSBridgeCall;
import com.facebook.browserextensions.ipc.messengerplatform.permission.AskPermissionJSBridgeCall;
import com.facebook.browserextensions.ipc.messengerplatform.permission.GetGrantedPermissionsJSBridgeCall;
import com.facebook.browserextensions.ipc.payments.CanMakePaymentJSBridgeCall;
import com.facebook.browserextensions.ipc.payments.PaymentsChargeRequestCall;
import com.facebook.browserextensions.ipc.payments.PaymentsCheckoutJSBridgeCall;
import com.facebook.browserextensions.ipc.payments.PaymentsShippingChangeCall;
import com.facebook.businessextension.jscalls.BusinessExtensionJSBridgeCall;
import com.facebook.businessextension.jscalls.GetUserContextJSBridgeCall;
import com.facebook.businessextension.jscalls.InitJSBridgeCall;
import com.facebook.businessextension.jscalls.InitJSBridgeCallData;
import com.facebook.businessextension.jscalls.RequestAutofillJSBridgeCall;
import com.facebook.businessextension.jscalls.SaveAutofillDataJSBridgeCall;
import com.facebook.businessextension.jscalls.promoautofill.GetPromoExtensionNonceJSBridgeCall;
import com.facebook.businessextension.jscalls.promoautofill.RequestPromoExtensionPromoCodeAutofillJSBridgeCall;
import com.facebook.businessintegrity.cloakingdetection.service.CloakingDetectionService;
import com.facebook.iabeventlogging.model.IABCopyLinkEvent;
import com.facebook.iabeventlogging.model.IABEvent;
import com.facebook.iabeventlogging.model.IABFirstPauseEvent;
import com.facebook.iabeventlogging.model.IABLandingPageFinishedEvent;
import com.facebook.iabeventlogging.model.IABLandingPageInteractiveEvent;
import com.facebook.iabeventlogging.model.IABLandingPageStartedEvent;
import com.facebook.iabeventlogging.model.IABLandingPageViewEndedEvent;
import com.facebook.iabeventlogging.model.IABLaunchEvent;
import com.facebook.iabeventlogging.model.IABOpenExternalEvent;
import com.facebook.iabeventlogging.model.IABWebviewEndEvent;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.payments.p2m.asynccontroller.AsyncControllerFragmentActivity;
import com.facebook.privacy.zone.api.ZonedValue;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.base.Present;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.meta.flytrap.attachment.model.BugReportAttachment;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaSource;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaType;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC10200Or;
import p000X.AbstractC10760Rg;
import p000X.AbstractC130916Dv;
import p000X.AbstractC130926Dw;
import p000X.AbstractC16250gj;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165637oT;
import p000X.AbstractC18130li;
import p000X.AbstractC18140lj;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC27654CzP;
import p000X.AbstractC33001b8;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36440HSv;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AbstractC47083Mc1;
import p000X.AbstractC47084Mc2;
import p000X.AbstractC47098McG;
import p000X.AbstractC47516Mjd;
import p000X.AbstractC48728NNx;
import p000X.AbstractC55752eO;
import p000X.AbstractC62122ri;
import p000X.AbstractC76803hP;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass154;
import p000X.C09a;
import p000X.C0A7;
import p000X.C0C4;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0NH;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C130936Dx;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C18Q;
import p000X.C1CO;
import p000X.C1GO;
import p000X.C1OD;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C30781Pp;
import p000X.C32895FeF;
import p000X.C34184GBi;
import p000X.C34594Gc5;
import p000X.C3A7;
import p000X.C461020s;
import p000X.C46834MRz;
import p000X.C46926MWp;
import p000X.C47653Mly;
import p000X.C47670MmG;
import p000X.C47R;
import p000X.C48012Ms4;
import p000X.C48142MuU;
import p000X.C48181MvR;
import p000X.C48252My3;
import p000X.C48336MzW;
import p000X.C48337MzX;
import p000X.C48341Mzc;
import p000X.C48425N4n;
import p000X.C48c;
import p000X.C49150Nha;
import p000X.C49931O4q;
import p000X.C49944O5d;
import p000X.C49Y;
import p000X.C4BJ;
import p000X.C4KB;
import p000X.C50302OKx;
import p000X.C52W;
import p000X.C53A;
import p000X.C62112rg;
import p000X.C79413mX;
import p000X.C80973pS;
import p000X.ECE;
import p000X.ECF;
import p000X.EnumC46647MJd;
import p000X.EnumC93794aH;
import p000X.FN1;
import p000X.G4Y;
import p000X.GAS;
import p000X.HTL;
import p000X.InterfaceC50572OaN;
import p000X.InterfaceC50585Ob1;
import p000X.InterfaceC83873v4;
import p000X.J6L;
import p000X.LD7;
import p000X.LGQ;
import p000X.LO6;
import p000X.LSi;
import p000X.LVQ;
import p000X.LVR;
import p000X.LVS;
import p000X.MOT;
import p000X.MQ6;
import p000X.MQ9;
import p000X.MTH;
import p000X.MVW;
import p000X.N2Q;
import p000X.N3V;
import p000X.N81;
import p000X.NDY;
import p000X.NEa;
import p000X.NN9;
import p000X.NNX;
import p000X.NRx;
import p000X.NyB;
import p000X.NyD;
import p000X.O46;
import p000X.O6D;
import p000X.ODV;
import p000X.ODW;
import p000X.OHJ;
import p000X.OL1;
import p000X.OTL;
import p000X.OW3;
import p000X.OWS;
import p000X.OY9;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MessengerBrowserLiteCallbackService extends C4KB {
    public static final String A0J = AbstractC10760Rg.A0Z("fb-messenger", "://closeWindow");
    public C49Y A00;
    public MQ6 A01;
    public HTL A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public DummyBrowserActivity A07;
    public Set A08;
    public final C80973pS A09;
    public final C461020s A0A;
    public final C48336MzW A0B;
    public final C48181MvR A0C;
    public final C1GO A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C48252My3 A0G;
    public final NDY A0H;
    public final AnonymousClass154 A0I;

    public final class DummyBrowserActivity extends Activity implements InterfaceC83873v4 {
        public ZonedValue A00;
        public boolean A01;

        @Override // p000X.InterfaceC83873v4
        public Map AYu() {
            Object objA02;
            ZonedValue zonedValue = this.A00;
            if (zonedValue != null) {
                try {
                    objA02 = this.A01 ? AbstractC130916Dv.A02(zonedValue) : zonedValue.A01;
                } catch (C79413mX unused) {
                    objA02 = null;
                }
                if (objA02 != null) {
                    return C18O.A0x(C18M.A00(1217), objA02);
                }
            }
            return null;
        }

        @Override // p000X.InterfaceC83863v3
        public String AYw() {
            return "webview";
        }
    }

    public final class P2MTransparentActivity extends FbFragmentActivity {
        public boolean A00;

        @Override // com.facebook.base.activity.FbFragmentActivity
        public void A31(Bundle bundle) {
            super.A31(bundle);
            LSi lSi = new LSi();
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            c0a7A0F.A0R(lSi, "MessengerBrowserLiteCallbackService");
            c0a7A0F.A06();
        }

        @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
        public void onActivityResult(int i, int i2, Intent intent) {
            super.onActivityResult(i, i2, intent);
            if (i == 1) {
                finish();
            }
        }

        @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
        public void onPostCreate(Bundle bundle) {
            super.onPostCreate(bundle);
            String stringExtra = getIntent().getStringExtra("type");
            if (!C24750yX.areEqual(stringExtra, "pre_txn")) {
                if (C24750yX.areEqual(stringExtra, "iab_app_switch")) {
                    String stringExtra2 = getIntent().getStringExtra("extra_p2m_deeplink");
                    if (stringExtra2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    Uri uriA0F = AbstractC93734aB.A0F(stringExtra2);
                    Intent flags = C18N.A0E(this, AsyncControllerFragmentActivity.class).putExtra("action_type", uriA0F.getQueryParameter("action_type")).putExtra("entry_point", uriA0F.getQueryParameter("entry_point")).putExtra("target_id", uriA0F.getQueryParameter("target_id")).putExtra("extra_data", uriA0F.getQueryParameter("extra_data")).setFlags(Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION);
                    C24750yX.A0C(flags);
                    startActivityForResult(flags, 1);
                    return;
                }
                return;
            }
            C47653Mly c47653Mly = (C47653Mly) AbstractC272018e.A05(66311);
            MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(AbstractC22353AkE.A08(this), 66203);
            Fragment fragmentA0a = BH4().A0a("MessengerBrowserLiteCallbackService");
            if (fragmentA0a == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            LD7 ld7A00 = LGQ.A00(fragmentA0a, c47653Mly, migColorScheme, null, null, 24);
            HashMap mapA0w = AnonymousClass001.A0w();
            HashMap mapA0w2 = AnonymousClass001.A0w();
            BitSet bitSetA1D = AbstractC93734aB.A1D(3);
            String stringExtra3 = getIntent().getStringExtra("seller_id");
            if (stringExtra3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            mapA0w.put("seller_id", stringExtra3);
            bitSetA1D.set(2);
            String stringExtra4 = getIntent().getStringExtra("redirect_url");
            if (stringExtra4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            mapA0w.put("redirect_url", stringExtra4);
            bitSetA1D.set(1);
            String stringExtra5 = getIntent().getStringExtra("order_ref");
            if (stringExtra5 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            mapA0w.put("order_ref", stringExtra5);
            bitSetA1D.set(0);
            Context applicationContext = getApplicationContext();
            C49944O5d c49944O5d = new C49944O5d(this, 0);
            if (bitSetA1D.nextClearBit(0) < 3) {
                throw AnonymousClass001.A0P("Missing Required Props");
            }
            AbstractC165637oT.A0s(c49944O5d, "com.bloks.www.payments.person_to_merchant.third_party_platform.action", mapA0w, mapA0w2).A00(applicationContext, ld7A00);
            ld7A00.A01().A00(new C34594Gc5(this, 0));
        }

        @Override // android.app.Activity
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (!this.A00) {
                return true;
            }
            finish();
            return true;
        }
    }

    public MessengerBrowserLiteCallbackService() {
        NDY ndy = new NDY();
        ndy.A02 = C273518x.A00(16618);
        ndy.A03 = C273518x.A00(16658);
        ndy.A01 = C273318u.A00(132519);
        ndy.A00 = AbstractC93734aB.A0X();
        ndy.A04 = C273318u.A00(131952);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0H = ndy;
        this.A0C = (C48181MvR) C272118f.A01(132517);
        this.A0B = (C48336MzW) C272118f.A01(132537);
        this.A0A = (C461020s) C272118f.A01(16711);
        this.A09 = (C80973pS) C272118f.A01(32861);
        this.A0E = C273518x.A00(101286);
        this.A0D = (C1GO) C272118f.A01(65725);
        this.A0I = new AnonymousClass154();
        this.A0F = AbstractC165607oQ.A0O();
        this.A0G = new C48252My3(this);
    }

    @Override // p000X.AbstractServiceC09550Lh
    public IBinder A10(Intent intent) {
        return new BrowserLiteCallbackImpl(C18P.A0K(), this);
    }

    @Override // p000X.C4KB
    public void A12() {
        int iA04 = C0DX.A04(-544921163);
        super.A12();
        AbstractC33001b8.A00(this);
        this.A02 = (HTL) AbstractC272018e.A05(405);
        this.A08 = C273318u.A08(this, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS);
        this.A04 = C273318u.A00(132765);
        this.A00 = (C49Y) AbstractC93734aB.A12(this);
        this.A05 = C273518x.A00(67075);
        this.A06 = C273518x.A00(66262);
        this.A03 = AbstractC93734aB.A0W();
        this.A07 = new DummyBrowserActivity();
        FbUserSession fbUserSessionA0K = C18P.A0K();
        boolean zA1W = AbstractC93744aC.A1W(fbUserSessionA0K);
        MQ6 mq6 = new MQ6();
        mq6.A00 = fbUserSessionA0K;
        mq6.A01 = zA1W;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = mq6;
        ((GAS) AbstractC272018e.A07(this, 99465)).A00(fbUserSessionA0K, new O46(fbUserSessionA0K, this, zA1W ? 1 : 0));
        C0DX.A0A(1888622914, iA04);
    }

    public final class BrowserLiteCallbackImpl extends BrowserLiteCallback.Stub {
        public J6L A00;
        public C48142MuU A01;
        public String A02;
        public String A03;
        public String A04;
        public boolean A05;
        public final FbUserSession A06;
        public final /* synthetic */ MessengerBrowserLiteCallbackService A07;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public BrowserLiteCallbackImpl(FbUserSession fbUserSession, MessengerBrowserLiteCallbackService messengerBrowserLiteCallbackService) {
            this();
            C24750yX.A0G(fbUserSession, 2);
            this.A07 = messengerBrowserLiteCallbackService;
            int iA03 = C0DX.A03(-1398355492);
            this.A06 = fbUserSession;
            C0DX.A09(1649926881, iA03);
        }

        private final ZonePolicy A03(Bundle bundle) {
            int iA03 = C0DX.A03(-647014581);
            ZonePolicy zonePolicy = (bundle == null || bundle.getBoolean("Tracking.ENABLED", true)) ? ZonePolicy.A03 : ZonePolicy.A0C;
            C0DX.A09(-1369645396, iA03);
            return zonePolicy;
        }

        public static final void A04(Bundle bundle, IABEvent iABEvent, BrowserLiteCallbackImpl browserLiteCallbackImpl) {
            String string;
            int i;
            C62112rg c62112rgA0K;
            NN9 nn9;
            List list;
            int iOrdinal;
            int iA03 = C0DX.A03(839367952);
            if (C24750yX.areEqual(IABEvent.A04, iABEvent)) {
                i = 2115719597;
            } else {
                String string2 = null;
                if (bundle != null) {
                    string = bundle.getString("tracking_codes");
                    string2 = bundle.getString("BrowserLiteIntent.MessengerExtras.EXTRA_SOURCE_TYPE");
                } else {
                    string = null;
                }
                if (string2 != null && !string2.equalsIgnoreCase(StrictModeDI.empty) && !string2.equalsIgnoreCase(EnumC93794aH.A1V.toString())) {
                    C1OD c1od = string == null ? C1OD.A02 : C1OD.A03;
                    MessengerBrowserLiteCallbackService messengerBrowserLiteCallbackService = browserLiteCallbackImpl.A07;
                    MQ6 mq6 = messengerBrowserLiteCallbackService.A01;
                    if (mq6 != null) {
                        FbUserSession fbUserSession = browserLiteCallbackImpl.A06;
                        if (mq6.A01 && ((iOrdinal = iABEvent.A02.ordinal()) == 3 || iOrdinal == 4 || iOrdinal == 5 || iOrdinal == 6)) {
                            i = -1987798040;
                        } else if (bundle == null) {
                            C273418w.A06(messengerBrowserLiteCallbackService.A0F).DBI("MessengerBrowserLiteCallbackService", "null tracking object when logging IAB events.");
                            i = 1879651248;
                        } else {
                            boolean z = bundle.getBoolean("Tracking.ENABLED", false);
                            NDY ndy = messengerBrowserLiteCallbackService.A0H;
                            MQ6 mq62 = messengerBrowserLiteCallbackService.A01;
                            if (mq62 != null) {
                                C48181MvR c48181MvR = messengerBrowserLiteCallbackService.A0C;
                                C48252My3 c48252My3 = messengerBrowserLiteCallbackService.A0G;
                                C24750yX.A0G(fbUserSession, 0);
                                AbstractC22361AkM.A0z(3, c1od, c48181MvR, c48252My3);
                                if (z) {
                                    switch (iABEvent.A02.ordinal()) {
                                        case 1:
                                            IABWebviewEndEvent iABWebviewEndEvent = (IABWebviewEndEvent) iABEvent;
                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                            Iterator itA0z = C18N.A0z(iABWebviewEndEvent.A0k);
                                            while (itA0z.hasNext()) {
                                                AbstractList abstractList = (AbstractList) itA0z.next();
                                                arrayListA0t.add(AbstractC16250gj.A1H(Double.valueOf(AnonymousClass001.A07(abstractList.get(0))), Double.valueOf(AnonymousClass001.A07(abstractList.get(1)))));
                                            }
                                            LO6 lo6 = new LO6();
                                            Double dValueOf = Double.valueOf(iABWebviewEndEvent.A0F);
                                            lo6.A04("js_based_dom_loaded_event_ts", dValueOf);
                                            Double dValueOf2 = Double.valueOf(iABWebviewEndEvent.A0J);
                                            lo6.A04("loading_finished_ts", dValueOf2);
                                            lo6.A04("estimated_progress_finished_ts", Double.valueOf(iABWebviewEndEvent.A0G));
                                            lo6.A04("content_size_changed_ts", Double.valueOf(iABWebviewEndEvent.A0E));
                                            c62112rgA0K = AbstractC93734aB.A0K(c1od, C273418w.A03(ndy.A00), "iab_webview_end");
                                            if (c62112rgA0K.isSampled()) {
                                                A06(c62112rgA0K, iABWebviewEndEvent);
                                                c62112rgA0K.A7f("click_source", string2);
                                                c62112rgA0K.A5g("user_click_ts", Double.valueOf(iABWebviewEndEvent.A0O));
                                                c62112rgA0K.A5g("browser_open_ts", Double.valueOf(iABWebviewEndEvent.A0B));
                                                String str = iABWebviewEndEvent.A0d;
                                                if (mq62.A01 && str != null) {
                                                    str = "[Sanitized for ePD Compliance]";
                                                }
                                                c62112rgA0K.A7f("initial_land_url", c48252My3.A00(str));
                                                A07(c62112rgA0K, c48252My3, iABWebviewEndEvent.A0S);
                                                c62112rgA0K.A5g("web_request_started_ts", Double.valueOf(iABWebviewEndEvent.A0P));
                                                c62112rgA0K.A7u("background_time_pairs", arrayListA0t);
                                                c62112rgA0K.A5g("landing_page_dom_content_loaded_ts", dValueOf);
                                                c62112rgA0K.A7h(lo6, "landing_page_loading_stages");
                                                c62112rgA0K.A6X("scroll_ready_ts", Long.valueOf(iABWebviewEndEvent.A0N));
                                                c62112rgA0K.A5g("landing_page_loaded_ts", dValueOf2);
                                                c62112rgA0K.A5g("landing_page_end_view_ts", Double.valueOf(iABWebviewEndEvent.A0L));
                                                c62112rgA0K.A5g("browser_close_ts", Double.valueOf(iABWebviewEndEvent.A0A));
                                                c62112rgA0K.A6X("interaction_count", C18N.A0l(iABWebviewEndEvent.A02));
                                                c62112rgA0K.A7f("browser_user_agent", iABWebviewEndEvent.A0W);
                                                c62112rgA0K.A6X("landing_page_status_code", C18N.A0l(iABWebviewEndEvent.A04));
                                                c62112rgA0K.A6X("ssl_error_code", C18N.A0l(iABWebviewEndEvent.A05));
                                                c62112rgA0K.A6X("dismiss_method", C18N.A0l(iABWebviewEndEvent.A01));
                                                A05(c62112rgA0K, iABWebviewEndEvent);
                                                c62112rgA0K.A5N("initial_url_is_open_app", Boolean.valueOf(iABWebviewEndEvent.A0w));
                                                c62112rgA0K.A7f("deeplink_url", c48252My3.A00(iABWebviewEndEvent.A0Y));
                                                c62112rgA0K.A7f("tracking_token", string);
                                                c62112rgA0K.A5N("google_oauth2_encountered", Boolean.valueOf(iABWebviewEndEvent.A0s));
                                                c62112rgA0K.A5N("google_oauth2_error_encountered", Boolean.valueOf(iABWebviewEndEvent.A0t));
                                                c62112rgA0K.A5N("google_oauth2_is_redirect_url_schema_storagerelay", Boolean.valueOf(iABWebviewEndEvent.A0v));
                                                c62112rgA0K.A5N("e2ee_black_hole_enforcement_unsafe_browsing_encountered", Boolean.valueOf(iABWebviewEndEvent.A0q));
                                                c62112rgA0K.A7f("iab_context", AbstractC93754aD.A0s(iABWebviewEndEvent.A0R));
                                                nn9 = NN9.A00;
                                                list = iABWebviewEndEvent.A0o;
                                                c62112rgA0K.A7a("post_click_eligible_experience_types", nn9.A02(list));
                                                c62112rgA0K.Beo();
                                                break;
                                            }
                                            break;
                                        case 2:
                                            IABLaunchEvent iABLaunchEvent = (IABLaunchEvent) iABEvent;
                                            c62112rgA0K = AbstractC93734aB.A0K(c1od, C273418w.A03(ndy.A00), "iab_launch");
                                            if (c62112rgA0K.isSampled()) {
                                                A06(c62112rgA0K, iABLaunchEvent);
                                                c62112rgA0K.A7f("click_source", string2);
                                                A07(c62112rgA0K, c48252My3, iABLaunchEvent.A03);
                                                c62112rgA0K.A5g("user_click_ts", Double.valueOf(iABLaunchEvent.A01));
                                                A05(c62112rgA0K, iABLaunchEvent);
                                                c62112rgA0K.A7f("tracking_token", string);
                                                c62112rgA0K.A7a("post_click_eligible_experience_types", NN9.A00.A02(iABLaunchEvent.A07));
                                                c62112rgA0K.A7f("iab_context", AbstractC93754aD.A0s(iABLaunchEvent.A02));
                                                c62112rgA0K.A7f(AbstractC22351AkC.A00(2), AbstractC55752eO.A00);
                                                c62112rgA0K.A7f(C18M.A00(1068), C3A7.A00);
                                                c62112rgA0K.Beo();
                                                break;
                                            }
                                            break;
                                        case 3:
                                            IABLandingPageStartedEvent iABLandingPageStartedEvent = (IABLandingPageStartedEvent) iABEvent;
                                            c62112rgA0K = AbstractC93734aB.A0K(c1od, C273418w.A03(ndy.A00), "iab_landing_page_started");
                                            if (c62112rgA0K.isSampled()) {
                                                A06(c62112rgA0K, iABLandingPageStartedEvent);
                                                A07(c62112rgA0K, c48252My3, iABLandingPageStartedEvent.A02);
                                                c62112rgA0K.A7f("tracking_token", string);
                                                c62112rgA0K.A7f("iab_context", AbstractC93754aD.A0s(iABLandingPageStartedEvent.A01));
                                                A05(c62112rgA0K, iABLandingPageStartedEvent);
                                                nn9 = NN9.A00;
                                                list = iABLandingPageStartedEvent.A03;
                                                c62112rgA0K.A7a("post_click_eligible_experience_types", nn9.A02(list));
                                                c62112rgA0K.Beo();
                                                break;
                                            }
                                            break;
                                        case 4:
                                            IABLandingPageInteractiveEvent iABLandingPageInteractiveEvent = (IABLandingPageInteractiveEvent) iABEvent;
                                            c62112rgA0K = AbstractC93734aB.A0K(c1od, C273418w.A03(ndy.A00), "iab_landing_page_interactive");
                                            if (c62112rgA0K.isSampled()) {
                                                A06(c62112rgA0K, iABLandingPageInteractiveEvent);
                                                A07(c62112rgA0K, c48252My3, iABLandingPageInteractiveEvent.A05);
                                                c62112rgA0K.A7f("tracking_token", string);
                                                c62112rgA0K.A7f("iab_context", AbstractC93754aD.A0s(iABLandingPageInteractiveEvent.A04));
                                                A05(c62112rgA0K, iABLandingPageInteractiveEvent);
                                                c62112rgA0K.A6X(C18M.A00(22), C18N.A0l(iABLandingPageInteractiveEvent.A01));
                                                c62112rgA0K.A6X("page_content_width", C18N.A0l(iABLandingPageInteractiveEvent.A00));
                                                nn9 = NN9.A00;
                                                list = iABLandingPageInteractiveEvent.A09;
                                                c62112rgA0K.A7a("post_click_eligible_experience_types", nn9.A02(list));
                                                c62112rgA0K.Beo();
                                                break;
                                            }
                                            break;
                                        case 5:
                                            IABLandingPageFinishedEvent iABLandingPageFinishedEvent = (IABLandingPageFinishedEvent) iABEvent;
                                            c62112rgA0K = AbstractC93734aB.A0K(c1od, C273418w.A03(ndy.A00), "iab_landing_page_finished");
                                            if (c62112rgA0K.isSampled()) {
                                                A06(c62112rgA0K, iABLandingPageFinishedEvent);
                                                A07(c62112rgA0K, c48252My3, iABLandingPageFinishedEvent.A02);
                                                String str2 = iABLandingPageFinishedEvent.A03;
                                                if (mq62.A01 && str2 != null) {
                                                    str2 = "[Sanitized for ePD Compliance]";
                                                }
                                                c62112rgA0K.A7f("initial_land_url", c48252My3.A00(str2));
                                                A05(c62112rgA0K, iABLandingPageFinishedEvent);
                                                c62112rgA0K.A7f("tracking_token", string);
                                                c62112rgA0K.A7f("iab_context", AbstractC93754aD.A0s(iABLandingPageFinishedEvent.A01));
                                                nn9 = NN9.A00;
                                                list = iABLandingPageFinishedEvent.A04;
                                                c62112rgA0K.A7a("post_click_eligible_experience_types", nn9.A02(list));
                                                c62112rgA0K.Beo();
                                                break;
                                            }
                                            break;
                                        case 6:
                                            IABLandingPageViewEndedEvent iABLandingPageViewEndedEvent = (IABLandingPageViewEndedEvent) iABEvent;
                                            c62112rgA0K = AbstractC93734aB.A0K(c1od, C273418w.A03(ndy.A00), "iab_landing_page_view_ended");
                                            if (c62112rgA0K.isSampled()) {
                                                A06(c62112rgA0K, iABLandingPageViewEndedEvent);
                                                A07(c62112rgA0K, c48252My3, iABLandingPageViewEndedEvent.A02);
                                                A05(c62112rgA0K, iABLandingPageViewEndedEvent);
                                                c62112rgA0K.A7f("tracking_token", string);
                                                c62112rgA0K.A7f("iab_context", AbstractC93754aD.A0s(iABLandingPageViewEndedEvent.A01));
                                                nn9 = NN9.A00;
                                                list = iABLandingPageViewEndedEvent.A05;
                                                c62112rgA0K.A7a("post_click_eligible_experience_types", nn9.A02(list));
                                                c62112rgA0K.Beo();
                                                break;
                                            }
                                            break;
                                        case 7:
                                            IABOpenExternalEvent iABOpenExternalEvent = (IABOpenExternalEvent) iABEvent;
                                            c62112rgA0K = AbstractC93734aB.A0K(c1od, C273418w.A03(ndy.A00), "iab_open_external");
                                            if (c62112rgA0K.isSampled()) {
                                                A06(c62112rgA0K, iABOpenExternalEvent);
                                                c62112rgA0K.A7f("reason", iABOpenExternalEvent.A01);
                                                c62112rgA0K.A7f("target_url", c48252My3.A00(iABOpenExternalEvent.A02));
                                                c62112rgA0K.A7f("iab_context", AbstractC93754aD.A0s(iABOpenExternalEvent.A00));
                                                c62112rgA0K.A7f("tracking_token", string);
                                                A05(c62112rgA0K, iABOpenExternalEvent);
                                                nn9 = NN9.A00;
                                                list = iABOpenExternalEvent.A03;
                                                c62112rgA0K.A7a("post_click_eligible_experience_types", nn9.A02(list));
                                                c62112rgA0K.Beo();
                                                break;
                                            }
                                            break;
                                        case 8:
                                            IABCopyLinkEvent iABCopyLinkEvent = (IABCopyLinkEvent) iABEvent;
                                            c62112rgA0K = AbstractC93734aB.A0K(c1od, C273418w.A03(ndy.A00), "iab_copy_link");
                                            if (c62112rgA0K.isSampled()) {
                                                String strA00 = c48252My3.A00(iABCopyLinkEvent.A01);
                                                if (strA00 == null) {
                                                    strA00 = "";
                                                }
                                                A06(c62112rgA0K, iABCopyLinkEvent);
                                                c62112rgA0K.A7f("target_url", strA00);
                                                c62112rgA0K.A7f("tracking_token", string);
                                                c62112rgA0K.A7f("iab_context", AbstractC93754aD.A0s(iABCopyLinkEvent.A00));
                                                A05(c62112rgA0K, iABCopyLinkEvent);
                                                nn9 = NN9.A00;
                                                list = iABCopyLinkEvent.A02;
                                                c62112rgA0K.A7a("post_click_eligible_experience_types", nn9.A02(list));
                                                c62112rgA0K.Beo();
                                                break;
                                            }
                                            break;
                                        case 9:
                                            c62112rgA0K = AbstractC93734aB.A0K(c1od, C273418w.A03(ndy.A00), "iab_open_menu");
                                            if (c62112rgA0K.isSampled()) {
                                                A06(c62112rgA0K, iABEvent);
                                                A05(c62112rgA0K, iABEvent);
                                                c62112rgA0K.A7f("tracking_token", string);
                                                c62112rgA0K.Beo();
                                                break;
                                            }
                                            break;
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 13:
                                        default:
                                            throw AnonymousClass001.A0q("encountered unsupported IABEvent");
                                        case 14:
                                            IABFirstPauseEvent iABFirstPauseEvent = (IABFirstPauseEvent) iABEvent;
                                            c62112rgA0K = AbstractC93734aB.A0K(c1od, C273418w.A03(ndy.A00), C18M.A00(1397));
                                            if (c62112rgA0K.isSampled()) {
                                                String str3 = ((IABEvent) iABFirstPauseEvent).A03;
                                                c62112rgA0K.A7f("iab_session_id", str3);
                                                c62112rgA0K.A7f("click_source", string2);
                                                c62112rgA0K.A5g("user_click_ts", Double.valueOf(iABFirstPauseEvent.A0D));
                                                c62112rgA0K.A5g("browser_open_ts", Double.valueOf(iABFirstPauseEvent.A05));
                                                String str4 = iABFirstPauseEvent.A0J;
                                                if (mq62.A01 && str4 != null) {
                                                    str4 = "[Sanitized for ePD Compliance]";
                                                }
                                                c62112rgA0K.A7f("initial_land_url", c48252My3.A00(str4));
                                                A07(c62112rgA0K, c48252My3, iABFirstPauseEvent.A0G);
                                                c62112rgA0K.A5g("web_request_started_ts", Double.valueOf(iABFirstPauseEvent.A0E));
                                                c62112rgA0K.A5g("landing_page_dom_content_loaded_ts", Double.valueOf(iABFirstPauseEvent.A06));
                                                c62112rgA0K.A6X("scroll_ready_ts", Long.valueOf(iABFirstPauseEvent.A0C));
                                                c62112rgA0K.A5g("landing_page_loaded_ts", Double.valueOf(iABFirstPauseEvent.A09));
                                                c62112rgA0K.A5g("landing_page_end_view_ts", Double.valueOf(iABFirstPauseEvent.A0A));
                                                c62112rgA0K.A5g("browser_close_ts", Double.valueOf(iABFirstPauseEvent.A04));
                                                c62112rgA0K.A6X("interaction_count", C18N.A0l(iABFirstPauseEvent.A01));
                                                c62112rgA0K.A6X("landing_page_status_code", C18N.A0l(iABFirstPauseEvent.A02));
                                                c62112rgA0K.A6X("ssl_error_code", C18N.A0l(iABFirstPauseEvent.A03));
                                                c62112rgA0K.A6X("dismiss_method", C18N.A0l(iABFirstPauseEvent.A00));
                                                A05(c62112rgA0K, iABFirstPauseEvent);
                                                c62112rgA0K.A5N("initial_url_is_open_app", Boolean.valueOf(iABFirstPauseEvent.A0M));
                                                c62112rgA0K.A7f("deeplink_url", c48252My3.A00(iABFirstPauseEvent.A0I));
                                                c62112rgA0K.A7f("tracking_token", string);
                                                c62112rgA0K.A5N("should_use_ledesign", Boolean.valueOf(iABFirstPauseEvent.A0N));
                                                C24750yX.A0B(str3);
                                                c62112rgA0K.A7f(C18M.A00(333), AnonymousClass001.A0c(str3, c48181MvR.A02));
                                                c62112rgA0K.A7f("iab_context", AbstractC93754aD.A0s(iABFirstPauseEvent.A0F));
                                                c62112rgA0K.Beo();
                                                break;
                                            }
                                            break;
                                    }
                                }
                                i = -1677272200;
                            }
                        }
                    }
                    C24750yX.A0O("epdPolicyEnforcer");
                    throw C0RU.createAndThrow();
                }
                C273418w.A06(browserLiteCallbackImpl.A07.A0F).DBI("MessengerBrowserLiteCallbackService", AbstractC10760Rg.A0Z("Received IAB events for messenger with invalid clickSource=", string2));
                i = 468793789;
            }
            C0DX.A09(i, iA03);
        }

        public static void A05(C62112rg c62112rg, IABEvent iABEvent) {
            c62112rg.A5g("event_ts", Double.valueOf(iABEvent.A01));
        }

        public static void A06(C62112rg c62112rg, IABEvent iABEvent) {
            c62112rg.A7f("iab_session_id", iABEvent.A03);
        }

        public static void A07(C62112rg c62112rg, C48252My3 c48252My3, ZonedValue zonedValue) {
            c62112rg.A7f("initial_url", c48252My3.A00((String) zonedValue.A01));
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0023  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final boolean A08() {
            boolean z;
            int iA03 = C0DX.A03(1514522404);
            OY9 oy9 = AbstractC130926Dw.A00;
            if (oy9 == null) {
                oy9 = C130936Dx.A00;
            }
            if (oy9.isEnabled()) {
                z = C18N.A1X(C1CO.A08(), 36315314287814274L);
            }
            C0DX.A09(1260119314, iA03);
            return z;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:231:0x0112  */
        /* JADX WARN: Removed duplicated region for block: B:237:0x0135  */
        /* JADX WARN: Removed duplicated region for block: B:349:0x0121 A[SYNTHETIC] */
        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void ACM(Bundle bundle, ZonePolicy zonePolicy, String str, Map map) throws JSONException {
            J6L j6l;
            C0NH c0nhA0I;
            String str2;
            String str3;
            J6L j6l2;
            EnumC46647MJd enumC46647MJd;
            ArrayList arrayListA02;
            C28051Cd c28051CdA00;
            String str4;
            C28051Cd c28051CdA0S;
            Iterator it;
            Iterator it2;
            C28051Cd c28051CdA002;
            String str5;
            int iA03 = C0DX.A03(-367579902);
            C24750yX.A0I(str, map);
            switch (str.hashCode()) {
                case -2124883230:
                    if (str.equals("INTEGRITY_LOGGER")) {
                        Object obj = map.get("INTEGRITY_LOGGER");
                        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.browser.lite.extensions.logging.ipc.IntegrityLoggingData");
                        O6D o6d = (O6D) obj;
                        if (o6d.originalUrl != null) {
                            MessengerBrowserLiteCallbackService messengerBrowserLiteCallbackService = this.A07;
                            Intent intentA0E = C18N.A0E(messengerBrowserLiteCallbackService.getApplicationContext(), CloakingDetectionService.class);
                            intentA0E.setAction("CloakingDetectionService.ACTION_MAYBE_PARSE_HTML");
                            intentA0E.putExtra("data", o6d);
                            intentA0E.setPackage("com.facebook.businessintegrity.cloakingdetection.service");
                            AbstractC10200Or.A00(messengerBrowserLiteCallbackService.getApplicationContext(), intentA0E);
                        }
                        MessengerBrowserLiteCallbackService messengerBrowserLiteCallbackService2 = this.A07;
                        boolean z = bundle != null ? bundle.getBoolean("Tracking.ENABLED", false) : false;
                        NDY ndy = messengerBrowserLiteCallbackService2.A0H;
                        C24750yX.A0G(this.A06, 0);
                        ZonePolicy zonePolicy2 = null;
                        if (zonePolicy != null) {
                            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                            if (!mobileConfigUnsafeContext.Ac4(36315314287879811L) || !mobileConfigUnsafeContext.Ac4(36315314287814274L)) {
                                zonePolicy = null;
                            }
                            zonePolicy2 = zonePolicy;
                        }
                        C48341Mzc c48341Mzc = new C48341Mzc(ndy, map, z);
                        C24750yX.A0G(N81.A00, 2);
                        if (zonePolicy2 == null) {
                            c48341Mzc.A00();
                        } else {
                            try {
                                AbstractC130916Dv.A00(new NyB(c48341Mzc, 1), zonePolicy2);
                            } catch (C79413mX unused) {
                            }
                        }
                    }
                    C0DX.A09(-1752158579, iA03);
                case -1667028512:
                    if (str.equals("AUTOFILL_BAR_ACCEPTED") && (j6l = this.A00) != null) {
                        BrowserExtensionsAutofillData browserExtensionsAutofillData = (BrowserExtensionsAutofillData) map.get("autofill_accepted_value");
                        Object obj2 = map.get("autofill_callback_id");
                        if (browserExtensionsAutofillData != null && obj2 != null) {
                            MVW mvw = j6l.A02;
                            Iterator it3 = mvw.A06.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    c0nhA0I = C18N.A0I(mvw.A03);
                                    str2 = "BrowserExtensionsJSBridge";
                                    str3 = "Request autofill handler not found for callback";
                                    break;
                                } else {
                                    OW3 ow3 = (OW3) it3.next();
                                    if (ow3 instanceof LVR) {
                                        LVR lvr = (LVR) ow3;
                                        AbstractC47098McG.A00();
                                        RequestAutofillJSBridgeCall requestAutofillJSBridgeCall = lvr.A03;
                                        if (requestAutofillJSBridgeCall == null || requestAutofillJSBridgeCall.AdQ() == null || !lvr.A03.AdQ().equals(obj2)) {
                                            c0nhA0I = C18N.A0I(lvr.A06);
                                            str2 = "RequestAutofillJSBridgeCallHandler";
                                            str3 = "Autofill callback ID does not match";
                                            break;
                                        } else {
                                            JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                            try {
                                                Iterator itA10 = AnonymousClass001.A10(browserExtensionsAutofillData.A03());
                                                while (itA10.hasNext()) {
                                                    AbstractC44813L6s.A1C(itA10, jSONObjectA15);
                                                }
                                            } catch (JSONException e) {
                                                C18N.A0I(lvr.A06).softReport("RequestAutofillJSBridgeCallHandler", "JSON exception creating autofill result", e);
                                            }
                                            new C50302OKx(EnumC46647MJd.A05, browserExtensionsAutofillData.A03().keySet());
                                            RequestAutofillJSBridgeCall requestAutofillJSBridgeCall2 = lvr.A03;
                                            Bundle bundleA09 = AbstractC44814L6t.A09(requestAutofillJSBridgeCall2.AdQ());
                                            AbstractC44814L6t.A13(bundleA09, jSONObjectA15, "callback_result");
                                            requestAutofillJSBridgeCall2.AH7(bundleA09);
                                            lvr.A03 = null;
                                        }
                                    }
                                }
                            }
                        } else {
                            c0nhA0I = C18N.A0I(j6l.A03);
                            str2 = "BrowserExtensionsEventDispatcher";
                            str3 = "Missing autofill value or callback ID";
                            break;
                        }
                    }
                    C0DX.A09(-1752158579, iA03);
                case -382600864:
                    if (str.equals("LOGOUT_USER")) {
                        MessengerBrowserLiteCallbackService messengerBrowserLiteCallbackService3 = this.A07;
                        C0M4 c0m4 = messengerBrowserLiteCallbackService3.A06;
                        String str6 = "loggedInUserAuthDataStore";
                        if (c0m4 != null) {
                            if (!((C4BJ) c0m4.get()).BZ1()) {
                                C0M4 c0m42 = messengerBrowserLiteCallbackService3.A06;
                                if (c0m42 != null) {
                                    if (AbstractC93754aD.A1W(c0m42)) {
                                        C0M4 c0m43 = messengerBrowserLiteCallbackService3.A05;
                                        if (c0m43 == null) {
                                            str6 = "launchAuthActivityUtil";
                                        } else {
                                            ((C30781Pp) c0m43.get()).A01(messengerBrowserLiteCallbackService3);
                                        }
                                    }
                                }
                            }
                        }
                        C24750yX.A0O(str6);
                        throw C0RU.createAndThrow();
                    }
                    C0DX.A09(-1752158579, iA03);
                case 95821983:
                    if (str.equals("SAVE_AUTOFILL_DIALOG_COMPLETED") && (j6l2 = this.A00) != null) {
                        Object obj3 = map.get("save_autofill_callback_id");
                        ArrayList arrayList = (ArrayList) map.get("save_autofill_data");
                        Boolean bool = (Boolean) map.get("save_autofill_accepted");
                        if (obj3 != null && arrayList != null && bool != null) {
                            AbstractC93744aC.A17(j6l2.A00);
                            MVW mvw2 = j6l2.A02;
                            boolean zBooleanValue = bool.booleanValue();
                            Iterator it4 = mvw2.A06.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    c0nhA0I = C18N.A0I(mvw2.A03);
                                    str2 = "BrowserExtensionsJSBridge";
                                    str3 = "Save autofill handler not found for callback";
                                    break;
                                } else {
                                    OW3 ow32 = (OW3) it4.next();
                                    if (ow32 instanceof LVS) {
                                        LVS lvs = (LVS) ow32;
                                        AbstractC47098McG.A00();
                                        SaveAutofillDataJSBridgeCall saveAutofillDataJSBridgeCall = lvs.A03;
                                        if (saveAutofillDataJSBridgeCall == null || saveAutofillDataJSBridgeCall.AdQ() == null || !lvs.A03.AdQ().equals(obj3)) {
                                            c0nhA0I = C18N.A0I(lvs.A06);
                                            str2 = "SaveAutofillDataJSBridgeCallHandler";
                                            str3 = "Save autofill callback ID does not match";
                                            break;
                                        } else {
                                            if (zBooleanValue) {
                                                AbstractC44810L6p.A1I(AbstractC272018e.A09(lvs.A09, 65552));
                                                SaveAutofillDataJSBridgeCall saveAutofillDataJSBridgeCall2 = lvs.A03;
                                                Preconditions.checkNotNull(saveAutofillDataJSBridgeCall2);
                                                Bundle bundle2 = saveAutofillDataJSBridgeCall2.A01;
                                                Integer numA00 = bundle2 == null ? C0RG.A0Y : AbstractC47083Mc1.A00(bundle2);
                                                if (C18N.A1X(C1CO.A08(), 36313871178342272L) && numA00 != null && numA00 == C0RG.A0N) {
                                                    Iterator it5 = arrayList.iterator();
                                                    while (it5.hasNext()) {
                                                        if (it5.next() instanceof NameAutofillData) {
                                                            N3V n3v = lvs.A0B;
                                                            n3v.A02.AFq(new OL1(n3v));
                                                        }
                                                    }
                                                }
                                                MTH mth = lvs.A00;
                                                Iterator it6 = arrayList.iterator();
                                                while (it6.hasNext()) {
                                                    BrowserExtensionsAutofillData browserExtensionsAutofillData2 = (BrowserExtensionsAutofillData) it6.next();
                                                    N3V n3v2 = mth.A02;
                                                    C24750yX.A0K(browserExtensionsAutofillData2, "null cannot be cast to non-null type com.facebook.android.instantexperiences.autofill.model.BrowserExtensionsAutofillData<*, *>");
                                                    AbstractC44810L6p.A1I(AbstractC272018e.A05(65552));
                                                    if (browserExtensionsAutofillData2 instanceof NameAutofillData) {
                                                        arrayListA02 = n3v2.A02();
                                                        c28051CdA00 = NEa.A00(n3v2);
                                                        str4 = "name";
                                                    } else {
                                                        if (browserExtensionsAutofillData2 instanceof TelephoneAutofillData) {
                                                            arrayListA02 = n3v2.A03();
                                                            c28051CdA002 = NEa.A00(n3v2);
                                                            str5 = "telephone";
                                                        } else if (browserExtensionsAutofillData2 instanceof AddressAutofillData) {
                                                            arrayListA02 = n3v2.A00();
                                                            c28051CdA002 = NEa.A00(n3v2);
                                                            str5 = "address";
                                                        } else if (browserExtensionsAutofillData2 instanceof EmailAutofillData) {
                                                            arrayListA02 = n3v2.A01();
                                                            c28051CdA00 = NEa.A00(n3v2);
                                                            str4 = "email";
                                                        } else {
                                                            n3v2.A00.DBI("FbAutofillDataStore", AbstractC10760Rg.A0Z("Unexpected type:", AnonymousClass001.A0X(browserExtensionsAutofillData2)));
                                                        }
                                                        c28051CdA0S = C18N.A0S(c28051CdA002, str5);
                                                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                        it = arrayListA02.iterator();
                                                        while (true) {
                                                            if (!it.hasNext()) {
                                                                BrowserExtensionsAutofillData browserExtensionsAutofillData3 = (BrowserExtensionsAutofillData) it.next();
                                                                if (browserExtensionsAutofillData3.A06(browserExtensionsAutofillData2)) {
                                                                    arrayListA02.remove(browserExtensionsAutofillData3);
                                                                }
                                                            }
                                                        }
                                                        arrayListA0t.add(browserExtensionsAutofillData2);
                                                        arrayListA0t.addAll(arrayListA02);
                                                        JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
                                                        it2 = arrayListA0t.iterator();
                                                        while (it2.hasNext()) {
                                                            try {
                                                                jSONArrayA12.put(((BrowserExtensionsAutofillData) it2.next()).A05());
                                                            } catch (JSONException e2) {
                                                                n3v2.A00.softReport("FbAutofillDataStore", e2);
                                                            }
                                                        }
                                                        C48c c48cEdit = n3v2.A02.edit();
                                                        c48cEdit.CkF(c28051CdA0S, jSONArrayA12.toString());
                                                        c48cEdit.commit();
                                                    }
                                                    c28051CdA0S = C18N.A0S(c28051CdA00, str4);
                                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                                    it = arrayListA02.iterator();
                                                    while (true) {
                                                        if (!it.hasNext()) {
                                                        }
                                                    }
                                                    arrayListA0t2.add(browserExtensionsAutofillData2);
                                                    arrayListA0t2.addAll(arrayListA02);
                                                    JSONArray jSONArrayA122 = AbstractC44810L6p.A12();
                                                    it2 = arrayListA0t2.iterator();
                                                    while (it2.hasNext()) {
                                                    }
                                                    C48c c48cEdit2 = n3v2.A02.edit();
                                                    c48cEdit2.CkF(c28051CdA0S, jSONArrayA122.toString());
                                                    c48cEdit2.commit();
                                                }
                                                enumC46647MJd = EnumC46647MJd.A05;
                                            } else {
                                                enumC46647MJd = EnumC46647MJd.A06;
                                            }
                                            new C50302OKx(enumC46647MJd, C48425N4n.A00(arrayList));
                                            lvs.A03 = null;
                                        }
                                    }
                                }
                            }
                        } else {
                            c0nhA0I = C18N.A0I(j6l2.A03);
                            str2 = "BrowserExtensionsEventDispatcher";
                            str3 = "Missing save autofill data, accepted, or callback ID";
                            break;
                        }
                    }
                    C0DX.A09(-1752158579, iA03);
                default:
                    C0DX.A09(-1752158579, iA03);
            }
            c0nhA0I.DBI(str2, str3);
            C0DX.A09(-1752158579, iA03);
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void ATS(AutofillContactDataCallback autofillContactDataCallback) {
            C0DX.A09(256299002, C0DX.A03(1192884843));
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void ATT(AutofillScriptCallback autofillScriptCallback) {
            C0DX.A09(1465260460, C0DX.A03(-1112053442));
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void BPv(String str) {
            C0DX.A09(-408469849, C0DX.A03(-1142490030));
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void BQ0(String str) {
            C0DX.A09(-176787226, C0DX.A03(-1705701740));
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void BQ1(String str, String str2) {
            C0DX.A09(-1670599841, C0DX.A03(-1466790102));
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0019  */
        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int BQN(String str) {
            int i;
            int iA0B = AbstractC36440HSv.A0B(str, -45733868);
            if (!C24750yX.A0W(AbstractC47516Mjd.A00, 1, str)) {
                i = C24750yX.A0W(MessengerBrowserLiteCallbackService.A0J, 1, str) ? 2 : 0;
            }
            C0DX.A09(357583579, iA0B);
            return i;
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public boolean BQQ(Bundle bundle, ZonePolicy zonePolicy, String str) {
            Object objDHK;
            Object objDHK2;
            int iA03 = C0DX.A03(538065371);
            C24750yX.A0G(str, 0);
            if (zonePolicy == null) {
                zonePolicy = ZonePolicy.A03;
            }
            ZonedValue zonedValue = new ZonedValue(zonePolicy, str);
            int iA032 = C0DX.A03(-2075817569);
            int iA033 = C0DX.A03(80535926);
            Integer num = C0RG.A0J;
            boolean zA08 = A08();
            C24750yX.A0G(num, 1);
            if (zA08) {
                OY9 oy9 = AbstractC130926Dw.A00;
                if (oy9 == null) {
                    oy9 = C130936Dx.A00;
                }
                objDHK = oy9.DHK(zonedValue, num);
            } else {
                objDHK = zonedValue.A01;
            }
            try {
                Uri uriA04 = C0C4.A04((String) objDHK);
                if (uriA04 != null) {
                    ZonedValue zonedValue2 = new ZonedValue(zonedValue.A00, C24750yX.A03(AbstractC22356AkH.A0A(uriA04.buildUpon(), "tactic", AbstractC93724aA.A00(361))));
                    C0DX.A09(-1325943924, iA033);
                    MessengerBrowserLiteCallbackService messengerBrowserLiteCallbackService = this.A07;
                    boolean z = bundle != null ? bundle.getBoolean("Tracking.ENABLED", false) : false;
                    NDY ndy = messengerBrowserLiteCallbackService.A0H;
                    FbUserSession fbUserSession = this.A06;
                    C24750yX.A0G(fbUserSession, 0);
                    if (z) {
                        if (NDY.A01()) {
                            ZonePolicy zonePolicy2 = ZonePolicy.A07;
                            String strA0Y = AnonymousClass001.A0Y(ndy);
                            C24750yX.A0C(strA0Y);
                            AbstractC130916Dv.A03(new NyD(2, fbUserSession, zonedValue2, ndy), zonePolicy2, strA0Y);
                        } else {
                            ((C34184GBi) C273418w.A0D(ndy.A01)).A01(fbUserSession, (String) zonedValue2.A01, "browser");
                        }
                    }
                    Intent intentA0C = AbstractC93734aB.A0C();
                    Integer num2 = C0RG.A0I;
                    boolean zA082 = A08();
                    C24750yX.A0G(num2, 1);
                    if (zA082) {
                        OY9 oy92 = AbstractC130926Dw.A00;
                        if (oy92 == null) {
                            oy92 = C130936Dx.A00;
                        }
                        objDHK2 = oy92.DHK(zonedValue2, num2);
                    } else {
                        objDHK2 = zonedValue2.A01;
                    }
                    Uri uriA042 = null;
                    try {
                        uriA042 = C0C4.A04((String) objDHK2);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    intentA0C.setData(uriA042);
                    intentA0C.setFlags(268435456);
                    C09a.A00().A09().A0B(messengerBrowserLiteCallbackService, intentA0C);
                    C0DX.A09(1533094651, iA032);
                    C0DX.A09(-403473761, iA03);
                    return true;
                }
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A09(869102945, iA033);
            throw illegalStateExceptionA0O;
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public boolean BQe(String str) {
            boolean z;
            Uri uriA04;
            int iA0B = AbstractC36440HSv.A0B(str, 224603781);
            J6L j6l = this.A00;
            if (j6l != null) {
                Context applicationContext = this.A07.getApplicationContext();
                for (C46834MRz c46834MRz : j6l.A04) {
                    Bundle bundle = j6l.A01;
                    if (AbstractC47084Mc2.A00(C0RG.A01).equals(bundle.getString("JS_BRIDGE_EXTENSION_TYPE")) && (Platform.stringIsNullOrEmpty(str) || (uriA04 = C0C4.A04(str)) == null || !C53A.A01(uriA04))) {
                        ArrayList<String> stringArrayList = bundle.getStringArrayList("JS_BRIDGE_WHITELISTED_DOMAINS");
                        AbstractC44812L6r.A1F(applicationContext);
                        if (!c46834MRz.A00.A00(bundle, str, stringArrayList)) {
                            Intent intentA09 = AbstractC44812L6r.A09(str);
                            intentA09.putExtra("fb_iab_click_source_intent_key", AbstractC27654CzP.A01(C0RG.A06));
                            intentA09.addFlags(268435456);
                            AbstractC36435HSq.A10(c46834MRz.A01).A03().A0B(applicationContext, intentA09);
                            z = true;
                            break;
                        }
                    }
                }
                z = false;
            } else {
                z = false;
            }
            C0DX.A09(554303433, iA0B);
            return z;
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public boolean BQz(String str, String str2) {
            C0DX.A09(315074015, C0DX.A03(-912463218));
            return false;
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void BSz() {
            C0DX.A09(45404474, C0DX.A03(-132065089));
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void BT3() {
            C0DX.A09(-361256665, C0DX.A03(-858056689));
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void BcI(IsUrlSavedCallback isUrlSavedCallback, String str) {
            C0DX.A09(612304677, C0DX.A03(180124853));
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void BdX(String str) {
            C0DX.A09(-1819443970, C0DX.A03(1728441582));
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void BfE(Bundle bundle, ZonePolicy zonePolicy, String str, Map map) {
            C0DX.A09(1603773014, C0DX.A03(-553093026));
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void BfF(String str, String str2, Map map, long j) {
            C0DX.A09(1345818656, C0DX.A03(1933518626));
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void BfG(String str, String str2, Map map, long j) {
            C0DX.A09(-637403683, C0DX.A03(1513845033));
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void BfY(String str) {
            int iA03 = C0DX.A03(-48857295);
            C24750yX.A0G(str, 0);
            FbUserSession fbUserSessionA0K = C18P.A0K();
            NDY ndy = this.A07.A0H;
            C24750yX.A0G(fbUserSessionA0K, 0);
            ((N2Q) C273418w.A0D(ndy.A04)).A00(fbUserSessionA0K, str);
            C0DX.A09(1443804839, iA03);
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void Bft(Bundle bundle, String str, String str2, boolean z) {
            C0DX.A09(-215265787, C0DX.A03(-1855237240));
        }

        /* JADX WARN: Removed duplicated region for block: B:45:0x0072  */
        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void Bfw(Bundle bundle, ZonePolicy zonePolicy, String str, String str2, Map map, Map map2, int i, long j, long j2, long j3, long j4, long j5, boolean z, boolean z2, boolean z3, boolean z4) {
            boolean z5;
            int iA03 = C0DX.A03(-781870650);
            C24750yX.A0G(str, 0);
            if (zonePolicy == null) {
                zonePolicy = ZonePolicy.A03;
            }
            new ZonedValue(zonePolicy, str);
            if (str2 != null) {
                new ZonedValue(zonePolicy, str2);
            }
            C48181MvR c48181MvR = this.A07.A0C;
            String str3 = c48181MvR.A01;
            C48142MuU c48142MuU = this.A01;
            if (c48142MuU == null) {
                C24750yX.A0O("loggerParam");
                throw C0RU.createAndThrow();
            }
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("page_id", c48142MuU.A02);
            mapA0w.put("display_height_ratio", Double.valueOf(c48142MuU.A00));
            mapA0w.put("is_browser_extension_enabled", Boolean.valueOf(c48142MuU.A04));
            mapA0w.put(ECE.A00(72), c48142MuU.A01);
            if (map != null) {
                mapA0w.putAll(map);
            }
            if (bundle != null) {
                bundle.getBoolean("Tracking.ENABLED", false);
            }
            if (j3 == -1) {
                z5 = j5 != -1;
            }
            this.A05 = z5;
            Map map3 = c48181MvR.A03;
            map3.get(str3);
            map3.get(str3);
            C0DX.A09(393802816, iA03);
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void Bg3(Bundle bundle, String str, String str2, long j, boolean z) {
            C0DX.A09(1927363037, C0DX.A03(-681448462));
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void BhA(String str, String str2) {
            int iA03 = C0DX.A03(35541751);
            C24750yX.A0I(str, str2);
            ((N2Q) C273418w.A0D(this.A07.A0H.A04)).A01(str, str2);
            C0DX.A09(-836736994, iA03);
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void BhS(Bundle bundle, Map map) {
            C0DX.A09(-1154190541, C0DX.A03(537070342));
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public String BjU(String str) {
            C0DX.A09(1384972062, C0DX.A03(-696227133));
            return null;
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void Bqa(AutofillOptOutCallback autofillOptOutCallback, String str) {
            C0DX.A09(1306143953, C0DX.A03(725850517));
        }

        /* JADX WARN: Removed duplicated region for block: B:82:0x00c8  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x00cb  */
        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void ByX(String str, Bundle bundle) {
            IllegalStateException illegalStateExceptionA0P;
            int i;
            C48142MuU c48142MuU;
            boolean z;
            String str2;
            int i2;
            int iA0B = AbstractC36440HSv.A0B(str, 69603104);
            new ZonedValue(A03(bundle), str);
            int iA03 = C0DX.A03(1768119785);
            if (bundle != null) {
                this.A03 = bundle.getString("BrowserLiteIntent.SESSION_ID");
                this.A02 = String.valueOf(bundle.getString(ECE.A00(284)));
                this.A04 = bundle.getString("BrowserLiteIntent.MessengerExtras.EXTRA_SOURCE_TYPE");
                MessengerBrowserLiteCallbackService messengerBrowserLiteCallbackService = this.A07;
                C48181MvR c48181MvR = messengerBrowserLiteCallbackService.A0C;
                String str3 = this.A03;
                if (str3 != null) {
                    c48181MvR.A03.put(str3, new C48012Ms4());
                    String string = bundle.getString("tracking_codes");
                    if (string != null) {
                        String str4 = this.A03;
                        if (str4 != null) {
                            c48181MvR.A05.put(str4, string);
                            c48181MvR.A06.put(str4, AbstractC48728NNx.A02(string));
                        } else {
                            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                            i = 1125803271;
                        }
                    }
                    this.A01 = new C48142MuU();
                    String str5 = "loggerParam";
                    if (AbstractC47083Mc1.A00(bundle) == C0RG.A0Y) {
                        this.A00 = null;
                        c48142MuU = this.A01;
                        if (c48142MuU != null) {
                            z = false;
                            c48142MuU.A04 = z;
                            str2 = this.A02;
                            if (str2 != null) {
                            }
                        }
                        C24750yX.A0O(str5);
                        throw C0RU.createAndThrow();
                    }
                    HTL htl = messengerBrowserLiteCallbackService.A02;
                    if (htl == null) {
                        str5 = "extensionsEventDispatcherProvider";
                    } else {
                        J6L j6lA02 = htl.A02(messengerBrowserLiteCallbackService, bundle);
                        this.A00 = j6lA02;
                        Iterator it = j6lA02.A07.iterator();
                        while (it.hasNext()) {
                            ((OTL) it.next()).BRt(j6lA02.A01);
                        }
                        c48142MuU = this.A01;
                        if (c48142MuU != null) {
                            z = true;
                            c48142MuU.A04 = z;
                            str2 = this.A02;
                            if (str2 != null) {
                                str5 = "pageId";
                            } else {
                                c48142MuU.A02 = str2;
                                if (string != null) {
                                    c48142MuU.A03 = string;
                                    if (bundle.getString("BrowserLiteIntent.MessengerExtras.EXTRA_SOURCE_TYPE") != null) {
                                        c48142MuU.A00 = bundle.getDouble(ECE.A00(282));
                                        String string2 = bundle.getString(ECE.A00(283));
                                        if (string2 != null) {
                                            c48142MuU.A01 = string2;
                                            i2 = 1203654451;
                                        } else {
                                            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                            i = 2112543767;
                                        }
                                    } else {
                                        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                        i = -1502487722;
                                    }
                                } else {
                                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                    i = 1240439968;
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str5);
                    throw C0RU.createAndThrow();
                }
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = 1297468552;
                C0DX.A09(i, iA03);
                throw illegalStateExceptionA0P;
            }
            this.A00 = null;
            i2 = -42112396;
            C0DX.A09(i2, iA03);
            C0DX.A09(-172523372, iA0B);
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void C3z(Bundle bundle, ZonePolicy zonePolicy, String str, String str2, Map map) {
            String str3;
            int iA03 = C0DX.A03(1840755402);
            AbstractC93764aE.A13(str, str2, map);
            if (zonePolicy == null) {
                zonePolicy = ZonePolicy.A03;
            }
            new ZonedValue(zonePolicy, str);
            int iA032 = C0DX.A03(-249466641);
            map.get("total_navigation_number");
            map.get("same_domain_navigation_number");
            map.get("number_scrolls");
            J6L j6l = this.A00;
            if (j6l != null) {
                Bundle bundle2 = j6l.A01;
                bundle2.putString("JS_BRIDGE_WEB_TITLE", str2);
                for (InterfaceC50585Ob1 interfaceC50585Ob1 : j6l.A07) {
                    if (interfaceC50585Ob1.BRt(bundle2)) {
                        interfaceC50585Ob1.C3w(bundle2);
                    }
                }
            }
            MessengerBrowserLiteCallbackService messengerBrowserLiteCallbackService = this.A07;
            if (bundle != null) {
                bundle.getBoolean("Tracking.ENABLED", false);
            }
            C48181MvR c48181MvR = messengerBrowserLiteCallbackService.A0C;
            Map map2 = c48181MvR.A03;
            map2.get(c48181MvR.A01);
            G4Y g4y = (G4Y) C273418w.A0D(messengerBrowserLiteCallbackService.A0E);
            synchronized (g4y) {
                g4y.A00 = 1;
                g4y.A01 = C273418w.A01(g4y.A05);
                g4y.A02 = 0L;
                g4y.A03 = 0L;
            }
            String str4 = c48181MvR.A01;
            map2.remove(str4);
            c48181MvR.A05.remove(str4);
            c48181MvR.A06.remove(str4);
            c48181MvR.A04.remove(str4);
            c48181MvR.A02.remove(str4);
            int iA033 = C0DX.A03(696772045);
            Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.ACTION_IN_APP_BROWSER_EXIT");
            intentA08.putExtra("browser_source_type", this.A04);
            String str5 = this.A02;
            if (str5 == null) {
                str3 = "pageId";
            } else {
                intentA08.putExtra("admined_page_id", str5);
                intentA08.putExtra("IN_APP_BROWSER_REACHED_LANDING_PAGE", this.A05);
                C48142MuU c48142MuU = this.A01;
                if (c48142MuU == null) {
                    str3 = "loggerParam";
                } else {
                    intentA08.putExtra("messenger_ads_tracking_code", c48142MuU.A03);
                    C49Y c49y = messengerBrowserLiteCallbackService.A00;
                    if (c49y != null) {
                        c49y.Cur(intentA08);
                        C0DX.A09(1120840552, iA033);
                        C0DX.A09(1625553525, iA032);
                        C0DX.A09(-506036623, iA03);
                        return;
                    }
                    str3 = "fbBroadcastManager";
                }
            }
            C24750yX.A0O(str3);
            throw C0RU.createAndThrow();
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void C6D() {
            int iA03 = C0DX.A03(-710420358);
            C48181MvR c48181MvR = this.A07.A0C;
            C48012Ms4 c48012Ms4 = (C48012Ms4) c48181MvR.A03.get(c48181MvR.A01);
            if (c48012Ms4 != null) {
                List list = c48012Ms4.A02;
                ZonedValue zonedValue = new ZonedValue(ZonePolicy.A03, "TOUCH");
                MQ9 mq9 = new MQ9();
                mq9.A00 = zonedValue;
                mq9.A01 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                list.add(mq9);
                if (c48012Ms4.A00 == -1) {
                    C272118f.A01(65752);
                    c48012Ms4.A00 = System.currentTimeMillis();
                }
            }
            C0DX.A09(-731254601, iA03);
        }

        /* JADX WARN: Removed duplicated region for block: B:44:0x0033  */
        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void C8c(Bundle bundle, IABEvent iABEvent, ZonePolicy zonePolicy) {
            boolean z;
            int iA03 = C0DX.A03(478267598);
            C24750yX.A0G(iABEvent, 0);
            if (bundle != null) {
                bundle.getBoolean("Tracking.ENABLED", false);
            }
            if (zonePolicy != null) {
                zonePolicy.A00();
            }
            OY9 oy9 = AbstractC130926Dw.A00;
            if (oy9 == null) {
                oy9 = C130936Dx.A00;
            }
            if (oy9.isEnabled()) {
                z = C18N.A1X(C1CO.A08(), 36315314287814274L);
            }
            if (zonePolicy == null || !z) {
                A04(bundle, iABEvent, this);
            } else {
                String strA00 = zonePolicy.A00();
                if (C24750yX.areEqual(strA00, ZonePolicy.A0B.A00())) {
                    zonePolicy = ZonePolicy.A0C;
                } else if (C24750yX.areEqual(strA00, ZonePolicy.A0D.A00())) {
                    zonePolicy = ZonePolicy.A0E;
                }
                try {
                    AbstractC130916Dv.A00(new NyD(1, iABEvent, bundle, this), zonePolicy);
                } catch (C79413mX unused) {
                }
            }
            C0DX.A09(-2137623301, iA03);
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void CAg(BrowserLiteJSBridgeCall browserLiteJSBridgeCall, BrowserLiteJSBridgeCallback browserLiteJSBridgeCallback) {
            BusinessExtensionJSBridgeCall requestAutofillJSBridgeCall;
            AbstractC62122ri abstractC62122riA00;
            int iA03 = C0DX.A03(-1888752614);
            boolean zA0Q = C24750yX.A0Q(0, browserLiteJSBridgeCall, browserLiteJSBridgeCallback);
            J6L j6l = this.A00;
            if (j6l != null) {
                FbUserSession fbUserSession = this.A06;
                Context applicationContext = this.A07.getApplicationContext();
                for (C49150Nha c49150Nha : j6l.A08) {
                    if (c49150Nha.BRt(j6l.A01) && (abstractC62122riA00 = C49150Nha.A00(browserLiteJSBridgeCall.A01, c49150Nha, "browser_extensions_native_bridge_called")) != null) {
                        abstractC62122riA00.A09("api_endpoint", browserLiteJSBridgeCall.A05);
                        abstractC62122riA00.A03();
                    }
                }
                MVW mvw = j6l.A02;
                String str = browserLiteJSBridgeCall.A04;
                if (str != null) {
                    String str2 = browserLiteJSBridgeCall.A05;
                    if (!Platform.stringIsNullOrEmpty(str2) && str.equals("_FBExtensions") && !"saveAutofillData".equals(str2) && !"requestAutoFill".equals(str2)) {
                        List list = (List) browserLiteJSBridgeCall.A03("JS_BRIDGE_WHITELISTED_DOMAINS");
                        C46926MWp c46926MWp = mvw.A00;
                        Bundle bundle = browserLiteJSBridgeCall.A01;
                        String str3 = browserLiteJSBridgeCall.A06;
                        if (c46926MWp.A00(bundle, str3, list)) {
                            Iterator it = mvw.A06.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                OW3 ow3 = (OW3) it.next();
                                if (str2.equals(ow3.Auo())) {
                                    ImmutableMap immutableMapA16 = MVW.A07;
                                    if (immutableMapA16 == null) {
                                        ImmutableMap.Builder builderA0O = C18O.A0O();
                                        builderA0O.put("requestCredentials", RequestCredentialsJSBridgeCall.CREATOR);
                                        builderA0O.put("requestAuthorizedCredentials", RequestAuthorizedCredentialsJSBridgeCall.CREATOR);
                                        builderA0O.put("processPayment", ProcessPaymentJSBridgeCall.CREATOR);
                                        builderA0O.put("updateCart", UpdateCartJSBridgeCall.CREATOR);
                                        builderA0O.put("resetCart", ResetCartJSBridgeCall.CREATOR);
                                        builderA0O.put("purchase_complete", PurchaseCompleteJSBridgeCall.CREATOR);
                                        builderA0O.put("getUserID", GetUserIDJSBridgeCall.CREATOR);
                                        builderA0O.put("canMakePayment", CanMakePaymentJSBridgeCall.CREATOR);
                                        builderA0O.put("requestCloseBrowser", RequestCloseBrowserJSBridgeCall.CREATOR);
                                        builderA0O.put("hasCapability", HasCapabilityJSBridgeCall.CREATOR);
                                        builderA0O.put("paymentsCheckout", PaymentsCheckoutJSBridgeCall.CREATOR);
                                        builderA0O.put("paymentShippingChange", PaymentsShippingChangeCall.CREATOR);
                                        builderA0O.put("paymentsChargeRequst", PaymentsChargeRequestCall.CREATOR);
                                        builderA0O.put("getGrantedPermissions", GetGrantedPermissionsJSBridgeCall.CREATOR);
                                        builderA0O.put("askPermission", AskPermissionJSBridgeCall.CREATOR);
                                        builderA0O.put("getSupportedFeatures", GetSupportedFeaturesJSBridgeCall.CREATOR);
                                        builderA0O.put("getContext", GetContextJSBridgeCall.CREATOR);
                                        builderA0O.put("getEnvironment", GetEnvironmentJSBridgeCall.CREATOR);
                                        builderA0O.put("getVersion", GetVersionJSBridgeCall.CREATOR);
                                        builderA0O.put("requestAutoFill", RequestAutofillJSBridgeCall.CREATOR);
                                        builderA0O.put("saveAutofillData", SaveAutofillDataJSBridgeCall.CREATOR);
                                        builderA0O.put("getUserContext", GetUserContextJSBridgeCall.CREATOR);
                                        immutableMapA16 = ECF.A16(builderA0O, "init", InitJSBridgeCall.CREATOR);
                                        MVW.A07 = immutableMapA16;
                                    }
                                    InterfaceC50572OaN interfaceC50572OaN = (InterfaceC50572OaN) immutableMapA16.get(str2);
                                    if (interfaceC50572OaN != null) {
                                        Bundle bundle2 = browserLiteJSBridgeCall.A02;
                                        switch (((NRx) interfaceC50572OaN).f2815$t) {
                                            case 0:
                                                requestAutofillJSBridgeCall = new GetUserIDJSBridgeCall(applicationContext, bundle, bundle2, str, "getUserID", str3);
                                                break;
                                            case 1:
                                                requestAutofillJSBridgeCall = new HasCapabilityJSBridgeCall(applicationContext, bundle, bundle2, str, "hasCapability", str3);
                                                break;
                                            case 2:
                                                requestAutofillJSBridgeCall = new ProcessPaymentJSBridgeCall(applicationContext, bundle, bundle2, str, "processPayment", str3);
                                                break;
                                            case 3:
                                                requestAutofillJSBridgeCall = new RequestAuthorizedCredentialsJSBridgeCall(applicationContext, bundle, bundle2, str, "requestAuthorizedCredentials", str3);
                                                break;
                                            case 4:
                                                requestAutofillJSBridgeCall = new RequestCloseBrowserJSBridgeCall(applicationContext, bundle, bundle2, str, "requestCloseBrowser", str3);
                                                break;
                                            case 5:
                                                requestAutofillJSBridgeCall = new RequestCredentialsJSBridgeCall(applicationContext, bundle, bundle2, str, "requestCredentials", str3);
                                                break;
                                            case 6:
                                                requestAutofillJSBridgeCall = new PurchaseCompleteJSBridgeCall(applicationContext, bundle, bundle2, str, "purchase_complete", str3);
                                                break;
                                            case 7:
                                                requestAutofillJSBridgeCall = new ResetCartJSBridgeCall(applicationContext, bundle, bundle2, str, "resetCart", str3);
                                                break;
                                            case 8:
                                                requestAutofillJSBridgeCall = new UpdateCartJSBridgeCall(applicationContext, bundle, bundle2, str, "updateCart", str3);
                                                break;
                                            case 9:
                                                requestAutofillJSBridgeCall = new GetContextJSBridgeCall(applicationContext, bundle, bundle2, str, "getContext", str3);
                                                break;
                                            case 10:
                                                requestAutofillJSBridgeCall = new GetEnvironmentJSBridgeCall(applicationContext, bundle, bundle2, str, "getEnvironment", str3);
                                                break;
                                            case 11:
                                                requestAutofillJSBridgeCall = new GetSupportedFeaturesJSBridgeCall(applicationContext, bundle, bundle2, str, "getSupportedFeatures", str3);
                                                break;
                                            case 12:
                                                requestAutofillJSBridgeCall = new GetVersionJSBridgeCall(applicationContext, bundle, bundle2, str, "getVersion", str3);
                                                break;
                                            case 13:
                                                requestAutofillJSBridgeCall = new AskPermissionJSBridgeCall(applicationContext, bundle, bundle2, str, "askPermission", str3);
                                                break;
                                            case 14:
                                                requestAutofillJSBridgeCall = new GetGrantedPermissionsJSBridgeCall(applicationContext, bundle, bundle2, str, "getGrantedPermissions", str3);
                                                break;
                                            case 15:
                                                requestAutofillJSBridgeCall = new CanMakePaymentJSBridgeCall(applicationContext, bundle, bundle2, str, "canMakePayment", str3);
                                                break;
                                            case 16:
                                                requestAutofillJSBridgeCall = new PaymentsChargeRequestCall(applicationContext, bundle, bundle2, str, "paymentsChargeRequst", str3);
                                                break;
                                            case 17:
                                                requestAutofillJSBridgeCall = new PaymentsCheckoutJSBridgeCall(applicationContext, bundle, bundle2, str, "paymentsCheckout", str3);
                                                break;
                                            case 18:
                                                requestAutofillJSBridgeCall = new PaymentsShippingChangeCall(applicationContext, bundle, bundle2, str, "paymentShippingChange", str3);
                                                break;
                                            case 19:
                                                requestAutofillJSBridgeCall = new GetUserContextJSBridgeCall(applicationContext, bundle, bundle2, str, "getUserContext", str3);
                                                break;
                                            case 20:
                                                requestAutofillJSBridgeCall = new InitJSBridgeCall(applicationContext, bundle, bundle2, str, "init", str3);
                                                break;
                                            case 21:
                                                requestAutofillJSBridgeCall = new RequestAutofillJSBridgeCall(applicationContext, bundle, bundle2, str, "requestAutoFill", str3);
                                                break;
                                            case 22:
                                                requestAutofillJSBridgeCall = new SaveAutofillDataJSBridgeCall(applicationContext, bundle, bundle2, str, "saveAutofillData", str3);
                                                break;
                                            case 23:
                                                C18Q.A0J(0, applicationContext, bundle, str3, bundle2);
                                                requestAutofillJSBridgeCall = new GetPromoExtensionNonceJSBridgeCall(applicationContext, bundle, bundle2, str, "getPromoExtensionNonce", str3);
                                                break;
                                            case 24:
                                                C18Q.A0J(0, applicationContext, bundle, str3, bundle2);
                                                requestAutofillJSBridgeCall = new RequestPromoExtensionPromoCodeAutofillJSBridgeCall(applicationContext, bundle, bundle2, str, "requestPromoExtensionPromoCodeAutofill", str3);
                                                break;
                                            default:
                                                requestAutofillJSBridgeCall = null;
                                                break;
                                        }
                                        requestAutofillJSBridgeCall.A03 = new C48337MzX(fbUserSession, browserLiteJSBridgeCallback, mvw);
                                        if ((requestAutofillJSBridgeCall instanceof InitJSBridgeCall) && (ow3 instanceof LVQ)) {
                                            LVQ lvq = (LVQ) ow3;
                                            InitJSBridgeCallData initJSBridgeCallData = (InitJSBridgeCallData) requestAutofillJSBridgeCall.A04("initData");
                                            if (initJSBridgeCallData != null && initJSBridgeCallData.A00 != null) {
                                                if (requestAutofillJSBridgeCall.A03("JS_BRIDGE_PAGE_ID") != null && C0C4.A04(requestAutofillJSBridgeCall.A06).toString() != null && C18N.A1X(C1CO.A08(), 36311934148087905L)) {
                                                    C32895FeF c32895FeF = lvq.A00;
                                                    InitJSBridgeCallData initJSBridgeCallData2 = (InitJSBridgeCallData) requestAutofillJSBridgeCall.A04("initData");
                                                    c32895FeF.A00(fbUserSession, null, initJSBridgeCallData2 == null ? null : initJSBridgeCallData2.A00, (String) requestAutofillJSBridgeCall.A03("JS_BRIDGE_PAGE_ID"), C0C4.A04(requestAutofillJSBridgeCall.A06).toString());
                                                }
                                                InitJSBridgeCallData initJSBridgeCallData3 = (InitJSBridgeCallData) requestAutofillJSBridgeCall.A04("initData");
                                                String str4 = initJSBridgeCallData3 == null ? null : initJSBridgeCallData3.A00;
                                                C24750yX.A0G(str4, zA0Q ? 1 : 0);
                                                MOT mot = new MOT();
                                                mot.A00 = str4;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                mvw.A01 = mot;
                                            }
                                        } else {
                                            ow3.BQO(fbUserSession, requestAutofillJSBridgeCall, mvw.A01);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            C0DX.A09(-363198599, iA03);
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void CFx(String str, String str2) {
            C0DX.A09(-1478203258, C0DX.A03(1186095708));
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void CFy(MoreInfoCallback moreInfoCallback, String str, String str2, String str3, String str4, String str5, boolean z) {
            C0DX.A09(282527299, C0DX.A03(1988812555));
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void CII(Map map) {
            int iA0B = AbstractC36440HSv.A0B(map, 1749239830);
            Intent intentA03 = AbstractC76803hP.A03();
            MessengerBrowserLiteCallbackService messengerBrowserLiteCallbackService = this.A07;
            intentA03.setClass(messengerBrowserLiteCallbackService.getApplicationContext(), P2MTransparentActivity.class);
            intentA03.setFlags(268435456);
            Iterator itA10 = AnonymousClass001.A10((AbstractMap) map);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                intentA03.putExtra(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
            }
            AbstractC10200Or.A09(messengerBrowserLiteCallbackService.getApplicationContext(), intentA03);
            C0DX.A09(1747691830, iA0B);
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void CJ0(int i, String str, Bundle bundle) {
            Object objDHK;
            int iA03 = C0DX.A03(76298613);
            C24750yX.A0G(str, 0);
            ZonedValue zonedValue = new ZonedValue(A03(bundle), str);
            int iA032 = C0DX.A03(1930858942);
            int iA033 = C0DX.A03(1342468910);
            if (C18N.A1X(C1CO.A08(), 36315314287814274L)) {
                Integer num = C0RG.A02;
                C24750yX.A0G(num, 1);
                OY9 oy9 = AbstractC130926Dw.A00;
                if (oy9 == null) {
                    oy9 = C130936Dx.A00;
                }
                objDHK = oy9.DHK(zonedValue, num);
            } else {
                objDHK = zonedValue.A01;
            }
            boolean zA0V = AbstractC18130li.A0V((String) objDHK, "messenger.com/closeWindow", false);
            C0DX.A09(680764092, iA033);
            if (zA0V) {
                MessengerBrowserLiteCallbackService messengerBrowserLiteCallbackService = this.A07;
                messengerBrowserLiteCallbackService.A0B.A00(messengerBrowserLiteCallbackService.getApplicationContext());
            }
            C0DX.A09(-160189025, iA032);
            C0DX.A09(-1135441023, iA03);
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void CJ2(Bundle bundle, String str, int i, long j) {
            int iA0B = AbstractC36440HSv.A0B(str, -552110684);
            new ZonedValue(A03(bundle), str);
            C0DX.A09(-299175203, C0DX.A03(-1614674741));
            C0DX.A09(-1036251459, iA0B);
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void CJ8(Bundle bundle, String str, String str2) {
            int iA03 = C0DX.A03(536447008);
            C24750yX.A0G(str2, 1);
            ZonedValue zonedValue = new ZonedValue(A03(bundle), str2);
            int iA032 = C0DX.A03(-1055883645);
            C48181MvR c48181MvR = this.A07.A0C;
            C48012Ms4 c48012Ms4 = (C48012Ms4) c48181MvR.A03.get(c48181MvR.A01);
            if (c48012Ms4 != null) {
                List list = c48012Ms4.A02;
                MQ9 mq9 = new MQ9();
                mq9.A00 = zonedValue;
                mq9.A01 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                list.add(mq9);
            }
            C0DX.A09(-373218846, iA032);
            C0DX.A09(348477895, iA03);
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void CJM(Bundle bundle, ZonePolicy zonePolicy, String str, boolean z) {
            String str2;
            C48012Ms4 c48012Ms4;
            int iA03 = C0DX.A03(-822689692);
            C24750yX.A0G(str, 0);
            if (zonePolicy == null) {
                zonePolicy = ZonePolicy.A03;
            }
            new ZonedValue(zonePolicy, str);
            int iA032 = C0DX.A03(-197746351);
            MessengerBrowserLiteCallbackService messengerBrowserLiteCallbackService = this.A07;
            boolean z2 = bundle != null ? bundle.getBoolean("Tracking.ENABLED", false) : false;
            G4Y g4y = (G4Y) C273418w.A0D(messengerBrowserLiteCallbackService.A0E);
            synchronized (g4y) {
                g4y.A04 = true;
            }
            FbUserSession fbUserSessionA0K = C18P.A0K();
            C0M4 c0m4 = messengerBrowserLiteCallbackService.A03;
            if (c0m4 == null) {
                str2 = "androidThreadUtil";
            } else {
                ECF.A0M(c0m4).A06(new ODV(fbUserSessionA0K, messengerBrowserLiteCallbackService, z2));
                J6L j6l = this.A00;
                if (j6l != null) {
                    Iterator it = j6l.A07.iterator();
                    while (it.hasNext()) {
                        if (((OTL) it.next()).BRt(j6l.A01)) {
                            AbstractC44812L6r.A1G(j6l.A00);
                        }
                    }
                }
                C48181MvR c48181MvR = messengerBrowserLiteCallbackService.A0C;
                Map map = c48181MvR.A03;
                if (map.containsKey(c48181MvR.A01) && (c48012Ms4 = (C48012Ms4) map.get(c48181MvR.A01)) != null) {
                    long j = c48012Ms4.A01;
                    C272118f.A01(65752);
                    c48012Ms4.A01 = j + (System.currentTimeMillis() - c48181MvR.A00);
                }
                int iA033 = C0DX.A03(2031468628);
                Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.ACTION_IN_APP_BROWSER_PAUSE");
                intentA08.putExtra("browser_source_type", this.A04);
                C49Y c49y = messengerBrowserLiteCallbackService.A00;
                if (c49y != null) {
                    c49y.Cur(intentA08);
                    C0DX.A09(194628173, iA033);
                    C0DX.A09(-2033885480, iA032);
                    C0DX.A09(-1664184257, iA03);
                    return;
                }
                str2 = "fbBroadcastManager";
            }
            C24750yX.A0O(str2);
            throw C0RU.createAndThrow();
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void CNo(Map map) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
            int iA03 = C0DX.A03(-1515437873);
            C24750yX.A0G(map, 0);
            MessengerBrowserLiteCallbackService messengerBrowserLiteCallbackService = this.A07;
            C0M4 c0m4 = messengerBrowserLiteCallbackService.A04;
            if (c0m4 == null) {
                C24750yX.A0O("bugReporter");
                throw C0RU.createAndThrow();
            }
            C47670MmG c47670MmG = (C47670MmG) c0m4.get();
            FbUserSession fbUserSession = this.A06;
            C24750yX.A0G(fbUserSession, 0);
            Uri uri = (Uri) map.get("screenshot_uri");
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if (uri != null) {
                C47R[] c47rArr = BugReportAttachment.A05;
                BugReportAttachment bugReportAttachmentA00 = BugReportAttachment.Companion.A00(uri, BugReportAttachmentMediaSource.A04, BugReportAttachmentMediaType.A04, "FbBrowserBugReporter");
                if (bugReportAttachmentA00 != null) {
                    arrayListA0t.add(bugReportAttachmentA00);
                }
            }
            Map map2 = (Map) map.get("debug_info_map");
            if (map2 != null) {
                ImmutableMap.Builder builderA0O = C18O.A0O();
                Iterator itA0v = C18O.A0v(map2);
                while (itA0v.hasNext()) {
                    Object next = itA0v.next();
                    if (next != null && map2.get(next) != null) {
                        Object obj = map2.get(next);
                        AbstractC44810L6p.A1J(obj);
                        builderA0O.put(next, obj);
                    }
                }
                Uri uri2 = (Uri) map.get("raw_view_description_file_uri");
                Map map3 = (Map) map.get("additional_misc_info");
                C52W c52w = c47670MmG.A00;
                FN1 fn1 = FN1.A08;
                RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
                C24750yX.A0C(regularImmutableSet);
                Present present = new Present(210094942460077L);
                ImmutableMap immutableMapA0R = AbstractC93744aC.A0R(builderA0O);
                C0M4 c0m42 = c52w.A0D.A00;
                long jA03 = ((NNX) c0m42.get()).A03();
                c0m42.get();
                ListenableFuture listenableFutureA02 = C52W.A02(messengerBrowserLiteCallbackService, c52w, new OHJ(messengerBrowserLiteCallbackService, uri2, c52w, fn1, immutableMapA0R, regularImmutableSet, regularImmutableSet, NNX.A02(), C52W.A04(c52w), arrayListA0t, map3, jA03));
                C273418w.A0J(c52w.A0N, new C49931O4q(0, jA03, messengerBrowserLiteCallbackService, fbUserSession, c52w, present), listenableFutureA02);
            }
            C0DX.A09(414657251, iA03);
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void CQc(Bundle bundle, ZonePolicy zonePolicy, String str) {
            int i;
            String str2;
            int iA03 = C0DX.A03(1634119161);
            AbstractC93754aD.A1K(str, zonePolicy);
            ZonedValue zonedValue = new ZonedValue(zonePolicy, str);
            int iA032 = C0DX.A03(1153368304);
            MessengerBrowserLiteCallbackService messengerBrowserLiteCallbackService = this.A07;
            DummyBrowserActivity dummyBrowserActivity = messengerBrowserLiteCallbackService.A07;
            if (dummyBrowserActivity == null) {
                str2 = "dummyBrowserActivity";
            } else {
                boolean zA08 = A08();
                dummyBrowserActivity.A00 = zonedValue;
                dummyBrowserActivity.A01 = zA08;
                G4Y g4y = (G4Y) C273418w.A0D(messengerBrowserLiteCallbackService.A0E);
                synchronized (g4y) {
                    g4y.A04 = false;
                }
                boolean z = bundle != null ? bundle.getBoolean("Tracking.ENABLED", false) : false;
                FbUserSession fbUserSessionA0K = C18P.A0K();
                C0M4 c0m4 = messengerBrowserLiteCallbackService.A03;
                if (c0m4 != null) {
                    ECF.A0M(c0m4).A06(new ODW(fbUserSessionA0K, messengerBrowserLiteCallbackService, z));
                    if (bundle == null) {
                        i = -212373039;
                    } else {
                        String str3 = this.A03;
                        if (str3 != null) {
                            C48181MvR c48181MvR = messengerBrowserLiteCallbackService.A0C;
                            c48181MvR.A01 = str3;
                            C272118f.A01(65752);
                            c48181MvR.A00 = System.currentTimeMillis();
                        }
                        if (this.A00 == null && AbstractC47083Mc1.A00(bundle) != C0RG.A0Y) {
                            HTL htl = messengerBrowserLiteCallbackService.A02;
                            if (htl == null) {
                                str2 = "extensionsEventDispatcherProvider";
                            } else {
                                this.A00 = htl.A02(messengerBrowserLiteCallbackService, bundle);
                            }
                        }
                        J6L j6l = this.A00;
                        if (j6l != null) {
                            for (InterfaceC50585Ob1 interfaceC50585Ob1 : j6l.A07) {
                                Bundle bundle2 = j6l.A01;
                                if (interfaceC50585Ob1.BRt(bundle2)) {
                                    AbstractC44812L6r.A1G(j6l.A00);
                                    interfaceC50585Ob1.CQd(bundle2);
                                }
                            }
                        }
                        i = 1218474285;
                    }
                    C0DX.A09(i, iA032);
                    C0DX.A09(1622544995, iA03);
                    return;
                }
                str2 = "androidThreadUtil";
            }
            C24750yX.A0O(str2);
            throw C0RU.createAndThrow();
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void CTY() {
            int iA03 = C0DX.A03(-109886056);
            G4Y g4y = (G4Y) C273418w.A0D(this.A07.A0E);
            synchronized (g4y) {
                g4y.A00 = 3;
                g4y.A03 = C273418w.A01(g4y.A05);
            }
            C0DX.A09(352787794, iA03);
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void Cco(String str, Bundle bundle) {
            C0DX.A09(206300710, C0DX.A03(544802460));
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void Ccr(Bundle bundle, Map map) {
            int i;
            int iA0B = AbstractC36440HSv.A0B(map, -340902244);
            if (map.containsKey("action") && (map.get("action") instanceof String)) {
                String strA0m = C18O.A0m("action", map);
                MessengerBrowserLiteCallbackService messengerBrowserLiteCallbackService = this.A07;
                Set<OWS> set = messengerBrowserLiteCallbackService.A08;
                if (set == null) {
                    C24750yX.A0O("messengerBrowserMenuItemHandlers");
                    throw C0RU.createAndThrow();
                }
                for (OWS ows : set) {
                    if (AbstractC18140lj.A0c(ows.Az0(), strA0m, true)) {
                        ows.BQS(messengerBrowserLiteCallbackService.getApplicationContext(), bundle, map);
                        i = -1279498501;
                        break;
                    }
                }
                i = 2127123462;
            } else {
                i = 2127123462;
            }
            C0DX.A09(i, iA0B);
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void Cfq() {
            C0DX.A09(397700084, C0DX.A03(-790650524));
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void Cr3(Bundle bundle, long[] jArr) {
            int iA0B = AbstractC36440HSv.A0B(jArr, 2084203154);
            int length = jArr.length;
            for (int i = 0; i < length; i++) {
                MessengerBrowserLiteCallbackService messengerBrowserLiteCallbackService = this.A07;
                messengerBrowserLiteCallbackService.A0A.CaX(jArr[i]);
                messengerBrowserLiteCallbackService.A09.CaX(jArr[i]);
            }
            C0DX.A09(1827846651, iA0B);
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void Cz0() {
            C0DX.A09(-1703263372, C0DX.A03(873357050));
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
        public void DEW() {
            C0DX.A09(-1331864639, C0DX.A03(-576232422));
        }

        public BrowserLiteCallbackImpl() {
            C0DX.A09(1309637067, C0DX.A03(-575371703));
        }
    }
}
