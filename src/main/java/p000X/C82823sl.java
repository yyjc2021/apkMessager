package p000X;

import android.app.ActivityManager;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.netchecker.NetChecker;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessageReactionNotification;
import com.facebook.messaging.notify.type.MessageRequestNotification;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.service.model.MarkThreadFields;
import com.facebook.messaging.service.model.SendMessageParams;
import com.facebook.push.constants.PushProperty;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.UserKey;
import com.google.common.base.Throwables;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.3sl */
/* loaded from: classes3.dex */
public final class C82823sl {
    public final C35261ff A00;
    public final C82873sr A01;
    public final C82863sq A02;
    public final NetChecker A03;
    public final C02S A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C82883ss A0H;
    public final C82913sv A0I;
    public final C27U A0J;
    public final ActivityManager.MemoryInfo A0K;
    public final Context A0L;

    public C82823sl() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0L = contextA00;
        this.A04 = (C02S) C272118f.A01(131140);
        this.A03 = (NetChecker) C272118f.A01(69482);
        this.A02 = (C82863sq) C272118f.A01(32871);
        this.A05 = C273518x.A00(69309);
        this.A06 = C273518x.A00(131160);
        this.A0D = C273518x.A00(65750);
        this.A0E = C273518x.A00(98421);
        this.A09 = C273518x.A00(68761);
        this.A01 = (C82873sr) C272118f.A01(32872);
        this.A08 = C273518x.A00(16518);
        this.A00 = (C35261ff) C272118f.A01(16661);
        this.A0H = (C82883ss) C272118f.A01(32873);
        this.A0A = C273518x.A00(68762);
        this.A0J = (C27U) C272118f.A01(16750);
        this.A0B = C273318u.A00(82985);
        this.A0K = new ActivityManager.MemoryInfo();
        this.A07 = C273518x.A00(65824);
        this.A0I = (C82913sv) C272118f.A01(32876);
        this.A0F = C273518x.A00(81927);
        this.A0G = C273518x.A00(68727);
        this.A0C = C273518x.A00(81983);
    }

    public static final ImmutableMap A00(ImmutableMap immutableMap) {
        ImmutableMap.Builder builder = new ImmutableMap.Builder();
        if (immutableMap != null) {
            Iterator it = immutableMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                String strA0j = AnonymousClass001.A0j(entryA13);
                builder.put(AbstractC10760Rg.A0Z("client_tag_", strA0j), entryA13.getValue());
            }
        }
        ImmutableMap immutableMapBuild = builder.build();
        C24750yX.A0C(immutableMapBuild);
        return immutableMapBuild;
    }

    public static final Integer A01(MessagingNotification messagingNotification) {
        PushProperty pushProperty = messagingNotification.A03;
        return C5JR.A00(pushProperty != null ? pushProperty.A04 : null);
    }

    public static final String A02(C82823sl c82823sl) {
        return String.valueOf(C273418w.A00(c82823sl.A06));
    }

    public static final String A03(C82823sl c82823sl, long j) {
        return String.valueOf(C273418w.A01(c82823sl.A0D) - j);
    }

    public static final String A04(ImmutableList immutableList) {
        if (immutableList.isEmpty()) {
            return null;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[");
        C4GG c4ggA0e = C18N.A0e(immutableList);
        boolean z = true;
        while (c4ggA0e.hasNext()) {
            String strA0h = AnonymousClass001.A0h(c4ggA0e);
            if (!z) {
                sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            }
            sbA0k.append('\"');
            sbA0k.append(strA0h);
            sbA0k.append('\"');
            z = false;
        }
        return AnonymousClass001.A0e("]", sbA0k);
    }

    public static final void A05(C69973Ik c69973Ik, Map map, boolean z) {
        AbstractC126435xG.A01(C18M.A00(2178), map, c69973Ik.A06);
        AbstractC126435xG.A01(C18M.A00(1991), map, c69973Ik.A02);
        AbstractC126435xG.A01(C18M.A00(2222), map, c69973Ik.A05);
        AbstractC126435xG.A01(C18M.A00(958), map, c69973Ik.A00);
        AbstractC126435xG.A01(C18M.A00(2141), map, c69973Ik.A04);
        AbstractC126435xG.A01(C18M.A00(1458), map, c69973Ik.A01);
        AbstractC126435xG.A01(C18M.A00(2118), map, c69973Ik.A03);
        ImmutableList immutableList = c69973Ik.A07;
        if (!immutableList.isEmpty()) {
            map.put(C18M.A00(955), A04(immutableList));
        }
        if (z) {
            ImmutableListMultimap immutableListMultimap = c69973Ik.A08;
            if (immutableListMultimap.isEmpty()) {
                return;
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("[");
            for (Object obj : immutableListMultimap.keySet()) {
                for (Object obj2 : immutableListMultimap.AWR(obj)) {
                    sbA0k.append("{\"");
                    AnonymousClass001.A1H(sbA0k, obj);
                    sbA0k.append("\":\"");
                    AnonymousClass001.A1H(sbA0k, obj2);
                    sbA0k.append("\"}");
                    sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                }
            }
            String strA0e = AnonymousClass001.A0e("]", sbA0k);
            C24750yX.A0C(strA0e);
            map.put("type_source_map", strA0e);
        }
    }

    public static final void A06(ThreadKey threadKey, Map map) {
        C2M9 c2m9;
        String strValueOf;
        String str;
        if (threadKey == null || (c2m9 = threadKey.A06) == null) {
            return;
        }
        int iOrdinal = c2m9.ordinal();
        if (iOrdinal == 1 || iOrdinal == 23) {
            strValueOf = String.valueOf(threadKey.A04);
            str = "thread_fbid";
        } else if (iOrdinal == 0) {
            strValueOf = String.valueOf(threadKey.A02);
            str = "user_fbid";
        } else {
            if (iOrdinal != 6) {
                return;
            }
            strValueOf = String.valueOf(threadKey.A04);
            str = "sms_tid";
        }
        map.put(str, strValueOf);
    }

    public static final void A07(C82823sl c82823sl, PushProperty pushProperty, String str, String str2) {
        double dA03 = AbstractC064005y.A03(c82823sl.A0L) / 1.073741824E9d;
        String str3 = (0.0d > dA03 || dA03 > 0.75d) ? (75.0d > dA03 || dA03 > 100.0d) ? (100.0d > dA03 || dA03 > 150.0d) ? (150.0d > dA03 || dA03 > 200.0d) ? (200.0d > dA03 || dA03 > 300.0d) ? (300.0d > dA03 || dA03 > 400.0d) ? "4+ gb" : "3-4 gb" : "2-3 gb" : "1.5-2 gb" : "1-1.5 gb" : "0.75-1 gb" : "0-0.75 gb";
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c82823sl.A08), "notif_debug");
        boolean zIsSampled = c62112rgA0A.isSampled();
        if (pushProperty == null) {
            if (!zIsSampled) {
                return;
            }
            c62112rgA0A.A7f("type", str);
            c62112rgA0A.A7f("debug_info", str2);
        } else {
            if (!zIsSampled) {
                return;
            }
            c62112rgA0A.A7f("debug_info", str2);
            c62112rgA0A.A7f("message_id", pushProperty.A0A);
            c62112rgA0A.A7f("notif_type", pushProperty.A0D);
            c62112rgA0A.A7f("push_id", pushProperty.A0C);
            c62112rgA0A.A7f(Property.SYMBOL_Z_ORDER_SOURCE, pushProperty.A04.toString());
            c62112rgA0A.A7f("type", str);
            c62112rgA0A.A7f("sender_id", pushProperty.A0H);
            c62112rgA0A.A7f("delivery_id", pushProperty.A08);
            c62112rgA0A.A7f("ram_class", str3);
            c62112rgA0A.A5N("is_memory_low", Boolean.valueOf(c82823sl.A0K.lowMemory));
            c62112rgA0A.A7f(AnonymousClass000.A00(123), ((FbNetworkManager) C273418w.A0D(c82823sl.A07)).A0H());
        }
        c62112rgA0A.Beo();
    }

    private final void A08(MessagingNotification messagingNotification, String str, C08Q c08q, boolean z) {
        String str2;
        String str3;
        String str4;
        String strA00;
        String string = EnumC110885Ia.A03.toString();
        PushProperty pushProperty = messagingNotification.A03;
        if (C24750yX.areEqual(string, pushProperty == null ? null : pushProperty.A04.toString())) {
            if (messagingNotification instanceof NewMessageNotification) {
                NewMessageNotification newMessageNotification = (NewMessageNotification) messagingNotification;
                String strA05 = newMessageNotification.A05();
                if (strA05 == null || (strA00 = C4IP.A00(strA05)) == null) {
                    return;
                }
                c08q.invoke(strA00, strA05, newMessageNotification.A06, newMessageNotification.A05);
                ((C94424bR) this.A0B.A00.get()).A04(null, "secure_message", "notif_displayed", strA00, null, strA05, null, null, null, null);
                str4 = newMessageNotification.A04;
                str3 = newMessageNotification.A06;
            } else if (messagingNotification instanceof MessageReactionNotification) {
                MessageReactionNotification messageReactionNotification = (MessageReactionNotification) messagingNotification;
                String str5 = messageReactionNotification.A02.A1f;
                String str6 = messageReactionNotification.A05;
                if (str5 == null || str6 == null) {
                    str2 = "try to log reaction notification but msg id or notification id is null";
                    C18960nH.A0G("MessagesReliabilityLogger", str2);
                    return;
                } else {
                    str3 = messageReactionNotification.A07;
                    c08q.invoke(str5, str6, str3, messageReactionNotification.A06);
                    ((C94424bR) this.A0B.A00.get()).A04(null, "secure_message", "notif_displayed", str5, null, str6, null, null, null, "Reaction notification");
                    str4 = messageReactionNotification.A02.A1r;
                }
            } else {
                if (!(messagingNotification instanceof MessageRequestNotification)) {
                    return;
                }
                MessageRequestNotification messageRequestNotification = (MessageRequestNotification) messagingNotification;
                String str7 = messageRequestNotification.A01;
                String str8 = messageRequestNotification.A04;
                if (str7 == null || str8 == null) {
                    str2 = "tried to log message request notification but msg id or notification id is null";
                    C18960nH.A0G("MessagesReliabilityLogger", str2);
                    return;
                } else {
                    str3 = messageRequestNotification.A05;
                    c08q.invoke(str7, str8, str3, null);
                    ((C94424bR) this.A0B.A00.get()).A04(null, "secure_message_request", "notif_displayed", str7, null, str8, null, null, null, "Message request notification");
                    str4 = messageRequestNotification.A03;
                }
            }
            ((C4A1) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 98567)).A02(str4, str3, !z, str);
        }
    }

    private final void A09(Map map) {
        C2R7 c2r7 = new C2R7(AbstractC93724aA.A00(422));
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            c2r7.A0E(AnonymousClass001.A0j(entryA13), (String) entryA13.getValue());
        }
        this.A01.A03(c2r7);
    }

    public final void A0A(FbUserSession fbUserSession, C23941BRs c23941BRs, MessagingNotification messagingNotification, Integer num, String str, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(num, 3);
        if (z) {
            AbstractC31411Sq.A00().CHy(AbstractC126435xG.A00(messagingNotification), C0RG.A00, str);
        } else {
            AbstractC31411Sq.A00().CI0(AbstractC126435xG.A00(messagingNotification), num);
        }
        A08(messagingNotification, str, new C1279060t(fbUserSession, this, str), true);
        A0G(c23941BRs, messagingNotification, str, z);
    }

    public final void A0B(FbUserSession fbUserSession, C23941BRs c23941BRs, NewMessageNotification newMessageNotification, Integer num, String str, String str2) {
        C24750yX.A0H(fbUserSession, 0, newMessageNotification);
        if (newMessageNotification.A06()) {
            A07(this, ((MessagingNotification) newMessageNotification).A03, str, str2);
            A0A(fbUserSession, c23941BRs, newMessageNotification, num, str, false);
        }
    }

    public final void A0C(FbUserSession fbUserSession, C23941BRs c23941BRs, NewMessageNotification newMessageNotification, String str, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(newMessageNotification, 2);
        if (newMessageNotification.A06()) {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("type", str);
            HashMap mapA03 = newMessageNotification.A03();
            C24750yX.A0C(mapA03);
            mapA0w.putAll(mapA03);
            A09(mapA0w);
            if (z) {
                A0A(fbUserSession, c23941BRs, newMessageNotification, C0RG.A00, str, true);
            }
        }
    }

    public final void A0D(FbUserSession fbUserSession, C69973Ik c69973Ik, FQP fqp, SendMessageParams sendMessageParams, String str, long j, boolean z) {
        FQP fqp2 = fqp;
        C18O.A1M(fbUserSession, 0, fqp2);
        Message message = sendMessageParams.A05;
        C24750yX.A0B(message);
        String strA0Z = AbstractC10760Rg.A0Z("messaging_send_", str);
        ImmutableMap immutableMapA00 = A00(message.A1B);
        String[] strArr = new String[28];
        String str2 = message.A1q;
        String strA00 = C18M.A00(574);
        String strValueOf = String.valueOf(message.A04);
        String strA002 = C18M.A00(2107);
        String strValueOf2 = String.valueOf(j);
        String strA003 = C18M.A00(406);
        String string = fqp2.failedMessage.A08().A02.toString();
        String message2 = fqp2.getMessage();
        String strA02 = A02(this);
        String strA004 = C18M.A00(103);
        String string2 = Boolean.toString(z);
        String strA005 = C3DY.A00(C0RG.A01);
        String strA006 = C18M.A00(1898);
        NetChecker netChecker = this.A03;
        System.arraycopy(new String[]{"offline_threading_id", str2, strA00, strValueOf, strA002, strValueOf2, strA003, string, "error_message", message2, "current_time", strA02, strA004, string2, "channel", strA005, strA006, String.valueOf(netChecker.A0C), C18M.A00(1452), String.valueOf(netChecker.A0B), AnonymousClass000.A00(31), String.valueOf(sendMessageParams.A01), "first_send_delta", A03(this, sendMessageParams.A03), "first_message_first_send_delta", A03(this, sendMessageParams.A02), AnonymousClass000.A00(48)}, 0, strArr, 0, 27);
        System.arraycopy(new String[]{this.A0H.A01(fbUserSession, message)}, 0, strArr, 27, 1);
        HashMap mapA00 = C82863sq.A00(strArr);
        if (!immutableMapA00.isEmpty()) {
            mapA00.putAll(immutableMapA00);
        }
        A06(message.A0V, mapA00);
        A05(c69973Ik, mapA00, false);
        C02Q c02q = this.A04.A01;
        C02Q c02q2 = C02Q.PUBLIC;
        String strA007 = AnonymousClass000.A00(10);
        Throwable cause = fqp2;
        if (c02q != c02q2) {
            mapA00.put(strA007, AbstractC059703u.A00(cause));
        } else if (fqp2.getCause() instanceof NullPointerException) {
            cause = fqp2.getCause();
            mapA00.put(strA007, AbstractC059703u.A00(cause));
        }
        this.A01.A06(strA0Z, "failed", null, null, null, mapA00);
    }

    public final void A0E(FbUserSession fbUserSession, C69973Ik c69973Ik, SendMessageParams sendMessageParams, Integer num, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(num, 4);
        Message message = sendMessageParams.A05;
        C24750yX.A0B(message);
        C82863sq c82863sq = this.A02;
        HashMap mapA00 = C82863sq.A00("offline_threading_id", message.A1q, "current_time", A02(this), C18M.A00(103), Boolean.toString(z), "channel", C3DY.A00(num), AnonymousClass000.A00(31), String.valueOf(sendMessageParams.A01), "first_send_delta", A03(this, sendMessageParams.A03), "first_message_first_send_delta", A03(this, sendMessageParams.A02), AnonymousClass000.A00(48), this.A0H.A01(fbUserSession, message));
        A06(message.A0V, mapA00);
        A05(c69973Ik, mapA00, true);
        c82863sq.A01(mapA00);
        this.A01.A0C("msg_send_attempted", mapA00);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0F(FbUserSession fbUserSession, MessagingNotification messagingNotification, String str, int i) {
        String str2;
        String str3;
        String string;
        String str4;
        String str5;
        String str6;
        String str7;
        C4MI c4miA02;
        boolean z;
        C62112rg c62112rgA0A;
        Long l;
        String string2;
        PushProperty pushProperty = messagingNotification.A03;
        if (pushProperty != null) {
            str2 = pushProperty.A0C;
            str3 = pushProperty.A0A;
            EnumC110885Ia enumC110885Ia = pushProperty.A04;
            if (enumC110885Ia != null) {
                string = enumC110885Ia.toString();
            }
            str4 = pushProperty.A0D;
            str5 = pushProperty.A09;
            str6 = pushProperty.A0I;
            str7 = pushProperty.A0F;
            this.A00.A00(StringFormatUtil.formatStrLocaleSafe("%s-%s-%s", "add_to_tray", string, str4));
            C2L6 c2l6A0H = ((C47P) C273418w.A0D(this.A0E)).A0H();
            if (str != null) {
                c2l6A0H.A0r("call_tag", str);
            }
            if (i != 0) {
                c2l6A0H.A0n("call_id", i);
            }
            c4miA02 = messagingNotification.A02();
            if (c4miA02 != null) {
                c2l6A0H.A0r("played_sound", String.valueOf(c4miA02.A02));
                c2l6A0H.A0r("vibrated", String.valueOf(c4miA02.A06));
                c2l6A0H.A0r("flashed_led", String.valueOf(c4miA02.A01));
            }
            z = messagingNotification instanceof NewMessageNotification;
            if (z) {
                NewMessageNotification newMessageNotification = (NewMessageNotification) messagingNotification;
                if (C273418w.A0D(((C5y6) C273418w.A0D(this.A09)).A00) == C02P.A0Q && C18N.A1X(C1CO.A08(), 36316233410358235L)) {
                    C126785y7 c126785y7 = (C126785y7) C273418w.A0D(this.A0A);
                    Message message = newMessageNotification.A0I;
                    C24750yX.A0B(message);
                    C63T c63tA03 = c126785y7.A03(fbUserSession, message);
                    if (c63tA03 != null) {
                        c2l6A0H.A0r("media_preview_mime", c63tA03.toString());
                    }
                }
            }
            String strA03 = C24750yX.A03(c2l6A0H);
            c62112rgA0A = C18O.A0A(C273418w.A03(this.A08), C18M.A00(1906));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("debug_info", strA03);
                c62112rgA0A.A7f(AbstractC93724aA.A00(1021), messagingNotification.A02.toString());
                c62112rgA0A.A7f("push_id", str2);
                c62112rgA0A.A7f(Property.SYMBOL_Z_ORDER_SOURCE, string);
                c62112rgA0A.A7f("notif_type", str4);
                c62112rgA0A.A7f("message_id", str3);
                c62112rgA0A.A7f("sender_id", pushProperty != null ? pushProperty.A0H : null);
                c62112rgA0A.A7f("delivery_id", pushProperty != null ? pushProperty.A08 : null);
                c62112rgA0A.Beo();
            }
            if (C24750yX.areEqual(EnumC110885Ia.A03.toString(), pushProperty != null ? null : pushProperty.A04.toString())) {
                ((C94424bR) C273418w.A0D(this.A0B)).A04(A01(messagingNotification), C18M.A00(1939), "notif_displayed", str3, pushProperty != null ? pushProperty.A0G : null, str2, str5, str6, str7, messagingNotification.A02.toString());
            } else {
                String strA00 = AbstractC126435xG.A00(messagingNotification);
                if (z && C4IA.A03(((NewMessageNotification) messagingNotification).A0I)) {
                    AbstractC31411Sq.A00().CHz(strA00);
                } else if (C24750yX.areEqual(str4, "generic_foreground")) {
                    HR8 hr8A00 = AbstractC872243y.A00();
                    if (str2 == null) {
                        str2 = "empty wapid";
                    }
                    hr8A00.C7j(str2);
                    if (C18N.A1X(C1CO.A03(), 72342423385613073L) && z && C24750yX.areEqual(((NewMessageNotification) messagingNotification).A08.get("envelope_type"), "media")) {
                        AbstractC31411Sq.A00().CHx(str3);
                    }
                } else {
                    AbstractC31411Sq.A00().CHx(strA00);
                }
            }
            A08(messagingNotification, null, new C44053Kpp(1, this, fbUserSession, messagingNotification), false);
            if (!z && (l = ((NewMessageNotification) messagingNotification).A03) != null && (string2 = l.toString()) != null) {
                ((C94334bD) C273418w.A0D(this.A0G)).A00(AnonymousClass641.A0U, str3, string2, true);
                return;
            }
            C110905Ic c110905Ic = (C110905Ic) C273418w.A0D(this.A0F);
            C1BN.A09();
            C110905Ic.A04(c110905Ic, pushProperty, null);
        }
        str2 = null;
        str3 = null;
        string = null;
        if (pushProperty == null) {
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
        } else {
            str4 = pushProperty.A0D;
            str5 = pushProperty.A09;
            str6 = pushProperty.A0I;
            str7 = pushProperty.A0F;
        }
        this.A00.A00(StringFormatUtil.formatStrLocaleSafe("%s-%s-%s", "add_to_tray", string, str4));
        C2L6 c2l6A0H2 = ((C47P) C273418w.A0D(this.A0E)).A0H();
        if (str != null) {
        }
        if (i != 0) {
        }
        c4miA02 = messagingNotification.A02();
        if (c4miA02 != null) {
        }
        z = messagingNotification instanceof NewMessageNotification;
        if (z) {
        }
        String strA032 = C24750yX.A03(c2l6A0H2);
        c62112rgA0A = C18O.A0A(C273418w.A03(this.A08), C18M.A00(1906));
        if (c62112rgA0A.isSampled()) {
        }
        if (C24750yX.areEqual(EnumC110885Ia.A03.toString(), pushProperty != null ? null : pushProperty.A04.toString())) {
        }
        A08(messagingNotification, null, new C44053Kpp(1, this, fbUserSession, messagingNotification), false);
        if (!z) {
        }
        C110905Ic c110905Ic2 = (C110905Ic) C273418w.A0D(this.A0F);
        C1BN.A09();
        C110905Ic.A04(c110905Ic2, pushProperty, null);
    }

    public final void A0G(C23941BRs c23941BRs, MessagingNotification messagingNotification, String str, boolean z) {
        NewMessageNotification newMessageNotification;
        Long l;
        String string;
        if (!(messagingNotification instanceof NewMessageNotification) || (l = (newMessageNotification = (NewMessageNotification) messagingNotification).A03) == null || (string = l.toString()) == null) {
            ((C110905Ic) C273418w.A0D(this.A0F)).A09(messagingNotification.A03, str);
            return;
        }
        C94334bD c94334bD = (C94334bD) C273418w.A0D(this.A0G);
        String strA05 = messagingNotification instanceof MessageReactionNotification ? ((MessageReactionNotification) messagingNotification).A02.A1f : newMessageNotification.A05();
        if (!z) {
            c94334bD.A00(c23941BRs, strA05, string, false);
            return;
        }
        Integer numValueOf = null;
        try {
            numValueOf = Integer.valueOf(Integer.parseInt(string));
        } catch (NumberFormatException unused) {
        }
        if (!c94334bD.A01 || c23941BRs == null || strA05 == null || strA05.length() == 0 || numValueOf == null) {
            return;
        }
        c94334bD.A00.markMessageDropped(strA05, numValueOf.intValue(), c23941BRs.A01);
    }

    public final void A0H(Message message) {
        this.A01.A0C("msg_error_retry_selected", C82863sq.A00("offline_threading_id", message.A1q, "send_error", message.A08().A02.serializedString));
    }

    public final void A0I(Message message, ThreadKey threadKey, EnumC83273tb enumC83273tb, String str, boolean z) {
        UserKey userKey;
        if (threadKey != null) {
            C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) this.A08.A00.get()), C1OD.A02, "messenger_notification_actions");
            if (c62112rgA00.isSampled()) {
                c62112rgA00.A7f("thread", threadKey.A0z());
                c62112rgA00.A7f("action", str);
                if (message != null) {
                    c62112rgA00.A7f("offlineThreadId", message.A1q);
                    ParticipantInfo participantInfo = message.A0L;
                    c62112rgA00.A7f("messageId", message.A1f);
                    if (participantInfo != null && (userKey = participantInfo.A0G) != null) {
                        String str2 = userKey.f3830id;
                        C24750yX.A0C(str2);
                        c62112rgA00.A6X("sender_id", Long.valueOf(Long.parseLong(str2)));
                    }
                }
                c62112rgA00.A7f("info", z ? "success" : "failed");
                if (enumC83273tb != null) {
                    c62112rgA00.A7f("notification_type", enumC83273tb.toString());
                }
                c62112rgA00.Beo();
            }
        }
    }

    public final void A0J(ThreadKey threadKey, String str, String str2) {
        String strA0g;
        C24750yX.A0G(str2, 2);
        String strA02 = A02(this);
        if (threadKey == null || (strA0g = C18O.A0g(threadKey)) == null) {
            strA0g = "";
        }
        this.A01.A0C("msg_send_waterfall", C82863sq.A00("offline_threading_id", str2, "waterfall_event", str, "current_time", strA02, "thread_key", strA0g));
    }

    public final void A0K(ThreadKey threadKey, String str, String str2, String str3, Throwable th) {
        String strA0g;
        C24750yX.A0J(str2, str3);
        String string = Throwables.getRootCause(th).toString();
        String str4 = "";
        if (string == null) {
            string = "";
        }
        String strA02 = A02(this);
        if (threadKey != null && (strA0g = C18O.A0g(threadKey)) != null) {
            str4 = strA0g;
        }
        this.A01.A0C("msg_send_waterfall", C82863sq.A00("offline_threading_id", str2, "waterfall_event", str, "current_time", strA02, "thread_key", str4, "error_message", StringFormatUtil.formatStrLocaleSafe("error_message: %s, addition_info: %s", string, str3)));
    }

    public final void A0L(MessagingNotification messagingNotification, String str) {
        A07(this, messagingNotification.A03, str, null);
    }

    public final void A0M(MessagingNotification messagingNotification, String str, String str2) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("type", str);
        HashMap mapA03 = messagingNotification.A03();
        C24750yX.A0C(mapA03);
        mapA0w.putAll(mapA03);
        if (str2 != null) {
            mapA0w.put("debug_info", str2);
        }
        A09(mapA0w);
    }

    public final void A0N(MarkThreadFields markThreadFields, Integer num, Integer num2) {
        C18Q.A0W(num, markThreadFields, num2);
        this.A01.A0C("mark_thread", C82863sq.A00("mark_type", C3KF.A00(num), "state", String.valueOf(markThreadFields.A07), "channel", C3DY.A00(num2)));
    }

    public final void A0O(PushProperty pushProperty, String str, String str2) {
        ((C110905Ic) C273418w.A0D(this.A0F)).A08(pushProperty, str);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("type", str);
        mapA0w.putAll(pushProperty.A00());
        if (str2 != null) {
            mapA0w.put("debug_info", str2);
        }
        A09(mapA0w);
    }
}
