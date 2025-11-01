package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.6q2 */
/* loaded from: classes4.dex */
public final class C145146q2 {
    public ThreadKey A00;
    public NavigationTrigger A01;
    public boolean A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;

    public C145146q2(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A04 = C273318u.A00(81982);
        this.A03 = fbUserSession;
        this.A05 = C273518x.A00(67500);
        this.A06 = C273518x.A00(83206);
    }

    private final ThreadParticipant A00(ThreadSummary threadSummary) {
        String str = ((FbUserSessionImpl) this.A03).A02;
        C4GG it = threadSummary.A1B.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            ThreadParticipant threadParticipant = (ThreadParticipant) it.next();
            String str2 = threadParticipant.A05.A0G.f3830id;
            if (str2 != null && !str2.equals(str)) {
                return threadParticipant;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:411:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x035d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C145146q2 c145146q2, ThreadKey threadKey, ThreadSummary threadSummary, NavigationTrigger navigationTrigger, ImmutableList immutableList, int i, int i2) throws JSONException, NumberFormatException {
        String strA0C;
        int i3;
        C2w4 c2w4;
        int i4;
        Long lValueOf;
        long jA0w;
        ParticipantInfo participantInfo;
        String str;
        int i5;
        if ((!c145146q2.A02 || i == 14 || i == 13 || i == 17 || i == 18 || i == 15 || i == 16) && threadKey != null) {
            if (threadKey.equals(c145146q2.A00)) {
                if (navigationTrigger == null) {
                    return;
                }
            } else {
                if (navigationTrigger == null) {
                    return;
                }
                String strA0C2 = navigationTrigger.A0C();
                C24750yX.A0C(strA0C2);
                if (!AbstractC18130li.A0V(strA0C2, "thread_list:montage_composer_header_item", false)) {
                    String strA0C3 = navigationTrigger.A0C();
                    C24750yX.A0C(strA0C3);
                    if (!AbstractC18130li.A0V(strA0C3, "thread_list:horizontal_tile_item", false)) {
                        String strA0C4 = navigationTrigger.A0C();
                        C24750yX.A0C(strA0C4);
                        if (!AbstractC18130li.A0V(strA0C4, "thread_list:close_connection_item", false)) {
                            return;
                        }
                    }
                }
            }
            String str2 = navigationTrigger.A07;
            if (str2 == null || (strA0C = navigationTrigger.A0C()) == null || strA0C.length() == 0) {
                return;
            }
            String strA0C5 = navigationTrigger.A0C();
            C24750yX.A0C(strA0C5);
            if (!AbstractC18130li.A0V(strA0C5, "friends_tab_active_thread", false) && !AbstractC18130li.A0V(strA0C5, "friends_tab_recently_active_trigger", false) && !AbstractC18130li.A0V(strA0C5, "thread_list:horizontal_tile_item", false) && !AbstractC18130li.A0V(strA0C5, "thread_list:close_connection_item", false) && !AbstractC18130li.A0V(strA0C5, "thread_list:montage_composer_header_item", false)) {
                if (A02(navigationTrigger) && A02(navigationTrigger)) {
                    ImmutableMap immutableMap = navigationTrigger.A04;
                    C24750yX.A0C(immutableMap);
                    if (threadKey.A1L()) {
                        i5 = 7;
                    } else {
                        i5 = 1;
                        if (C24750yX.areEqual(immutableMap.getOrDefault("an", ""), ConstantsKt.CAMERA_ID_FRONT)) {
                            i5 = 8;
                        }
                    }
                    int i6 = C24750yX.areEqual(immutableMap.getOrDefault("ut", ""), "26") ? 26 : 2;
                    long jA0w2 = threadKey.A0w();
                    String str3 = (String) immutableMap.getOrDefault("anrp", "-1");
                    String str4 = (String) immutableMap.getOrDefault("rp", "-1");
                    String str5 = (String) immutableMap.getOrDefault("ap", "-1");
                    String str6 = (String) immutableMap.getOrDefault("r", "");
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    String str7 = ((FbUserSessionImpl) c145146q2.A03).A02;
                    if (threadSummary != null) {
                        C4GG c4ggA0e = C18N.A0e(threadSummary.A1B);
                        while (c4ggA0e.hasNext()) {
                            ParticipantInfo participantInfo2 = AbstractC93734aB.A0j(c4ggA0e).A05;
                            String str8 = participantInfo2.A0G.f3830id;
                            if (str8 != null && !str8.equals(str7)) {
                                arrayListA0t.add(str8);
                                arrayListA0t2.add(participantInfo2.A08.equals(C1CR.A05) ? EnumC1079154t.INSTAGRAM : EnumC1079154t.FACEBOOK);
                            }
                            if (jA0w2 == -1 && str8 != null) {
                                jA0w2 = Long.parseLong(str8);
                            }
                        }
                    }
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "msg_active_now_conversion");
                    int i7 = threadKey.A15() ? 2 : 0;
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A6X("target_id", Long.valueOf(jA0w2));
                        C62112rg.A07(c62112rgA0A, "target_type", i5);
                        C62112rg.A07(c62112rgA0A, "unit_type", i6);
                        C24750yX.A0F(str3);
                        c62112rgA0A.A7f("an_relative_position", str3);
                        C24750yX.A0F(str4);
                        c62112rgA0A.A7f("inbox_relative_position", str4);
                        C62112rg.A07(c62112rgA0A, "conversion_type", i);
                        c62112rgA0A.A7f(TraceFieldType.RequestID, str6);
                        c62112rgA0A.A7u("recipient_ids", arrayListA0t);
                        c62112rgA0A.A7u("recipient_interop_types", arrayListA0t2);
                        c62112rgA0A.A7f("absolute_position", str5);
                        C62112rg.A07(c62112rgA0A, TraceFieldType.TransportType, i7);
                        c62112rgA0A.Beo();
                        c145146q2.A02 = true;
                        return;
                    }
                    return;
                }
                return;
            }
            FbUserSession fbUserSession = c145146q2.A03;
            try {
                JSONObject jSONObjectA18 = C18N.A18(str2);
                if (jSONObjectA18.getInt("tt") > -1) {
                    if (jSONObjectA18.getInt("ut") == 1 || jSONObjectA18.getInt("ut") == 24 || jSONObjectA18.getInt("ut") == 68) {
                        if (threadKey.A1L()) {
                            i3 = 7;
                        } else {
                            int i8 = jSONObjectA18.getInt("tt");
                            i3 = 2;
                            if (i8 != 2) {
                                i3 = 7;
                                if (i8 != 7) {
                                    i3 = 9;
                                    if (i8 != 9) {
                                        i3 = 17;
                                        if (i8 != 17) {
                                            i3 = 14;
                                            if (i8 != 14) {
                                                i3 = 15;
                                                if (i8 != 15) {
                                                    throw AbstractC10760Rg.A03(AbstractC76793hO.A00(21), i8);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        String strA0C6 = navigationTrigger.A0C();
                        C24750yX.A0C(strA0C6);
                        if (!AbstractC18130li.A0V(strA0C6, "thread_list:close_connection_item", false)) {
                            String string = jSONObjectA18.getString("item_presence");
                            C24750yX.A0C(string);
                            int iHashCode = string.hashCode();
                            if (iHashCode == 3387192) {
                                if (string.equals("none")) {
                                    c2w4 = C2w4.NONE;
                                }
                                throw AbstractC10760Rg.A04("Unknown presence type value: ", string);
                            }
                            if (iHashCode == 74462717) {
                                if (string.equals(C18M.A00(111))) {
                                    c2w4 = C2w4.RECENTLY_ACTIVE;
                                }
                                throw AbstractC10760Rg.A04("Unknown presence type value: ", string);
                            }
                            if (iHashCode == 2044290589 && string.equals("active_now")) {
                                c2w4 = C2w4.ACTIVE_NOW;
                            }
                            throw AbstractC10760Rg.A04("Unknown presence type value: ", string);
                        }
                        c2w4 = C2w4.CLOSE_CONNECTION;
                        if (jSONObjectA18.getInt("ut") == 1) {
                            i4 = 1;
                        } else {
                            i4 = 68;
                            if (jSONObjectA18.getInt("ut") != 68) {
                                i4 = 24;
                            }
                        }
                        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36324131856012507L);
                        String strA00 = AbstractC76793hO.A00(178);
                        if (zAc4) {
                            lValueOf = jSONObjectA18.has(strA00) ? Long.valueOf(jSONObjectA18.getLong(strA00)) : null;
                        } else if (jSONObjectA18.getLong(strA00) != -1) {
                            lValueOf = Long.valueOf(jSONObjectA18.getLong(strA00));
                        }
                        boolean zA0W = ThreadKey.A0W(threadKey);
                        if (!zA0W) {
                            jA0w = threadKey.A0w();
                        } else if (threadSummary != null) {
                            ThreadParticipant threadParticipantA00 = c145146q2.A00(threadSummary);
                            jA0w = (threadParticipantA00 == null || (participantInfo = threadParticipantA00.A05) == null || (str = participantInfo.A0G.f3830id) == null) ? -1L : Long.parseLong(str);
                        } else if (immutableList.size() >= 1) {
                            jA0w = AbstractC93734aB.A09(((C5W0) immutableList.get(0)).A06);
                        }
                        String strValueOf = String.valueOf(jSONObjectA18.getInt("anrp"));
                        String strValueOf2 = String.valueOf(jSONObjectA18.getInt("rp"));
                        String string2 = jSONObjectA18.getString("r");
                        double d = jSONObjectA18.getDouble("rs");
                        String string3 = jSONObjectA18.getString("rfv");
                        Long lValueOf2 = (i == 13 || jSONObjectA18.getLong("note_id") == -1) ? null : Long.valueOf(jSONObjectA18.getLong("note_id"));
                        Long lValueOf3 = jSONObjectA18.getLong("story_id") == -1 ? null : Long.valueOf(jSONObjectA18.getLong("story_id"));
                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                        if (threadSummary != null) {
                            String str9 = ((FbUserSessionImpl) fbUserSession).A02;
                            C4GG c4ggA0e2 = C18N.A0e(threadSummary.A1B);
                            while (c4ggA0e2.hasNext()) {
                                ParticipantInfo participantInfo3 = AbstractC93734aB.A0j(c4ggA0e2).A05;
                                String str10 = participantInfo3.A0G.f3830id;
                                if (str10 != null && !str10.equals(str9)) {
                                    arrayListA0t3.add(str10);
                                    arrayListA0t4.add(participantInfo3.A08.equals(C1CR.A05) ? EnumC1079154t.INSTAGRAM : EnumC1079154t.FACEBOOK);
                                }
                            }
                        } else if (zA0W && !immutableList.isEmpty()) {
                            C4GG c4ggA0e3 = C18N.A0e(immutableList);
                            while (c4ggA0e3.hasNext()) {
                                String str11 = ((C5W0) c4ggA0e3.next()).A06;
                                C24750yX.A0C(str11);
                                arrayListA0t3.add(str11);
                                arrayListA0t4.add(EnumC1079154t.FACEBOOK);
                            }
                        }
                        C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), "msg_active_now_conversion");
                        int i9 = threadKey.A15() ? 2 : 0;
                        C152947Df c152947Df = new C152947Df();
                        c152947Df.A06("note_id", lValueOf2);
                        String strA002 = C18M.A00(1904);
                        JSONArray jSONArray = jSONObjectA18.getJSONArray(strA002);
                        C24750yX.A0C(jSONArray);
                        c152947Df.A08(strA002, C0FA.A0K(jSONArray));
                        if (c62112rgA0A2.isSampled()) {
                            if (i == 1) {
                                if (mobileConfigUnsafeContext.Ac4(36324131855750359L)) {
                                    if (i2 == 5) {
                                        ((C2QP) C273418w.A0D(c145146q2.A05)).A0A(EnumC81693qi.A0H, fbUserSession, lValueOf, string2, string3, d, Integer.parseInt(strValueOf2), jA0w);
                                    } else if (i2 == 10) {
                                        ((C2QP) C273418w.A0D(c145146q2.A05)).A0A(EnumC81693qi.A20, fbUserSession, lValueOf, string2, string3, d, Integer.parseInt(strValueOf2), jA0w);
                                    }
                                }
                            } else if (i == 0 && mobileConfigUnsafeContext.Ac4(36324131855619286L)) {
                                ((C2QP) C273418w.A0D(c145146q2.A05)).A0A(EnumC81693qi.A1f, fbUserSession, lValueOf, string2, string3, d, Integer.parseInt(strValueOf2), jA0w);
                            }
                            c62112rgA0A2.A6X("target_id", Long.valueOf(jA0w));
                            C62112rg.A07(c62112rgA0A2, "target_type", i3);
                            C62112rg.A07(c62112rgA0A2, "unit_type", i4);
                            c62112rgA0A2.A7f("an_relative_position", strValueOf);
                            c62112rgA0A2.A7f("inbox_relative_position", strValueOf2);
                            C62112rg.A07(c62112rgA0A2, "conversion_type", i);
                            c62112rgA0A2.A7f(TraceFieldType.RequestID, string2);
                            c62112rgA0A2.A7u("recipient_ids", arrayListA0t3);
                            c62112rgA0A2.A7u("recipient_interop_types", arrayListA0t4);
                            c62112rgA0A2.A5q(c2w4, "item_presence");
                            c62112rgA0A2.A6X(strA00, lValueOf);
                            C62112rg.A07(c62112rgA0A2, TraceFieldType.TransportType, i9);
                            c62112rgA0A2.A6X("note_id", lValueOf2);
                            c62112rgA0A2.A6X("story_id", lValueOf3);
                            c62112rgA0A2.A7h(c152947Df, "item_note");
                            c62112rgA0A2.Beo();
                            c145146q2.A02 = true;
                        }
                        if (ThreadKey.A0q(threadKey) || threadKey.A12()) {
                            String str12 = XplatRemoteAsset.UNKNOWN;
                            if (i4 == 1) {
                                str12 = "tab";
                            } else if (i4 == 24) {
                                str12 = "inbox";
                            }
                            if (i == 1) {
                                C81393qD c81393qD = (C81393qD) C273418w.A0D(c145146q2.A04);
                                if (C18N.A1X(C104234uA.A00(C81393qD.A01(c81393qD)), 72341444131625884L)) {
                                    C81393qD.A02(fbUserSession, c81393qD, str12, "an", string2, 8, -1, 3, jA0w);
                                }
                            }
                        }
                    }
                }
            } catch (JSONException e) {
                C18960nH.A0M("ActiveNowConversionLogger", "Failed converting extraData string %s for active now logging", e, str2);
            }
        }
    }

    public static final boolean A02(NavigationTrigger navigationTrigger) {
        Object orDefault;
        String strA0C = navigationTrigger.A0C();
        C24750yX.A0C(strA0C);
        if (!AbstractC18130li.A0V(strA0C, "thread_list:thread", false)) {
            return false;
        }
        ImmutableMap immutableMap = navigationTrigger.A04;
        C24750yX.A0C(immutableMap);
        if (!immutableMap.containsKey("an")) {
            return false;
        }
        if ((C24750yX.areEqual(immutableMap.get("an"), ConstantsKt.CAMERA_ID_BACK) || immutableMap.containsKey("lat")) && (orDefault = immutableMap.getOrDefault("ut", null)) != null) {
            return orDefault.equals("26") || orDefault.equals("2");
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(EnumC131656Hr enumC131656Hr, C2KN c2kn, ThreadKey threadKey, ThreadSummary threadSummary, NavigationTrigger navigationTrigger, Boolean bool, int i) throws JSONException, NumberFormatException {
        String str;
        EnumC81763qp enumC81763qp;
        long jA0w;
        ThreadParticipant threadParticipantA00;
        ParticipantInfo participantInfo;
        String str2;
        C24750yX.A0G(enumC131656Hr, 5);
        if (navigationTrigger != null && (str = navigationTrigger.A07) != null) {
            FbUserSession fbUserSession = this.A03;
            if (C18N.A1X(C1CO.A08(), 36324131855946970L)) {
                Long lValueOf = null;
                EnumC81693qi enumC81693qi = i != 13 ? i != 14 ? i != 17 ? i != 18 ? null : EnumC81693qi.A1n : EnumC81693qi.A0w : EnumC81693qi.A1R : EnumC81693qi.A1f;
                JSONObject jSONObjectA18 = C18N.A18(str);
                if (i != 13 && jSONObjectA18.getLong("note_id") != -1) {
                    lValueOf = Long.valueOf(jSONObjectA18.getLong("note_id"));
                }
                if (((C31951Xi) C273418w.A0D(this.A06)).A07()) {
                    String string = jSONObjectA18.getString("item_presence");
                    enumC81763qp = C24750yX.areEqual(string, "active_now") ? EnumC81763qp.ACTIVE_NOW : C24750yX.areEqual(string, C18M.A00(111)) ? EnumC81763qp.RECENTLY_ACTIVE : EnumC81763qp.OFFLINE;
                } else {
                    enumC81763qp = EnumC81763qp.DISABLED;
                }
                long jA0w2 = threadKey == null ? -1L : ThreadKey.A0W(threadKey) ? threadKey.A01 : threadKey.A0w();
                if (ThreadKey.A0W(threadKey)) {
                    jA0w = (threadSummary == null || (threadParticipantA00 = A00(threadSummary)) == null || (participantInfo = threadParticipantA00.A05) == null || (str2 = participantInfo.A0G.f3830id) == null) ? -1L : Long.parseLong(str2);
                    int i2 = jSONObjectA18.getInt("rp");
                    boolean zA1N = AnonymousClass001.A1N((jSONObjectA18.getLong("story_id") > (-1L) ? 1 : (jSONObjectA18.getLong("story_id") == (-1L) ? 0 : -1)));
                    String strA00 = C18M.A00(1905);
                    long j = jSONObjectA18.getLong(strA00) != -1 ? 0L : jSONObjectA18.getLong(strA00);
                    String string2 = jSONObjectA18.getString("r");
                    double d = jSONObjectA18.getDouble("rs");
                    String string3 = jSONObjectA18.getString("rfv");
                    if (enumC81693qi != null) {
                        C2QP c2qp = (C2QP) C273418w.A0D(this.A05);
                        C2KS c2ks = C2KS.A0S;
                        c2qp.A09(enumC81693qi, c2kn, enumC81763qp, c2ks, fbUserSession, lValueOf, string2, string3, d, i2, jA0w2, jA0w, zA1N, false);
                        C81433qH c81433qH = (C81433qH) AbstractC29061Hl.A06(fbUserSession, 83211);
                        C2KN c2kn2 = C2KN.A05;
                        boolean zA1W = C18O.A1W(c2kn, c2kn2);
                        C2KO c2ko = C2KO.A05;
                        C2KL c2kl = C2KL.SINGLE_CLICK;
                        if (!zA1W) {
                            c2kn2 = C2KN.A0N;
                        }
                        C81433qH.A01(enumC81693qi, enumC131656Hr, c2kn2, c2ko, null, enumC81763qp, c2ks, null, c2kl, c81433qH, bool, Integer.valueOf(i2), lValueOf, null, jA0w, j, jA0w2, zA1N);
                    }
                } else {
                    if (threadKey != null) {
                        jA0w = threadKey.A0w();
                    }
                    int i22 = jSONObjectA18.getInt("rp");
                    boolean zA1N2 = AnonymousClass001.A1N((jSONObjectA18.getLong("story_id") > (-1L) ? 1 : (jSONObjectA18.getLong("story_id") == (-1L) ? 0 : -1)));
                    String strA002 = C18M.A00(1905);
                    if (jSONObjectA18.getLong(strA002) != -1) {
                    }
                    String string22 = jSONObjectA18.getString("r");
                    double d2 = jSONObjectA18.getDouble("rs");
                    String string32 = jSONObjectA18.getString("rfv");
                    if (enumC81693qi != null) {
                    }
                }
            }
        }
        A01(this, threadKey, threadSummary, navigationTrigger, ImmutableList.m410of(), i, 0);
    }

    public final void A04(ThreadKey threadKey, ThreadSummary threadSummary, NavigationTrigger navigationTrigger, ImmutableList immutableList, int i) throws JSONException, NumberFormatException {
        if (C7BJ.A00.contains(Integer.valueOf(i))) {
            NavigationTrigger navigationTrigger2 = this.A01;
            if (navigationTrigger2 == null) {
                navigationTrigger2 = navigationTrigger;
            }
            A01(this, threadKey, threadSummary, navigationTrigger2, immutableList, 1, i);
        }
    }
}
