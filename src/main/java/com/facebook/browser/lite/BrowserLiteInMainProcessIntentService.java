package com.facebook.browser.lite;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.CookieSyncManager;
import android.webkit.WebStorage;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.lang.ref.WeakReference;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.regex.Pattern;
import org.chromium.support_lib_boundary.WebStorageBoundaryInterface;
import p000X.AbstractC07770Ce;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165637oT;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC47081Mbz;
import p000X.AbstractC47468Mid;
import p000X.AbstractC48728NNx;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0T4;
import p000X.C18960nH;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C48210Mvz;
import p000X.C48710NLy;
import p000X.C49079NgA;
import p000X.C49101NgX;
import p000X.ECE;
import p000X.InterfaceC50561OYr;
import p000X.InterfaceC50584Ob0;
import p000X.LBA;
import p000X.LLK;
import p000X.LVK;
import p000X.MTQ;
import p000X.N6n;
import p000X.N7R;
import p000X.NBY;
import p000X.NC9;
import p000X.NCX;
import p000X.O7H;
import p000X.O7I;
import p000X.OEW;
import p000X.OZ4;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class BrowserLiteInMainProcessIntentService extends C0T4 {
    public BrowserLiteInMainProcessIntentService(int i) {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void A01(Intent intent) {
        InterfaceC50561OYr interfaceC50561OYr;
        Runnable o7i;
        String stringExtra;
        final LVK lvkBKL;
        C49079NgA c49079NgA;
        C49079NgA c49079NgA2;
        if (intent != null) {
            String stringExtra2 = intent.getStringExtra("EXTRA_ACTION");
            if (TextUtils.isEmpty(stringExtra2)) {
                return;
            }
            NBY.A00 = intent.getBooleanExtra("BrowserLiteIntent.EXTRA_LOGCAT", false);
            C48710NLy c48710NLy = NBY.A01;
            c48710NLy.A05("Service got action request: %s", stringExtra2);
            switch (stringExtra2.hashCode()) {
                case -1896793051:
                    if (stringExtra2.equals("ACTION_CLEAR_DATA")) {
                        boolean booleanExtra = intent.getBooleanExtra("EXTRA_ASYNC_DELETE", false);
                        try {
                            CookieSyncManager.createInstance(this);
                            C49101NgX c49101NgXA00 = C49101NgX.A00();
                            try {
                                c49101NgXA00.CoF();
                            } catch (Exception e) {
                                C18960nH.A0H("WebKitWrapperUtil", "Failed to clear cookies", e);
                            }
                            try {
                                c49101NgXA00.flush();
                            } catch (Exception e2) {
                                C18960nH.A0H("WebKitWrapperUtil", "Failed to flush cookies", e2);
                            }
                            if (!booleanExtra) {
                                if (AbstractC165637oT.A1V()) {
                                    AbstractC47081Mbz.A00(this);
                                    return;
                                } else {
                                    N7R.A00(new Runnable() { // from class: X.O7U
                                        public static final String __redex_internal_original_name = "WebKitWrapperAppImpl$$ExternalSyntheticLambda1";

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            AbstractC47081Mbz.A00(this);
                                        }
                                    });
                                    return;
                                }
                            }
                            WebStorage webStorage = WebStorage.getInstance();
                            if (webStorage != null) {
                                Runnable runnable = new Runnable() { // from class: X.O6l
                                    public static final String __redex_internal_original_name = "WebKitWrapperAppImpl$$ExternalSyntheticLambda0";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                    }
                                };
                                LBA lba = new LBA(1);
                                if (!NC9.A0Q.A01()) {
                                    throw AnonymousClass001.A0q(AnonymousClass000.A00(53));
                                }
                                ((WebStorageBoundaryInterface) N6n.A00(WebStorageBoundaryInterface.class, AbstractC47468Mid.A00.A00.convertWebStorage(webStorage))).deleteBrowsingData(lba, runnable);
                                return;
                            }
                            return;
                        } catch (Exception e3) {
                            C18960nH.A0H("WebKitWrapperUtil", "Failed to clear cookies and cache", e3);
                            return;
                        }
                    }
                    break;
                case 270752123:
                    if (stringExtra2.equals("ACTION_EXTRACT_HTML_RESOURCE")) {
                        return;
                    }
                    break;
                case 1206811370:
                    if (stringExtra2.equals("ACTION_INJECT_COOKIES")) {
                        AbstractMap abstractMap = (AbstractMap) intent.getSerializableExtra(ECE.A00(101));
                        if (abstractMap != null) {
                            boolean booleanExtra2 = intent.getBooleanExtra("EXTRA_FLUSH_COOKIES", true);
                            c48710NLy.A05("Inject cookies for %d urls, flush %s", Integer.valueOf(abstractMap.size()), Boolean.valueOf(booleanExtra2));
                            AbstractC48728NNx.A03(this, abstractMap, booleanExtra2);
                            return;
                        }
                        return;
                    }
                    break;
            }
            NCX ncxA00 = NCX.A00();
            synchronized (ncxA00) {
                LinkedList linkedList = ncxA00.A00;
                if (linkedList.size() > 0 && (interfaceC50561OYr = (InterfaceC50561OYr) ((WeakReference) linkedList.get(0)).get()) != null) {
                    final LLK llk = (LLK) interfaceC50561OYr;
                    String stringExtra3 = intent.getStringExtra("EXTRA_ACTION");
                    if (stringExtra3 != null) {
                        Iterator it = llk.A0o.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                switch (stringExtra3.hashCode()) {
                                    case -2116976163:
                                        if (stringExtra3.equals("BrowserLiteIntent.EXTRA_IAB_CLICKID_RECEIVED")) {
                                            String stringExtra4 = intent.getStringExtra("BrowserLiteIntent.EXTRA_IAB_CLICKID");
                                            Intent intent2 = llk.A08;
                                            if (intent2 != null) {
                                                intent2.putExtra("BrowserLiteIntent.EXTRA_IAB_CLICKID", stringExtra4);
                                                llk.A08.putExtra("BrowserLiteIntent.EXTRA_IAB_CLICKID_STATUS", "YES");
                                                llk.A08.putExtra("BrowserLiteIntent.EXTRA_SHOULD_ATTACH_CLICKID", intent.getBooleanExtra("BrowserLiteIntent.EXTRA_SHOULD_ATTACH_CLICKID", false));
                                                break;
                                            }
                                        }
                                        break;
                                    case -2074076840:
                                        if (!stringExtra3.equals("ACTION_CLOSE_BROWSER")) {
                                            break;
                                        }
                                        o7i = new O7I(llk);
                                        N7R.A00(o7i);
                                        break;
                                    case -460868349:
                                        if (stringExtra3.equals("NOTIFY_ON_BROWSER_TAB_MENU_CLOSE")) {
                                            intent.getIntExtra("EXTRA_BROWSER_TAB_MENU_TAB_COUNT", 0);
                                            if (!intent.getBooleanExtra("EXTRA_BROWSER_TAB_MENU_CLOSE_ON_BACK", false)) {
                                                OZ4 oz4 = llk.A0X;
                                                if (oz4 != null) {
                                                    oz4.Clt();
                                                    break;
                                                }
                                            }
                                            o7i = new O7I(llk);
                                            N7R.A00(o7i);
                                            break;
                                        }
                                        break;
                                    case 355478542:
                                        if (stringExtra3.equals("ACTION_TOGGLE_WEB_PAGE_TRANSLATION") && (stringExtra = intent.getStringExtra("session_id")) != null) {
                                            AbstractC44812L6r.A1O(llk);
                                            if (stringExtra.equals(LLK.A0A(llk)) && (lvkBKL = llk.BKL()) != null) {
                                                try {
                                                    if (llk.A0z) {
                                                        llk.A0z = false;
                                                        MTQ mtq = llk.A0Z;
                                                        if (mtq != null) {
                                                            mtq.A03 = false;
                                                        }
                                                        N7R.A00(new Runnable() { // from class: X.O7E
                                                            public static final String __redex_internal_original_name = "BrowserLiteFragment$$ExternalSyntheticLambda22";

                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                lvkBKL.A08();
                                                            }
                                                        });
                                                    } else {
                                                        llk.A0P();
                                                        Intent intent3 = llk.A08;
                                                        String languageTag = Locale.getDefault().toLanguageTag();
                                                        if (intent3 != null && intent3.getStringExtra("BrowserLiteIntent.EXTRA_APP_LOCALE_LANGUAGE") != null) {
                                                            languageTag = intent3.getStringExtra("BrowserLiteIntent.EXTRA_APP_LOCALE_LANGUAGE");
                                                        }
                                                        llk.A0z = true;
                                                        MTQ mtq2 = llk.A0Z;
                                                        if (mtq2 == null) {
                                                            FbUserSession fbUserSessionA0K = C18P.A0K();
                                                            C273418w c273418wA0L = AbstractC165607oQ.A0L();
                                                            Context context = llk.A07;
                                                            if (llk.getIntent() == null || llk.getIntent().getExtras() == null) {
                                                                new Bundle();
                                                            } else {
                                                                llk.getIntent().getExtras();
                                                            }
                                                            C24750yX.A0G(context, 0);
                                                            C24750yX.A0G(fbUserSessionA0K, 0);
                                                            QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(c273418wA0L);
                                                            mtq2 = new MTQ();
                                                            mtq2.A02 = fbUserSessionA0K;
                                                            mtq2.A00 = context;
                                                            mtq2.A01 = quickPerformanceLoggerA0C;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            llk.A0Z = mtq2;
                                                        } else {
                                                            mtq2.A03 = true;
                                                        }
                                                        if (languageTag != null && mtq2.A03) {
                                                            AbstractC44812L6r.A1O(llk);
                                                            throw AnonymousClass001.A0R("injectBrowserTranslationScript");
                                                        }
                                                    }
                                                    C48210Mvz c48210Mvz = llk.A0L;
                                                    if (c48210Mvz != null && (c49079NgA2 = c48210Mvz.A09) != null) {
                                                        c49079NgA2.A02 = llk.A0z;
                                                        break;
                                                    }
                                                } catch (Exception e4) {
                                                    C18960nH.A0H(llk.A0j, "handleToggleWebPageTranslation: error toggling translation", e4);
                                                    llk.A0z = false;
                                                    C48210Mvz c48210Mvz2 = llk.A0L;
                                                    if (c48210Mvz2 != null && (c49079NgA = c48210Mvz2.A09) != null) {
                                                        c49079NgA.A02 = false;
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        break;
                                    case 1305823940:
                                        if (stringExtra3.equals("ACTION_IAB_AUTOFILL_OPTOUT_FETCHED")) {
                                            String stringExtra5 = intent.getStringExtra("BrowserLiteIntent.EXTRA_AUTOFILL_OPTOUT_INFO_BUNDLE_DOMAIN_KEY");
                                            Intent intent4 = llk.A08;
                                            if (intent4 != null) {
                                                intent4.putExtra("BrowserLiteIntent.EXTRA_AUTOFILL_OPTOUT_INFO_BUNDLE_DOMAIN_KEY", stringExtra5);
                                                llk.A08.putExtra("BrowserLiteIntent.EXTRA_AUTOFILL_OPTOUT_INFO_BUNDLE_IS_OPTOUT_KEY", intent.getBooleanExtra("BrowserLiteIntent.EXTRA_AUTOFILL_OPTOUT_INFO_BUNDLE_IS_OPTOUT_KEY", true));
                                                break;
                                            }
                                        }
                                        break;
                                    case 1505276866:
                                        if (stringExtra3.equals("ACTION_REFRESH_TOP_WEBVIEW")) {
                                            o7i = new O7H(llk);
                                            N7R.A00(o7i);
                                            break;
                                        }
                                        break;
                                    case 1544542948:
                                        if (stringExtra3.equals("ACTION_CREATE_SITE_INTEGRITY_REPORT")) {
                                            o7i = new Runnable() { // from class: X.O7G
                                                public static final String __redex_internal_original_name = "BrowserLiteFragment$$ExternalSyntheticLambda9";

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    LLK llk2 = llk;
                                                    MW3 mw3 = llk2.A0M;
                                                    if (mw3 != null) {
                                                        View view = llk2.A0D;
                                                        AnonymousClass066.A00(view);
                                                        C24750yX.A0G(view, 0);
                                                        mw3.A01.B3D().onClick(view);
                                                    }
                                                }
                                            };
                                            N7R.A00(o7i);
                                            break;
                                        }
                                        break;
                                    case 1776594544:
                                        if (stringExtra3.equals("ACTION_COMPLETE_WEB_SHARE_DIALOG")) {
                                            String stringExtra6 = intent.getStringExtra("BrowserLiteIntent.EXTRA_WEB_SHARE_COMPLETION_MESSAGE");
                                            String stringExtra7 = intent.getStringExtra("BrowserLiteIntent.EXTRA_REFERER");
                                            LVK lvkBKL2 = llk.BKL();
                                            if (lvkBKL2 != null && stringExtra7 != null && stringExtra6 != null) {
                                                Pattern pattern = AbstractC48728NNx.A01;
                                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                                for (int i = 0; i < stringExtra6.length(); i++) {
                                                    char cCharAt = stringExtra6.charAt(i);
                                                    if (Character.isLetterOrDigit(cCharAt)) {
                                                        sbA0k.append(cCharAt);
                                                    } else {
                                                        sbA0k.append(StringFormatUtil.formatStrLocaleSafe(cCharAt <= '\u00ff' ? "\\x%02X" : "\\u%04X", Integer.valueOf(cCharAt)));
                                                    }
                                                }
                                                lvkBKL2.A0B(new OEW(llk, lvkBKL2, stringExtra7, AbstractC10760Rg.A0k("  (function dispatchEvent(eventName, data){    var event = document.createEvent('Event');    event.initEvent(eventName,true,true);    event.data = data;    document.dispatchEvent(event);  })('message', '", sbA0k.toString(), "');")));
                                                break;
                                            }
                                        }
                                        break;
                                }
                            } else if (((InterfaceC50584Ob0) it.next()).onHandleNewIntentInBackground(stringExtra3, intent)) {
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // p000X.C0T3
    public void A05(Intent intent) {
        A01(intent);
    }

    @Override // p000X.C0T3, android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, 1294123826);
        int iA04 = C0DX.A04(695558224);
        super.onCreate();
        C0DX.A0A(1616241197, iA04);
        AbstractC07770Ce.A02(-121299002, iA00);
    }

    @Override // p000X.C0T3, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int iA01 = AbstractC07770Ce.A01(this, 271823284);
        int iA04 = C0DX.A04(1991039513);
        super.onStartCommand(intent, i, i2);
        if (intent != null && AbstractC44811L6q.A1Z("EXTRA_START_AS_SERVICE", intent)) {
            A01(intent);
        }
        C0DX.A0A(625382614, iA04);
        AbstractC07770Ce.A03(1604662829, iA01);
        return 3;
    }

    public BrowserLiteInMainProcessIntentService() {
    }
}
