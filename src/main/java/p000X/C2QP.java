package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.distribgw.client.presence.streamhandler.PresenceStreamHandler;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.2QP */
/* loaded from: classes2.dex */
public final class C2QP {
    public static final Set A07 = AbstractC061004r.A0G(new EnumC81693qi[]{EnumC81693qi.A1f, EnumC81693qi.A0w, EnumC81693qi.A1n, EnumC81693qi.A0I});
    public int A00;
    public boolean A01;
    public long A02;
    public String A03;
    public final C273418w A05 = C273518x.A00(68262);
    public final C273418w A04 = C273518x.A00(131160);
    public final C273418w A06 = C273518x.A00(83206);

    public static C2SN A00(AbstractC09640Lv abstractC09640Lv, C0M4 c0m4, String str, double d) {
        abstractC09640Lv.A04(str, Double.valueOf(d));
        return (C2SN) c0m4.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0022 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String A01() {
        long jA00;
        String str;
        if (this.A03 != null) {
            long j = this.A02;
            jA00 = C273418w.A00(this.A04);
            if (jA00 - j > 3600000) {
                this.A03 = C18O.A0e();
            }
            str = this.A03;
            if (str == null) {
                return str;
            }
            throw AnonymousClass001.A0O();
        }
        this.A03 = AbstractC066106z.A00().toString();
        jA00 = ((InterfaceC17960lN) this.A04.A00.get()).now();
        this.A02 = jA00;
        str = this.A03;
        if (str == null) {
        }
    }

    public static final Map A02(String str) {
        if (str == null || str.length() == 0) {
            return C05A.A0E();
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObject.keys();
            C24750yX.A0C(itKeys);
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                linkedHashMap.put(next, Double.valueOf(jSONObject.getDouble(next)));
            }
            return linkedHashMap;
        } catch (JSONException e) {
            C18960nH.A0I("InboxTrayEventLogger", "Failed to parse json string to map, returning empty map", e);
            return C05A.A0E();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x00aa A[PHI: r7
      0x00aa: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:72:0x00a7, B:63:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C2KL c2kl, AnonymousClass304 anonymousClass304, C81783qr c81783qr, AbstractC127115ys abstractC127115ys, C2QP c2qp) {
        int iIntValue;
        int i;
        String str;
        C81813qu c81813qu;
        C2KO c2ko;
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC187008qz.A00(), C1OD.A02, "messenger_inbox_tray_event");
        if (c62112rgA00.isSampled()) {
            if (c2kl == C2KL.SINGLE_CLICK) {
                synchronized (c2qp) {
                    c2qp.A00++;
                }
                iIntValue = C1Oq.A0I.intValue();
                synchronized (c2qp) {
                    i = c2qp.A00;
                }
            } else {
                iIntValue = -1;
                i = 0;
            }
            if (abstractC127115ys == null || !(abstractC127115ys instanceof AnonymousClass348)) {
                str = null;
                if (abstractC127115ys == null) {
                    c81813qu = new C81813qu();
                    c81813qu.A01(C2KN.A0C, "major_surface");
                    c2ko = C2KO.A0Z;
                }
                c81813qu.A01(c2ko, "minor_surface");
                C81823qv c81823qv = new C81823qv();
                c81823qv.A07("bottomsheet_view_type", str);
                c81823qv.A06("startup_status", Long.valueOf(iIntValue));
                c81823qv.A06("event_count_since_last_foreground", Long.valueOf(i));
                c62112rgA00.A5q(c2kl, "event_type");
                c62112rgA00.A7h(c81813qu, "surface");
                c62112rgA00.A7h(c81783qr, "target");
                c62112rgA00.A7h(anonymousClass304, "action_context");
                c62112rgA00.A7h(c81823qv, "extra");
                c62112rgA00.Beo();
            }
            str = 1 - ((AnonymousClass348) abstractC127115ys).A00.intValue() != 0 ? "list_view" : "grid_view";
            if (abstractC127115ys instanceof AnonymousClass348) {
                Integer num = ((AnonymousClass348) abstractC127115ys).A03;
                Integer num2 = C0RG.A00;
                c81813qu = new C81813qu();
                c81813qu.A01(C2KN.A0D, "major_surface");
                c2ko = num == num2 ? C2KO.A10 : C2KO.A0n;
            }
            c81813qu.A01(c2ko, "minor_surface");
            C81823qv c81823qv2 = new C81823qv();
            c81823qv2.A07("bottomsheet_view_type", str);
            c81823qv2.A06("startup_status", Long.valueOf(iIntValue));
            c81823qv2.A06("event_count_since_last_foreground", Long.valueOf(i));
            c62112rgA00.A5q(c2kl, "event_type");
            c62112rgA00.A7h(c81813qu, "surface");
            c62112rgA00.A7h(c81783qr, "target");
            c62112rgA00.A7h(anonymousClass304, "action_context");
            c62112rgA00.A7h(c81823qv2, "extra");
            c62112rgA00.Beo();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x01c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A04(C66712zz c66712zz, FbUserSession fbUserSession, String str, String str2, double d, long j) {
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
        String str12;
        AnonymousClass301 anonymousClass301;
        Double dValueOf;
        c66712zz.A07("service_id", "messenger_inbox2");
        c66712zz.A04("score", Double.valueOf(d));
        c66712zz.A07(TraceFieldType.RequestID, str);
        Map mapA02 = A02(str2);
        if (mapA02.isEmpty() || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324131855488213L)) {
            return;
        }
        C56682gM c56682gM = (C56682gM) C1C7.A01(null, null, fbUserSession, 68268);
        String strValueOf = String.valueOf(j);
        C56692gN c56692gNA04 = c56682gM.A04(strValueOf);
        C0M4 c0m4 = this.A05.A00;
        if (!((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m4.get())).Ac4(72340009615560563L) || c56692gNA04 == null) {
            boolean zA1X = C18N.A1X(C1CO.A08(), 36324131855881433L);
            anonymousClass300 = new AnonymousClass300();
            str3 = "active_now";
            anonymousClass300.A04("active_now", C18N.A0h(!zA1X ? "active_now_score" : "inbox_active_now", mapA02));
            str4 = "note_click";
            anonymousClass300.A04("note_click", C18N.A0h("note_click_score", mapA02));
            str5 = "note";
            anonymousClass300.A04("note", C18N.A0h("note_content_score", mapA02));
            str6 = "note_impression";
            anonymousClass300.A04("note_impression", C18N.A0h("note_impression_score", mapA02));
            str7 = "note_recency";
            anonymousClass300.A04("note_recency", C18N.A0h("note_recency_score", mapA02));
            str8 = "note_reply";
            anonymousClass300.A04("note_reply", C18N.A0h("note_reply_score", mapA02));
            str9 = "seen_state";
            anonymousClass300.A04("seen_state", C18N.A0h("pog_interacted_score", mapA02));
            Double dA0h = C18N.A0h("presence_score", mapA02);
            str10 = PresenceStreamHandler.STREAM_NAME;
            anonymousClass300.A04(PresenceStreamHandler.STREAM_NAME, dA0h);
            str11 = "story_recency";
            anonymousClass300.A04("story_recency", C18N.A0h("story_recency_score", mapA02));
            str12 = "story_score";
        } else {
            anonymousClass300 = new AnonymousClass300();
            str3 = "active_now";
            anonymousClass300.A04("active_now", (Double) mapA02.get("inbox_active_now"));
            str4 = "note_click";
            anonymousClass300.A04("note_click", (Double) mapA02.get("rs_note_click_score"));
            str5 = "note";
            anonymousClass300.A04("note", (Double) mapA02.get("rs_note_content_score"));
            str6 = "note_impression";
            anonymousClass300.A04("note_impression", (Double) mapA02.get("rs_note_impression_score"));
            str7 = "note_recency";
            anonymousClass300.A04("note_recency", (Double) mapA02.get("rs_note_recency_score"));
            str8 = "note_reply";
            anonymousClass300.A04("note_reply", (Double) mapA02.get("rs_note_reply_score"));
            str9 = "seen_state";
            anonymousClass300.A04("seen_state", (Double) mapA02.get(AbstractC82233rj.A00(C0RG.A0C)));
            Double d2 = (Double) mapA02.get("rs_presence_score");
            str10 = PresenceStreamHandler.STREAM_NAME;
            anonymousClass300.A04(PresenceStreamHandler.STREAM_NAME, d2);
            str11 = "story_recency";
            anonymousClass300.A04("story_recency", (Double) mapA02.get("rs_story_recency_score"));
            str12 = "rs_story_score";
        }
        String str13 = "story";
        anonymousClass300.A04("story", (Double) mapA02.get(str12));
        c66712zz.A02(anonymousClass300, "score_breakdown");
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 67890);
        String str14 = ((FbUserSessionImpl) fbUserSession).A00;
        if (((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m4.get())).Ac4(72340009615560563L)) {
            Map mapA022 = A02(str2);
            C56692gN c56692gNA042 = ((C56682gM) C1C7.A01(null, null, fbUserSession, 68268)).A04(strValueOf);
            if (mapA022.isEmpty() || c56692gNA042 == null) {
                anonymousClass301 = new AnonymousClass301();
                C0M4 c0m42 = c273418wA02.A00;
                dValueOf = Double.valueOf(A00(anonymousClass301, c0m42, str11, A00(anonymousClass301, c0m42, str10, A00(anonymousClass301, c0m42, str9, A00(anonymousClass301, c0m42, str8, A00(anonymousClass301, c0m42, str7, A00(anonymousClass301, c0m42, str6, A00(anonymousClass301, c0m42, str5, A00(anonymousClass301, c0m42, str4, A00(anonymousClass301, c0m42, str3, ((C2SN) c0m42.get()).A01(str14)).A02(str14)).A03(str14)).A04(str14)).A05(str14)).A06(str14)).A07(str14)).A08(str14)).A09(str14)).A0A(str14));
            } else {
                anonymousClass301 = new AnonymousClass301();
                anonymousClass301.A04(str3, Double.valueOf(((C2SN) c273418wA02.A00.get()).A01(str14)));
                anonymousClass301.A04(str4, (Double) mapA022.get("rs_note_click_weight"));
                anonymousClass301.A04(str5, (Double) mapA022.get("rs_note_content_weight"));
                anonymousClass301.A04(str6, (Double) mapA022.get("rs_note_impression_weight"));
                anonymousClass301.A04(str7, (Double) mapA022.get("rs_note_recency_weight"));
                anonymousClass301.A04(str8, (Double) mapA022.get("rs_note_reply_weight"));
                anonymousClass301.A04(str10, (Double) mapA022.get("rs_presence_weight"));
                anonymousClass301.A04(str11, (Double) mapA022.get("rs_story_recency_weight"));
                anonymousClass301.A04("story", (Double) mapA022.get("rs_story_weight"));
                dValueOf = (Double) mapA022.get("rs_pog_interacted_weight");
                str13 = str9;
            }
        }
        anonymousClass301.A04(str13, dValueOf);
        c66712zz.A02(anonymousClass301, "weight_breakdown");
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0397  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A05(FbUserSession fbUserSession, C23917BQu c23917BQu, RankingLoggingItem rankingLoggingItem, C27174Cq5 c27174Cq5, C123755sA c123755sA, AbstractC127115ys abstractC127115ys, C125025uX c125025uX, C2QP c2qp, Integer num, Integer num2, Long l, boolean z, boolean z2, boolean z3, boolean z4) {
        C2KL c2kl;
        C81773qq c81773qq;
        Long lValueOf;
        int iIntValue;
        Integer num3;
        C2KS c2ks;
        C123765sB c123765sB;
        long j;
        AnonymousClass304 anonymousClass304;
        Map mapA02;
        C125055ua c125055ua;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        C125065ub c125065ub;
        Double dValueOf;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(num, 1);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (num != C0RG.A15 && num != C0RG.A1G && num != C0RG.A1O && num != C0RG.A02) {
            if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(num == C0RG.A00 ? z ? 36324131855291602L : 36324131855226065L : z ? 36324131855422676L : 36324131855357139L)) {
                return;
            }
        }
        int iIntValue2 = num.intValue();
        switch (iIntValue2) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                c2kl = C2KL.SINGLE_CLICK;
                break;
            default:
                c2kl = C2KL.ONE_PX_IMPRESSION;
                break;
        }
        EnumC81763qp enumC81763qp = !z2 ? EnumC81763qp.DISABLED : z ? EnumC81763qp.SELF : z3 ? EnumC81763qp.ACTIVE_NOW : z4 ? EnumC81763qp.RECENTLY_ACTIVE : EnumC81763qp.OFFLINE;
        if (c27174Cq5 != null) {
            c81773qq = new C81773qq();
            iIntValue = c27174Cq5.A00;
        } else if (abstractC127115ys == null || !(abstractC127115ys instanceof AnonymousClass348) || (num3 = ((AnonymousClass348) abstractC127115ys).A01) == null) {
            c81773qq = new C81773qq();
            if (num2 == null) {
                lValueOf = null;
                c81773qq.A06("absolute_position", lValueOf);
                if (!z && rankingLoggingItem != null) {
                    c81773qq.A07("service_id", "messenger_inbox2");
                    c81773qq.A04("score", Double.valueOf(rankingLoggingItem.A00));
                    c81773qq.A07(TraceFieldType.RequestID, rankingLoggingItem.A03);
                    String str11 = rankingLoggingItem.A02;
                    mapA02 = A02(str11);
                    InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                    if (!mapA02.isEmpty()) {
                        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA082;
                        if (mobileConfigUnsafeContext.Ac4(36324131855488213L)) {
                            boolean zAc4 = mobileConfigUnsafeContext.Ac4(36324131855881433L);
                            C56692gN c56692gNA04 = ((C56682gM) C1C7.A01(null, null, fbUserSession, 68268)).A04(c23917BQu != null ? String.valueOf(c23917BQu.A00) : String.valueOf(l));
                            C0M4 c0m4 = c2qp.A05.A00;
                            if (!((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m4.get())).Ac4(72340009615560563L) || c56692gNA04 == null) {
                                c125055ua = new C125055ua();
                                str = "active_now";
                                c125055ua.A04("active_now", (Double) mapA02.get(zAc4 ? "inbox_active_now" : "active_now_score"));
                                str2 = "note_click";
                                c125055ua.A04("note_click", (Double) mapA02.get("note_click_score"));
                                str3 = "note";
                                c125055ua.A04("note", (Double) mapA02.get("note_content_score"));
                                str4 = "note_impression";
                                c125055ua.A04("note_impression", (Double) mapA02.get("note_impression_score"));
                                str5 = "note_recency";
                                c125055ua.A04("note_recency", (Double) mapA02.get("note_recency_score"));
                                str6 = "note_reply";
                                c125055ua.A04("note_reply", (Double) mapA02.get("note_reply_score"));
                                str7 = "seen_state";
                                c125055ua.A04("seen_state", (Double) mapA02.get("pog_interacted_score"));
                                Double d = (Double) mapA02.get("presence_score");
                                str8 = PresenceStreamHandler.STREAM_NAME;
                                c125055ua.A04(PresenceStreamHandler.STREAM_NAME, d);
                                str9 = "story_recency";
                                c125055ua.A04("story_recency", (Double) mapA02.get("story_recency_score"));
                                str10 = "story_score";
                            } else {
                                c125055ua = new C125055ua();
                                str = "active_now";
                                c125055ua.A04("active_now", (Double) mapA02.get("inbox_active_now"));
                                str2 = "note_click";
                                c125055ua.A04("note_click", (Double) mapA02.get("rs_note_click_score"));
                                str3 = "note";
                                c125055ua.A04("note", (Double) mapA02.get("rs_note_content_score"));
                                str4 = "note_impression";
                                c125055ua.A04("note_impression", (Double) mapA02.get("rs_note_impression_score"));
                                c125055ua.A04("prompt", Double.valueOf(c56692gNA04.A04));
                                str5 = "note_recency";
                                c125055ua.A04("note_recency", (Double) mapA02.get("rs_note_recency_score"));
                                str6 = "note_reply";
                                c125055ua.A04("note_reply", (Double) mapA02.get("rs_note_reply_score"));
                                str7 = "seen_state";
                                c125055ua.A04("seen_state", (Double) mapA02.get(AbstractC82233rj.A00(C0RG.A0C)));
                                Double d2 = (Double) mapA02.get("rs_presence_score");
                                str8 = PresenceStreamHandler.STREAM_NAME;
                                c125055ua.A04(PresenceStreamHandler.STREAM_NAME, d2);
                                str9 = "story_recency";
                                c125055ua.A04("story_recency", (Double) mapA02.get("rs_story_recency_score"));
                                str10 = "rs_story_score";
                            }
                            String str12 = "story";
                            c125055ua.A04("story", (Double) mapA02.get(str10));
                            c81773qq.A02(c125055ua, "score_breakdown");
                            C29931Lm c29931Lm = new C29931Lm(fbUserSession, 67890);
                            String str13 = ((FbUserSessionImpl) fbUserSession).A00;
                            if (!((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m4.get())).Ac4(72340009615560563L) || l == null) {
                                c125065ub = new C125065ub();
                                dValueOf = Double.valueOf(C29931Lm.A00(c125065ub, c29931Lm, str9, C29931Lm.A00(c125065ub, c29931Lm, str8, C29931Lm.A00(c125065ub, c29931Lm, str7, C29931Lm.A00(c125065ub, c29931Lm, str6, C29931Lm.A00(c125065ub, c29931Lm, str5, C29931Lm.A00(c125065ub, c29931Lm, str4, C29931Lm.A00(c125065ub, c29931Lm, str3, C29931Lm.A00(c125065ub, c29931Lm, str2, C29931Lm.A00(c125065ub, c29931Lm, str, ((C2SN) c29931Lm.get()).A01(str13)).A02(str13)).A03(str13)).A04(str13)).A05(str13)).A06(str13)).A07(str13)).A08(str13)).A09(str13)).A0A(str13));
                                c125065ub.A04(str12, dValueOf);
                                c81773qq.A02(c125065ub, "weight_breakdown");
                            } else {
                                Map mapA022 = A02(str11);
                                C56692gN c56692gNA042 = ((C56682gM) C1C7.A01(null, null, fbUserSession, 68268)).A04(l.toString());
                                if (!mapA022.isEmpty() && c56692gNA042 != null) {
                                    c125065ub = new C125065ub();
                                    c125065ub.A04(str, Double.valueOf(((C2SN) c29931Lm.get()).A01(str13)));
                                    c125065ub.A04(str2, (Double) mapA022.get("rs_note_click_weight"));
                                    c125065ub.A04(str3, (Double) mapA022.get("rs_note_content_weight"));
                                    c125065ub.A04(str4, (Double) mapA022.get("rs_note_impression_weight"));
                                    c125065ub.A04("self_prompt", Double.valueOf(c56692gNA042.A03));
                                    c125065ub.A04("other_prompt", Double.valueOf(c56692gNA042.A02));
                                    c125065ub.A04(str5, (Double) mapA022.get("rs_note_recency_weight"));
                                    c125065ub.A04(str6, (Double) mapA022.get("rs_note_reply_weight"));
                                    c125065ub.A04(str8, (Double) mapA022.get("rs_presence_weight"));
                                    c125065ub.A04(str9, (Double) mapA022.get("rs_story_recency_weight"));
                                    c125065ub.A04("story", (Double) mapA022.get("rs_story_weight"));
                                    dValueOf = (Double) mapA022.get("rs_pog_interacted_weight");
                                    str12 = str7;
                                }
                                c125065ub.A04(str12, dValueOf);
                                c81773qq.A02(c125065ub, "weight_breakdown");
                            }
                        }
                    }
                }
                C81783qr c81783qr = new C81783qr();
                switch (iIntValue2) {
                    case 0:
                        if (c23917BQu != null) {
                            c2ks = C2KS.A0i;
                            break;
                        } else if (c125025uX == null) {
                            if (c123755sA == null) {
                                c2ks = C2KS.A12;
                                break;
                            } else {
                                c2ks = C2KS.A14;
                                break;
                            }
                        } else if (c123755sA == null) {
                            c2ks = C2KS.A16;
                            break;
                        } else {
                            c2ks = C2KS.A15;
                            break;
                        }
                    case 7:
                    case 8:
                        c2ks = C2KS.A06;
                        break;
                    case 9:
                        c2ks = C2KS.A0K;
                        break;
                    case 11:
                        c2ks = C2KS.A0d;
                        break;
                    case 12:
                        c2ks = C2KS.A0e;
                        break;
                    case 13:
                        c2ks = C2KS.A0g;
                        break;
                    case 14:
                        c2ks = C2KS.A0f;
                        break;
                }
                c81783qr.A01(c2ks, "type");
                C81793qs c81793qs = new C81793qs();
                c81793qs.A06("id", Long.valueOf(l == null ? l.longValue() : 0L));
                c81783qr.A02(c81793qs, "user");
                C81803qt c81803qt = new C81803qt();
                c81803qt.A01(enumC81763qp, "status");
                c81783qr.A02(c81803qt, PresenceStreamHandler.STREAM_NAME);
                C125075uc c125075uc = null;
                if (c125025uX != null) {
                    C125075uc c125075uc2 = new C125075uc();
                    c125075uc2.A06("first_card_id", c125025uX.A01);
                    c125075uc2.A06("bucket_id", c125025uX.A00);
                    c125075uc2.A07("card_ids_list", null);
                    c125075uc = c125075uc2;
                }
                c81783qr.A02(c125075uc, "story");
                if (c123755sA == null) {
                    c123765sB = new C123765sB();
                    j = c123755sA.A00;
                } else {
                    if (c23917BQu == null) {
                        c123765sB = null;
                        c81783qr.A02(c123765sB, "note");
                        c81783qr.A02(c81773qq, "ranking");
                        if (c27174Cq5 != null) {
                            Integer num4 = c27174Cq5.A01;
                            Integer num5 = C0RG.A00;
                            AnonymousClass305 anonymousClass305 = new AnonymousClass305();
                            anonymousClass305.A01(num4 == num5 ? EnumC81693qi.A1d : EnumC81693qi.A1L, "type");
                            c81783qr.A02(anonymousClass305, "button");
                        }
                        if (abstractC127115ys != null && (abstractC127115ys instanceof AnonymousClass348)) {
                            c81783qr.A06("num_items", Long.valueOf(((AnonymousClass348) abstractC127115ys).A02 != null ? r0.intValue() : 0L));
                        }
                        if (num == C0RG.A00) {
                            anonymousClass304 = null;
                        } else {
                            anonymousClass304 = new AnonymousClass304();
                            anonymousClass304.A01(c125025uX != null ? c123755sA != null ? C2KS.A15 : C2KS.A16 : c123755sA != null ? C2KS.A14 : C2KS.A12, "click_attribution");
                        }
                        A03(c2kl, anonymousClass304, c81783qr, abstractC127115ys, c2qp);
                    }
                    c123765sB = new C123765sB();
                    j = c23917BQu.A00;
                }
                c123765sB.A06("id", Long.valueOf(j));
                c81783qr.A02(c123765sB, "note");
                c81783qr.A02(c81773qq, "ranking");
                if (c27174Cq5 != null) {
                }
                if (abstractC127115ys != null) {
                    c81783qr.A06("num_items", Long.valueOf(((AnonymousClass348) abstractC127115ys).A02 != null ? r0.intValue() : 0L));
                }
                if (num == C0RG.A00) {
                }
                A03(c2kl, anonymousClass304, c81783qr, abstractC127115ys, c2qp);
            }
            iIntValue = num2.intValue();
        } else {
            c81773qq = new C81773qq();
            iIntValue = num3.intValue();
        }
        lValueOf = Long.valueOf(iIntValue);
        c81773qq.A06("absolute_position", lValueOf);
        if (!z) {
            c81773qq.A07("service_id", "messenger_inbox2");
            c81773qq.A04("score", Double.valueOf(rankingLoggingItem.A00));
            c81773qq.A07(TraceFieldType.RequestID, rankingLoggingItem.A03);
            String str112 = rankingLoggingItem.A02;
            mapA02 = A02(str112);
            InterfaceC90164Io interfaceC90164IoA0822 = C1CO.A08();
            if (!mapA02.isEmpty()) {
            }
        }
        C81783qr c81783qr2 = new C81783qr();
        switch (iIntValue2) {
        }
        c81783qr2.A01(c2ks, "type");
        C81793qs c81793qs2 = new C81793qs();
        c81793qs2.A06("id", Long.valueOf(l == null ? l.longValue() : 0L));
        c81783qr2.A02(c81793qs2, "user");
        C81803qt c81803qt2 = new C81803qt();
        c81803qt2.A01(enumC81763qp, "status");
        c81783qr2.A02(c81803qt2, PresenceStreamHandler.STREAM_NAME);
        C125075uc c125075uc3 = null;
        if (c125025uX != null) {
        }
        c81783qr2.A02(c125075uc3, "story");
        if (c123755sA == null) {
        }
        c123765sB.A06("id", Long.valueOf(j));
        c81783qr2.A02(c123765sB, "note");
        c81783qr2.A02(c81773qq, "ranking");
        if (c27174Cq5 != null) {
        }
        if (abstractC127115ys != null) {
        }
        if (num == C0RG.A00) {
        }
        A03(c2kl, anonymousClass304, c81783qr2, abstractC127115ys, c2qp);
    }

    public static final void A06(FbUserSession fbUserSession, RankingLoggingItem rankingLoggingItem, C123755sA c123755sA, C125025uX c125025uX, C2QP c2qp, int i, long j, boolean z, boolean z2) {
        C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(fbUserSession), "messenger_inbox_tray_conversion_click_event");
        EnumC81763qp enumC81763qp = !((C31951Xi) C273418w.A0D(c2qp.A06)).A07() ? EnumC81763qp.DISABLED : z ? EnumC81763qp.ACTIVE_NOW : z2 ? EnumC81763qp.RECENTLY_ACTIVE : EnumC81763qp.OFFLINE;
        C66672zv c66672zv = new C66672zv();
        C2KS c2ks = C2KS.A12;
        c66672zv.A01(c2ks, "type");
        C18O.A10(new AnonymousClass303(), c66672zv, Long.valueOf(j));
        C66702zy c66702zy = new C66702zy();
        c66702zy.A01(enumC81763qp, "status");
        c66672zv.A02(c66702zy, PresenceStreamHandler.STREAM_NAME);
        C66712zz c66712zz = new C66712zz();
        c66712zz.A06("absolute_position", C18N.A0l(i));
        c66712zz.A06("relative_position", C18O.A0Z());
        if (rankingLoggingItem != null) {
            double d = rankingLoggingItem.A00;
            String str = rankingLoggingItem.A03;
            if (str == null) {
                str = "";
            }
            String str2 = rankingLoggingItem.A02;
            if (str2 == null) {
                str2 = "";
            }
            c2qp.A04(c66712zz, fbUserSession, str, str2, d, j);
        }
        c66672zv.A02(c66712zz, "ranking");
        C66662zu c66662zu = new C66662zu();
        c66662zu.A01(EnumC81693qi.A0z, "type");
        c66672zv.A02(c66662zu, "button");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A0C();
            C66652zt c66652zt = new C66652zt();
            c66652zt.A01(C2KN.A0C, "major_surface");
            c66652zt.A01(C2KO.A0Z, "minor_surface");
            c66652zt.A01(EnumC131656Hr.A0D, "entry_point");
            C62112rg.A01(c66652zt, c66672zv, c62112rgA0A);
            C66632zr c66632zr = new C66632zr();
            C66642zs c66642zs = new C66642zs();
            c66642zs.A07("id", c2qp.A01());
            c66632zr.A02(c66642zs, "session");
            C66622zq c66622zq = new C66622zq();
            if (c125025uX != null) {
                c2ks = c123755sA != null ? C2KS.A15 : C2KS.A16;
            } else if (c123755sA != null) {
                c2ks = C2KS.A14;
            }
            C62112rg.A00(c2ks, c66622zq, c66632zr, c62112rgA0A);
        }
    }

    public static final void A07(FbUserSession fbUserSession, C27174Cq5 c27174Cq5, AbstractC127115ys abstractC127115ys, C2QP c2qp, Integer num, Integer num2, boolean z) {
        A05(fbUserSession, null, null, c27174Cq5, null, abstractC127115ys, null, c2qp, num, num2, 0L, false, z, false, false);
    }

    public static final void A08(FbUserSession fbUserSession, AbstractC127115ys abstractC127115ys, C2QP c2qp, Integer num, Integer num2) {
        A05(fbUserSession, null, null, null, null, abstractC127115ys, null, c2qp, num, num2, 0L, false, true, false, false);
    }

    public final void A09(EnumC81693qi enumC81693qi, C2KN c2kn, EnumC81763qp enumC81763qp, C2KS c2ks, FbUserSession fbUserSession, Long l, String str, String str2, double d, int i, long j, long j2, boolean z, boolean z2) {
        C66692zx c66692zx;
        C18O.A1Q(fbUserSession, 0, str);
        C24750yX.A0G(str2, 11);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_inbox_tray_conversion_click_event");
        C66662zu c66662zu = new C66662zu();
        c66662zu.A01(enumC81693qi, "type");
        C66712zz c66712zz = new C66712zz();
        c66712zz.A06("absolute_position", C18N.A0l(i));
        c66712zz.A06("relative_position", C18O.A0Z());
        A04(c66712zz, fbUserSession, str, str2, d, j2);
        if (A07.contains(enumC81693qi)) {
            c66692zx = null;
        } else {
            c66692zx = new C66692zx();
            c66692zx.A06("id", l);
        }
        C66672zv c66672zv = new C66672zv();
        c66672zv.A01(c2ks, "type");
        C18O.A10(new AnonymousClass303(), c66672zv, Long.valueOf(j2));
        C66682zw c66682zw = new C66682zw();
        c66682zw.A07("consistent_thread_fbid", String.valueOf(j));
        c66672zv.A02(c66682zw, "message_thread");
        c66672zv.A02(c66662zu, "button");
        c66672zv.A02(c66692zx, "note");
        C66702zy c66702zy = new C66702zy();
        c66702zy.A01(enumC81763qp, "status");
        c66672zv.A02(c66702zy, PresenceStreamHandler.STREAM_NAME);
        c66672zv.A02(c66712zz, "ranking");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A0C();
            C66652zt c66652zt = new C66652zt();
            c66652zt.A01(c2kn, "major_surface");
            c66652zt.A01(C2KO.A0i, "minor_surface");
            c66652zt.A01(EnumC131656Hr.A0D, "entry_point");
            C62112rg.A01(c66652zt, c66672zv, c62112rgA0A);
            C66632zr c66632zr = new C66632zr();
            C66642zs c66642zs = new C66642zs();
            c66642zs.A07("id", A01());
            c66632zr.A02(c66642zs, "session");
            C62112rg.A00(z ? C2KS.A15 : z2 ? C2KS.A0i : C2KS.A14, new C66622zq(), c66632zr, c62112rgA0A);
        }
    }

    public final synchronized void A0A(EnumC81693qi enumC81693qi, FbUserSession fbUserSession, Long l, String str, String str2, double d, int i, long j) {
        C66702zy c66702zy;
        C24750yX.A0G(str, 5);
        C24750yX.A0G(str2, 7);
        if (l == null) {
            c66702zy = new C66702zy();
            c66702zy.A01(EnumC81763qp.OFFLINE, "status");
        } else {
            c66702zy = new C66702zy();
            c66702zy.A01(EnumC81763qp.ACTIVE_NOW, "status");
        }
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC187008qz.A00(), C1OD.A02, "messenger_inbox_tray_conversion_click_event");
        C66662zu c66662zu = new C66662zu();
        c66662zu.A01(enumC81693qi, "type");
        C66712zz c66712zz = new C66712zz();
        c66712zz.A06("absolute_position", Long.valueOf(i));
        c66712zz.A06("relative_position", 0L);
        A04(c66712zz, fbUserSession, str, str2, d, j);
        C66672zv c66672zv = new C66672zv();
        c66672zv.A01(C2KS.A0S, "type");
        AnonymousClass303 anonymousClass303 = new AnonymousClass303();
        anonymousClass303.A06("id", Long.valueOf(j));
        c66672zv.A02(anonymousClass303, "user");
        c66672zv.A02(c66662zu, "button");
        c66672zv.A02(c66702zy, PresenceStreamHandler.STREAM_NAME);
        C66682zw c66682zw = new C66682zw();
        c66682zw.A07("consistent_thread_fbid", String.valueOf(j));
        c66672zv.A02(c66682zw, "message_thread");
        c66672zv.A02(c66712zz, "ranking");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A5q(C2KL.SINGLE_CLICK, "event_type");
            C66652zt c66652zt = new C66652zt();
            c66652zt.A01(C2KN.A0W, "major_surface");
            c66652zt.A01(C2KO.A0i, "minor_surface");
            c66652zt.A01(EnumC131656Hr.A0D, "entry_point");
            c62112rgA00.A7h(c66652zt, "surface");
            c62112rgA00.A7h(c66672zv, "target");
            C66632zr c66632zr = new C66632zr();
            C66642zs c66642zs = new C66642zs();
            c66642zs.A07("id", A01());
            c66632zr.A02(c66642zs, "session");
            C66622zq c66622zq = new C66622zq();
            c66622zq.A01(this.A01 ? C2KS.A14 : C2KS.A12, "click_attribution");
            c66632zr.A02(c66622zq, "click");
            c62112rgA00.A7h(c66632zr, "action_context");
            c62112rgA00.Beo();
        }
    }

    public final void A0B(FbUserSession fbUserSession, AbstractC127115ys abstractC127115ys, Long l, Long l2) {
        if (C18N.A1X(C1CO.A0A(fbUserSession), 2342167141069771996L)) {
            C8B3 c8b3 = new C8B3();
            c8b3.A06("first_visible_item_position", l);
            c8b3.A06("last_visible_item_position", l2);
            long jIntValue = ((AnonymousClass348) abstractC127115ys).A02 != null ? r0.intValue() : 0L;
            C81783qr c81783qr = new C81783qr();
            c81783qr.A01(C2KS.A0K, "type");
            C18O.A10(new C81793qs(), c81783qr, 0L);
            c81783qr.A06("num_items", Long.valueOf(jIntValue));
            c81783qr.A02(c8b3, "scroll");
            A03(C2KL.SCROLL, null, c81783qr, abstractC127115ys, this);
        }
    }

    public final void A0C(FbUserSession fbUserSession, Long l, Long l2) {
        if (C18N.A1X(C1CO.A0A(fbUserSession), 2342167141069771996L)) {
            C8B3 c8b3 = new C8B3();
            c8b3.A06("first_visible_item_position", l);
            c8b3.A06("last_visible_item_position", l2);
            C81783qr c81783qr = new C81783qr();
            c81783qr.A01(C2KS.A06, "type");
            C18O.A10(new C81793qs(), c81783qr, C18O.A0Z());
            c81783qr.A02(c8b3, "scroll");
            A03(C2KL.SCROLL, null, c81783qr, null, this);
        }
    }
}
