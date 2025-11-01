package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.8dZ */
/* loaded from: classes5.dex */
public final class C180148dZ {
    public Context A00;
    public final C0M4 A01;
    public final C180158da A02;
    public final FbUserSession A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06 = new C271818c(131142);
    public final C0M4 A07;
    public final C48332Ba A08;
    public final String A09;

    public C180148dZ(FbUserSession fbUserSession) {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A05 = new C271818c(66220);
        this.A09 = (String) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 66270);
        this.A07 = new C271818c(131141);
        this.A04 = new C271818c(67365);
        this.A01 = new C271918d(68409);
        this.A03 = fbUserSession;
        this.A02 = (C180158da) C1C7.A04(fbUserSession, 66536);
        this.A08 = (C48332Ba) C1C7.A04(fbUserSession, 65744);
    }

    public Integer A00(ThreadKey threadKey, ThreadSummary threadSummary) {
        if (this.A07.get() == C02P.A0X) {
            Context context = this.A00;
            C28231Dh.A01(context, 66622);
            C28231Dh.A01(context, 66622);
        }
        if (A01(threadKey, threadSummary, null) && threadSummary != null && threadSummary.A0l != null && C18N.A1X(C1CO.A08(), 36310512515809671L)) {
            return C0RG.A0C;
        }
        C28231Dh.A01(this.A00, 66622);
        return C0RG.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A01(ThreadKey threadKey, ThreadSummary threadSummary, User user) {
        ImmutableList immutableList;
        SecretString secretString;
        MarketplaceThreadData marketplaceThreadData;
        FbUserSession fbUserSession = this.A03;
        C48332Ba c48332Ba = (C48332Ba) C1C7.A04(fbUserSession, 65744);
        if (!ThreadKey.A0m(threadKey) && !ThreadKey.A0o(threadKey) && !C2TH.A04(threadSummary) && !((Boolean) this.A06.get()).booleanValue() && ((threadSummary == null || (marketplaceThreadData = threadSummary.A0l) == null || !AbstractC118605iD.A01(threadSummary) || marketplaceThreadData.A0E) && ((C34331dm) this.A04.get()).A03(fbUserSession, 11))) {
            if (threadSummary != null) {
                threadKey = threadSummary.A0i;
            }
            if (ThreadKey.A0u(threadKey) && !ThreadKey.A0k(threadKey)) {
                return false;
            }
            if (threadSummary != null && (immutableList = threadSummary.A1B) != null) {
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    ParticipantInfo participantInfo = ((ThreadParticipant) it.next()).A05;
                    if (participantInfo != null && (secretString = participantInfo.A0E) != null && !AbstractC29281Ij.A09(secretString.A00)) {
                        return false;
                    }
                }
            }
            if (user != null && user.A0E()) {
                return false;
            }
            if (threadSummary == null) {
                if (!ThreadKey.A0m(threadKey)) {
                    return ((C1A9) this.A05.get()).A06(35, true);
                }
                if (user == null) {
                    user = this.A08.A00(new UserKey(EnumC27841Bf.FACEBOOK, Long.toString(threadKey.A02)));
                    if (user != null) {
                    }
                    return true;
                }
                String str = this.A09;
                if (str != null && !str.equals(user.A17) && !user.A1e && !user.A0D()) {
                    return true;
                }
            } else if (!C2P5.A0A(threadSummary)) {
                ImmutableList immutableList2 = threadSummary.A1B;
                if (immutableList2 != null && c48332Ba != null && (!(immutableList2 instanceof Collection) || !immutableList2.isEmpty())) {
                    Iterator<E> it2 = immutableList2.iterator();
                    while (it2.hasNext()) {
                        ThreadParticipant threadParticipant = (ThreadParticipant) it2.next();
                        C24750yX.A0F(threadParticipant);
                        User userA00 = c48332Ba.A00(C2NN.A00(threadParticipant));
                        if (userA00 != null && userA00.A0E()) {
                            return false;
                        }
                    }
                }
                if (!ThreadKey.A0m(threadKey)) {
                }
            }
        }
        return false;
    }
}
