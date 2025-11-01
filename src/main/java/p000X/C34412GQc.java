package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.DexStore;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mci.PlatformLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.GQc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34412GQc {
    public static final int A00(String str, boolean z) {
        if (z) {
            return 1;
        }
        if ("MEDIA_LABEL".equals(str)) {
            return 4;
        }
        if ("POST_COVER".equals(str)) {
            return 5;
        }
        if ("POST_LABEL".equals(str)) {
            return 6;
        }
        return "WARNING_SCREENS".equals(str) ? 7 : 0;
    }

    public static final String A01(String str, String str2, boolean z) {
        if (z || !("MEDIA_LABEL".equals(str) || "POST_COVER".equals(str) || "POST_LABEL".equals(str) || "WARNING_SCREENS".equals(str))) {
            return null;
        }
        return str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12, types: [org.json.JSONArray] */
    public final C5XE A02(Context context, FbUserSession fbUserSession, C7JN c7jn) throws JSONException {
        EZX ezx;
        EZW ezw;
        Uri uriA04;
        String queryParameter;
        EnumC32493FMl enumC32493FMl;
        Object jSONArray;
        AbstractC93754aD.A1K(context, fbUserSession);
        if (c7jn == null) {
            return null;
        }
        Object obj = c7jn.A0A;
        Object obj2 = c7jn.A0J;
        try {
            if (obj == null || obj2 == null) {
                String str = c7jn.A0I;
                if (str != null) {
                    try {
                        uriA04 = C0C4.A04(str);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    if (uriA04 == null || uriA04.getHost() == null || !AbstractC30267EFv.A00(str) || !C18N.A1X(C1CO.A03(), 72339915125427791L)) {
                        Uri uriA042 = null;
                        try {
                            uriA042 = C0C4.A04(str);
                        } catch (SecurityException | UnsupportedOperationException unused2) {
                        }
                        if (GHH.A00(uriA042) && C18N.A1X(C1CO.A03(), 72343875083118834L)) {
                            ezx = new EZX();
                            ezw = new EZW();
                            JSONObject jSONObjectA15 = AnonymousClass001.A15();
                            try {
                                jSONObjectA15.put("subtitle_decoration_type", EnumC112775Qf.META_HORIZON_ICON.toString());
                            } catch (JSONException unused3) {
                            }
                            try {
                                jSONObjectA15.put("source_text", "Meta Horizon");
                            } catch (JSONException unused4) {
                            }
                            AbstractC93734aB.A1O(ezw, jSONObjectA15, "body");
                        }
                    } else {
                        boolean zA1V = C18O.A1V(str, AbstractC30267EFv.A01);
                        ezx = new EZX();
                        ezw = new EZW();
                        JSONObject jSONObjectA152 = AnonymousClass001.A15();
                        boolean z = !zA1V;
                        Boolean boolValueOf = Boolean.valueOf(z);
                        try {
                            if (boolValueOf == null) {
                                AbstractC93734aB.A1Z("body_as_overlay", jSONObjectA152);
                            } else {
                                jSONObjectA152.put("body_as_overlay", z);
                            }
                        } catch (JSONException unused5) {
                        }
                        try {
                            if (boolValueOf == null) {
                                AbstractC93734aB.A1Z("header_as_overlay", jSONObjectA152);
                            } else {
                                jSONObjectA152.put("header_as_overlay", z);
                            }
                        } catch (JSONException unused6) {
                        }
                        try {
                            AbstractC93734aB.A1O(ezw, jSONObjectA152, DexStore.CONFIG_FILENAME);
                        } catch (JSONException unused7) {
                        }
                        JSONObject jSONObjectA153 = AnonymousClass001.A15();
                        try {
                            jSONObjectA153.put("subtitle_decoration_type", EnumC112775Qf.META_AI_ICON.toString());
                        } catch (JSONException unused8) {
                        }
                        String string = context.getString(2132026687);
                        try {
                            if (string == null) {
                                AbstractC93734aB.A1Z("source_text", jSONObjectA153);
                            } else {
                                jSONObjectA153.put("source_text", string);
                            }
                        } catch (JSONException unused9) {
                        }
                        AbstractC93734aB.A1O(ezw, jSONObjectA153, "body");
                    }
                }
                InterfaceC88924Cq interfaceC88924Cq = (InterfaceC88924Cq) C273418w.A0D(C273518x.A00(131089));
                Uri uriA043 = null;
                try {
                    uriA043 = C0C4.A04(str);
                } catch (SecurityException | UnsupportedOperationException unused10) {
                }
                if (uriA043 == null || (queryParameter = (String) ECF.A1C(uriA043.getPathSegments())) == null || !C18N.A1X(interfaceC88924Cq, 72339756209605434L)) {
                    return null;
                }
                if (C24750yX.areEqual(uriA043.getHost(), AbstractC93724aA.A00(218))) {
                    enumC32493FMl = EnumC32493FMl.YOUTUBE_VIDEO;
                } else {
                    String host = uriA043.getHost();
                    if (host == null || !host.endsWith(AbstractC93724aA.A00(219))) {
                        return null;
                    }
                    if (queryParameter.equals("shorts")) {
                        enumC32493FMl = EnumC32493FMl.YOUTUBE_SHORTS;
                        List<String> pathSegments = uriA043.getPathSegments();
                        C24750yX.A0C(pathSegments);
                        queryParameter = (String) AbstractC12100Xa.A0a(pathSegments, 1);
                    } else {
                        if (!queryParameter.equals("watch")) {
                            return null;
                        }
                        enumC32493FMl = EnumC32493FMl.YOUTUBE_VIDEO;
                        queryParameter = uriA043.getQueryParameter("v");
                    }
                    if (queryParameter == null) {
                        return null;
                    }
                }
                if (queryParameter.length() <= 0) {
                    return null;
                }
                EZX ezx2 = new EZX();
                EZW ezw2 = new EZW();
                JSONObject jSONObjectA154 = AnonymousClass001.A15();
                try {
                    jSONObjectA154.put(AbstractC93724aA.A00(1731), queryParameter);
                } catch (JSONException unused11) {
                }
                try {
                    jSONObjectA154.put(AbstractC93724aA.A00(1732), enumC32493FMl.toString());
                } catch (JSONException unused12) {
                }
                try {
                    AbstractC93734aB.A1O(ezw2, jSONObjectA154, "youtube_preview");
                } catch (JSONException unused13) {
                }
                EZZ.A02(ezw2, ezx2);
                return new C5XE(ezx2.A00);
            }
            List list = c7jn.A0O;
            C1CO.A03();
            ezx = new EZX();
            ezw = new EZW();
            JSONObject jSONObjectA155 = AnonymousClass001.A15();
            try {
                jSONObjectA155.put(AbstractC93724aA.A00(1406), obj);
            } catch (JSONException unused14) {
            }
            try {
                jSONObjectA155.put(AbstractC93724aA.A00(1407), obj2);
            } catch (JSONException unused15) {
            }
            String strA00 = AbstractC93724aA.A00(1405);
            try {
                if (list == null) {
                    jSONArray = JSONObject.NULL;
                } else {
                    jSONArray = new JSONArray();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next());
                    }
                }
                jSONObjectA155.put(strA00, jSONArray);
            } catch (JSONException unused16) {
            }
            AbstractC93734aB.A1O(ezw, jSONObjectA155, "music_preview");
        } catch (JSONException unused17) {
        }
        EZZ.A02(ezw, ezx);
        return new C5XE(ezx.A00);
    }

    public final String A03(Context context, C105094wT c105094wT, ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0J(c105094wT, context);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        boolean zA0Y = ThreadKey.A0Y(threadKey);
        int i = zA0Y ? 15 : 4;
        String str = ((AbstractC187088rA) interfaceC164647mX).A0A;
        String strA02 = c105094wT.A02(str, arrayListA0t, i);
        Integer num = C0RG.A00;
        ArrayList arrayListA01 = C5QP.A01(context, num);
        Long lA0g = str != null ? AbstractC18180ln.A0g(str) : null;
        AbstractC93754aD.A13(context);
        if (threadKey.A19() && lA0g != null) {
            long jLongValue = lA0g.longValue();
            if (jLongValue != 0 && ECJ.A1M()) {
                PlatformLogger.platformEventStructuredLoggerFBNStartS2SFlowForMedia(jLongValue, 0, "xma_message_send_helper", null);
                PlatformLogger.platformEventStructuredLoggerFBNAddS2SStrAnnotationForMedia(jLongValue, 0, "entry_point", C5QP.A00(context, num));
            }
        }
        if (strA02 != null) {
            c105094wT.A06(strA02, arrayListA01, zA0Y ? 15 : 4, 2222);
        }
        return strA02;
    }

    public final boolean A04(AnonymousClass154 anonymousClass154, String str) {
        C24750yX.A0G(anonymousClass154, 1);
        if (str != null && str.length() != 0) {
            try {
                Uri uriA01 = C0C4.A01(anonymousClass154, str);
                if (!AbstractC139826gX.A02(uriA01)) {
                    C1CO.A03();
                    if (AbstractC83543uH.A00(uriA01)) {
                    }
                }
                return true;
            } catch (Exception e) {
                C18960nH.A0H("XmaMessageSendBinder", " Fail to parse url.", e);
                return false;
            }
        }
        return false;
    }
}
