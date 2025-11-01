package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.messages.ProfileRange;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.push.flags.ServerMessageAlertFlags;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.messaging.service.model.NewMessageResult;
import com.facebook.push.constants.PushProperty;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Queue;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class GD6 {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C90254Jb A03;
    public C45E A04;
    public C82823sl A05;
    public G1P A06;
    public C34592Gc3 A07;
    public C32719Fa4 A08;
    public C56H A09;
    public InterfaceC36352HPd[] A0A;

    private final NewMessageNotification A00(NewMessageResult newMessageResult) throws JSONException {
        ThreadCustomization threadCustomizationBIp;
        ThreadSummary threadSummary = newMessageResult.A03;
        Message message = newMessageResult.A01;
        C24750yX.A0C(message);
        EnumC110885Ia enumC110885Ia = EnumC110885Ia.A0M;
        String str = message.A1f;
        C28051Cd c28051Cd = GHV.A05;
        ParticipantInfo participantInfo = message.A0L;
        PushProperty pushProperty = new PushProperty(enumC110885Ia, null, null, threadSummary != null ? threadSummary.A1Y : null, str, str, null, participantInfo != null ? participantInfo.A0G.f3830id : null, null, null, null, null, null, null, null, newMessageResult.hashCode(), 0L, 0L, 0L, false);
        if (threadSummary != null) {
            EnumC28011By enumC28011By = EnumC28011By.A0M;
            EnumC28011By enumC28011By2 = threadSummary.A0c;
            if (enumC28011By != enumC28011By2) {
                C82823sl.A07(this.A05, pushProperty, "dcpe_not_inbox", enumC28011By2 != null ? enumC28011By2.name() : null);
                return null;
            }
        }
        G1P g1p = this.A06;
        synchronized (g1p) {
            if (str != null) {
                Set set = g1p.A01;
                if (!set.add(str)) {
                    C82823sl.A07(this.A05, pushProperty, "dcpe_dup_message", null);
                    return null;
                }
                Queue queue = g1p.A00;
                queue.add(str);
                if (queue.size() > 100) {
                    set.remove(queue.poll());
                }
            }
            EnumC32462FLe enumC32462FLe = EnumC32462FLe.A09;
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            for (InterfaceC36352HPd interfaceC36352HPd : this.A0A) {
                EnumC32462FLe enumC32462FLeAEk = interfaceC36352HPd.AEk(this.A00, newMessageResult);
                C24750yX.A0F(enumC32462FLeAEk);
                C24750yX.A0G(enumC32462FLeAEk, 1);
                if (enumC32462FLe.priority <= enumC32462FLeAEk.priority) {
                    enumC32462FLe = enumC32462FLeAEk;
                }
                try {
                    jSONObjectA15.put(interfaceC36352HPd.name(), enumC32462FLeAEk.namee);
                } catch (JSONException unused) {
                }
            }
            int iOrdinal = enumC32462FLe.ordinal();
            ServerMessageAlertFlags serverMessageAlertFlags = (iOrdinal == 4 || iOrdinal == 1) ? ServerMessageAlertFlags.A04 : (iOrdinal == 5 || iOrdinal == 2) ? ServerMessageAlertFlags.A05 : ServerMessageAlertFlags.A06;
            this.A09.A00(this.A00, message);
            if (EnumC32462FLe.A08 != enumC32462FLe) {
                ImmutableList immutableList = message.A16;
                if (immutableList != null) {
                    Iterator<E> it = immutableList.iterator();
                    while (it.hasNext()) {
                        if (C24750yX.areEqual(AbstractC133786Qd.A00(C0RG.A0Y), ((ProfileRange) it.next()).type)) {
                        }
                    }
                }
                if (serverMessageAlertFlags == ServerMessageAlertFlags.A06) {
                    ThreadSummary threadSummary2 = newMessageResult.A03;
                    long j = threadSummary2 == null ? -1L : threadSummary2.A0O;
                    long jAxM = this.A07.A00.AxM(GHV.A03, 0L);
                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                    try {
                        jSONObjectA152.put("decision", enumC32462FLe);
                        jSONObjectA152.put("rules", jSONObjectA15);
                        jSONObjectA152.put("numUnread", j);
                        jSONObjectA152.put("lastWebActive", jAxM);
                    } catch (JSONException unused2) {
                    }
                    C82823sl.A07(this.A05, pushProperty, "dcpe_rule_suppress", C24750yX.A03(jSONObjectA152));
                }
                C90254Jb c90254Jb = this.A03;
                ThreadSummary threadSummary3 = newMessageResult.A03;
                if (threadSummary3 == null) {
                    threadCustomizationBIp = ThreadCustomization.A03;
                } else {
                    threadCustomizationBIp = threadSummary3.BIp();
                    C24750yX.A0C(threadCustomizationBIp);
                }
                return c90254Jb.A02(message, threadCustomizationBIp, serverMessageAlertFlags, pushProperty);
            }
            return null;
        }
    }

    public final NewMessageNotification A01(NewMessageResult newMessageResult) {
        ThreadKey threadKey;
        String strA0z;
        C02M.A05("NotificationEngine.createNotification", -2013356978);
        if (((C2AO) C273418w.A0D(this.A02)).A0B()) {
            return null;
        }
        try {
            NewMessageNotification newMessageNotificationA00 = A00(newMessageResult);
            C02M.A00(-20006290);
            if (newMessageNotificationA00 == null || !C18N.A1X(C1CO.A08(), 36314073042460738L)) {
                return newMessageNotificationA00;
            }
            Message message = newMessageResult.A01;
            C24750yX.A0C(message);
            C32719Fa4 c32719Fa4 = this.A08;
            if (GHV.A00(message, c32719Fa4.A02) || (threadKey = message.A0V) == null || (strA0z = threadKey.A0z()) == null) {
                return newMessageNotificationA00;
            }
            C4JC c4jcA06 = GHV.A00.A06(strA0z);
            C24750yX.A0C(c4jcA06);
            long j = message.A05;
            GE5 ge5 = c32719Fa4.A01;
            if (j <= ge5.A00(c4jcA06)) {
                return newMessageNotificationA00;
            }
            ge5.A03(c4jcA06, Long.toString(j));
            return newMessageNotificationA00;
        } catch (Throwable th) {
            C02M.A00(-448239345);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00be  */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(FetchThreadResult fetchThreadResult) {
        C17700kr c17700kr;
        String str;
        String str2;
        String str3;
        ThreadKey threadKey;
        C24750yX.A0G(fetchThreadResult, 0);
        FbUserSession fbUserSession = this.A00;
        if (!C18N.A1X(C1CO.A08(), 36314073042460738L) || ((C2AO) C273418w.A0D(this.A02)).A0B()) {
            return;
        }
        C32719Fa4 c32719Fa4 = this.A08;
        MessagesCollection messagesCollection = fetchThreadResult.A03;
        c32719Fa4.A00.A00();
        if (messagesCollection != null) {
            ImmutableList immutableList = messagesCollection.A01;
            if (immutableList.isEmpty() || (threadKey = AbstractC93734aB.A0i(immutableList, 0).A0V) == null) {
                c17700kr = C17700kr.A00;
            } else {
                C4JC c4jcA06 = GHV.A00.A06(AbstractC93734aB.A14(threadKey));
                C24750yX.A0C(c4jcA06);
                GE5 ge5 = c32719Fa4.A01;
                long jA00 = ge5.A00(c4jcA06);
                if (jA00 < 0) {
                    long j = AbstractC93734aB.A0i(immutableList, 0).A05;
                    jA00 = c32719Fa4.A03.get();
                    if (jA00 == -1) {
                        jA00 = c32719Fa4.A01.A00(GHV.A01);
                    }
                    if (jA00 == -1 && c32719Fa4.A03.compareAndSet(-1L, j)) {
                        c32719Fa4.A01.A03(GHV.A01, Long.toString(j));
                    }
                }
                if (jA00 >= 0) {
                    ?? A0t = AnonymousClass001.A0t();
                    long jMax = 0;
                    for (int iA06 = ECF.A06(immutableList); -1 < iA06; iA06--) {
                        Message messageA0i = AbstractC93734aB.A0i(immutableList, iA06);
                        C24750yX.A0C(messageA0i);
                        if (!GHV.A00(messageA0i, c32719Fa4.A02) && messageA0i.A05 > jA00) {
                            A0t.add(messageA0i);
                            jMax = Math.max(jMax, messageA0i.A05);
                        }
                    }
                    c17700kr = A0t;
                    if (jMax > 0) {
                        ge5.A03(c4jcA06, Long.toString(jMax));
                        c17700kr = A0t;
                    }
                }
            }
        }
        Iterator it = c17700kr.iterator();
        while (it.hasNext()) {
            NewMessageNotification newMessageNotificationA00 = A00(new NewMessageResult(EnumC94414bQ.A06, (Message) it.next(), null, fetchThreadResult.A05, 0L));
            if (newMessageNotificationA00 != null) {
                this.A04.BmW(newMessageNotificationA00);
                C5JV c5jv = (C5JV) C273418w.A0D(this.A01);
                PushProperty pushProperty = ((MessagingNotification) newMessageNotificationA00).A03;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_business_snapshot_notification_impression");
                if (C5JV.A04(c5jv)) {
                    if (pushProperty == null || (str = pushProperty.A0D) == null) {
                        str = "";
                    }
                    if (C5JV.A05(c5jv, str) && c62112rgA0A.isSampled()) {
                        C62112rg.A06(c62112rgA0A, AbstractC93724aA.A00(31));
                        ES6 es6 = new ES6();
                        if (pushProperty == null || (str2 = pushProperty.A0A) == null) {
                            str2 = "";
                        }
                        es6.A07(AbstractC93724aA.A00(186), str2);
                        if (pushProperty == null || (str3 = pushProperty.A0D) == null) {
                            str3 = "";
                        }
                        es6.A07("notification_type", str3);
                        c62112rgA0A.A7h(es6, "event_data");
                        c62112rgA0A.A6X("page_id", C5JV.A00(fbUserSession));
                        c62112rgA0A.Beo();
                    }
                }
            }
        }
    }
}
