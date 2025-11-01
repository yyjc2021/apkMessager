package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.5xq */
/* loaded from: classes4.dex */
public final class C126705xq {
    public final C876846i A02 = (C876846i) C272118f.A01(32937);
    public final C101044nh A03 = (C101044nh) AbstractC93744aC.A0b(49184);
    public final Context A00 = FbInjector.A00();
    public final C0M4 A01 = AbstractC93744aC.A0I(100106);

    public static ArrayList A00(FbUserSession fbUserSession, ThreadKey threadKey, C126705xq c126705xq, List list, int i) {
        ImmutableList immutableListA02;
        C876846i c876846i = c126705xq.A02;
        MessagesCollection messagesCollectionA04 = c876846i.A04(fbUserSession, threadKey, i + 1);
        if (messagesCollectionA04 == null) {
            immutableListA02 = ImmutableList.copyOf((Collection) list);
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList immutableList = messagesCollectionA04.A01;
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                hashSetA0x.add(AbstractC93734aB.A0h(it).A1f);
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Message messageA0h = AbstractC93734aB.A0h(it2);
                String str = messageA0h.A1f;
                if (!hashSetA0x.contains(str)) {
                    builder.add((Object) messageA0h);
                    hashSetA0x.add(str);
                }
            }
            immutableListA02 = C1C4.A02(builder, immutableList);
        }
        ImmutableList immutableListReverse = immutableListA02.reverse();
        ArrayList arrayListA0u = AnonymousClass001.A0u(i);
        Object objA0b = AbstractC93744aC.A0b(66271);
        int size = immutableListReverse.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            Message messageA0i = AbstractC93734aB.A0i(immutableListReverse, size);
            ParticipantInfo participantInfoA05 = c876846i.A05(fbUserSession, messageA0i);
            if (objA0b == null || !objA0b.equals(participantInfoA05.A0G)) {
                arrayListA0u.add(messageA0i);
                i--;
                if (i == 0) {
                    break;
                }
            }
        }
        return arrayListA0u;
    }
}
