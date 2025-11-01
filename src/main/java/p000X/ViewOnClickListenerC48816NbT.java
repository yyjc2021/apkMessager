package p000X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.chrome.container.BondiBrowserHeader;
import com.facebook.browser.lite.chrome.container.ChromeUrlBar;
import com.facebook.browser.lite.chrome.container.defaultchrome.DefaultBrowserLiteChrome;
import com.facebook.browser.lite.views.BrowserLiteErrorScreen;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.iabeventlogging.model.IABEvent;
import com.facebook.iabeventlogging.model.IABOpenMenuEvent;
import com.facebook.iabeventlogging.model.IABRefreshEvent;
import com.facebook.messaging.aibot.plugins.core.threadsettings.sharecontactrow.ThreadSettingsAiBotShareRow;
import com.facebook.messaging.business.messengerextensions.permission.PlatformAskPermissionDialogFragment;
import com.facebook.messaging.events.plugins.p048qp.publicchats.EventBanner;
import com.facebook.messaging.interop.plugins.banner.xacsunset.XacSunsetImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$style.C01942;
import com.facebook.payments.cart.PaymentsCartActivity;
import com.facebook.payments.cart.model.PaymentsCartParams;
import com.facebook.payments.cart.model.SimpleCartItem;
import com.facebook.payments.confirmation.ConfirmationCommonParams;
import com.facebook.payments.confirmation.ConfirmationCommonParamsCore;
import com.facebook.payments.confirmation.ConfirmationData;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.payments.p2p.service.model.request.DeclinePaymentRequestParams;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.payments.paymentmethods.cardform.DeleteFbPaymentCardDialogFragment;
import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsPickerRunTimeData;
import com.facebook.payments.receipt.components.ReceiptListView;
import com.facebook.payments.shipping.addresspicker.ShippingAddressPickerRunTimeData;
import com.facebook.payments.shipping.model.ShippingCommonParams;
import com.facebook.quicksilver.webviewservice.QuicksilverSandboxConsentBottomSheetActivity;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;
import com.facebook.user.model.User;
import com.facebook.widget.loadingindicator.LoadingIndicatorView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.C0424R;
import java.io.File;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.Timer;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.NbT */
/* loaded from: classes9.dex */
public final class ViewOnClickListenerC48816NbT implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2835$t;
    public final Object A00;
    public final Object A01;

    public ViewOnClickListenerC48816NbT(NP2 np2, C48201Mvq c48201Mvq, int i) {
        this.f2835$t = i;
        if (38 - i != 0) {
            this.A00 = np2;
            this.A01 = c48201Mvq;
        } else {
            this.A01 = c48201Mvq;
            this.A00 = np2;
        }
    }

    public static void A00(View view, Object obj, Object obj2, int i) {
        view.setOnClickListener(new ViewOnClickListenerC48816NbT(obj, obj2, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:1048:0x0a8f  */
    /* JADX WARN: Removed duplicated region for block: B:886:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:898:0x0251  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) throws Throwable {
        int iA05;
        int i;
        Function0 function0;
        IABEvent iABEvent;
        String str;
        IABEvent iABOpenMenuEvent;
        NLh nLhA00;
        C180208df c180208df;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        FragmentActivity fragmentActivityA01;
        int i2;
        ListenableFuture listenableFutureA08;
        QuicksilverWebviewService quicksilverWebviewService;
        QuicksilverWebviewService quicksilverWebviewService2;
        MutableLiveData mutableLiveData;
        Object objA00;
        Object nd8;
        Bundle bundle;
        String str2;
        switch (this.f2835$t) {
            case 0:
                iA05 = C0DX.A05(1440629644);
                if (AbstractC879047q.A00((Context) this.A00) && (function0 = ((LJ1) this.A01).A05) != null) {
                    function0.invoke();
                }
                i = -5147264;
                C0DX.A0B(i, iA05);
                return;
            case 1:
                C0DX.A05(593276570);
                view.setEnabled(false);
                throw AnonymousClass001.A0R("resendCode");
            case 2:
                iA05 = C0DX.A05(-297915915);
                AbstractC44810L6p.A1H(C44871L9k.A01, (InterfaceC44543KyP) this.A01, this.A00);
                i = -83129087;
                C0DX.A0B(i, iA05);
                return;
            case 3:
                iA05 = C0DX.A05(539424899);
                LLK llk = (LLK) this.A00;
                AbstractC48721NNh.A00(llk.A1M, "BLWVC.onRenderProcessGone.refreshClick");
                C48408N3o c48408N3o = llk.A0f;
                if (c48408N3o.A0g) {
                    long jA00 = C48408N3o.A00(c48408N3o);
                    IABRefreshEvent iABRefreshEvent = new IABRefreshEvent(MJe.A0V, c48408N3o.A0a, jA00, jA00);
                    iABRefreshEvent.A00 = "renderer_crash_recovery_screen_tap";
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    iABEvent = iABRefreshEvent;
                } else {
                    iABEvent = IABEvent.A04;
                }
                AbstractC44810L6p.A1C(llk, iABEvent);
                ((AbstractC46992MZn) this.A01).A08();
                i = 1916468784;
                C0DX.A0B(i, iA05);
                return;
            case 4:
                iA05 = C0DX.A05(562212005);
                Function2 function2 = ((LM5) this.A01).A05;
                Lr8 lr8 = (Lr8) this.A00;
                function2.invoke(lr8.A05, lr8.A06);
                i = -17778151;
                C0DX.A0B(i, iA05);
                return;
            case 5:
                iA05 = C0DX.A05(1450065785);
                LM5 lm5 = (LM5) this.A01;
                lm5.A04.invoke(((Lr8) this.A00).A05);
                if (lm5.A00.size() > 0) {
                    lm5.A08(AnonymousClass001.A05(lm5.A00));
                }
                i = 771610084;
                C0DX.A0B(i, iA05);
                return;
            case 6:
                iA05 = C0DX.A05(-1263071539);
                C49082NgD c49082NgD = (C49082NgD) this.A01;
                OZQ.A00(c49082NgD.A02, MJR.A1m);
                String str3 = ((LLK) c49082NgD.A04).A0l;
                if (str3 != null) {
                    FbUserSession fbUserSession = (FbUserSession) this.A00;
                    InterfaceC50561OYr interfaceC50561OYr = c49082NgD.A03;
                    C48408N3o c48408N3o2 = ((LLK) interfaceC50561OYr).A0f;
                    c49082NgD.A01.A04(c49082NgD.A00, c48408N3o2 != null ? c48408N3o2.A03(str3) : null, ((LLK) interfaceC50561OYr).A0g);
                    Mm3 mm3 = new Mm3(c49082NgD);
                    C03R c03rA17 = C18N.A17("action", "ACTION_REPORT");
                    InterfaceC50550OYb interfaceC50550OYb = c49082NgD.A04;
                    LinkedHashMap linkedHashMapA0w = AbstractC165637oT.A0w("current_url", ((LLK) interfaceC50550OYb).A0l, c03rA17);
                    Uri uri = ((LLK) interfaceC50550OYb).A09;
                    if (uri != null) {
                        AbstractC93734aB.A1S(uri, "url", linkedHashMapA0w);
                    }
                    LVK lvkBKL = interfaceC50550OYb.BKL();
                    if (lvkBKL != null) {
                        File fileA0F = lvkBKL.A0F();
                        if (fileA0F != null) {
                            linkedHashMapA0w.put("screenshot_uri", fileA0F.getCanonicalPath());
                        }
                        lvkBKL.A0P(new C49133NhG(fbUserSession, mm3, lvkBKL, linkedHashMapA0w));
                    } else {
                        C49082NgD c49082NgD2 = mm3.A00;
                        c49082NgD2.A01.A07(c49082NgD2.A00, linkedHashMapA0w);
                    }
                }
                i = -2140617888;
                C0DX.A0B(i, iA05);
                return;
            case 7:
                iA05 = C0DX.A05(-281621952);
                OZQ ozq = (OZQ) this.A00;
                if (ozq != null) {
                    OZQ.A00(ozq, MJR.A1F);
                }
                if (((BondiBrowserHeader) this.A01).A09 == null) {
                    str = "browserMobileConfig";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                i = 1149206089;
                C0DX.A0B(i, iA05);
                return;
            case 8:
                iA05 = C0DX.A05(1625862647);
                ChromeUrlBar chromeUrlBar = ((ViewOnClickListenerC48797NbA) this.A00).A01;
                InterfaceC50550OYb interfaceC50550OYb2 = chromeUrlBar.A0D;
                if (interfaceC50550OYb2 != null && interfaceC50550OYb2.BKL() != null) {
                    chromeUrlBar.A0D.BKL().A0C("https://www.facebook.com/help/713015355575644?ref=iab");
                    ((PopupWindow) this.A01).dismiss();
                    BrowserLiteErrorScreen browserLiteErrorScreen = ((LLK) chromeUrlBar.A0D).A0b;
                    if (browserLiteErrorScreen != null && browserLiteErrorScreen.A01 == C0RG.A00) {
                        browserLiteErrorScreen.A00();
                    }
                }
                i = -1541500310;
                C0DX.A0B(i, iA05);
                return;
            case 9:
                iA05 = C0DX.A05(787030095);
                NOT notA00 = NOT.A00();
                DefaultBrowserLiteChrome defaultBrowserLiteChrome = (DefaultBrowserLiteChrome) this.A00;
                C48408N3o c48408N3o3 = ((LLK) defaultBrowserLiteChrome.A0E).A0f;
                if (c48408N3o3.A0g) {
                    long jA002 = C48408N3o.A00(c48408N3o3);
                    iABOpenMenuEvent = new IABOpenMenuEvent(MJe.A0O, c48408N3o3.A0a, jA002, jA002);
                } else {
                    iABOpenMenuEvent = IABEvent.A04;
                }
                notA00.A04(defaultBrowserLiteChrome.A03, iABOpenMenuEvent, ((LLK) defaultBrowserLiteChrome.A0E).A0g);
                AbstractCollection abstractCollection = (AbstractCollection) this.A01;
                LVK lvk = defaultBrowserLiteChrome.A0H;
                if (lvk != null && !TextUtils.isEmpty(lvk.A0H())) {
                    HashSet hashSetA0y = C18N.A0y(Collections.singleton("OPEN_SAVED_LINKS"));
                    Bundle bundleExtra = defaultBrowserLiteChrome.A01.getBundleExtra("BrowserLiteIntent.EXTRA_ACTION_BUTTON");
                    NLh nLh = new NLh();
                    Context context = defaultBrowserLiteChrome.A00;
                    InterfaceC50550OYb interfaceC50550OYb3 = defaultBrowserLiteChrome.A0F;
                    InterfaceC50561OYr interfaceC50561OYr2 = defaultBrowserLiteChrome.A0E;
                    boolean z = defaultBrowserLiteChrome.A0J;
                    boolean z2 = !z;
                    if (z2 && bundleExtra != null) {
                        String string = bundleExtra.getString("KEY_LABEL");
                        NLh nLh2 = new NLh(bundleExtra.getString("action"));
                        nLh2.A03 = string;
                        nLh2.A00 = C01892.browser_share;
                        nLh.A03(nLh2);
                    }
                    if (interfaceC50550OYb3.ADV() || interfaceC50550OYb3.ADW()) {
                        NLh nLh3 = new NLh("navigation");
                        nLh.A03(nLh3);
                        LUP lup = new LUP();
                        lup.A05 = interfaceC50550OYb3.ADV();
                        nLh3.A03(lup);
                        LUS lus = new LUS();
                        lus.A05 = interfaceC50550OYb3.ADW();
                        nLh3.A03(lus);
                    }
                    Iterator it = abstractCollection.iterator();
                    while (it.hasNext()) {
                        BaseBundle baseBundle = (BaseBundle) it.next();
                        String string2 = baseBundle.getString("action");
                        if (!hashSetA0y.contains(string2)) {
                            String string3 = baseBundle.getString("KEY_LABEL");
                            LVK lvkBKL2 = ((LLK) interfaceC50550OYb3).BKL();
                            if (lvkBKL2 == null || !lvkBKL2.A0a || AbstractC47558MkO.A01.contains(string2)) {
                                int i3 = baseBundle.getInt("KEY_ICON_RES");
                                if ((string2 == null && string3.equals("MENU_OPEN_WITH") && interfaceC50550OYb3.BYL() && (nLhA00 = AbstractC47024Mar.A00(context, interfaceC50561OYr2)) != null) || (nLhA00 = AbstractC47023Maq.A00(context, interfaceC50561OYr2, interfaceC50550OYb3, string2, string3, i3)) != null) {
                                    nLh.A03(nLhA00);
                                }
                            }
                        }
                    }
                    LUX luxA00 = LUX.A00(context, interfaceC50561OYr2, interfaceC50550OYb3);
                    if (luxA00 != null) {
                        nLh.A03(luxA00);
                    }
                    ArrayList arrayList = nLh.A04;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        if (!z2) {
                            Iterator it2 = nLh.A04.iterator();
                            while (it2.hasNext()) {
                                NLh nLh4 = (NLh) it2.next();
                                nLh4.A00 = 0;
                                boolean zA00 = AbstractC47077Mbv.A00(context);
                                int i4 = C01942._name_removed__res_0x7f1f0449;
                                if (zA00) {
                                    i4 = C01942._name_removed__res_0x7f1f044a;
                                }
                                nLh4.A01 = i4;
                            }
                        }
                        if (z) {
                            NLh nLh5 = new NLh("fb_browser_footer");
                            nLh5.A01 = C01942._name_removed__res_0x7f1f0473;
                            nLh.A03(nLh5);
                        }
                    }
                    ArrayList arrayList2 = nLh.A04;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        ArrayList arrayList3 = nLh.A04;
                        C49098NgU c49098NgU = new C49098NgU(defaultBrowserLiteChrome);
                        C45005LJk c45005LJk = new C45005LJk(context);
                        c45005LJk.A02 = arrayList3;
                        c45005LJk.A00 = context;
                        c45005LJk.A01 = c49098NgU;
                        c45005LJk.A03 = z;
                        defaultBrowserLiteChrome.A0D = c45005LJk;
                        c45005LJk.A00(C01892.browser_menu_bg);
                        defaultBrowserLiteChrome.A0D.setAnchorView(defaultBrowserLiteChrome.A07);
                        defaultBrowserLiteChrome.A0D.show();
                        defaultBrowserLiteChrome.A0D.getListView().setOverScrollMode(2);
                        defaultBrowserLiteChrome.A0D.getListView().setVerticalScrollBarEnabled(false);
                        defaultBrowserLiteChrome.A0D.getListView().setDivider(null);
                    }
                }
                i = 285488700;
                C0DX.A0B(i, iA05);
                return;
            case 10:
                iA05 = C0DX.A05(326872151);
                N0Q n0q = ((LLH) this.A01).A00;
                if (n0q != null) {
                    n0q.A01();
                    ((Dialog) this.A00).dismiss();
                    i = -2013208342;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "warningListener";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 11:
                iA05 = C0DX.A05(-820753444);
                N0Q n0q2 = ((LLH) this.A01).A00;
                if (n0q2 != null) {
                    InterfaceC50561OYr interfaceC50561OYr3 = n0q2.A03;
                    C0X0 childFragmentManager = interfaceC50561OYr3.getChildFragmentManager();
                    if (childFragmentManager == null) {
                        throw AnonymousClass001.A0O();
                    }
                    childFragmentManager.A0v();
                    interfaceC50561OYr3.D5f(0);
                    C47903MqD c47903MqD = n0q2.A01;
                    String str4 = n0q2.A04;
                    C24750yX.A0F(str4);
                    c47903MqD.A01.A0C(str4);
                    c47903MqD.A00.A05 = true;
                    OY1 oy1 = n0q2.A02;
                    if (oy1 != null) {
                        String str5 = n0q2.A04;
                        C24750yX.A0F(str5);
                        oy1.Bho(str5);
                    }
                    N0Q.A00(n0q2);
                    ((Dialog) this.A00).dismiss();
                    i = -1388242210;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "warningListener";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 12:
                iA05 = C0DX.A05(1988026831);
                BrowserLiteErrorScreen browserLiteErrorScreen2 = (BrowserLiteErrorScreen) this.A00;
                browserLiteErrorScreen2.A00();
                ((View.OnClickListener) this.A01).onClick(view);
                browserLiteErrorScreen2.A02 = "proceed";
                i = -1434692748;
                C0DX.A0B(i, iA05);
                return;
            case 13:
                iA05 = C0DX.A05(855543582);
                C62112rg.A0A(AbstractC93754aD.A0K(), "third_party_ai_connected_apps_settings_click");
                ((InterfaceC30127E9n) this.A00).Cfy(15);
                i = 1808934179;
                C0DX.A0B(i, iA05);
                return;
            case 14:
                iA05 = C0DX.A05(989313428);
                ThreadSettingsAiBotShareRow threadSettingsAiBotShareRow = (ThreadSettingsAiBotShareRow) this.A01;
                User user = threadSettingsAiBotShareRow.A04;
                if (user != null) {
                    ((C34202GCf) C273418w.A0D(threadSettingsAiBotShareRow.A02)).A00(threadSettingsAiBotShareRow.A00, C2ON.A0u, threadSettingsAiBotShareRow.A01, user, (C5TO) this.A00, C18O.A0g(threadSettingsAiBotShareRow.A03));
                }
                i = -829528743;
                C0DX.A0B(i, iA05);
                return;
            case 15:
                iA05 = C0DX.A05(2104784576);
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                C272118f.A01(67782);
                if (!C40501pk.A03(fbUserSession2)) {
                    int i5 = C40501pk.A02(fbUserSession2) ? 1030 : 1024;
                    ((InterfaceC30127E9n) this.A01).Cfy(i5);
                    i = -1787032894;
                }
                C0DX.A0B(i, iA05);
                return;
            case 16:
                iA05 = C0DX.A05(1866732847);
                M28 m28 = (M28) this.A01;
                InterfaceC161457h9 interfaceC161457h9 = m28.A03;
                if (interfaceC161457h9 != null && (c180208df = ((C136696ax) interfaceC161457h9).A00.A0I) != null && (threadKey = c180208df.A01) != null) {
                    long j = threadKey.A05;
                    long j2 = threadKey.A02;
                    Calendar calendar = Calendar.getInstance();
                    C24750yX.A0C(calendar);
                    TimeZone timeZone = calendar.getTimeZone();
                    C205519oz c205519oz = (C205519oz) AbstractC272018e.A05(67329);
                    String strValueOf = String.valueOf(j);
                    String strValueOf2 = String.valueOf(j2);
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c205519oz.A00), AbstractC165597oP.A00(223));
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("page_id", strValueOf);
                        c62112rgA0A.A7f("consumer_id", strValueOf2);
                        c62112rgA0A.A7f(AbstractC165597oP.A00(12), "biim_composer");
                        c62112rgA0A.A7f("referrer_ui_surface", "message");
                        AbstractC44811L6q.A0x(c62112rgA0A, "booking_admin_biim_appointment_tab_button_click");
                    }
                    C44827L7j c44827L7j = (C44827L7j) C273418w.A0D(m28.A00);
                    Context contextA0B = AbstractC93734aB.A0B(m28);
                    N3I n3i = new N3I(AbstractC165597oP.A00(462));
                    n3i.A02("page_id", strValueOf);
                    n3i.A02("customer_id", strValueOf2);
                    n3i.A02(AbstractC165597oP.A00(152), timeZone.getID());
                    n3i.A02(AbstractC165597oP.A00(12), "biim_composer");
                    c44827L7j.A0B(contextA0B, n3i.A00());
                }
                i = 802026588;
                C0DX.A0B(i, iA05);
                return;
            case 17:
                iA05 = C0DX.A05(1711582362);
                PlatformAskPermissionDialogFragment platformAskPermissionDialogFragment = (PlatformAskPermissionDialogFragment) this.A01;
                CallerContext callerContext = PlatformAskPermissionDialogFragment.A08;
                String str6 = platformAskPermissionDialogFragment.A07;
                String str7 = platformAskPermissionDialogFragment.A06;
                String string4 = ((BaseBundle) this.A00).getString("selected_permission");
                MXC mxc = platformAskPermissionDialogFragment.A05;
                if (mxc != null) {
                    FbUserSession fbUserSession3 = platformAskPermissionDialogFragment.A00;
                    if (fbUserSession3 != null) {
                        mxc.A00(fbUserSession3, new C49564Nqf(platformAskPermissionDialogFragment, string4), str6, str7, AnonymousClass001.A0t());
                    }
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                i = 2123240531;
                C0DX.A0B(i, iA05);
                return;
            case 18:
                iA05 = C0DX.A05(-1029775295);
                PlatformAskPermissionDialogFragment platformAskPermissionDialogFragment2 = (PlatformAskPermissionDialogFragment) this.A01;
                CallerContext callerContext2 = PlatformAskPermissionDialogFragment.A08;
                String str8 = platformAskPermissionDialogFragment2.A07;
                String str9 = platformAskPermissionDialogFragment2.A06;
                String string5 = ((BaseBundle) this.A00).getString("selected_permission");
                MXC mxc2 = platformAskPermissionDialogFragment2.A05;
                if (mxc2 != null) {
                    FbUserSession fbUserSession4 = platformAskPermissionDialogFragment2.A00;
                    if (fbUserSession4 != null) {
                        mxc2.A00(fbUserSession4, new C49563Nqe(platformAskPermissionDialogFragment2, string5), str8, str9, AbstractC93744aC.A0y(string5));
                    }
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                i = -1806538665;
                C0DX.A0B(i, iA05);
                return;
            case 19:
                iA05 = C0DX.A05(-1155277810);
                ((C30781Pp) AbstractC272018e.A05(67074)).A02((Context) this.A00, C18N.A0G());
                i = 1137948494;
                C0DX.A0B(i, iA05);
                return;
            case 20:
                iA05 = C0DX.A05(1022107839);
                C18O.A0M().A0B(((C2H4) this.A00).A00.A0C, AbstractC93734aB.A0D(AbstractC93734aB.A0H(((C46139Lrt) this.A01).A02.A04)));
                i = -139094012;
                C0DX.A0B(i, iA05);
                return;
            case 21:
                iA05 = C0DX.A05(-459372059);
                C18O.A0M().A0B(((C2H4) this.A00).A00.A0C, AbstractC93734aB.A0D(AbstractC93734aB.A0H(((C46139Lrt) this.A01).A02.A02)));
                i = -916083764;
                C0DX.A0B(i, iA05);
                return;
            case 22:
                iA05 = C0DX.A05(382364700);
                EventBanner eventBanner = (EventBanner) this.A01;
                C24750yX.A0F(view);
                List list = (List) this.A00;
                ThreadKey threadKey3 = eventBanner.A07;
                Context context2 = eventBanner.A00;
                C273418w.A0G(eventBanner.A05);
                FbUserSession fbUserSession5 = eventBanner.A03;
                ThreadSummary threadSummary = eventBanner.A08;
                Long lValueOf = (threadSummary == null || (threadKey2 = threadSummary.A0i) == null) ? null : Long.valueOf(threadKey2.A04);
                C24750yX.A0G(fbUserSession5, 0);
                C30185ECc.A03(fbUserSession5, lValueOf, 67, 15);
                AbstractC27860DAt.A02(context2, view, fbUserSession5, list, new C22496Ama(14, view, eventBanner, threadKey3), C29844DzP.A00);
                i = 1729336236;
                C0DX.A0B(i, iA05);
                return;
            case 23:
                iA05 = C0DX.A05(-477999757);
                AbstractC22359AkK.A0W().A0B(((XacSunsetImplementation) this.A01).A01, AbstractC93734aB.A0H(AbstractC22351AkC.A00(553)), (FbUserSession) this.A00);
                i = -897835537;
                C0DX.A0B(i, iA05);
                return;
            case 24:
                iA05 = C0DX.A05(996103086);
                C46316Lwc c46316Lwc = (C46316Lwc) this.A01;
                LSh lSh = ((NFz) c46316Lwc).A01;
                if (lSh != null && lSh.getActivity() != null) {
                    if (((C48145Mue) AbstractC165617oR.A0o(this.A00)).A03) {
                        ((C49808Nzl) C273418w.A0D(c46316Lwc.A02)).A00(NFz.A01(c46316Lwc), ((NFz) c46316Lwc).A00.A0B);
                        fragmentActivityA01 = NFz.A01(c46316Lwc);
                        i2 = 0;
                    } else {
                        fragmentActivityA01 = NFz.A01(c46316Lwc);
                        i2 = -1;
                    }
                    fragmentActivityA01.setResult(i2);
                    NFz.A01(c46316Lwc).finish();
                }
                i = 514773844;
                C0DX.A0B(i, iA05);
                return;
            case 25:
                iA05 = C0DX.A05(1393781567);
                C48043Msd.A00((C48043Msd) this.A00, (SimpleCartItem) this.A01, "edit_item_button_view");
                i = 272526191;
                C0DX.A0B(i, iA05);
                return;
            case 26:
                iA05 = C0DX.A05(-1097997640);
                C48043Msd.A00((C48043Msd) this.A00, (SimpleCartItem) this.A01, "edit_item_button_view");
                i = -1806917876;
                C0DX.A0B(i, iA05);
                return;
            case 27:
                iA05 = C0DX.A05(1233865744);
                C48043Msd.A00((C48043Msd) this.A00, (SimpleCartItem) this.A01, "remove_item_button_view");
                i = 976234013;
                C0DX.A0B(i, iA05);
                return;
            case 28:
                iA05 = C0DX.A05(1341079043);
                AbstractC1072652a.A00((Activity) this.A01);
                PaymentsCartActivity paymentsCartActivity = ((C45150LTe) this.A00).A05.A00;
                if (paymentsCartActivity.A01 == null) {
                    PaymentsCartParams paymentsCartParams = paymentsCartActivity.A02;
                    LTF ltf = new LTF();
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putParcelable("payments_cart_params", paymentsCartParams);
                    ltf.setArguments(bundleA0G);
                    paymentsCartActivity.A01 = ltf;
                }
                C0A7 c0a7A0F = AbstractC22357AkI.A0F(paymentsCartActivity);
                c0a7A0F.A0O(paymentsCartActivity.A01, R.id._name_removed__res_0x7f0b08f6);
                c0a7A0F.A0X(null);
                c0a7A0F.A06();
                i = -816158457;
                C0DX.A0B(i, iA05);
                return;
            case 29:
                iA05 = C0DX.A05(163466861);
                LTD ltd = (LTD) this.A00;
                InterfaceC50533OXg interfaceC50533OXg = ltd.A05;
                FbUserSession fbUserSession6 = ltd.A01;
                AnonymousClass066.A00(fbUserSession6);
                ConfirmationData confirmationData = ltd.A03;
                ConfirmationCommonParamsCore confirmationCommonParamsCore = ((ConfirmationCommonParams) this.A01).A02;
                PaymentItemType paymentItemType = confirmationCommonParamsCore.A06;
                String str10 = confirmationCommonParamsCore.A08;
                String str11 = confirmationCommonParamsCore.A07;
                C49710Nuu c49710Nuu = new C49710Nuu();
                c49710Nuu.A00 = paymentItemType;
                c49710Nuu.A01 = str10;
                c49710Nuu.A02 = "";
                c49710Nuu.A03 = str11;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC50533OXg.Buq(fbUserSession6, confirmationData, c49710Nuu);
                i = -377476546;
                C0DX.A0B(i, iA05);
                return;
            case 30:
                iA05 = C0DX.A05(1546227659);
                NxT nxT = ((O50) this.A00).A06;
                NxS nxS = (NxS) nxT.A03.get();
                InterfaceC50841OfB interfaceC50841OfB = nxT.A06;
                P2pPaymentConfig p2pPaymentConfig = (P2pPaymentConfig) this.A01;
                P2pPaymentData p2pPaymentData = nxT.A08;
                if (C18N.A1X(AbstractC36439HSu.A0X(nxS.A07), 36312651414115722L)) {
                    C28301Dr c28301DrA0N = AbstractC93734aB.A0N(C1Dq.A00(nxS.A06.get()), new LAW(nxS, 9), "BROADCAST_PAYMENT_STATUS_CHANGE");
                    nxS.A00 = c28301DrA0N;
                    c28301DrA0N.Cm1();
                    Context context3 = nxS.A05;
                    String lowerCase = "PAYMENT_RECEIPT_VIEW".toLowerCase();
                    String str12 = p2pPaymentConfig.A0L;
                    String str13 = p2pPaymentConfig.A0N;
                    boolean zA0Q = C24750yX.A0Q(0, context3, lowerCase);
                    C24750yX.A0G(str12, 2);
                    C51X c51x = (C51X) C272118f.A01(68224);
                    HXU.A00(context3);
                    C49946O5f c49946O5fA0M = AbstractC165627oS.A0M();
                    HashMap mapA0w = AnonymousClass001.A0w();
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    HashMap mapA0w3 = AnonymousClass001.A0w();
                    BitSet bitSetA1D = AbstractC93734aB.A1D(4);
                    mapA0w.put("entry_point", lowerCase);
                    bitSetA1D.set(0);
                    mapA0w.put("payment_request_id", str12);
                    bitSetA1D.set(2);
                    mapA0w.put("session_id", str13);
                    bitSetA1D.set(3);
                    mapA0w.put("offline_threading_id", String.valueOf(c51x.A02()));
                    bitSetA1D.set(zA0Q ? 1 : 0);
                    if (bitSetA1D.nextClearBit(0) < 4) {
                        throw AnonymousClass001.A0P("Missing Required Props");
                    }
                    HashMap mapA01 = C3K5.A01(mapA0w);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    HashMap mapA0w4 = AnonymousClass001.A0w();
                    mapA0w4.putAll(mapA0w3);
                    L7Y.A02(context3, c49946O5fA0M, "com.bloks.www.p2p.payments.payment_receipt.pay_request.confirm_view.screen_controller", arrayListA0t, mapA0w4, mapA0w2, mapA01);
                } else {
                    Context context4 = nxS.A05;
                    C34820Gfu c34820Gfu = new C34820Gfu(context4, context4.getString(2132030144));
                    nxS.A01 = c34820Gfu;
                    c34820Gfu.ABM();
                    nxS.A02 = interfaceC50841OfB;
                    nxS.A0A.A02(MFC.A07, p2pPaymentConfig, p2pPaymentData);
                    FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context4);
                    C6UO c6uo = nxS.A0B;
                    MZp mZpA00 = NEc.A00(nxS.A03, "action_click");
                    mZpA00.A02(ML3.PAY);
                    c6uo.A06(mZpA00);
                    MY2 my2 = nxS.A09;
                    ImmutableList immutableList = my2.A05;
                    if (immutableList.isEmpty()) {
                        listenableFutureA08 = AbstractC76803hP.A0E(true);
                    } else {
                        listenableFutureA08 = ((N3y) C18N.A0p(immutableList)).A08();
                        for (int i6 = 1; i6 < immutableList.size(); i6++) {
                            listenableFutureA08 = ECI.A0n(my2.A02, new O4S(immutableList.get(i6), my2, 1), listenableFutureA08);
                        }
                    }
                    O4S o4s = new O4S(fbUserSessionA0N, nxS, 2);
                    ExecutorService executorService = nxS.A0H;
                    C1E6.A0E(nxS.A0F, C2AA.A00(o4s, listenableFutureA08, executorService), executorService);
                }
                i = 1696427670;
                C0DX.A0B(i, iA05);
                return;
            case 31:
                iA05 = C0DX.A05(-57639303);
                O50 o50 = (O50) this.A00;
                NxT nxT2 = o50.A06;
                NxS nxS2 = (NxS) nxT2.A03.get();
                FbUserSession fbUserSession7 = o50.A02;
                P2pPaymentConfig p2pPaymentConfig2 = (P2pPaymentConfig) this.A01;
                P2pPaymentData p2pPaymentData2 = nxT2.A08;
                nxS2.A0A.A02(MFC.A02, p2pPaymentConfig2, p2pPaymentData2);
                C6UO c6uo2 = nxS2.A0B;
                MZp mZpA002 = NEc.A00(nxS2.A03, "action_click");
                mZpA002.A02(ML3.DECLINE_REQUEST);
                c6uo2.A06(mZpA002);
                MZp mZpA003 = NEc.A00(nxS2.A03, "init");
                mZpA003.A01(MLA.A0B);
                c6uo2.A06(mZpA003);
                NjN njN = nxS2.A0C;
                Context context5 = nxS2.A05;
                String str14 = p2pPaymentConfig2.A0L;
                String string6 = context5.getString(2132021481);
                Bundle bundleA0G2 = C18N.A0G();
                DeclinePaymentRequestParams declinePaymentRequestParams = new DeclinePaymentRequestParams();
                declinePaymentRequestParams.A00 = str14;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                bundleA0G2.putParcelable("DeclinePaymentRequestParams", declinePaymentRequestParams);
                C1E6.A0E(new O54(6, p2pPaymentConfig2, p2pPaymentData2, fbUserSession7, nxS2), AbstractC44810L6p.A0E(C1EO.A01(bundleA0G2, fbUserSession7, AbstractC93744aC.A0C(njN), njN.A09, C18M.A00(395), 0, -1141476053).A05(new C34820Gfu(context5, string6))), nxS2.A0H);
                i = -1958689692;
                C0DX.A0B(i, iA05);
                return;
            case 32:
                iA05 = C0DX.A05(-851687687);
                CardFormParams cardFormParams = (CardFormParams) this.A01;
                DeleteFbPaymentCardDialogFragment deleteFbPaymentCardDialogFragmentA06 = DeleteFbPaymentCardDialogFragment.A06(cardFormParams, cardFormParams.AeC().fbPaymentCard, 2132019802, 2132019803);
                AbstractC48678NGv abstractC48678NGv = ((NwF) this.A00).A00;
                deleteFbPaymentCardDialogFragmentA06.A01 = abstractC48678NGv;
                abstractC48678NGv.A06(deleteFbPaymentCardDialogFragmentA06);
                i = 1136471787;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                iA05 = C0DX.A05(170058545);
                ((Fragment) this.A01).requireActivity().onBackPressed();
                i = -1065456265;
                C0DX.A0B(i, iA05);
                return;
            case 34:
                Object obj = this.A00;
                String[] strArr = (String[]) this.A01;
                C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(view.getContext());
                c37893HzjA0T.A03(2132033107);
                NQZ nqz = new NQZ(strArr, obj, 9);
                JXT jxt = ((C41804Jnv) c37893HzjA0T).A01;
                jxt.A0L = strArr;
                jxt.A04 = nqz;
                c37893HzjA0T.A01();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                iA05 = C0DX.A05(-1751065603);
                Nxd nxd = (Nxd) this.A00;
                NMB nmb = (NMB) nxd.A03.get();
                ShippingCommonParams shippingCommonParams = nxd.A05;
                nmb.A02(null, PaymentsFlowStep.A0h, shippingCommonParams.paymentsLoggingSessionData, shippingCommonParams.paymentItemType);
                Preconditions.checkNotNull(nxd.A07);
                Context context6 = view.getContext();
                DialogInterface.OnClickListener onClickListener = nxd.A01;
                DialogInterface.OnClickListener onClickListener2 = nxd.A00;
                C37893Hzj c37893HzjA0T2 = AbstractC44810L6p.A0T(context6);
                c37893HzjA0T2.A03(2132034725);
                c37893HzjA0T2.A02(2132034724);
                c37893HzjA0T2.A05(onClickListener, 2132034718);
                c37893HzjA0T2.A04(onClickListener2, 2132034721);
                c37893HzjA0T2.A01();
                i = 1523676792;
                C0DX.A0B(i, iA05);
                return;
            case 36:
                iA05 = C0DX.A05(1214694684);
                ((Fragment) this.A01).requireActivity().onBackPressed();
                i = 954128341;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                iA05 = C0DX.A05(-867489279);
                ((M2J) this.A00).A00.A03(AbstractC93734aB.A0C().setData((Uri) this.A01));
                i = 1213438882;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                iA05 = C0DX.A05(1411975203);
                C48201Mvq c48201Mvq = (C48201Mvq) this.A01;
                ((NjB) AbstractC165617oR.A0o(c48201Mvq.A04)).A01();
                ((NP2) this.A00).A0B(EnumC46668MKu.A0z, c48201Mvq.A02, c48201Mvq.A03);
                C47979MrU c47979MrU = c48201Mvq.A00;
                if (c47979MrU != null && (quicksilverWebviewService = c47979MrU.A00.A0M) != null) {
                    quicksilverWebviewService.CsM(c47979MrU.A01, AnonymousClass001.A15());
                }
                C273418w.A0G(c48201Mvq.A05);
                C41880Jr0.A01(c48201Mvq.A09, new C49781Nyk(c48201Mvq, 1));
                C48291Myi c48291Myi = c48201Mvq.A01;
                if (c48291Myi != null) {
                    c48291Myi.A00();
                }
                i = -1026656162;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                iA05 = C0DX.A05(-125065503);
                NP2 np2 = (NP2) this.A00;
                EnumC46668MKu enumC46668MKu = EnumC46668MKu.A10;
                C48201Mvq c48201Mvq2 = (C48201Mvq) this.A01;
                np2.A0B(enumC46668MKu, c48201Mvq2.A02, c48201Mvq2.A03);
                C47979MrU c47979MrU2 = c48201Mvq2.A00;
                if (c47979MrU2 != null && (quicksilverWebviewService2 = c47979MrU2.A00.A0M) != null) {
                    quicksilverWebviewService2.Cmi(c47979MrU2.A01, "User cancelled", "USER_INPUT");
                }
                C273418w.A0G(c48201Mvq2.A05);
                C41880Jr0.A01(c48201Mvq2.A09, new C49781Nyk(c48201Mvq2, 2));
                C48291Myi c48291Myi2 = c48201Mvq2.A01;
                if (c48291Myi2 != null) {
                    c48291Myi2.A00();
                }
                i = 79821203;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                iA05 = C0DX.A05(342408672);
                C48738NPt c48738NPt = (C48738NPt) this.A01;
                FbUserSession fbUserSession8 = (FbUserSession) this.A00;
                Timer timer = c48738NPt.A0L;
                if (timer != null) {
                    timer.cancel();
                }
                Timer timer2 = c48738NPt.A0M;
                if (timer2 != null) {
                    timer2.cancel();
                }
                C48738NPt.A05(fbUserSession8, c48738NPt);
                C48738NPt.A07(c48738NPt);
                C48738NPt.A04(fbUserSession8, c48738NPt);
                C48738NPt.A06(fbUserSession8, c48738NPt, 0);
                i = 1537879321;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                iA05 = C0DX.A05(1636578345);
                C48738NPt c48738NPt2 = (C48738NPt) this.A01;
                Timer timer3 = c48738NPt2.A0L;
                if (timer3 != null) {
                    timer3.cancel();
                }
                C48738NPt.A05((FbUserSession) this.A00, c48738NPt2);
                C48738NPt.A07(c48738NPt2);
                C48738NPt.A08(c48738NPt2);
                C48287Mye c48287Mye = c48738NPt2.A07;
                if (c48287Mye != null) {
                    c48287Mye.A00();
                }
                i = -1046879235;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                QuicksilverSandboxConsentBottomSheetActivity quicksilverSandboxConsentBottomSheetActivity = (QuicksilverSandboxConsentBottomSheetActivity) this.A00;
                Object obj2 = this.A01;
                if (quicksilverSandboxConsentBottomSheetActivity.A08 == null || quicksilverSandboxConsentBottomSheetActivity.A04 == null || quicksilverSandboxConsentBottomSheetActivity.A0I == null) {
                    return;
                }
                Handler handler = quicksilverSandboxConsentBottomSheetActivity.A00;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                C48223MwL c48223MwL = (C48223MwL) AbstractC272018e.A05(82939);
                FbUserSession fbUserSession9 = quicksilverSandboxConsentBottomSheetActivity.A02;
                AnonymousClass066.A00(fbUserSession9);
                c48223MwL.A00(quicksilverSandboxConsentBottomSheetActivity, fbUserSession9, quicksilverSandboxConsentBottomSheetActivity.A08, String.valueOf(quicksilverSandboxConsentBottomSheetActivity.A04).toLowerCase(Locale.ROOT), new C28927Dj2(obj2, quicksilverSandboxConsentBottomSheetActivity, 1), AbstractC27657CzS.A00(quicksilverSandboxConsentBottomSheetActivity.A0I));
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                iA05 = C0DX.A05(1356234922);
                NFY nfy = (NFY) this.A01;
                Object obj3 = this.A00;
                if (nfy.A0F != null && nfy.A07 != null && nfy.A0P != null) {
                    C48223MwL c48223MwL2 = (C48223MwL) AbstractC272018e.A05(82939);
                    FbUserSession fbUserSession10 = nfy.A04;
                    if (fbUserSession10 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    Activity activity = nfy.A00;
                    String str15 = nfy.A0F;
                    if (str15 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String strA04 = C24750yX.A04(String.valueOf(nfy.A07));
                    String str16 = nfy.A0P;
                    if (str16 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c48223MwL2.A00(activity, fbUserSession10, str15, strA04, new E53(2, obj3, nfy), AbstractC27657CzS.A00(str16));
                }
                i = 1641775441;
                C0DX.A0B(i, iA05);
                return;
            case 44:
                iA05 = C0DX.A05(-851473771);
                QuicksilverWebviewService quicksilverWebviewService3 = (QuicksilverWebviewService) this.A01;
                N3O n3o = quicksilverWebviewService3.A0J;
                if (n3o == null) {
                    i = -2017278680;
                } else {
                    String str17 = n3o.A06;
                    if (!"UNSUPPORTED_DEVICE".equals(n3o.A00()) && str17 != null && str17.length() != 0) {
                        AbstractC10200Or.A09((Context) this.A00, new Intent(AbstractC93734aB.A0D(AbstractC44812L6r.A0C(str17))));
                    }
                    ((NP2) C273418w.A0D(quicksilverWebviewService3.A12)).A0J("webview_service_start_fail", "User clicked error view");
                    quicksilverWebviewService3.stopSelf();
                    N6M.A01("Exception when trying to close overlay error activity", QuicksilverWebviewService.A00(quicksilverWebviewService3).A03);
                    i = 854948740;
                }
                C0DX.A0B(i, iA05);
                return;
            case 45:
                iA05 = C0DX.A05(310057036);
                ((LoadingIndicatorView) this.A00).A0U();
                C49842O0u c49842O0u = (C49842O0u) ((OSE) this.A01);
                switch (c49842O0u.f2970$t) {
                    case 0:
                        LSv.A01((LSv) c49842O0u.A00);
                        break;
                    case 1:
                        C45150LTe c45150LTe = (C45150LTe) c49842O0u.A00;
                        if (c45150LTe.A09 == null) {
                            OYQ oyq = c45150LTe.A03;
                            AnonymousClass066.A00(c45150LTe.A02);
                            oyq.DBw(c45150LTe.A08);
                            c45150LTe.A0C.A0U();
                        }
                        C45150LTe.A02(c45150LTe);
                        break;
                    case 2:
                        C45190LWk c45190LWk = (C45190LWk) c49842O0u.A00;
                        ((C49746Nwi) c45190LWk.A00).DC6((PaymentMethodsPickerRunTimeData) c45190LWk.A02, (OUQ) c45190LWk.A01);
                        break;
                    case 3:
                        ((ReceiptListView) c49842O0u.A00).A02.A1Y(new C47959MrA(null, C0RG.A0Y));
                        break;
                    default:
                        C45190LWk c45190LWk2 = (C45190LWk) c49842O0u.A00;
                        ((C49747Nwj) c45190LWk2.A00).DC6((OUQ) c45190LWk2.A01, (ShippingAddressPickerRunTimeData) c45190LWk2.A02);
                        break;
                }
                i = -168832988;
                C0DX.A0B(i, iA05);
                return;
            case 46:
                iA05 = C0DX.A05(593363351);
                LLE lle = (LLE) this.A00;
                C45047LLp c45047LLp = lle.A01;
                FragmentActivity fragmentActivityRequireActivity = lle.requireActivity();
                Bundle bundleRequireArguments = lle.requireArguments();
                boolean zIsChecked = ((CompoundButton) this.A01).isChecked();
                LinkedHashMap linkedHashMapA04 = AbstractC104534v3.A04(NHS.A00(bundleRequireArguments));
                linkedHashMapA04.put("auth_factor_type", MKW.BIO);
                InterfaceC50570OZf.A01(zIsChecked ? EnumC46655MKh.TURN_OFF_USE_BIO_ID : EnumC46655MKh.TURN_ON_USE_BIO_ID, linkedHashMapA04);
                LLs lLs = c45047LLp.A06;
                NPO npo = (NPO) lLs.A01.getValue();
                if (npo != null) {
                    if (NPO.A07(npo)) {
                        String strA00 = C45047LLp.A00(c45047LLp);
                        Bundle bundle2 = c45047LLp.A00;
                        if (!NPO.A06((NPO) lLs.A02.getValue())) {
                            NPO.A04(lLs.A01, new C48885Nch(bundle2, lLs, strA00, 1));
                        }
                    } else if (NPO.A05(npo)) {
                        Throwable th = npo.A02;
                        if (th instanceof OKA) {
                            C06D.A02(th);
                            int i7 = ((OKA) th).code;
                            if (i7 == 102) {
                                if (npo.A01 != null) {
                                    String strA002 = C45047LLp.A00(c45047LLp);
                                    Object obj4 = npo.A01;
                                    C06D.A02(obj4);
                                    lLs.A02(c45047LLp.A00, strA002, ((C48643NDz) obj4).A07);
                                } else if (i7 != 1) {
                                    NPO npo2 = (NPO) c45047LLp.A01.getValue();
                                    if (NPO.A07(npo2)) {
                                        C06D.A02(npo2);
                                        Object obj5 = npo2.A01;
                                        C06D.A02(obj5);
                                        String str18 = "DELETED".equalsIgnoreCase(((MPZ) obj5).A00) ? "SETUP_PIN_TO_CREATE_BIO_HUB" : "VERIFY_PIN_TO_ENABLE_BIO_HUB";
                                        String strA003 = C45047LLp.A00(c45047LLp);
                                        Bundle bundle3 = c45047LLp.A00;
                                        mutableLiveData = lLs.A03;
                                        if (!NPO.A06((NPO) mutableLiveData.getValue())) {
                                            mutableLiveData.postValue(NPO.A01(null));
                                            int iA04 = lLs.A00.A04(15);
                                            if (iA04 != 0) {
                                                OKA oka = new OKA();
                                                oka.code = iA04;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                nd8 = NPO.A03(null, oka);
                                                mutableLiveData.postValue(nd8);
                                            } else {
                                                O1Z o1z = new O1Z(bundle3, lLs, str18, strA003, 1);
                                                MPX mpxA00 = N6W.A00(NHS.A00(bundle3), strA003);
                                                Bundle bundle4 = mpxA00.A00;
                                                AbstractC48731NOc.A03(str18, bundle4);
                                                if (bundle3 != null) {
                                                    bundle4.putParcelable("logger_data", bundle3.getParcelable("logger_data"));
                                                }
                                                AbstractC44812L6r.A1I(bundle4, "CREATE_AUTH_TICKET_BASED_FACTOR");
                                                mutableLiveData = lLs.A04;
                                                objA00 = C48371N0o.A00(o1z, mpxA00, lLs.A08.A00.A03);
                                                nd8 = new ND8(objA00);
                                                mutableLiveData.postValue(nd8);
                                            }
                                        }
                                    }
                                }
                            } else if (i7 == 11) {
                                mutableLiveData = c45047LLp.A05;
                                NQZ nqz2 = new NQZ(fragmentActivityRequireActivity, c45047LLp, 17);
                                MYx mYx = new MYx();
                                mYx.A00 = 2132018805;
                                mYx.A01 = 2132018808;
                                mYx.A04 = nqz2;
                                mYx.A02 = 2132018809;
                                mYx.A03 = 2132018806;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                objA00 = mYx;
                                nd8 = new ND8(objA00);
                                mutableLiveData.postValue(nd8);
                            } else if (i7 != 12) {
                            }
                            C0DX.A0B(i, iA05);
                            return;
                        }
                    }
                }
                C95914eP.A09().A04.Beu("fbpay_use_faceid_click", NHS.A02(lle.requireArguments()));
                i = -2063885562;
                C0DX.A0B(i, iA05);
                return;
            case 47:
                iA05 = C0DX.A05(2054666974);
                ((View.OnClickListener) this.A01).onClick(view);
                i = -895907890;
                C0DX.A0B(i, iA05);
                return;
            default:
                iA05 = C0DX.A05(-825916332);
                LLE lle2 = (LLE) this.A00;
                C45047LLp c45047LLp2 = lle2.A01;
                Bundle bundleRequireArguments2 = lle2.requireArguments();
                boolean zIsChecked2 = ((CompoundButton) this.A01).isChecked();
                LinkedHashMap linkedHashMapA042 = AbstractC104534v3.A04(NHS.A00(bundleRequireArguments2));
                linkedHashMapA042.put("auth_factor_type", MKW.PIN);
                InterfaceC50570OZf.A01(zIsChecked2 ? EnumC46655MKh.TURN_OFF_ALWAYS_ASK_FOR_PIN : EnumC46655MKh.TURN_ON_ALWAYS_ASK_FOR_PIN, linkedHashMapA042);
                LiveData liveData = c45047LLp2.A01;
                if (NPO.A07((NPO) liveData.getValue())) {
                    Object value = liveData.getValue();
                    C06D.A02(value);
                    MPZ mpz = (MPZ) ((NPO) value).A01;
                    if (mpz != null) {
                        MutableLiveData mutableLiveData2 = c45047LLp2.A04;
                        String strA004 = C45047LLp.A00(c45047LLp2);
                        Bundle bundle5 = c45047LLp2.A00;
                        C06D.A02(bundle5);
                        MPX mpxA002 = N6W.A00(NHS.A00(bundle5), strA004);
                        String str19 = mpz.A00;
                        if ("ACTIVE".equalsIgnoreCase(str19)) {
                            Bundle bundle6 = mpxA002.A00;
                            AbstractC48731NOc.A03("VERIFY_PIN_TO_DISABLE_PIN_HUB", bundle6);
                            if (!TextUtils.isEmpty("DISABLE_PIN")) {
                                mpxA002.A00.putString("AUTH_EXTENSION_ID", "DISABLE_PIN");
                            }
                            AbstractC44812L6r.A1I(bundle6, "DISABLE_FBPAY_PIN");
                        } else {
                            if ("DELETED".equalsIgnoreCase(str19)) {
                                bundle = mpxA002.A00;
                                AbstractC44812L6r.A1I(bundle, "ENABLE_FBPAY_PIN");
                                str2 = "CREATE_PIN_FROM_HUB";
                            } else if ("DISABLED".equalsIgnoreCase(str19)) {
                                if (!TextUtils.isEmpty("ENABLE_PIN")) {
                                    mpxA002.A00.putString("AUTH_EXTENSION_ID", "ENABLE_PIN");
                                }
                                bundle = mpxA002.A00;
                                AbstractC44812L6r.A1I(bundle, "ENABLE_FBPAY_PIN");
                                str2 = "VERIFY_PIN_TO_ENABLE_PIN_HUB";
                            } else if ("LOCKED".equalsIgnoreCase(str19)) {
                                if (!TextUtils.isEmpty("ENABLE_PIN")) {
                                    mpxA002.A00.putString("AUTH_EXTENSION_ID", "ENABLE_PIN");
                                }
                                bundle = mpxA002.A00;
                                AbstractC44812L6r.A1I(bundle, "RESET_FBPAY_PIN");
                                str2 = "LOCKED_PIN_RECOVER_WITH_PASSWORD_HUB";
                            }
                            AbstractC48731NOc.A03(str2, bundle);
                        }
                        ND8.A00(mutableLiveData2, mpxA002);
                    }
                }
                C95914eP.A09().A04.Beu("fbpay_always_ask_for_pin_click", NHS.A02(lle2.requireArguments()));
                i = 1638021574;
                C0DX.A0B(i, iA05);
                return;
        }
    }

    public ViewOnClickListenerC48816NbT(Object obj, Object obj2, int i) {
        this.f2835$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }
}
