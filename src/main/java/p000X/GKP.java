package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GKP {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07 = C273518x.A00(66956);
    public final C273418w A04 = ECG.A0L();

    public GKP(FbUserSession fbUserSession, Context context) {
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 65744);
        this.A05 = AbstractC29061Hl.A00(context, fbUserSession, 49244);
        this.A03 = C273318u.A01(context, 66826);
        this.A02 = C273318u.A01(context, 100163);
    }

    public static final boolean A00(ThreadSummary threadSummary, GKP gkp) {
        User userA0f;
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        if (ThreadKey.A0m(threadKeyA0b) || ThreadKey.A0o(threadKeyA0b) || ThreadKey.A0b(threadKeyA0b) || (userA0f = ECI.A0f((C48332Ba) C273418w.A0D(gkp.A06), AbstractC93734aB.A15(threadKeyA0b))) == null) {
            return false;
        }
        return userA0f.A2B || userA0f.A0B();
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A01(ThreadSummary threadSummary) {
        User userA0f;
        if (threadSummary == null || A00(threadSummary, this)) {
            return false;
        }
        C273418w.A0G(this.A04);
        FbUserSession fbUserSession = this.A01;
        if (C18N.A1X(C1CO.A08(), 36317556260876972L) && threadSummary.A0i.A1F()) {
            ImmutableList immutableListA00 = C1072752b.A00((C1072752b) C273418w.A0D(this.A05), threadSummary, true);
            C24750yX.A0C(immutableListA00);
            if (!immutableListA00.isEmpty()) {
                try {
                    if (((User) AbstractC165617oR.A0L(this.A03).A00(this.A00, fbUserSession, C18N.A0a(C18N.A0w(immutableListA00, 0))).A00().get()).A02() != C2MA.NOT_BLOCKED) {
                        return false;
                    }
                } catch (Exception unused) {
                }
            }
        } else if (!threadSummary.A29) {
            return false;
        }
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        if (ThreadKey.A0q(threadKeyA0b)) {
            ((C48332Ba) C273418w.A0D(this.A06)).A00(C18N.A0a(AbstractC93734aB.A15(threadKeyA0b)));
        }
        if (!C18N.A1X(C273418w.A09(this.A07), 36317045160161278L) || ThreadKey.A0m(threadKeyA0b) || ThreadKey.A0o(threadKeyA0b) || ThreadKey.A0b(threadKeyA0b) || (userA0f = ECI.A0f((C48332Ba) C273418w.A0D(this.A06), AbstractC93734aB.A15(threadKeyA0b))) == null || !userA0f.A0r.A00(74)) {
            return !C2TH.A07(threadSummary) || ECI.A1a(this.A02, threadSummary);
        }
        return false;
    }
}
