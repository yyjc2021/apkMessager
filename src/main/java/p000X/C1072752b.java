package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.util.TriState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;

/* renamed from: X.52b */
/* loaded from: classes4.dex */
public final class C1072752b {
    public final C36611i3 A00;
    public final UserKey A01;
    public final C2NL A02;
    public final C48332Ba A03;

    public C1072752b(FbUserSession fbUserSession) {
        UserKey userKey = new UserKey(EnumC27841Bf.FACEBOOK, ((FbUserSessionImpl) fbUserSession).A00);
        C2NL c2nl = (C2NL) C272118f.A01(16776);
        C36611i3 c36611i3 = (C36611i3) C1C7.A04(fbUserSession, 16671);
        C48332Ba c48332Ba = (C48332Ba) C1C7.A04(fbUserSession, 65744);
        this.A01 = userKey;
        this.A00 = c36611i3;
        this.A02 = c2nl;
        this.A03 = c48332Ba;
    }

    public static ImmutableList A00(C1072752b c1072752b, ThreadSummary threadSummary, boolean z) {
        ImmutableList immutableList;
        ImmutableList.Builder builder = ImmutableList.builder();
        if (threadSummary != null && (immutableList = threadSummary.A1B) != null) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                String str = ((ThreadParticipant) it.next()).A05.A0G.f3830id;
                if (str != null && (!z || !Objects.equal(c1072752b.A01.f3830id, str))) {
                    builder.add((Object) str);
                }
            }
        }
        return builder.build();
    }

    public static ImmutableList A01(C1072752b c1072752b, ThreadSummary threadSummary, boolean z) {
        ImmutableList immutableList;
        ImmutableList.Builder builder = ImmutableList.builder();
        if (threadSummary != null && (immutableList = threadSummary.A1B) != null) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                ThreadParticipant threadParticipant = (ThreadParticipant) it.next();
                UserKey userKeyA00 = C2NN.A00(threadParticipant);
                if (!z || !Objects.equal(c1072752b.A01, userKeyA00)) {
                    builder.add((Object) C2NN.A00(threadParticipant));
                }
            }
        }
        return c1072752b.A03.A01(builder.build());
    }

    public User A02(ThreadKey threadKey) {
        if (!ThreadKey.A0q(threadKey)) {
            return null;
        }
        return this.A03.A00(new UserKey(EnumC27841Bf.FACEBOOK, Long.toString(threadKey.A02)));
    }

    public boolean A03(ThreadKey threadKey) {
        User userA02;
        return ((threadKey == null || (userA02 = A02(threadKey)) == null) ? TriState.UNSET : userA02.A0D() ? TriState.YES : TriState.NO) == TriState.YES;
    }

    public boolean A04(ThreadSummary threadSummary) {
        if (threadSummary != null) {
            ImmutableList immutableList = threadSummary.A1C;
            if (immutableList != null) {
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    if (it.next() == C1CS.A02) {
                        return true;
                    }
                }
            } else {
                C4GG it2 = A01(this, threadSummary, true).iterator();
                while (it2.hasNext()) {
                    if (((User) it2.next()).A0s == C1CS.A02) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean A05(ImmutableList immutableList) {
        if (immutableList.isEmpty()) {
            return false;
        }
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            if (((User) it.next()).A0s == C1CS.A02) {
                return true;
            }
        }
        return false;
    }
}
