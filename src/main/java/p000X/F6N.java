package p000X;

import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessengerCallLogProperties;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.rtc.calllog.database.api.RtcCallLogInfo;
import com.facebook.messaging.service.model.NewMessageResult;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Optional;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableBiMap;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class F6N extends F6Z {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C101054ni A04;
    public C100654n3 A05;
    public C34682Gda A06;
    public C34589Gc0 A07;
    public C34444GSs A08;
    public GQV A09;
    public String A0A;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:292:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x03ad  */
    @Override // p000X.F6Z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bundle A0g(ThreadSummary threadSummary, C34199GCc c34199GCc) throws Throwable {
        String str;
        C35827H3r c35827H3r;
        int i;
        Executor executorA0E;
        Runnable runnableC36040HCi;
        ThreadSummary threadSummaryA0D = threadSummary;
        H3Z h3z = (H3Z) C32394FEw.A00((C32394FEw) c34199GCc.A02, 17);
        ThreadKey threadKeyA01 = this.A09.A01(h3z.messageMetadata.threadKey);
        if (threadSummary == null) {
            Boolean bool = h3z.messageMetadata.skipBumpThread;
            if (bool != null) {
                boolean z = bool.booleanValue();
                if (z && (threadSummaryA0D = this.A04.A0D(threadKeyA01)) == null) {
                    return C18N.A0G();
                }
            }
        }
        if ("messenger_call_log".equals(h3z.type)) {
            Map map = h3z.untypedData;
            String str2 = h3z.messageMetadata.messageId;
            if (!threadKeyA01.A1L()) {
                ((C34684Gdc) this.A03.get()).A05(new RtcCallLogInfo(threadKeyA01, str2, this.A0A.equals(map.get("caller_id")) ? 1 : 2, "missed_call".equals(map.get("event")) ? 2 : 1, ECH.A00(ConstantsKt.CAMERA_ID_BACK.equals(map.get("video")) ? 1 : 0), Long.parseLong((String) Optional.fromNullable(map.get(AbstractC165597oP.A00(432))).mo10or(ConstantsKt.CAMERA_ID_FRONT)), AnonymousClass001.A07(Optional.fromNullable(h3z.messageMetadata.timestamp).mo10or(C18O.A0Z()))));
            } else if (C18M.A00(449).equals(map.get("event"))) {
                String strA0c = AnonymousClass001.A0c(AbstractC165597oP.A00(631), map);
                boolean zContains = false;
                if (!TextUtils.isEmpty(strA0c) && strA0c.length() > 2) {
                    zContains = AbstractC29281Ij.A07(strA0c.replace("[", "").replace("]", ""), ',').contains(this.A0A);
                }
                C34684Gdc c34684Gdc = (C34684Gdc) this.A03.get();
                if (zContains) {
                    FbUserSession fbUserSessionA03 = C1BN.A03();
                    executorA0E = C273418w.A0E(c34684Gdc.A02);
                    runnableC36040HCi = new HEA(fbUserSessionA03, threadKeyA01, c34684Gdc);
                } else {
                    executorA0E = C273418w.A0E(c34684Gdc.A02);
                    runnableC36040HCi = new RunnableC36040HCi(threadKeyA01, c34684Gdc);
                }
                executorA0E.execute(runnableC36040HCi);
            }
        }
        EnumC94414bQ enumC94414bQ = EnumC94414bQ.A06;
        C34444GSs c34444GSs = this.A08;
        FbUserSession fbUserSession = this.A00;
        String strAVe = GraphQLStringDefUtil.A00().AVe(AbstractC93724aA.A00(57), h3z.type);
        ImmutableBiMap immutableBiMap = GenericAdminMessageInfo.A0P;
        GenericAdminMessageInfo.AdProperties adProperties = null;
        String str3 = null;
        GenericAdminMessageExtensibleData genericAdminMessageExtensibleDataAKS = null;
        Integer numA00 = null;
        Integer numA002 = null;
        String str4 = null;
        boolean zEquals = false;
        int i2 = 0;
        String str5 = null;
        String str6 = null;
        boolean z2 = false;
        FLW flw = null;
        int i3 = 0;
        String str7 = null;
        String str8 = null;
        boolean z3 = false;
        String str9 = null;
        String str10 = null;
        int i4 = 0;
        String str11 = null;
        String str12 = null;
        Integer numA003 = null;
        boolean zEquals2 = true;
        Map map2 = h3z.untypedData;
        if (map2 != null) {
            Iterator itA12 = AnonymousClass001.A12(map2);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                String lowerCase = AnonymousClass001.A0j(entryA13).toLowerCase(Locale.US);
                String strA0i = AnonymousClass001.A0i(entryA13);
                if (lowerCase.equals("theme_color")) {
                    if (!AbstractC29281Ij.A09(strA0i)) {
                        i4 = (int) Long.parseLong(strA0i, 16);
                    }
                } else if (lowerCase.equals("should_show_icon")) {
                    zEquals2 = ConstantsKt.CAMERA_ID_BACK.equals(strA0i);
                } else if (lowerCase.equals("gradient")) {
                    str6 = strA0i;
                } else if (lowerCase.equals("thread_icon")) {
                    str11 = strA0i;
                } else if (lowerCase.equals("nickname")) {
                    str7 = strA0i;
                } else if (lowerCase.equals("participant_id")) {
                    str10 = strA0i;
                } else if (lowerCase.equals("ttl")) {
                    i3 = Integer.parseInt(strA0i);
                } else if (lowerCase.equals("event")) {
                    str8 = strA0i;
                } else if (lowerCase.equals(C18M.A00(55))) {
                    str9 = strA0i;
                } else if (lowerCase.equals(AbstractC93724aA.A00(1181))) {
                    if (strA0i != null) {
                        z3 = false;
                        if (strA0i.equalsIgnoreCase(ConstantsKt.CAMERA_ID_BACK)) {
                        }
                    }
                    z3 = true;
                } else if (lowerCase.equals("is_video_call")) {
                    z3 = Boolean.parseBoolean(strA0i);
                } else if (lowerCase.equals("game_type")) {
                    str5 = strA0i;
                } else if (lowerCase.equals("score")) {
                    try {
                        i2 = Integer.parseInt(strA0i);
                    } catch (NumberFormatException unused) {
                    }
                } else if (lowerCase.equals("new_high_score")) {
                    zEquals = ConstantsKt.CAMERA_ID_BACK.equals(strA0i);
                } else if (lowerCase.equals("joinable_event")) {
                    FLW[] flwArrValues = FLW.values();
                    int length = flwArrValues.length;
                    while (true) {
                        if (i >= length) {
                            flw = FLW.UNKNOWN;
                            break;
                        }
                        flw = flwArrValues[i];
                        i = flw.serverEventName.equals(strA0i) ? 0 : i + 1;
                    }
                } else if (lowerCase.equals("thread_joinable_promotion_text")) {
                    z2 = Boolean.parseBoolean(strA0i);
                } else if (lowerCase.equals("token_ent_id_string")) {
                    str12 = strA0i;
                } else if (lowerCase.equals("user_action_type")) {
                    numA003 = FiK.A00(Integer.parseInt(strA0i));
                } else if (lowerCase.equals("cta_text")) {
                    str3 = strA0i;
                } else if (lowerCase.equals("user_subscription_management_action_type")) {
                    numA00 = AbstractC33085Fjh.A00(Integer.parseInt(strA0i));
                } else if (lowerCase.equals("user_mute_management_action_type")) {
                    numA002 = AbstractC33087Fjj.A00(Integer.parseInt(strA0i));
                } else if (lowerCase.equals("game_id")) {
                    str4 = strA0i;
                }
            }
            InterfaceC36415HRq interfaceC36415HRqA07 = GenericAdminMessageExtensibleData.A07(strAVe);
            if (interfaceC36415HRqA07 != null) {
                interfaceC36415HRqA07.AKS(map2);
            }
            String strA0t = AbstractC93744aC.A0t("ad_preferences_url", map2);
            String strA0t2 = AbstractC93744aC.A0t("ad_hide_uri", map2);
            String strA0t3 = AbstractC93744aC.A0t("ad_reporting_uri", map2);
            String strA0t4 = AbstractC93744aC.A0t("ad_help_uri", map2);
            String strA0t5 = AbstractC93744aC.A0t("ad_client_token", map2);
            String strA0t6 = AbstractC93744aC.A0t("ad_id", map2);
            String strA0t7 = AbstractC93744aC.A0t("ad_properties", map2);
            if (!Platform.stringIsNullOrEmpty(strA0t)) {
                int i5 = 0;
                if (!Platform.stringIsNullOrEmpty(strA0t7)) {
                    try {
                        JSONArray jSONArray = new JSONArray(strA0t7);
                        int i6 = 0;
                        while (i5 < jSONArray.length()) {
                            try {
                                if ("OFFSITE_AD".equals(GraphQLStringDefUtil.A00().AVe("GraphQLMessengerAdPropertyType", jSONArray.getString(i5)))) {
                                    i6 = 1;
                                }
                                i5++;
                            } catch (JSONException unused2) {
                                i5 = i6;
                            }
                        }
                        i5 = i6;
                    } catch (JSONException unused3) {
                    }
                }
                adProperties = new GenericAdminMessageInfo.AdProperties(strA0t, strA0t2, strA0t3, strA0t4, strA0t5, strA0t6, i5);
            }
            Map map3 = h3z.untypedData;
            InterfaceC36415HRq interfaceC36415HRqA072 = GenericAdminMessageExtensibleData.A07(strAVe);
            genericAdminMessageExtensibleDataAKS = interfaceC36415HRqA072 == null ? null : interfaceC36415HRqA072.AKS(map3);
        }
        GenericAdminMessageInfo genericAdminMessageInfoA00 = AbstractC33152Fkp.A00(genericAdminMessageExtensibleDataAKS, adProperties, flw, numA00, numA002, numA003, strAVe, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, i2, i3, i4, zEquals, z2, z3, false, zEquals2);
        C5QF c5qfA02 = C34444GSs.A02(threadSummaryA0D, h3z.messageMetadata);
        c5qfA02.A0D = genericAdminMessageInfoA00;
        if ("MESSENGER_CALL_LOG".equals(genericAdminMessageInfoA00.A09)) {
            H5E h5e = h3z.messageMetadata;
            String str13 = h5e.adminText;
            long jLongValue = h5e.timestamp.longValue();
            GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfoA00.A03;
            if (genericAdminMessageExtensibleData == null) {
                genericAdminMessageExtensibleData = null;
            }
            Preconditions.checkNotNull(genericAdminMessageExtensibleData);
            MessengerCallLogProperties messengerCallLogProperties = (MessengerCallLogProperties) genericAdminMessageExtensibleData;
            String str14 = messengerCallLogProperties.A07;
            if (!AbstractC29281Ij.A0B(str14, "one_on_one_call_ended")) {
                boolean z4 = AbstractC29281Ij.A0B(str14, "missed_call");
                if (z4) {
                    C6GM c6gmA00 = A5J.A00(fbUserSession, messengerCallLogProperties, null, str13, null, jLongValue);
                    c5qfA02.A05(C2A9.A07);
                    C5QF.A00(c5qfA02, null);
                    c5qfA02.A02(c6gmA00);
                } else {
                    C6GM c6gmA002 = AbstractC202899js.A00(messengerCallLogProperties, str13, null, jLongValue);
                    c5qfA02.A05(C2A9.A0B);
                    C5QF.A00(c5qfA02, null);
                    c5qfA02.A02(c6gmA002);
                }
            }
        } else {
            c5qfA02.A05(C2A9.A04);
        }
        Message messageA0g = AbstractC93734aB.A0g(c5qfA02);
        C34444GSs.A05(messageA0g, c34444GSs, fbUserSession).A01(messageA0g, EnumC182358i5.SYNC_PROTOCOL_ADMIN_TEXT_MESSAGE_DELTA);
        if (c34444GSs.A01.get() == C02P.A0j) {
            FTH fth = (FTH) C1C7.A04(fbUserSession, 100254);
            GenericAdminMessageExtensibleData genericAdminMessageExtensibleData2 = genericAdminMessageInfoA00.A03;
            if (genericAdminMessageExtensibleData2 == null) {
                genericAdminMessageExtensibleData2 = null;
            }
            if (genericAdminMessageExtensibleData2 instanceof MessengerCallLogProperties) {
                MessengerCallLogProperties messengerCallLogProperties2 = (MessengerCallLogProperties) genericAdminMessageExtensibleData2;
                if (AbstractC93744aC.A0b(66271) != null && (str = messengerCallLogProperties2.A07) != null && str.equals("missed_call")) {
                    H5E h5e2 = h3z.messageMetadata;
                    long jLongValue2 = h5e2.actorFbId.longValue();
                    long j = Long.parseLong(((UserKey) AbstractC93744aC.A0b(66271)).f3830id);
                    ThreadKey threadKeyA012 = fth.A00.A01(h5e2.threadKey);
                    String str15 = h5e2.messageId;
                    long jLongValue3 = h5e2.timestamp.longValue();
                    RtcCallLogInfo rtcCallLogInfo = new RtcCallLogInfo(threadKeyA012, str15, jLongValue2 == j ? 1 : 2, 2, ECH.A00(messengerCallLogProperties2.A09 ? 1 : 0), messengerCallLogProperties2.A00, jLongValue3);
                    H5E h5e3 = h3z.messageMetadata;
                    if (h5e3 != null && (c35827H3r = h5e3.threadKey) != null && c35827H3r.otherUserFbId != null) {
                        c34444GSs.A05.A05(rtcCallLogInfo);
                    }
                }
            }
        }
        NewMessageResult newMessageResultA0O = this.A05.A0O(ECG.A0b(enumC94414bQ, messageA0g, C18P.A0D(this.A02)), AbstractC33389Foi.A00(h3z.messageMetadata), c34199GCc.A00, true);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("newMessageResult", newMessageResultA0O);
        H5E h5e4 = h3z.messageMetadata;
        if (h5e4 != null && Boolean.TRUE.equals(h5e4.shouldBuzzDevice)) {
            C34682Gda c34682Gda = this.A06;
            C06D.A02(newMessageResultA0O);
            c34682Gda.A07(newMessageResultA0O);
        }
        if (newMessageResultA0O != null) {
            threadSummaryA0D = newMessageResultA0O.A03;
        }
        C06D.A02(threadSummaryA0D);
        ThreadSummary threadSummaryA0M = this.A05.A0M(threadSummaryA0D, Boolean.valueOf("messenger_call_log".equals(h3z.type) && "missed_call".equals(h3z.untypedData.get("event")) && (threadSummaryA0D.A2J || threadSummaryA0D.A0O == 1)));
        if (threadSummaryA0M == null) {
            return bundleA0G;
        }
        bundleA0G.putParcelable("isAllUnreadMessageMissedCallXmaThreadSummary", threadSummaryA0M);
        return bundleA0G;
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        NewMessageResult newMessageResultA0a = ECG.A0a(bundle);
        if (newMessageResultA0a != null) {
            ECF.A0g(this.A01).A0C(newMessageResultA0a, AbstractC33389Foi.A00(((H3Z) C32394FEw.A00((C32394FEw) c34199GCc.A02, 17)).messageMetadata), c34199GCc.A00);
            C34589Gc0.A00(newMessageResultA0a.A01.A0V, this.A07);
        }
        ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "isAllUnreadMessageMissedCallXmaThreadSummary");
        if (threadSummaryA0o != null) {
            ECK.A1T(this.A01, threadSummaryA0o);
        }
    }
}
