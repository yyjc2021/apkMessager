package p000X;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.AdCallToAction;
import com.facebook.messaging.business.common.calltoaction.model.CTAUserConfirmation;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;
import java.util.Set;

/* renamed from: X.GQb */
/* loaded from: classes7.dex */
public final class C34411GQb {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public Set A0G;

    /* JADX WARN: Removed duplicated region for block: B:109:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(FbUserSession fbUserSession, CallToActionContextParams callToActionContextParams, C34411GQb c34411GQb, CallToAction callToAction) throws NumberFormatException {
        ThreadSummary threadSummary;
        boolean zA05;
        Uri uri;
        C34421GQn c34421GQn;
        String str;
        Integer num;
        String str2;
        boolean z;
        Uri uriA04;
        Uri uriA042;
        Uri uriA02;
        String host;
        callToActionContextParams.A02 = fbUserSession;
        C3jX c3jX = callToAction.A07;
        Message message = callToActionContextParams.A05;
        if (c3jX != null) {
            for (InterfaceC36336HOl interfaceC36336HOl : c34411GQb.A0G) {
                C3jX c3jXAdM = interfaceC36336HOl.AdM();
                if (c3jX == c3jXAdM && interfaceC36336HOl.BQ4(c34411GQb.A00, fbUserSession, callToActionContextParams, callToAction)) {
                    ((C34421GQn) C273418w.A0D(c34411GQb.A05)).A06(message != null ? message.A1f : null, AbstractC56223RyW.A00(121), c3jXAdM.dbValue);
                    C34421GQn c34421GQn2 = (C34421GQn) C273418w.A0D(c34411GQb.A05);
                    String str3 = message != null ? message.A1f : null;
                    String strA0X = AnonymousClass001.A0X(interfaceC36336HOl);
                    C24750yX.A0C(strA0X);
                    c34421GQn2.A06(str3, "callToActionClass", strA0X);
                    c34421GQn = (C34421GQn) C273418w.A0D(c34411GQb.A05);
                    str = message != null ? message.A1f : null;
                    num = C0RG.A05;
                    str2 = null;
                    z = true;
                }
            }
            C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 49244);
            threadSummary = callToActionContextParams.A07;
            if (threadSummary == null) {
                zA05 = ((C1072752b) C273418w.A0D(c273418wA02)).A04(threadSummary);
            } else {
                ThreadKey threadKey = callToActionContextParams.A06;
                if (threadKey != null) {
                    C0M4 c0m4 = c273418wA02.A00;
                    C1072752b c1072752b = (C1072752b) c0m4.get();
                    C1072752b c1072752b2 = (C1072752b) c0m4.get();
                    zA05 = c1072752b.A05(C1072752b.A01(c1072752b2, c1072752b2.A00.A05(threadKey), false));
                } else {
                    zA05 = false;
                }
            }
            uri = callToAction.A00;
            if (uri == null) {
                long jA0B = C18N.A0B(C1CO.A08(), 36598734884311692L);
                if (!zA05 || jA0B == 0 || AnonymousClass001.A1Q(uri, "fb-messenger")) {
                    A01(fbUserSession, callToActionContextParams, c34411GQb, callToAction);
                    return;
                }
                String host2 = uri.getHost();
                if (jA0B != 2 || host2 == null) {
                    uriA04 = uri;
                } else {
                    try {
                        uriA04 = C0C4.A04(host2);
                        if (uriA04 == null) {
                        }
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
                if (!NPS.A06(uri) || (uriA02 = NPS.A02(uri)) == null || (host = uriA02.getHost()) == null) {
                    uriA042 = uriA04;
                } else {
                    try {
                        uriA042 = C0C4.A04(host);
                        if (uriA042 == null) {
                        }
                    } catch (SecurityException | UnsupportedOperationException unused2) {
                    }
                }
                String str4 = callToAction.A0G;
                if (str4 != null) {
                    ((GLN) C273418w.A0D(c34411GQb.A01)).A04(str4, uriA042);
                }
                NQk nQk = new NQk(1, callToAction, callToActionContextParams, c34411GQb, uriA042, fbUserSession);
                ((C34421GQn) C273418w.A0D(c34411GQb.A05)).A04(message != null ? message.A1f : null, "open_3pic_dialog");
                C273418w.A07(c34411GQb.A02).A06(new HF4(nQk, uriA042, fbUserSession, c34411GQb, callToAction, message));
                return;
            }
            c34421GQn = (C34421GQn) C273418w.A0D(c34411GQb.A05);
            str = message != null ? message.A1f : null;
            num = null;
            str2 = "empty_url";
            z = false;
        } else {
            C273418w c273418wA022 = AbstractC29061Hl.A02(fbUserSession, 49244);
            threadSummary = callToActionContextParams.A07;
            if (threadSummary == null) {
            }
            uri = callToAction.A00;
            if (uri == null) {
            }
        }
        c34421GQn.A03(num, str, str2, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(FbUserSession fbUserSession, CallToActionContextParams callToActionContextParams, C34411GQb c34411GQb, CallToAction callToAction) throws NumberFormatException {
        String str;
        MessengerWebViewParams messengerWebViewParams;
        MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam;
        EnumC32458FLa enumC32458FLaA00;
        boolean z;
        ThreadKey threadKey;
        ThreadSummary threadSummary;
        Message message = callToActionContextParams.A05;
        ((C34421GQn) C273418w.A0D(c34411GQb.A05)).A04(message != null ? message.A1f : null, "handle_fallback_uri");
        Uri uriA06 = callToAction.A00;
        if (uriA06 == null) {
            ((C34421GQn) C273418w.A0D(c34411GQb.A05)).A03(null, message != null ? message.A1f : null, "empty_url", false);
            return;
        }
        C273418w.A0G(c34411GQb.A04);
        GJM gjm = new GJM(GEU.A00(fbUserSession, callToActionContextParams));
        if (!(callToAction instanceof AdCallToAction)) {
            if (callToActionContextParams.A0G) {
                str = callToAction.A0F;
            }
            messengerWebViewParams = callToAction.A0A;
            if (messengerWebViewParams != null) {
                gjm.A04 = messengerWebViewParams;
            }
            messengerInAppBrowserLaunchParam = new MessengerInAppBrowserLaunchParam(gjm);
            enumC32458FLaA00 = EnumC32458FLa.A00.A00(uriA06);
            if (enumC32458FLaA00 == EnumC32458FLa.A0F || !((GTB) C273418w.A0D(c34411GQb.A0B)).A0F(c34411GQb.A00, uriA06, fbUserSession)) {
                z = messengerInAppBrowserLaunchParam.A04.A00 < 1.0d;
            }
            boolean zA1W = C18O.A1W(enumC32458FLaA00, EnumC32458FLa.A09);
            boolean zA1W2 = C18O.A1W(enumC32458FLaA00, EnumC32458FLa.A0B);
            boolean zA00 = C34348GJh.A00.A00(uriA06);
            Uri uriA01 = GST.A01(uriA06);
            C24750yX.A0C(uriA01);
            boolean zA002 = AbstractC33113FkC.A00(uriA01);
            if (!z && !zA1W && !zA1W2 && !zA00 && !zA002) {
                C1E6.A0D(new C35959H8x(3, callToActionContextParams, c34411GQb, fbUserSession, callToAction, messengerInAppBrowserLaunchParam, message), ((NEn) C273418w.A0D(c34411GQb.A03)).A01(fbUserSession, callToActionContextParams.A06, messengerInAppBrowserLaunchParam));
                return;
            }
            threadKey = callToActionContextParams.A06;
            threadSummary = callToActionContextParams.A07;
            if (c34411GQb.A04(uriA06, fbUserSession, message, threadKey, threadSummary == null ? threadSummary.A1s : null)) {
                ((C34421GQn) C273418w.A0D(c34411GQb.A05)).A04(message != null ? message.A1f : null, "open_external_link_by_link_handler");
                C140926iV c140926iVA0K = ECH.A0K(c34411GQb.A09);
                Context context = c34411GQb.A00;
                if (threadKey != null && c34411GQb.A02(uriA06, fbUserSession)) {
                    Uri.Builder builderBuildUpon = uriA06.buildUpon();
                    C273418w.A0G(c34411GQb.A09);
                    C24750yX.A0F(builderBuildUpon);
                    String strA0g = C18O.A0g(threadKey);
                    C273418w c273418w = C140926iV.A0Q;
                    C24750yX.A0G(builderBuildUpon, 0);
                    if (strA0g != null && strA0g.length() != 0) {
                        builderBuildUpon.appendQueryParameter("fb_shorts_source_thread_id_from_reshared_uri", strA0g);
                    }
                    uriA06 = ECG.A06(builderBuildUpon);
                }
                c140926iVA0K.A0K(context, uriA06, fbUserSession, message, EnumC93794aH.A1V);
                return;
            }
            return;
        }
        str = ((AdCallToAction) callToAction).A00;
        if (str != null && str.length() != 0) {
            gjm.A05 = str;
        }
        messengerWebViewParams = callToAction.A0A;
        if (messengerWebViewParams != null) {
        }
        messengerInAppBrowserLaunchParam = new MessengerInAppBrowserLaunchParam(gjm);
        enumC32458FLaA00 = EnumC32458FLa.A00.A00(uriA06);
        if (enumC32458FLaA00 == EnumC32458FLa.A0F) {
            if (messengerInAppBrowserLaunchParam.A04.A00 < 1.0d) {
            }
        }
        boolean zA1W3 = C18O.A1W(enumC32458FLaA00, EnumC32458FLa.A09);
        boolean zA1W22 = C18O.A1W(enumC32458FLaA00, EnumC32458FLa.A0B);
        boolean zA003 = C34348GJh.A00.A00(uriA06);
        Uri uriA012 = GST.A01(uriA06);
        C24750yX.A0C(uriA012);
        boolean zA0022 = AbstractC33113FkC.A00(uriA012);
        if (!z) {
        }
        threadKey = callToActionContextParams.A06;
        threadSummary = callToActionContextParams.A07;
        if (c34411GQb.A04(uriA06, fbUserSession, message, threadKey, threadSummary == null ? threadSummary.A1s : null)) {
        }
    }

    private final boolean A02(Uri uri, FbUserSession fbUserSession) {
        return (AbstractC139826gX.A03(uri) || AbstractC139826gX.A02(uri) || AbstractC83543uH.A00(uri) || (AbstractC83543uH.A02(uri) && C18N.A1X(C273418w.A09(this.A0C), 36323659408822816L))) && ((GAQ) C273418w.A0D(this.A0C)).A00(fbUserSession);
    }

    public final void A03(FbUserSession fbUserSession, CallToActionContextParams callToActionContextParams, CallToAction callToAction) {
        String str;
        String str2;
        String str3;
        String str4;
        CallToActionContextParams callToActionContextParams2 = callToActionContextParams;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, callToAction);
        C273418w.A0C(this.A0D).markerStart(508636507);
        Message message = callToActionContextParams.A05;
        boolean z = false;
        if (callToActionContextParams.A06 != null) {
            C3jX c3jX = callToAction.A07;
            if (AnonymousClass039.A00(this.A00, Service.class) != null && ((C3jX.A0H == c3jX || C3jX.A0D == c3jX) && EnumC32459FLb.A0E == callToActionContextParams.A03)) {
                z = true;
            }
        }
        if (z) {
            if (callToActionContextParams.A09 == null) {
                GJL gjl = new GJL(callToActionContextParams);
                gjl.A09 = EnumC28021Bz.A0Y;
                callToActionContextParams2 = new CallToActionContextParams(gjl);
            }
            ThreadKey threadKey = callToActionContextParams2.A06;
            if (threadKey != null) {
                Intent intentA0C = AbstractC93734aB.A0C();
                intentA0C.setData(((C122035or) C273418w.A0D(this.A0A)).A09(threadKey));
                intentA0C.putExtra("extra_call_to_action", callToAction);
                intentA0C.putExtra("extra_call_to_action_param", callToActionContextParams2);
                intentA0C.putExtra("prefer_chat_if_possible", false);
                intentA0C.putExtra("extra_thread_view_source", callToActionContextParams2.A09);
                intentA0C.setFlags(335544320);
                ((C10E) ((C06I) C273418w.A0D(this.A0E)).A05.get()).A0B(this.A00, intentA0C);
            }
            ((C34421GQn) C273418w.A0D(this.A05)).A03(C0RG.A1O, message != null ? message.A1f : null, null, zA0Q);
        } else {
            CTAUserConfirmation cTAUserConfirmation = callToAction.A05;
            if (cTAUserConfirmation == null || (((str = cTAUserConfirmation.A02) == null || str.length() == 0) && (((str2 = cTAUserConfirmation.A01) == null || str2.length() == 0) && (((str3 = cTAUserConfirmation.A03) == null || str3.length() == 0) && ((str4 = cTAUserConfirmation.A00) == null || str4.length() == 0))))) {
                A00(fbUserSession, callToActionContextParams, this, callToAction);
            } else {
                C273418w.A07(this.A02).A06(new RunnableC36059HDb(new GTc(zA0Q ? 1 : 0, callToAction, callToActionContextParams2, fbUserSession, this), this, cTAUserConfirmation));
                ((C34421GQn) C273418w.A0D(this.A05)).A03(C0RG.A1O, message != null ? message.A1f : null, null, zA0Q);
            }
            if (callToAction.A0L) {
                C32686FWc c32686FWc = (C32686FWc) C273418w.A0D(this.A06);
                String str5 = message != null ? message.A1f : null;
                String str6 = callToAction.A0E;
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str6, "cta_id");
                if (str5 != null) {
                    C06T.A00(c06tA0Q, str5, "message_id");
                }
                C30643EZd c30643EZd = new C30643EZd();
                GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) c30643EZd).A00, "input");
                ECH.A0d(c32686FWc.A02).A08(null, AbstractC10760Rg.A0Z(str6, "cta_internal_postback_handling"), new HGI(zA0Q ? 1 : 0, fbUserSession, c30643EZd, c32686FWc));
            }
            ((GLN) C273418w.A0D(this.A01)).A02(callToActionContextParams, callToAction);
        }
        C273418w.A0C(this.A0D).markerEnd(508636507, (short) 2);
    }

    public final boolean A04(Uri uri, FbUserSession fbUserSession, Message message, ThreadKey threadKey, String str) throws NumberFormatException {
        String str2;
        String strA13;
        boolean zA1C;
        String str3 = str;
        C24750yX.A0G(fbUserSession, 0);
        if ((ThreadKey.A0q(threadKey) || (ThreadKey.A0m(threadKey) && !ThreadKey.A0c(threadKey) && C18N.A1X(C1CO.A08(), 36323659408953890L))) && A02(uri, fbUserSession)) {
            String string = null;
            String strValueOf = String.valueOf(threadKey != null ? Long.valueOf(threadKey.A02) : null);
            String strA06 = "";
            if (message != null) {
                ParticipantInfo participantInfo = message.A0L;
                str2 = participantInfo != null ? participantInfo.A0G.f3830id : "";
                strA13 = AbstractC93734aB.A13(message);
                String str4 = strA13;
                if (strA13 == null) {
                    str4 = "";
                }
                Uri uriA02 = C0C4.A02(new C83953vD(C273418w.A06(this.A08), "SecureUriParser"), str4);
                if (strA13 == null || AbstractC139826gX.A02(uriA02) || AbstractC139826gX.A03(uriA02) || AbstractC139826gX.A05(uriA02)) {
                    strA13 = "";
                }
            } else {
                str2 = "";
                strA13 = "";
            }
            User userA00 = ((C48332Ba) C1C7.A02(null, fbUserSession, 65744)).A00(UserKey.A00(threadKey != null ? Long.valueOf(threadKey.A02) : null));
            if (str2 == null || !ECG.A1b(str2, fbUserSession)) {
                if (threadKey == null || !threadKey.A1C() || str == null || str3.length() == 0) {
                    if (userA00 != null) {
                        str3 = userA00.A0a.displayName;
                        strA06 = userA00.A06();
                    } else {
                        str3 = "";
                    }
                }
                ((C34421GQn) C273418w.A0D(this.A05)).A04(message != null ? message.A1f : null, "open_link_with_sender_info_by_link_handler");
                C140926iV c140926iVA0K = ECH.A0K(this.A09);
                Context context = this.A00;
                if (threadKey != null) {
                    string = AbstractC165617oR.A0j(threadKey).toString();
                    zA1C = threadKey.A1C();
                } else {
                    zA1C = false;
                }
                C24750yX.A0G(context, 1);
                if (strValueOf == null || strValueOf.length() == 0) {
                    c140926iVA0K.A0J(context, uri, fbUserSession, null, null, EnumC93794aH.A1V, C18O.A0e());
                    return true;
                }
                Uri.Builder builderBuildUpon = uri.buildUpon();
                builderBuildUpon.appendQueryParameter("fb_shorts_sender_id_from_reshared_uri", strValueOf);
                if (str3 != null && str3.length() != 0) {
                    builderBuildUpon.appendQueryParameter("fb_shorts_sender_name_from_reshared_uri", str3);
                }
                if (strA06 != null && strA06.length() != 0) {
                    builderBuildUpon.appendQueryParameter("fb_shorts_sender_profile_url_from_reshared_uri", strA06);
                }
                if (string != null && string.length() != 0) {
                    builderBuildUpon.appendQueryParameter("fb_shorts_source_thread_id_from_reshared_uri", string);
                }
                if (strA13 != null && strA13.length() != 0) {
                    builderBuildUpon.appendQueryParameter("fb_shorts_message_text_from_reshared_uri", strA13);
                }
                if (message != null) {
                    String str5 = message.A1f;
                    if (str5 != null) {
                        builderBuildUpon.appendQueryParameter("fb_shorts_message_id_from_reshared_uri", str5);
                    }
                    ((C138236df) C1C7.A05(fbUserSession, 67155)).A02(EnumC125845w6.A0Y, C140926iV.A00(uri), message);
                }
                if (C18N.A1X(AbstractC93744aC.A0L(C140926iV.A0Q), 36323659408953890L)) {
                    builderBuildUpon.appendQueryParameter("fb_shorts_source_thread_type_from_reshared_uri", zA1C ? "group" : "one_to_one");
                }
                Uri uriBuild = builderBuildUpon.build();
                C273418w.A0G(c140926iVA0K.A0F);
                Intent intentA01 = NPS.A01(context, uriBuild);
                intentA01.addCategory("android.intent.category.BROWSABLE");
                C140926iV.A0A(context, intentA01, uriBuild, fbUserSession, c140926iVA0K, message, EnumC93794aH.A13, null);
                return true;
            }
        }
        return false;
    }
}
