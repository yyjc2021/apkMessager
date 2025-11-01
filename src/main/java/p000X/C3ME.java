package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.distribgw.client.presence.streamhandler.PresenceStreamHandler;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.3ME */
/* loaded from: classes2.dex */
public final class C3ME {
    public final C273418w A00 = C273518x.A00(68262);

    public static final Map A00(String str) {
        if (str == null || str.length() == 0) {
            return C05A.A0E();
        }
        try {
            JSONObject jSONObjectA18 = C18N.A18(str);
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            Iterator<String> itKeys = jSONObjectA18.keys();
            C24750yX.A0C(itKeys);
            while (itKeys.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itKeys);
                linkedHashMapA10.put(strA0h, Double.valueOf(jSONObjectA18.getDouble(strA0h)));
            }
            return linkedHashMapA10;
        } catch (JSONException e) {
            C18960nH.A0I("MontageReactionReplyLogger", "Failed to parse json string to map, returning empty map", e);
            return C05A.A0E();
        }
    }

    public static void A01(AbstractC09640Lv abstractC09640Lv, Object obj, String str, Map map) {
        abstractC09640Lv.A04(str, (Double) map.get(obj));
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x029b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(EnumC81693qi enumC81693qi, EnumC81763qp enumC81763qp, FbUserSession fbUserSession, MontageBucket montageBucket, NavigationTrigger navigationTrigger, String str, String str2, int i) throws JSONException, NumberFormatException {
        double d;
        String string;
        AnonymousClass300 anonymousClass300;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        AnonymousClass301 anonymousClass301;
        Double dValueOf;
        C24750yX.A0I(fbUserSession, montageBucket);
        C24750yX.A0G(str2, 5);
        UserKey userKey = montageBucket.A02;
        if (userKey != null) {
            EnumC131656Hr enumC131656Hr = EnumC131656Hr.A0D;
            String str12 = userKey.f3830id;
            C24750yX.A0C(str12);
            long j = Long.parseLong(str12);
            long j2 = montageBucket.A01.A00;
            ImmutableSet immutableSet = montageBucket.A04;
            C24750yX.A0C(immutableSet);
            String string2 = "";
            String strA0b = AbstractC12100Xa.A0b(", ", "", "", immutableSet, null, -1);
            String str13 = navigationTrigger != null ? navigationTrigger.A07 : null;
            if (str13 == null) {
                str13 = "";
            }
            if (str13.length() > 0) {
                JSONObject jSONObjectA18 = C18N.A18(str13);
                string = jSONObjectA18.getString("r");
                d = jSONObjectA18.getDouble("rs");
                string2 = jSONObjectA18.getString("rfv");
            } else {
                d = 0.0d;
                string = "";
            }
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_inbox_tray_conversion_click_event");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A0C();
                C66652zt c66652zt = new C66652zt();
                c66652zt.A01(C2KN.A0V, "major_surface");
                c66652zt.A01(C2KO.A0i, "minor_surface");
                c66652zt.A01(enumC131656Hr, "entry_point");
                c62112rgA0A.A7h(c66652zt, "surface");
                C66672zv c66672zv = new C66672zv();
                c66672zv.A01(C2KS.A0S, "type");
                C18O.A10(new AnonymousClass303(), c66672zv, Long.valueOf(j));
                AnonymousClass302 anonymousClass302 = new AnonymousClass302();
                anonymousClass302.A06("bucket_id", Long.valueOf(j2));
                anonymousClass302.A07("card_ids_list", strA0b);
                String str14 = "story";
                c66672zv.A02(anonymousClass302, "story");
                C66702zy c66702zy = new C66702zy();
                c66702zy.A01(enumC81763qp, "status");
                c66672zv.A02(c66702zy, PresenceStreamHandler.STREAM_NAME);
                C66682zw c66682zw = new C66682zw();
                c66682zw.A07("consistent_thread_fbid", str2);
                c66672zv.A02(c66682zw, "message_thread");
                C66712zz c66712zz = new C66712zz();
                c66712zz.A06("absolute_position", C18N.A0l(i));
                c66712zz.A06("relative_position", C18O.A0Z());
                c66712zz.A07("service_id", "messenger_inbox2");
                c66712zz.A04("score", Double.valueOf(d));
                c66712zz.A07(TraceFieldType.RequestID, string);
                Map mapA00 = A00(string2);
                if (!mapA00.isEmpty() && C18N.A1X(C1CO.A08(), 36324131855488213L)) {
                    C56682gM c56682gM = (C56682gM) C1C7.A01(null, null, fbUserSession, 68268);
                    String strValueOf = String.valueOf(j);
                    C56692gN c56692gNA04 = c56682gM.A04(strValueOf);
                    C0M4 c0m4 = this.A00.A00;
                    if (!C18N.A1X(C31991Xn.A00(c0m4), 72340009615560563L) || c56692gNA04 == null) {
                        boolean zA1X = C18N.A1X(C1CO.A08(), 36324131855881433L);
                        anonymousClass300 = new AnonymousClass300();
                        str3 = "active_now";
                        anonymousClass300.A04("active_now", C18N.A0h(!zA1X ? "active_now_score" : "inbox_active_now", mapA00));
                        str4 = "note_click";
                        anonymousClass300.A04("note_click", C18N.A0h("note_click_score", mapA00));
                        str5 = "note";
                        anonymousClass300.A04("note", C18N.A0h("note_content_score", mapA00));
                        str6 = "note_impression";
                        anonymousClass300.A04("note_impression", C18N.A0h("note_impression_score", mapA00));
                        str7 = "note_recency";
                        anonymousClass300.A04("note_recency", C18N.A0h("note_recency_score", mapA00));
                        str8 = "note_reply";
                        anonymousClass300.A04("note_reply", C18N.A0h("note_reply_score", mapA00));
                        str9 = "seen_state";
                        anonymousClass300.A04("seen_state", C18N.A0h("pog_interacted_score", mapA00));
                        A01(anonymousClass300, "presence_score", PresenceStreamHandler.STREAM_NAME, mapA00);
                        str10 = "story_recency";
                        anonymousClass300.A04("story_recency", C18N.A0h("story_recency_score", mapA00));
                        str11 = "story_score";
                    } else {
                        anonymousClass300 = new AnonymousClass300();
                        str3 = "active_now";
                        anonymousClass300.A04("active_now", C18N.A0h("inbox_active_now", mapA00));
                        str4 = "note_click";
                        anonymousClass300.A04("note_click", C18N.A0h("rs_note_click_score", mapA00));
                        str5 = "note";
                        anonymousClass300.A04("note", C18N.A0h("rs_note_content_score", mapA00));
                        str6 = "note_impression";
                        anonymousClass300.A04("note_impression", C18N.A0h("rs_note_impression_score", mapA00));
                        str7 = "note_recency";
                        anonymousClass300.A04("note_recency", C18N.A0h("rs_note_recency_score", mapA00));
                        str8 = "note_reply";
                        anonymousClass300.A04("note_reply", C18N.A0h("rs_note_reply_score", mapA00));
                        str9 = "seen_state";
                        anonymousClass300.A04("seen_state", C18N.A0h(AbstractC82233rj.A00(C0RG.A0C), mapA00));
                        A01(anonymousClass300, "rs_presence_score", PresenceStreamHandler.STREAM_NAME, mapA00);
                        str10 = "story_recency";
                        anonymousClass300.A04("story_recency", C18N.A0h("rs_story_recency_score", mapA00));
                        str11 = "rs_story_score";
                    }
                    anonymousClass300.A04("story", C18N.A0h(str11, mapA00));
                    c66712zz.A02(anonymousClass300, "score_breakdown");
                    C29931Lm c29931Lm = new C29931Lm(fbUserSession, 67890);
                    String str15 = ((FbUserSessionImpl) fbUserSession).A00;
                    if (C18N.A1X(C31991Xn.A00(c0m4), 72340009615560563L)) {
                        Map mapA002 = A00(string2);
                        C56692gN c56692gNA042 = ((C56682gM) C1C7.A01(null, null, fbUserSession, 68268)).A04(strValueOf);
                        if (mapA002.isEmpty() || c56692gNA042 == null) {
                            anonymousClass301 = new AnonymousClass301();
                            dValueOf = Double.valueOf(C29931Lm.A00(anonymousClass301, c29931Lm, str10, C29931Lm.A00(anonymousClass301, c29931Lm, PresenceStreamHandler.STREAM_NAME, C29931Lm.A00(anonymousClass301, c29931Lm, str9, C29931Lm.A00(anonymousClass301, c29931Lm, str8, C29931Lm.A00(anonymousClass301, c29931Lm, str7, C29931Lm.A00(anonymousClass301, c29931Lm, str6, C29931Lm.A00(anonymousClass301, c29931Lm, str5, C29931Lm.A00(anonymousClass301, c29931Lm, str4, C29931Lm.A00(anonymousClass301, c29931Lm, str3, ((C2SN) c29931Lm.get()).A01(str15)).A02(str15)).A03(str15)).A04(str15)).A05(str15)).A06(str15)).A07(str15)).A08(str15)).A09(str15)).A0A(str15));
                        } else {
                            anonymousClass301 = new AnonymousClass301();
                            anonymousClass301.A04(str3, Double.valueOf(((C2SN) c29931Lm.get()).A01(str15)));
                            A01(anonymousClass301, "rs_note_click_weight", str4, mapA002);
                            A01(anonymousClass301, "rs_note_content_weight", str5, mapA002);
                            A01(anonymousClass301, "rs_note_impression_weight", str6, mapA002);
                            A01(anonymousClass301, "rs_note_recency_weight", str7, mapA002);
                            A01(anonymousClass301, "rs_note_reply_weight", str8, mapA002);
                            A01(anonymousClass301, "rs_presence_weight", PresenceStreamHandler.STREAM_NAME, mapA002);
                            A01(anonymousClass301, "rs_story_recency_weight", str10, mapA002);
                            A01(anonymousClass301, "rs_story_weight", "story", mapA002);
                            dValueOf = C18N.A0h("rs_pog_interacted_weight", mapA002);
                            str14 = str9;
                        }
                        anonymousClass301.A04(str14, dValueOf);
                        c66712zz.A02(anonymousClass301, "weight_breakdown");
                    }
                }
                c66672zv.A02(c66712zz, "ranking");
                C66662zu c66662zu = new C66662zu();
                c66662zu.A01(enumC81693qi, "type");
                c66672zv.A02(c66662zu, "button");
                c62112rgA0A.A7h(c66672zv, "target");
                C66632zr c66632zr = new C66632zr();
                C66642zs c66642zs = new C66642zs();
                c66642zs.A07("id", str);
                c66632zr.A02(c66642zs, "session");
                C62112rg.A00(C2KS.A16, new C66622zq(), c66632zr, c62112rgA0A);
            }
        }
    }
}
