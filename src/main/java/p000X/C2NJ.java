package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.2NJ */
/* loaded from: classes2.dex */
public final class C2NJ {
    public final C37991kY A00 = (C37991kY) AbstractC272018e.A05(98420);
    public final C2NK A01;
    public final FbUserSession A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C48332Ba A05;
    public final UserKey A06;
    public final Set A07;

    public C2NJ(FbUserSession fbUserSession) {
        this.A06 = (UserKey) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 66271);
        this.A03 = new C271918d(66272);
        this.A04 = new C271918d(67416);
        this.A07 = new HashSet();
        this.A02 = fbUserSession;
        this.A05 = (C48332Ba) C1C7.A04(fbUserSession, 65744);
        this.A01 = (C2NK) C1C7.A04(fbUserSession, 16775);
    }

    public static ParticipantInfo A00(Message message, ThreadSummary threadSummary) {
        ParticipantInfo participantInfo = message.A0L;
        if (threadSummary != null) {
            if (participantInfo == null) {
                return null;
            }
            ImmutableList immutableList = threadSummary.A1B;
            UserKey userKey = participantInfo.A0G;
            ParticipantInfo participantInfoA01 = A01(userKey, immutableList);
            if (participantInfoA01 != null) {
                return participantInfoA01;
            }
            ParticipantInfo participantInfoA012 = A01(userKey, threadSummary.A17);
            if (participantInfoA012 != null) {
                return participantInfoA012;
            }
        }
        return participantInfo;
    }

    public static ParticipantInfo A01(UserKey userKey, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ThreadParticipant threadParticipant = (ThreadParticipant) it.next();
            if (Objects.equal(userKey, C2NN.A00(threadParticipant))) {
                return threadParticipant.A05;
            }
        }
        return null;
    }

    public static ParticipantInfo A02(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ThreadParticipant threadParticipant = (ThreadParticipant) it.next();
            if (Objects.equal(str, C2NN.A02(threadParticipant))) {
                return threadParticipant.A05;
            }
        }
        return null;
    }

    public static ThreadParticipant A03(C2NJ c2nj, ThreadSummary threadSummary) {
        UserKey userKey = c2nj.A06;
        if (userKey != null) {
            C4GG it = threadSummary.A1B.iterator();
            while (it.hasNext()) {
                ThreadParticipant threadParticipant = (ThreadParticipant) it.next();
                if (!Objects.equal(C2NN.A00(threadParticipant), userKey)) {
                    return threadParticipant;
                }
            }
        }
        return null;
    }

    public static ThreadParticipant A04(ThreadSummary threadSummary, UserKey userKey) {
        C4GG it = threadSummary.A1B.iterator();
        while (it.hasNext()) {
            ThreadParticipant threadParticipant = (ThreadParticipant) it.next();
            if (C2NN.A00(threadParticipant).equals(userKey)) {
                return threadParticipant;
            }
        }
        return null;
    }

    public static ImmutableList A05(C2NJ c2nj, ThreadSummary threadSummary) {
        ImmutableList immutableList = threadSummary.A1B;
        C51192Og c51192Og = new C51192Og(immutableList.size());
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            ThreadParticipant threadParticipant = (ThreadParticipant) it.next();
            UserKey userKey = threadParticipant.A05.A0G;
            if (!Objects.equal(userKey, c2nj.A06)) {
                c51192Og.put(userKey, threadParticipant);
            }
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it2 = threadSummary.A1G.iterator();
        while (it2.hasNext()) {
            Object objRemove = c51192Og.remove(((ParticipantInfo) it2.next()).A0G);
            if (objRemove != null) {
                builder.add(objRemove);
            }
        }
        builder.addAll(c51192Og.values());
        return builder.build();
    }

    public static ImmutableList A06(List list, boolean z) {
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ThreadParticipant threadParticipant = (ThreadParticipant) it.next();
            if (!z || threadParticipant.A03() != C0RG.A0C) {
                builder.add((Object) threadParticipant.A05);
            }
        }
        return builder.build();
    }

    public ThreadParticipant A07(ThreadSummary threadSummary) {
        C2M9 c2m9 = C2M9.A0M;
        if (threadSummary == null || threadSummary.A1B.size() < 1 || threadSummary.A0i.A06 != c2m9) {
            return null;
        }
        return A08(threadSummary);
    }

    public ThreadParticipant A08(ThreadSummary threadSummary) {
        ThreadParticipant threadParticipantA03 = A03(this, threadSummary);
        if (threadParticipantA03 != null) {
            return threadParticipantA03;
        }
        ImmutableList immutableList = threadSummary.A1B;
        if (immutableList.isEmpty()) {
            return null;
        }
        return (ThreadParticipant) C18N.A0p(immutableList);
    }

    public ImmutableList A09(ThreadSummary threadSummary) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        C4GG it = threadSummary.A1B.iterator();
        while (it.hasNext()) {
            UserKey userKeyA00 = C2NN.A00((ThreadParticipant) it.next());
            if (!userKeyA00.equals(this.A03.get())) {
                builder.add((Object) userKeyA00);
            }
        }
        return builder.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ImmutableList A0A(ThreadSummary threadSummary) {
        ImmutableList immutableListA06;
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey.A06 == C2M9.A0M) {
            ThreadParticipant threadParticipantA03 = A03(this, threadSummary);
            immutableListA06 = threadParticipantA03 != null ? ImmutableList.m411of((Object) threadParticipantA03.A05) : ImmutableList.m410of();
        } else {
            immutableListA06 = A06(A05(this, threadSummary), false);
        }
        if (immutableListA06.size() == 1) {
            ParticipantInfo participantInfo = (ParticipantInfo) immutableListA06.get(0);
            UserKey userKey = participantInfo.A0G;
            String strA0E = A0E(threadSummary, userKey.f3830id);
            if (strA0E != null || (strA0E = this.A01.A00(participantInfo)) != null) {
                return ImmutableList.m411of((Object) strA0E);
            }
            Set set = this.A07;
            if (!set.contains(userKey)) {
                set.add(userKey);
                C18960nH.A0P("ThreadParticipantUtils", "ThreadKey [%s], ParticipantInfo [%s]", threadKey, participantInfo);
            }
            return ImmutableList.m410of();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((C51302Ou) this.A04.get()).A00(this.A02, immutableListA06).iterator();
        while (it.hasNext()) {
            ParticipantInfo participantInfo2 = (ParticipantInfo) it.next();
            String strA0E2 = A0E(threadSummary, participantInfo2.A0G.f3830id);
            if (Platform.stringIsNullOrEmpty(strA0E2)) {
                strA0E2 = this.A01.A01(participantInfo2);
                if (Platform.stringIsNullOrEmpty(strA0E2)) {
                    String str = participantInfo2.A09.A00;
                    strA0E2 = null;
                    if (!TextUtils.isEmpty(str)) {
                        strA0E2 = str;
                    }
                }
            }
            if (!Platform.stringIsNullOrEmpty(strA0E2)) {
                arrayList.add(strA0E2);
            }
        }
        return ImmutableList.copyOf((Collection) arrayList);
    }

    @NeverInline
    public ImmutableList A0B(ThreadSummary threadSummary) {
        if (threadSummary.A0i.A06 != C2M9.A0M) {
            return A06(A05(this, threadSummary), false);
        }
        ThreadParticipant threadParticipantA03 = A03(this, threadSummary);
        return threadParticipantA03 != null ? ImmutableList.m411of((Object) threadParticipantA03.A05) : ImmutableList.m410of();
    }

    public Boolean A0C(ThreadSummary threadSummary) {
        ImmutableList immutableListA06;
        boolean z;
        UserKey userKey;
        if (threadSummary.A0i.A06 == C2M9.A0M) {
            ThreadParticipant threadParticipantA03 = A03(this, threadSummary);
            immutableListA06 = threadParticipantA03 != null ? ImmutableList.m411of((Object) threadParticipantA03.A05) : ImmutableList.m410of();
        } else {
            immutableListA06 = A06(A05(this, threadSummary), false);
        }
        Iterator<E> it = immutableListA06.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            ParticipantInfo participantInfo = (ParticipantInfo) it.next();
            C1CR c1cr = participantInfo.A08;
            z = true;
            if (c1cr == C1CR.A0D && (userKey = participantInfo.A0G) != null) {
                User userA00 = this.A05.A00(userKey);
                if (userA00 != null && userA00.A0E()) {
                    break;
                }
            } else if (c1cr == C1CR.A09) {
                break;
            }
        }
        return Boolean.valueOf(z);
    }

    public String A0D(ParticipantInfo participantInfo, ThreadCustomization threadCustomization) {
        String str;
        if (participantInfo != null && ((Boolean) C272118f.A01(65719)).booleanValue() && (str = participantInfo.A0G.f3830id) != null) {
            String strA02 = threadCustomization.A00.A02(this.A00, str);
            if (!AbstractC29281Ij.A0A(strA02)) {
                return strA02;
            }
        }
        return null;
    }

    public String A0E(ThreadSummary threadSummary, String str) {
        if (threadSummary == null || !((Boolean) C272118f.A01(65719)).booleanValue()) {
            return null;
        }
        ThreadCustomization threadCustomizationBIp = threadSummary.BIp();
        if (str != null) {
            String strA02 = threadCustomizationBIp.A00.A02(this.A00, str);
            if (!AbstractC29281Ij.A0A(strA02)) {
                return strA02;
            }
        }
        return null;
    }

    public boolean A0F(ThreadSummary threadSummary) {
        C4GG it = threadSummary.A1B.iterator();
        while (it.hasNext()) {
            if (Objects.equal(C2NN.A00((ThreadParticipant) it.next()), this.A06)) {
                return true;
            }
        }
        return false;
    }
}
