package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

/* renamed from: X.4nP */
/* loaded from: classes4.dex */
public final class C100864nP {
    public final C0M4 A00 = new C271818c(16759);
    public final Comparator A01 = new C187428rm(this, 5);

    @NeverInline
    public C100864nP() {
    }

    public static MessagesCollection A00(MessagesCollection messagesCollection, MessagesCollection messagesCollection2, C100864nP c100864nP, boolean z) {
        ImmutableList immutableListCopyOf;
        Message message;
        ThreadKey threadKey = messagesCollection.A00;
        ThreadKey threadKey2 = messagesCollection2.A00;
        Object[] objArr = {threadKey, threadKey2};
        if (!Objects.equal(threadKey, threadKey2)) {
            throw AnonymousClass001.A0L(StringFormatUtil.formatStrLocaleSafe("ThreadKeys mismatch in new messages(ThreadKey: %s) and old messages(ThreadKey: %s).", objArr));
        }
        ImmutableList immutableList = messagesCollection2.A01;
        if (!immutableList.isEmpty()) {
            ImmutableList immutableList2 = messagesCollection.A01;
            if (immutableList2.isEmpty()) {
                return messagesCollection2;
            }
            HashMap map = new HashMap(immutableList.size());
            HashMap map2 = new HashMap(immutableList.size());
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                Message messageA0h = AbstractC93734aB.A0h(it);
                String str = messageA0h.A1f;
                map.put(str, messageA0h);
                String str2 = messageA0h.A1q;
                if (str2 != null) {
                    map2.put(str2, str);
                }
            }
            C4GG it2 = immutableList2.iterator();
            while (it2.hasNext()) {
                Message messageA0h2 = AbstractC93734aB.A0h(it2);
                String str3 = messageA0h2.A1f;
                Object obj = str3;
                if (!map.containsKey(str3) && (obj = map2.get(messageA0h2.A1q)) == null) {
                    obj = str3;
                }
                if (!messageA0h2.A2C || (message = (Message) map.get(obj)) == null || message.A2C) {
                    map.put(obj, messageA0h2);
                }
            }
            if (z) {
                if (immutableList.size() + immutableList2.size() != map.size()) {
                    AnonymousClass066.A05(immutableList.size() + immutableList2.size() > map.size());
                }
            }
            Collection collectionValues = map.values();
            if (collectionValues.isEmpty()) {
                immutableListCopyOf = ImmutableList.m410of();
            } else {
                ArrayList arrayListA0v = AnonymousClass001.A0v(collectionValues);
                Collections.sort(arrayListA0v, c100864nP.A01);
                immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0v);
            }
            boolean z2 = messagesCollection.A02 || messagesCollection2.A02;
            Message messageA04 = messagesCollection.A04();
            AnonymousClass066.A00(messageA04);
            long j = messageA04.A05;
            Message messageA042 = messagesCollection2.A04();
            AnonymousClass066.A00(messageA042);
            boolean z3 = j >= messageA042.A05 ? messagesCollection.A03 : messagesCollection2.A03;
            C5T1 c5t1 = new C5T1();
            c5t1.A00 = threadKey;
            c5t1.A01(immutableListCopyOf);
            c5t1.A03 = z2;
            c5t1.A04 = z3;
            c5t1.A02 = true;
            return new MessagesCollection(c5t1);
        }
        return messagesCollection;
    }

    public boolean A01(MessagesCollection messagesCollection, MessagesCollection messagesCollection2) {
        ImmutableList immutableList = messagesCollection.A01;
        if ((!immutableList.isEmpty() || !messagesCollection2.A01.isEmpty()) && !immutableList.isEmpty()) {
            ImmutableList immutableList2 = messagesCollection2.A01;
            if (!immutableList2.isEmpty()) {
                Message messageA05 = messagesCollection.A05();
                C4GG it = immutableList2.iterator();
                while (it.hasNext()) {
                    Message messageA0h = AbstractC93734aB.A0h(it);
                    if (!Objects.equal(messageA0h.A1f, messageA05.A1f)) {
                        C0M4 c0m4 = this.A00;
                        c0m4.get();
                        ImmutableSet immutableSet = C2A7.A07;
                        String str = messageA0h.A1q;
                        if (!AbstractC29281Ij.A0A(str)) {
                            c0m4.get();
                            String str2 = messageA05.A1q;
                            if ((!AbstractC29281Ij.A0A(str2)) && Objects.equal(str, str2)) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }
}
