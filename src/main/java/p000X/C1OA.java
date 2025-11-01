package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadUpdate;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;

/* renamed from: X.1OA */
/* loaded from: classes2.dex */
public final class C1OA {
    public final C273418w A00 = C273518x.A00(65608);

    public static final void A00(FbUserSession fbUserSession, ThreadUpdate threadUpdate) {
        MessagesCollection messagesCollection;
        ImmutableList immutableList;
        C24750yX.A0G(threadUpdate, 0);
        C24750yX.A0G(fbUserSession, 1);
        ThreadSummary threadSummary = threadUpdate.A02;
        if (threadSummary != null) {
            ThreadKey threadKey = threadSummary.A0i;
            if ((threadKey != null ? threadKey.A06 : null) != C2M9.A0M || (messagesCollection = threadUpdate.A01) == null || (immutableList = messagesCollection.A01) == null) {
                return;
            }
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                Message message = (Message) c4ggA0e.next();
                ParticipantInfo participantInfo = message.A0L;
                UserKey userKey = participantInfo != null ? participantInfo.A0G : null;
                UserKey userKeyA0a = C18N.A0a(((FbUserSessionImpl) fbUserSession).A02);
                if (!C24750yX.areEqual(userKey, userKeyA0a)) {
                    C78T c78t = (C78T) C1C7.A01(null, null, fbUserSession, 68477);
                    long j = message.A05;
                    Map map = c78t.A00;
                    Number numberA0m = C18N.A0m(userKeyA0a, map);
                    if (numberA0m == null || numberA0m.longValue() < j) {
                        map.put(userKeyA0a, Long.valueOf(j));
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final void A01(FbUserSession fbUserSession, EnumC28011By enumC28011By, ThreadsCollection threadsCollection) {
        C24750yX.A0G(threadsCollection, 1);
        C24750yX.A0G(fbUserSession, 2);
        if (enumC28011By == EnumC28011By.A0M) {
            C2NJ c2nj = (C2NJ) C1C7.A01(null, null, fbUserSession, 16774);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            boolean zAc4 = ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36312612753184095L);
            int iA00 = C1Vd.A00(C2NM.A00, interfaceC90164IoA08, 10);
            C4GG it = threadsCollection.A01.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                ThreadSummary threadSummary = (ThreadSummary) it.next();
                if (zAc4) {
                    ImmutableList immutableListA0B = c2nj.A0B(threadSummary);
                    C24750yX.A0C(immutableListA0B);
                    Iterator<E> it2 = immutableListA0B.iterator();
                    while (it2.hasNext()) {
                        UserKey userKey = ((ParticipantInfo) it2.next()).A0G;
                        if (userKey != null && userKey.type == EnumC27841Bf.FACEBOOK) {
                            linkedHashSet.add(userKey);
                            if (linkedHashSet.size() >= iA00) {
                                break;
                            }
                        }
                    }
                } else {
                    ThreadParticipant threadParticipantA07 = c2nj.A07(threadSummary);
                    if (threadParticipantA07 != null) {
                        UserKey userKey2 = threadParticipantA07.A05.A0G;
                        C24750yX.A0B(userKey2);
                        if (userKey2.type == EnumC27841Bf.FACEBOOK) {
                            linkedHashSet.add(userKey2);
                            if (linkedHashSet.size() >= iA00) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
            }
            DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) ((C46M) this.A00.A00.get());
            boolean z = false;
            for (Object obj : AbstractC12100Xa.A0m(linkedHashSet)) {
                if (defaultPresenceManager.A0I.A05(obj, obj) == null && defaultPresenceManager.A0J.A03(obj) == null) {
                    z = true;
                }
            }
            if (z) {
                defaultPresenceManager.A0X();
            }
        }
    }
}
