package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.auth.credentials.SessionCookie;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.browser.lite.BrowserLiteActivity;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.location.platform.api.Location;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.games.interfaces.GamesStartConfig;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Ffu */
/* loaded from: classes7.dex */
public abstract class AbstractC32952Ffu {
    public String A02() {
        return this instanceof AbstractC32153Ezw ? ((AbstractC32153Ezw) this) instanceof F0V ? AnonymousClass000.A00(47) : AnonymousClass000.A00(71) : this instanceof C32156Ezz ? "business_extensions" : this instanceof C32155Ezy ? "m.me" : "deeplinking";
    }

    /* JADX WARN: Removed duplicated region for block: B:248:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x048c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A03(Context context, Uri uri, FbUserSession fbUserSession, CallToActionContextParams callToActionContextParams, CallToAction callToAction) throws NumberFormatException {
        String string;
        double d;
        Uri uriA04;
        String str;
        Message message;
        Integer num;
        C118265hN c118265hNBG0;
        Integer num2;
        Bundle bundle;
        String string2;
        Bundle bundle2;
        String string3;
        ArrayList<String> stringArrayList;
        if (this instanceof F0W) {
            C24750yX.A0G(context, 0);
            C18O.A1M(callToActionContextParams, 2, fbUserSession);
            if (C18N.A1X(C273418w.A09(((F0W) this).A00), 36317474656432712L)) {
                return true;
            }
            String strA00 = AbstractC47194Me2.A00(C0RG.A0S);
            ThreadKey threadKey = callToActionContextParams.A06;
            EnumC32459FLb enumC32459FLb = EnumC32459FLb.A0A;
            EnumC32459FLb enumC32459FLb2 = callToActionContextParams.A03;
            if (enumC32459FLb == enumC32459FLb2) {
                num = C0RG.A1G;
            } else {
                message = callToActionContextParams.A05;
                if (message != null && threadKey != null) {
                    InterfaceC22304AjR interfaceC22304AjR = message.A09;
                    if (interfaceC22304AjR != null && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null) {
                        ImmutableList immutableListBGY = c118265hNBG0.BGY();
                        if (immutableListBGY == null) {
                            num2 = C0RG.A04;
                            strA00 = AbstractC47194Me2.A00(num2);
                        } else {
                            if (!immutableListBGY.isEmpty() && C6GL.A0S == immutableListBGY.get(0)) {
                                num2 = C0RG.A0Y;
                            } else if (!immutableListBGY.isEmpty() && C6GL.A0T == immutableListBGY.get(0)) {
                                num2 = C0RG.A0j;
                            }
                            strA00 = AbstractC47194Me2.A00(num2);
                        }
                    }
                    HashMap mapA0w = AnonymousClass001.A0w();
                    bundle = callToActionContextParams.A00;
                    if (bundle != null) {
                    }
                    if (message != null) {
                    }
                    Bundle bundle3 = callToActionContextParams.A00;
                    string2 = null;
                    if (bundle3 == null) {
                    }
                    ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) mapA0w);
                    bundle2 = callToActionContextParams.A00;
                    if (bundle2 != null) {
                        string2 = bundle2.getString("games_tab_inbox_unit_logging_data");
                    }
                    return ((C84753wp) C28231Dh.A01(context, 101015)).A00(context, uri, new GamesStartConfig(null, threadKey, immutableListCopyOf, immutableMapCopyOf, null, null, null, null, null, null, null, null, null, null, strA00, string2, str, null, null, null, null, true, false));
                }
                if (EnumC32459FLb.A0P == enumC32459FLb2) {
                    num = C0RG.A0A;
                } else {
                    if (enumC32459FLb2 != EnumC32459FLb.A07) {
                        Bundle bundle4 = callToActionContextParams.A00;
                        if (bundle4 != null && bundle4.getBoolean("instant_game_bot_welcome_page")) {
                            num = C0RG.A03;
                        }
                        message = null;
                        HashMap mapA0w2 = AnonymousClass001.A0w();
                        bundle = callToActionContextParams.A00;
                        if (bundle != null) {
                            String string4 = bundle.getString("cta_text");
                            if (string4 != null) {
                                mapA0w2.put("cta_text", string4);
                            }
                            strA00 = ECI.A10(bundle.getString("games_entry_point"), strA00);
                        }
                        String str2 = message != null ? message.A1f : null;
                        Bundle bundle32 = callToActionContextParams.A00;
                        string2 = null;
                        ImmutableList immutableListCopyOf = (bundle32 == null || (stringArrayList = bundle32.getStringArrayList("instant_games_permission_list")) == null) ? null : ImmutableList.copyOf((Collection) stringArrayList);
                        ImmutableMap immutableMapCopyOf2 = ImmutableMap.copyOf((Map) mapA0w2);
                        bundle2 = callToActionContextParams.A00;
                        if (bundle2 != null && (string3 = bundle2.getString("games_tab_inbox_unit_logging_data")) != null && string3.length() != 0) {
                            string2 = bundle2.getString("games_tab_inbox_unit_logging_data");
                        }
                        return ((C84753wp) C28231Dh.A01(context, 101015)).A00(context, uri, new GamesStartConfig(null, threadKey, immutableListCopyOf, immutableMapCopyOf2, null, null, null, null, null, null, null, null, null, null, strA00, string2, str2, null, null, null, null, true, false));
                    }
                    num = C0RG.A02;
                }
            }
            strA00 = AbstractC47194Me2.A00(num);
            message = null;
            HashMap mapA0w22 = AnonymousClass001.A0w();
            bundle = callToActionContextParams.A00;
            if (bundle != null) {
            }
            if (message != null) {
            }
            Bundle bundle322 = callToActionContextParams.A00;
            string2 = null;
            if (bundle322 == null) {
            }
            ImmutableMap immutableMapCopyOf22 = ImmutableMap.copyOf((Map) mapA0w22);
            bundle2 = callToActionContextParams.A00;
            if (bundle2 != null) {
            }
            return ((C84753wp) C28231Dh.A01(context, 101015)).A00(context, uri, new GamesStartConfig(null, threadKey, immutableListCopyOf, immutableMapCopyOf22, null, null, null, null, null, null, null, null, null, null, strA00, string2, str2, null, null, null, null, true, false));
        }
        if (this instanceof F0V) {
            AbstractC165637oT.A11(0, context, callToActionContextParams, fbUserSession);
            return ((AbstractC32952Ffu) C273418w.A0D(((F0V) this).A00)).A03(context, uri, fbUserSession, callToActionContextParams, callToAction);
        }
        if (!(this instanceof C32156Ezz)) {
            if (this instanceof C32155Ezy) {
                C24750yX.A0G(context, 0);
                Uri uriA0A = AbstractC22356AkH.A0A(uri.buildUpon(), "tactic", AbstractC93724aA.A00(361));
                ((C32155Ezy) this).A00.A00(uriA0A);
                new C14860eI(new C16070gR("android.intent.action.VIEW")).Bd4(context, uriA0A);
                return true;
            }
            C32154Ezx c32154Ezx = (C32154Ezx) this;
            C24750yX.A0G(context, 0);
            C18O.A1M(callToActionContextParams, 2, fbUserSession);
            String path = uri.getPath();
            if (path == null) {
                throw AnonymousClass001.A0O();
            }
            if (C24750yX.A0W("/", 1, path)) {
                path = AbstractC93734aB.A18(path, 1);
            }
            if (!path.equals("maps")) {
                return false;
            }
            String queryParameter = uri.getQueryParameter(Location.LATITUDE);
            String queryParameter2 = uri.getQueryParameter("longitude");
            uri.getQueryParameter("label");
            if (queryParameter == null || queryParameter.length() == 0 || queryParameter2 == null || queryParameter2.length() == 0) {
                return false;
            }
            try {
                GPg gPg = (GPg) C273418w.A0D(c32154Ezx.A00);
                double d2 = Double.parseDouble(queryParameter);
                double d3 = Double.parseDouble(queryParameter2);
                C10E c10e = (C10E) ((C06I) gPg.A02.get()).A07.get();
                if (TextUtils.isEmpty(null)) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(d2);
                    sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                    sbA0k.append(d3);
                    string = sbA0k.toString();
                } else {
                    string = Uri.encode(null);
                }
                Intent intentA00 = GPg.A00(AbstractC10760Rg.A0Z("geo:0,0?q=", string));
                if (!GPM.A00(context, intentA00)) {
                    intentA00.setData(C0C4.A04(StringFormatUtil.formatStrLocaleSafe("%s?q=%s", "https://maps.google.com/maps", string)));
                }
                c10e.A0B(context, intentA00);
                return true;
            } catch (NumberFormatException e) {
                AbstractC19000nL.A04("DeeplinkingCallToActionUriHandler", "Failed to parse latitude or longitude as double", e);
                return false;
            }
        }
        C32156Ezz c32156Ezz = (C32156Ezz) this;
        C24750yX.A0G(context, 0);
        C18O.A1M(callToActionContextParams, 2, fbUserSession);
        if (callToActionContextParams.A06 == null || !FiH.A00(uri)) {
            return false;
        }
        String queryParameter3 = uri.getQueryParameter("extension_uri");
        String str3 = (String) AbstractC93744aC.A0g(uri.getPathSegments(), 0);
        if (queryParameter3 == null || queryParameter3.length() == 0 || str3.length() == 0) {
            return false;
        }
        C34045G1q c34045G1q = (C34045G1q) C273418w.A0D(c32156Ezz.A04);
        MessengerWebViewParams messengerWebViewParams = callToActionContextParams.A0A;
        if (messengerWebViewParams != null) {
            d = messengerWebViewParams.A00;
            if (Double.valueOf(d) == null) {
                throw AnonymousClass001.A0O();
            }
        } else {
            d = 1.0d;
        }
        ArrayList<? extends Parcelable> arrayListA0t = null;
        Intent intentA0C = AbstractC93734aB.A0C();
        intentA0C.putExtra("BrowserLiteIntent.EXTRA_LOCALE", context.getResources().getConfiguration().locale);
        C0M4 c0m4 = c34045G1q.A02;
        GKD gkd = (GKD) c0m4.get();
        C0M4 c0m42 = gkd.A00.A00;
        ViewerContext viewerContextAx1 = ((InterfaceC89084Dk) c0m42.get()).Ax1();
        if (!((C4BJ) c0m42.get()).BYw() || viewerContextAx1 == ViewerContext.A01) {
            C18P.A12(C273418w.A06(gkd.A01), "FbBrowserUtil", "No logged in user at IAB session start");
        } else {
            ImmutableList immutableListA00 = ((C43Z) C273418w.A0D(gkd.A04)).A00(viewerContextAx1.mSessionCookiesString);
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            if (immutableListA00 != null) {
                C4GG c4ggA0e = C18N.A0e(immutableListA00);
                while (c4ggA0e.hasNext()) {
                    SessionCookie sessionCookie = (SessionCookie) c4ggA0e.next();
                    Iterator it = C18O.A0w(C18O.A0l(AbstractC93744aC.A0L(gkd.A03), "", 36873526902521941L), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0).iterator();
                    while (it.hasNext()) {
                        String strA0r = AbstractC93744aC.A0r(AnonymousClass001.A0h(it));
                        if (strA0r != null && strA0r.length() != 0 && strA0r.equalsIgnoreCase(sessionCookie.mName) && ((str = sessionCookie.mSameSite) == null || str.length() == 0)) {
                            sessionCookie.mSameSite = "None";
                        }
                    }
                    C18N.A1L(sessionCookie, arrayListA0t2);
                }
            }
            if (!arrayListA0t2.isEmpty()) {
                Bundle bundleA0E = ECK.A0E("https://facebook.com/", arrayListA0t2);
                arrayListA0t = AnonymousClass001.A0t();
                arrayListA0t.add(bundleA0E);
            }
            if (C273418w.A0K(gkd.A02) && !arrayListA0t2.isEmpty()) {
                Bundle bundleA0E2 = ECK.A0E("https://workplace.com/", arrayListA0t2);
                if (arrayListA0t == null) {
                    arrayListA0t = AnonymousClass001.A0t();
                }
                arrayListA0t.add(bundleA0E2);
            }
        }
        GKD gkd2 = (GKD) c0m4.get();
        C02P c02p = c34045G1q.A00;
        C27661Am c27661Am = (C27661Am) c34045G1q.A01.get();
        C24750yX.A0G(c02p, 1);
        intentA0C.putExtra("BrowserLiteIntent.EXTRA_UA", AbstractC10760Rg.A0k(gkd2.A01(c02p, c27661Am, ""), "/", "FB_MEXT_IAB"));
        if (d != 0.0d) {
            intentA0C.putExtra("BrowserLiteIntent.DISPLAY_HEIGHT_RATIO", d);
        }
        Intent data = C18N.A0E(context, BrowserLiteActivity.class).setData(C0C4.A04(queryParameter3));
        if (arrayListA0t != null) {
            intentA0C.putParcelableArrayListExtra("BrowserLiteIntent.EXTRA_COOKIES", arrayListA0t);
        }
        data.putExtras(intentA0C);
        data.putExtra(AbstractC44809L6o.A00(21), AbstractC27654CzP.A01(C0RG.A0k));
        boolean zA05 = false;
        ThreadSummary threadSummary = callToActionContextParams.A07;
        if (threadSummary != null) {
            zA05 = ((C1072752b) AbstractC93754aD.A0m(c32156Ezz.A01, fbUserSession, 49244)).A04(threadSummary);
        } else {
            ThreadKey threadKey2 = callToActionContextParams.A06;
            if (threadKey2 != null) {
                C1072752b c1072752b = (C1072752b) AbstractC93754aD.A0m(c32156Ezz.A01, fbUserSession, 49244);
                zA05 = c1072752b.A05(C1072752b.A01(c1072752b, c1072752b.A00.A05(threadKey2), false));
            }
        }
        long jA0B = C18N.A0B(C1CO.A08(), 36598734884311692L);
        if (!zA05 || jA0B == 0) {
            C32156Ezz.A00(context, data, uri, fbUserSession, callToActionContextParams, c32156Ezz);
            return true;
        }
        String queryParameter4 = uri.getQueryParameter("extension_uri");
        if (queryParameter4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        try {
            Uri uriA042 = C0C4.A04(queryParameter4);
            if (uriA042 != null) {
                String host = uriA042.getHost();
                if (jA0B != 2) {
                    uriA04 = uriA042;
                } else if (callToAction == null || (uriA04 = callToAction.A00) == null) {
                    if (host != null) {
                        try {
                            uriA04 = C0C4.A04(host);
                            if (uriA04 != null) {
                            }
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                    }
                }
                ThreadKey threadKey3 = callToActionContextParams.A06;
                if (threadKey3 != null) {
                    c32156Ezz.A06.A04(String.valueOf(Long.valueOf(threadKey3.A02)), uriA04);
                }
                c32156Ezz.A00.A06(new RunnableC36101HEr(context, new DialogInterfaceOnClickListenerC34458GTn(0, context, data, uriA04, uri, fbUserSession, callToActionContextParams, callToAction, c32156Ezz), uriA04, callToAction, c32156Ezz));
                return true;
            }
        } catch (SecurityException | UnsupportedOperationException unused2) {
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }
}
