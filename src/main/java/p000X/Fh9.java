package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes7.dex */
public final class Fh9 {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C31481Sx A05;
    public C4IH A06;

    public final SettableFuture A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, User user) {
        boolean z;
        C18O.A1L(fbUserSession, 0, context);
        SettableFuture settableFutureA0f = C18N.A0f();
        if (threadSummary != null && AbstractC22352AkD.A0b(threadSummary).A11()) {
            z = true;
        } else {
            if (!C31481Sx.A00() && user != null) {
                SettableFuture settableFutureA04 = ((C112695Px) AbstractC272018e.A07(context, 82912)).A04(fbUserSession, user, false);
                C273418w.A0J(this.A02, EDM.A00(settableFutureA0f, 60), settableFutureA04);
                return settableFutureA0f;
            }
            z = false;
        }
        settableFutureA0f.set(z);
        return settableFutureA0f;
    }

    public final boolean A01(FbUserSession fbUserSession, C2MG c2mg, ThreadSummary threadSummary, boolean z) {
        C18O.A1L(fbUserSession, 0, c2mg);
        boolean zA04 = ((C113355Tl) C273418w.A0D(this.A01)).A04(threadSummary);
        C2MG c2mgA02 = ((C113355Tl) C273418w.A0D(this.A01)).A02(threadSummary, (UserKey) ECF.A1B());
        if (AbstractC33245FmL.A00(threadSummary.A0i) || !zA04) {
            return false;
        }
        C2MG c2mg2 = C2MG.A05;
        if (z) {
            if (c2mgA02 != c2mg2 && c2mgA02 != C2MG.A03) {
                return false;
            }
            if (((C113355Tl) C273418w.A0D(this.A01)).A07(threadSummary) && ((C113355Tl) C273418w.A0D(this.A01)).A08(threadSummary)) {
                return false;
            }
            if (C2TH.A08(threadSummary)) {
                C273418w.A0G(this.A03);
                if (!(!C18P.A1O()) && !C18N.A1X(C273418w.A08(this.A03), 36318990780742432L)) {
                    return false;
                }
            }
        } else {
            if (c2mgA02 != c2mg2 && c2mgA02 != C2MG.A03 && c2mgA02 != C2MG.A02) {
                return false;
            }
            if (c2mg != c2mg2 && c2mg != C2MG.A03) {
                return false;
            }
            if (C2TH.A08(threadSummary)) {
                C273418w.A0G(this.A03);
                return !C18P.A1O();
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A02(C2MG c2mg, ThreadSummary threadSummary, User user, boolean z) {
        ThreadParticipant threadParticipantA0j;
        boolean z2;
        boolean z3;
        C24750yX.A0G(c2mg, 3);
        if (this.A06.A03(C5T5.A02(threadSummary))) {
            return false;
        }
        C4GG c4ggA0e = C18N.A0e(threadSummary.A1B);
        while (true) {
            if (!c4ggA0e.hasNext()) {
                threadParticipantA0j = null;
                break;
            }
            threadParticipantA0j = AbstractC93734aB.A0j(c4ggA0e);
            String str = threadParticipantA0j.A05.A0G.f3830id;
            if (str != null && str.equals(user.A17)) {
                break;
            }
        }
        C2TH.A08(threadSummary);
        if (threadParticipantA0j != null) {
            z2 = threadParticipantA0j.A03() == C0RG.A0C;
        }
        boolean zA07 = C2TH.A07(threadSummary);
        if (z2 || zA07) {
            return false;
        }
        boolean zA04 = ((C113355Tl) C273418w.A0D(this.A01)).A04(threadSummary);
        boolean zA1a = ECI.A1a(this.A01, threadSummary);
        boolean zA1X = AbstractC93744aC.A1X(c2mg, C2MG.A04);
        if (zA04) {
            z3 = ((C113355Tl) C273418w.A0D(this.A01)).A05(threadSummary) ? false : true;
        }
        return z ? z3 : (AbstractC33245FmL.A00(threadSummary.A0i) || !zA1a || zA1X) ? false : true;
    }
}
