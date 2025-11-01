package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.EGx */
/* loaded from: classes7.dex */
public final class C30293EGx {
    public final C273418w A00 = C273518x.A00(16776);

    /* JADX WARN: Removed duplicated region for block: B:39:0x002f A[PHI: r0
      0x002f: PHI (r0v6 com.facebook.messaging.model.messages.ParticipantInfo) = 
      (r0v5 com.facebook.messaging.model.messages.ParticipantInfo)
      (r0v10 com.facebook.messaging.model.messages.ParticipantInfo)
     binds: [B:32:0x0016, B:38:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final UserKey A00(FbUserSession fbUserSession, ThreadKey threadKey) {
        UserKey userKey;
        Message messageA04;
        ParticipantInfo participantInfo;
        C36611i3 c36611i3 = (C36611i3) AbstractC29061Hl.A06(fbUserSession, 16671);
        ThreadSummary threadSummaryA05 = c36611i3.A05(threadKey);
        if (threadSummaryA05 == null || threadSummaryA05.A0c != EnumC28011By.A0Q) {
            MessagesCollection messagesCollectionA04 = c36611i3.A04(threadKey);
            userKey = null;
            if (messagesCollectionA04 != null && (messageA04 = messagesCollectionA04.A04()) != null && (participantInfo = messageA04.A0L) != null) {
                return participantInfo.A0G;
            }
        } else {
            ParticipantInfo participantInfo2 = threadSummaryA05.A0e;
            if (participantInfo2 == null) {
                ImmutableList immutableList = threadSummaryA05.A1G;
                if (C0DB.A00(immutableList) && immutableList.size() == 1 && (participantInfo2 = (ParticipantInfo) C18N.A0p(immutableList)) != null) {
                    userKey = participantInfo2.A0G;
                    if (userKey == null) {
                    }
                }
            }
        }
        return userKey;
    }

    public final ImmutableList A01(FbUserSession fbUserSession, List list) {
        UserKey userKeyA00;
        C24750yX.A0I(fbUserSession, list);
        C1F6 c1f6A17 = ECF.A17();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ThreadKey threadKeyA0m = ECF.A0m(it);
            C24750yX.A0F(threadKeyA0m);
            if (threadKeyA0m.A1Q() && (userKeyA00 = A00(fbUserSession, threadKeyA0m)) != null) {
                c1f6A17.A08(userKeyA00);
            }
        }
        ImmutableSet immutableSetBuild = c1f6A17.build();
        C24750yX.A0C(immutableSetBuild);
        if (immutableSetBuild.isEmpty()) {
            return null;
        }
        C1F6 c1f6A172 = ECF.A17();
        C36611i3 c36611i3 = (C36611i3) C1C7.A05(fbUserSession, 16671);
        Iterator it2 = c36611i3.A0B(C0RG.A00).iterator();
        while (it2.hasNext()) {
            ThreadSummary threadSummaryA05 = c36611i3.A05(ECF.A0m(it2));
            if (threadSummaryA05 != null) {
                C4GG c4ggA0e = C18N.A0e(threadSummaryA05.A1B);
                while (true) {
                    if (!c4ggA0e.hasNext()) {
                        break;
                    }
                    if (immutableSetBuild.contains(C2NN.A00(ECH.A0O(c4ggA0e)))) {
                        c1f6A172.A08(threadSummaryA05.A0i);
                        break;
                    }
                }
            }
        }
        return ImmutableList.copyOf((Collection) c1f6A172.build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String A02(FbUserSession fbUserSession, MontageCard montageCard, UserKey userKey, long j) {
        String str;
        Message messageA04;
        ParticipantInfo participantInfo;
        String str2;
        ImmutableList immutableList;
        String str3;
        Name name;
        String strA00;
        MontageUser montageUser;
        if (montageCard == null || j != montageCard.A03 || (montageUser = montageCard.A08) == null || (str = montageUser.A02) == null) {
            ThreadKey threadKeyA0E = ThreadKey.A0E(j);
            str = null;
            User userA00 = ((C48332Ba) C1C7.A02(null, fbUserSession, 65744)).A00(userKey);
            if (userA00 != null && (strA00 = (name = userA00.A0a).A00()) != null && !AbstractC18130li.A0Q(strA00)) {
                return name.A00();
            }
            C36611i3 c36611i3 = (C36611i3) C1C7.A02(null, fbUserSession, 16671);
            ThreadSummary threadSummaryA05 = c36611i3.A05(threadKeyA0E);
            if (threadSummaryA05 == null || (immutableList = threadSummaryA05.A1G) == null || immutableList.size() != 1 || (str3 = ((ParticipantInfo) immutableList.get(0)).A0A.A00) == null || AbstractC18130li.A0Q(str3)) {
                MessagesCollection messagesCollectionA04 = c36611i3.A04(threadKeyA0E);
                if (messagesCollectionA04 != null && (messageA04 = messagesCollectionA04.A04()) != null && (participantInfo = messageA04.A0L) != null && (str2 = participantInfo.A0A.A00) != null) {
                    if (AbstractC18130li.A0Q(str2)) {
                        return null;
                    }
                }
            } else {
                participantInfo = (ParticipantInfo) immutableList.get(0);
            }
            return participantInfo.A0A.A00;
        }
        return str;
    }

    public final String A03(FbUserSession fbUserSession, MontageUser montageUser) {
        String str = montageUser.A02;
        if (str != null && !AbstractC18130li.A0Q(str)) {
            return str;
        }
        C24750yX.A0F(fbUserSession);
        User userA00 = ((C48332Ba) AbstractC29061Hl.A06(fbUserSession, 65744)).A00(montageUser.A01);
        if (userA00 == null) {
            return null;
        }
        String strA0z = AbstractC22353AkE.A0z(userA00);
        return (strA0z == null || AbstractC18130li.A0Q(strA0z)) ? ((C2NL) C273418w.A0D(this.A00)).A01(userA00) : strA0z;
    }
}
