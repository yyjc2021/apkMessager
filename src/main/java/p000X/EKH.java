package p000X;

import com.facebook.assistant.stella.ipc.common.model.StellaInboxMessage;
import com.facebook.assistant.stella.ipc.common.model.StellaInboxThread;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.contacts.graphql.Contact;
import com.facebook.contacts.server.FetchContactsResult;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.messaging.service.model.FetchUnreadMessageResult;
import com.facebook.user.model.User;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EKH implements Function {

    /* renamed from: $t */
    public final int f1677$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public EKH(int i, Object obj, Object obj2, Object obj3) {
        this.f1677$t = i;
        this.A00 = obj3;
        this.A02 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        ImmutableList immutableListBuild;
        EKM ekm;
        ImmutableList immutableListM410of;
        String str;
        C51b c51b;
        DataSourceIdentifier dataSourceIdentifier;
        String strError;
        switch (this.f1677$t) {
            case 0:
                ImmutableCollection immutableCollection = (ImmutableCollection) obj;
                if (immutableCollection == null) {
                    throw AnonymousClass001.A0T("Failed to load user");
                }
                HashMap mapA0w = AnonymousClass001.A0w();
                C4GG it = immutableCollection.iterator();
                while (it.hasNext()) {
                    User userA0Z = C18N.A0Z(it);
                    mapA0w.put(userA0Z.A0n, ((C36611i3) this.A01).A0A((ThreadSummary) this.A02, userA0Z));
                }
                return mapA0w;
            case 1:
                EDX edx = (EDX) this.A00;
                Collection collection = (Collection) this.A01;
                ImmutableList.Builder builder = ImmutableList.builder();
                ImmutableList.Builder builder2 = ImmutableList.builder();
                C4GG it2 = ((ImmutableCollection) obj).iterator();
                while (it2.hasNext()) {
                    User user = (User) it2.next();
                    if (!user.A0r.A00(74) && user.A02() == C2MA.NOT_BLOCKED) {
                        if (collection.contains(user.A0n)) {
                            builder.add((Object) user);
                        } else {
                            builder2.add((Object) user);
                        }
                    }
                }
                EKF ekf = new EKF(builder.build());
                EDY edy = edx.A05;
                ImmutableList immutableListBuild2 = builder2.build();
                if (immutableListBuild2.isEmpty()) {
                    ekm = EKM.A02;
                } else {
                    ImmutableMap.Builder builderA15 = ECF.A15();
                    C4GG it3 = immutableListBuild2.iterator();
                    while (it3.hasNext()) {
                        User user2 = (User) it3.next();
                        builderA15.put(user2.A17, edy.A00.AvK(user2.A0n));
                    }
                    ImmutableMap immutableMapBuild = builderA15.build();
                    if (immutableListBuild2.isEmpty()) {
                        immutableListBuild = ImmutableList.m410of();
                    } else {
                        ImmutableList.Builder builder3 = ImmutableList.builder();
                        C4GG it4 = immutableListBuild2.iterator();
                        while (it4.hasNext()) {
                            User user3 = (User) it4.next();
                            if (immutableMapBuild.containsKey(user3.A17)) {
                                builder3.add((Object) user3);
                            }
                        }
                        immutableListBuild = builder3.build();
                    }
                    ekm = new EKM(immutableListBuild, immutableMapBuild);
                }
                C32663FUl c32663FUl = new C32663FUl();
                c32663FUl.A00 = ekf;
                c32663FUl.A01 = ekm;
                return c32663FUl;
            case 2:
                OperationResult operationResult = (OperationResult) obj;
                if (operationResult == null) {
                    str = "operationResult is null";
                } else {
                    FetchContactsResult fetchContactsResult = (FetchContactsResult) operationResult.A0A();
                    if (fetchContactsResult != null) {
                        C34632Gci c34632Gci = (C34632Gci) this.A02;
                        ImmutableList immutableList = fetchContactsResult.A01;
                        FOT fot = (FOT) this.A01;
                        if (immutableList == null || immutableList.isEmpty()) {
                            immutableListM410of = ImmutableList.m410of();
                        } else {
                            ImmutableList.Builder builder4 = ImmutableList.builder();
                            C4GG c4ggA0e = C18N.A0e(immutableList);
                            while (c4ggA0e.hasNext()) {
                                User userA01 = AbstractC1920093d.A01((Contact) c4ggA0e.next());
                                ThreadKey threadKeyA02 = c34632Gci.A07.A02(AbstractC22358AkJ.A0B(userA01));
                                if (threadKeyA02 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                builder4.add((Object) new GsP(fot, threadKeyA02, userA01, "hoisted_threads"));
                            }
                            immutableListM410of = builder4.build();
                        }
                        C24750yX.A0C(immutableListM410of);
                        return immutableListM410of;
                    }
                    str = "fetchContactsResult is null";
                }
                C18960nH.A0G("BroadcastFlow_UsersFetcher", str);
                return ImmutableList.m410of();
            case 3:
                ThreadKey threadKey = (ThreadKey) obj;
                User user4 = (User) this.A02;
                InterfaceC36423HSd interfaceC36423HSd = (InterfaceC36423HSd) this.A01;
                FOT fotA00 = AbstractC33352Fo7.A00(interfaceC36423HSd);
                String str2 = EG7.A00(interfaceC36423HSd).loggingName;
                float f = user4.A0A;
                Float fValueOf = Float.valueOf(f);
                if (interfaceC36423HSd == null) {
                    interfaceC36423HSd = EL0.A11;
                }
                C32673FVi c32673FVi = (C32673FVi) this.A00;
                if (c32673FVi != null) {
                    c51b = c32673FVi.A01.A08;
                    C24750yX.A0B(c51b);
                    dataSourceIdentifier = c32673FVi.A01.A07;
                    C24750yX.A0B(dataSourceIdentifier);
                } else {
                    c51b = C51b.A0T;
                    dataSourceIdentifier = null;
                }
                GsP gsP = new GsP();
                gsP.A06 = user4;
                gsP.A02 = threadKey;
                gsP.A01 = fotA00;
                gsP.A07 = null;
                gsP.A08 = null;
                gsP.A09 = str2;
                if (fValueOf == null) {
                    f = 0.0f;
                }
                gsP.A00 = f;
                if (interfaceC36423HSd == null) {
                    interfaceC36423HSd = EL0.A11;
                }
                gsP.A05 = interfaceC36423HSd;
                gsP.A04 = c51b;
                gsP.A03 = dataSourceIdentifier;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return gsP;
            default:
                FetchUnreadMessageResult fetchUnreadMessageResult = (FetchUnreadMessageResult) obj;
                if (fetchUnreadMessageResult == null) {
                    return GSH.error(FN3.A0X);
                }
                fetchUnreadMessageResult.A00.keySet().size();
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                C209239xC c209239xC = (C209239xC) AbstractC272018e.A05(69554);
                ImmutableMap immutableMap = fetchUnreadMessageResult.A00;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator itA15 = ECH.A15(immutableMap);
                while (itA15.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA15);
                    ThreadSummary threadSummary = (ThreadSummary) entryA13.getKey();
                    MessagesCollection messagesCollection = (MessagesCollection) entryA13.getValue();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    String str3 = ((FbUserSessionImpl) fbUserSession).A02;
                    C4GG it5 = messagesCollection.A01.iterator();
                    while (it5.hasNext()) {
                        Message messageA0h = AbstractC93734aB.A0h(it5);
                        String strA07 = C2A7.A0c(messageA0h) ? "sticker" : C2A7.A07(fbUserSession, messageA0h, false);
                        ParticipantInfo participantInfo = messageA0h.A0L;
                        if (participantInfo != null) {
                            String str4 = messageA0h.A1f;
                            String strA01 = c209239xC.A01(messageA0h);
                            String str5 = participantInfo.A0A.A00;
                            String str6 = participantInfo.A0G.f3830id;
                            long j = messageA0h.A05;
                            StellaInboxMessage stellaInboxMessage = new StellaInboxMessage();
                            stellaInboxMessage.mid = str4;
                            stellaInboxMessage.prevMid = null;
                            stellaInboxMessage.type = strA01;
                            stellaInboxMessage.senderName = str5;
                            stellaInboxMessage.senderId = str6;
                            stellaInboxMessage.timestamp = j;
                            stellaInboxMessage.content = strA07;
                            stellaInboxMessage.isAdminMessage = false;
                            stellaInboxMessage.adminMessageContentSubTypeId = 0;
                            stellaInboxMessage.attachments = null;
                            stellaInboxMessage.messageDelivery = null;
                            arrayListA0t2.add(stellaInboxMessage);
                        } else {
                            C18960nH.A02(C32181F4g.class, "Message without sender info");
                        }
                    }
                    ImmutableList immutableListA00 = c209239xC.A00(fbUserSession, threadSummary);
                    ThreadKey threadKey2 = threadSummary.A0i;
                    String strA0g = C18O.A0g(threadKey2);
                    String str7 = threadSummary.A1s;
                    StellaInboxMessage[] stellaInboxMessageArr = (StellaInboxMessage[]) arrayListA0t2.toArray(new StellaInboxMessage[0]);
                    String[] strArrA1b = C18O.A1b((AbstractCollection) immutableListA00.get(0), 0);
                    String[] strArrA1b2 = C18O.A1b((AbstractCollection) immutableListA00.get(1), 0);
                    boolean zA1L = threadKey2.A1L();
                    boolean zA19 = threadKey2.A19();
                    long j2 = threadSummary.A0O;
                    StellaInboxThread stellaInboxThread = new StellaInboxThread();
                    stellaInboxThread.threadId = strA0g;
                    stellaInboxThread.threadName = str7;
                    stellaInboxThread.messageList = stellaInboxMessageArr;
                    stellaInboxThread.participantIds = strArrA1b;
                    stellaInboxThread.participantNames = strArrA1b2;
                    stellaInboxThread.isE2ee = zA19;
                    stellaInboxThread.isGroup = zA1L;
                    stellaInboxThread.isMuted = false;
                    stellaInboxThread.viewerId = str3;
                    stellaInboxThread.unreadCount = j2;
                    arrayListA0t.add(stellaInboxThread);
                }
                try {
                    strError = new C47P().A0T(arrayListA0t);
                } catch (AbstractC79203mA e) {
                    C18960nH.A08(C32181F4g.class, "Failed to send inbox messages to Stella", e, new Object[0]);
                    strError = GSH.error(FN3.A0X);
                }
                return GSH.success(strError);
        }
    }
}
