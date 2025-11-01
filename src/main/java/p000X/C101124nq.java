package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;

/* renamed from: X.4nq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C101124nq {
    public final C0M4 A02;
    public final C101094nn A03;
    public final C101084nm A04;
    public final boolean A05;
    public final C0SJ A01 = new C0SJ(0);
    public final C0SJ A00 = new C0SJ(0);

    public C101124nq(C0M4 c0m4, C101094nn c101094nn, C101084nm c101084nm, boolean z) {
        this.A03 = c101094nn;
        this.A04 = c101084nm;
        this.A02 = c0m4;
        this.A05 = z;
    }

    public static String A00(MessagesCollection messagesCollection) {
        StringBuilder sbA0l = AnonymousClass001.A0l(1024);
        sbA0l.append("[");
        C4GG it = messagesCollection.A01.iterator();
        int i = 0;
        while (it.hasNext()) {
            sbA0l.append(AbstractC93734aB.A0h(it).A1f);
            sbA0l.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            i++;
            if (i >= 10) {
                break;
            }
        }
        return AnonymousClass001.A0e("]", sbA0l);
    }

    public Message A01(ThreadKey threadKey, String str) {
        this.A03.A01();
        MessagesCollection messagesCollection = (MessagesCollection) this.A01.get(threadKey);
        if (messagesCollection != null) {
            C4GG it = messagesCollection.A01.iterator();
            while (it.hasNext()) {
                Message messageA0h = AbstractC93734aB.A0h(it);
                if (Objects.equal(messageA0h.A1q, str)) {
                    return messageA0h;
                }
            }
        }
        return null;
    }

    public Message A02(String str) {
        this.A03.A01();
        return (Message) this.A00.get(str);
    }

    public MessagesCollection A03(ThreadKey threadKey) {
        this.A03.A01();
        return (MessagesCollection) this.A01.get(threadKey);
    }

    public MessagesCollection A04(ThreadKey threadKey) {
        this.A03.A01();
        if (threadKey != null) {
            threadKey.toString();
            C101084nm c101084nm = this.A04;
            MessagesCollection messagesCollectionA03 = A03(threadKey);
            synchronized (c101084nm) {
                if (AbstractC93764aE.A1F() && C101084nm.A06(threadKey) && AbstractC93764aE.A1E()) {
                    C101084nm.A04(C101084nm.A01(messagesCollectionA03 == null ? null : C101084nm.A00(messagesCollectionA03.A01, true), c101084nm, threadKey, "removeMessagesFromCache", null), c101084nm);
                }
            }
        }
        MessagesCollection messagesCollection = (MessagesCollection) this.A01.remove(threadKey);
        if (messagesCollection != null) {
            C4GG it = messagesCollection.A01.iterator();
            while (it.hasNext()) {
                this.A00.remove(AbstractC93734aB.A0h(it).A1f);
            }
        }
        return messagesCollection;
    }

    public void A05() {
        this.A03.A01();
        this.A01.clear();
        this.A00.clear();
        C101084nm c101084nm = this.A04;
        synchronized (c101084nm) {
            if (AbstractC93764aE.A1F() && AbstractC93764aE.A1E()) {
                C101084nm.A04(C101084nm.A01(null, c101084nm, null, "clearAllMessagesFromCache", null), c101084nm);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0080 A[PHI: r0 r2
      0x0080: PHI (r0v61 long) = (r0v50 long), (r0v63 long) binds: [B:31:0x007d, B:24:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x0080: PHI (r2v10 long) = (r2v7 long), (r2v11 long) binds: [B:31:0x007d, B:24:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A06(MessagesCollection messagesCollection, User user, boolean z, boolean z2) {
        String strA0Z;
        MessagesCollection messagesCollectionA03;
        long j;
        long j2;
        C101084nm c101084nm;
        C101094nn c101094nn = this.A03;
        c101094nn.A01();
        ThreadKey threadKey = messagesCollection.A00;
        if (threadKey == null) {
            C18960nH.A0G("MessagesCache", "Null thread key");
        } else {
            threadKey.toString();
        }
        if (((user != null && user.A1f) || C18960nH.A01.BYv(3)) && !z && !z2 && threadKey != null && (messagesCollectionA03 = A03(threadKey)) != null) {
            ImmutableList immutableList = messagesCollectionA03.A01;
            if (!immutableList.isEmpty()) {
                C7Q1 c7q1A00 = C101084nm.A00(immutableList, false);
                C7Q1 c7q1A002 = C101084nm.A00(messagesCollection.A01, false);
                Message message = c7q1A00.A00;
                Message message2 = c7q1A002.A00;
                if (message != null) {
                    if (message2 != null) {
                        j = message.A05;
                        j2 = message2.A05;
                        if (j != j2) {
                            if (j > j2) {
                            }
                        }
                    }
                    String str = String.format("newLatest=%s, newSecondLatest=%s, oldLatest=%s, oldSecondLatest=%s", C4IA.A02(message2), C4IA.A02(c7q1A002.A01), C4IA.A02(c7q1A00.A00), C4IA.A02(c7q1A00.A01));
                    c101084nm = this.A04;
                    synchronized (c101084nm) {
                        C7ZA c7zaA01 = C101084nm.A01(null, c101084nm, threadKey, "wrongMessagesCollectionUpdate", str);
                        C1BN.A0B();
                        C101084nm.A04(c7zaA01, c101084nm);
                    }
                    C18960nH.A0J("wrongMessagesCollectionUpdate", str, AnonymousClass001.A0T("Wrong MessagesCollection update"));
                } else if (message2 == null) {
                }
                Message message3 = c7q1A00.A01;
                Message message4 = c7q1A002.A01;
                if (message3 != null) {
                    if (message4 != null) {
                        j = message3.A05;
                        j2 = message4.A05;
                        if (j != j2) {
                        }
                    } else {
                        String str2 = String.format("newLatest=%s, newSecondLatest=%s, oldLatest=%s, oldSecondLatest=%s", C4IA.A02(message2), C4IA.A02(c7q1A002.A01), C4IA.A02(c7q1A00.A00), C4IA.A02(c7q1A00.A01));
                        c101084nm = this.A04;
                        synchronized (c101084nm) {
                        }
                    }
                }
            }
        }
        MessagesCollection messagesCollectionA04 = A04(threadKey);
        c101094nn.A01();
        ImmutableList immutableList2 = messagesCollection.A01;
        C4GG it = immutableList2.iterator();
        while (it.hasNext()) {
            Message messageA0h = AbstractC93734aB.A0h(it);
            this.A00.put(messageA0h.A1f, messageA0h);
        }
        this.A01.put(threadKey, messagesCollection);
        C101084nm c101084nm2 = this.A04;
        synchronized (c101084nm2) {
            C101084nm.A05(c101084nm2, messagesCollection, "putMessagesIntoCache");
        }
        if (this.A05 && threadKey != null && ((ThreadKey.A0q(threadKey) || threadKey.A1L()) && messagesCollectionA04 != null && !z && !z2)) {
            ImmutableList immutableList3 = messagesCollectionA04.A01;
            if (immutableList3.size() > immutableList2.size()) {
                C18960nH.A0O("MessagesCache", "Logging message collection size decrease, threadKey=%s, oldSize=%d, newSize=%d", C18O.A1a(threadKey, Integer.valueOf(immutableList3.size()), immutableList2.size()));
                C0NH c0nhA0I = C18N.A0I(this.A02);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Thread=");
                sbA0k.append(threadKey);
                sbA0k.append(", old messages=");
                sbA0k.append(A00(messagesCollectionA04));
                sbA0k.append(", new messages=");
                sbA0k.append(A00(messagesCollection));
                sbA0k.append(", message text sizes=");
                StringBuilder sbA0l = AnonymousClass001.A0l(36);
                sbA0l.append("[");
                C4GG it2 = immutableList3.iterator();
                int i = 0;
                while (it2.hasNext()) {
                    String strA13 = AbstractC93734aB.A13(AbstractC93734aB.A0h(it2));
                    sbA0l.append((strA13 == null || AbstractC29281Ij.A0A(strA13)) ? 0 : strA13.length());
                    sbA0l.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                    i++;
                    if (i >= 10) {
                        break;
                    }
                }
                sbA0l.append("]");
                AnonymousClass001.A1H(sbA0k, sbA0l);
                sbA0k.append("\n\nDebugEvents=");
                c0nhA0I.DBI("missing-messages", AnonymousClass001.A0e(C101084nm.A03(c101084nm2), sbA0k));
            }
        }
        if (((user == null || !user.A1f) && !C18960nH.A01.BYv(3)) || MessagesCollection.A03(immutableList2) == null) {
            return;
        }
        String string = threadKey == null ? "Unknown" : Boolean.toString(ThreadKey.A0q(threadKey));
        if (immutableList2.size() > 100) {
            strA0Z = "Thread messages is not in order in cache";
        } else {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append("Thread messages is not in order in cache, isCanonicalThread=");
            sbA0k2.append(string);
            strA0Z = AnonymousClass001.A0Z(messagesCollection, ", messagesCollection=", sbA0k2);
        }
        C18960nH.A0G("MessagesOutOfOrderInCache", strA0Z);
    }
}
