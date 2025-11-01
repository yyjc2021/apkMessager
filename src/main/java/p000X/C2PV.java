package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.MessageDraft;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.Map;

/* renamed from: X.2PV */
/* loaded from: classes2.dex */
public final class C2PV {
    public final C273418w A00 = C273318u.A00(66045);

    public static final MessageDraft A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C2PX c2px = (C2PX) C1C7.A01(null, null, fbUserSession, 67375);
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        return c2px.A00(threadKey, threadSummary);
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x006a, code lost:
    
        if (r2 != false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A01(FbUserSession fbUserSession, ThreadSummary threadSummary, boolean z) {
        boolean z2;
        if (!C2P5.A0G(threadSummary) && threadSummary.A29) {
            C0M4 c0m4 = this.A00.A00;
            c0m4.get();
            MessageDraft messageDraftA00 = A00(fbUserSession, threadSummary);
            if (threadSummary.A0O > 0 || messageDraftA00 == null) {
                z2 = false;
                if (!z) {
                    c0m4.get();
                    C54022as c54022as = (C54022as) C1C7.A01(null, null, fbUserSession, 68254);
                    if (z2) {
                        EnumC54032at enumC54032at = EnumC54032at.DRAFT;
                        C54022as.A01(enumC54032at, threadSummary, c54022as, 2, Integer.MIN_VALUE);
                        c0m4.get();
                        Map map = c54022as.A02;
                        ThreadKey threadKey = threadSummary.A0i;
                        if (map.get(threadKey) != enumC54032at) {
                            C54022as.A01(enumC54032at, threadSummary, c54022as, 0, Integer.MIN_VALUE);
                            map.put(threadKey, enumC54032at);
                        }
                        c0m4.get();
                        return true;
                    }
                    int i = C2P5.A0H(threadSummary) ? 0 : 2;
                    EnumC54032at enumC54032at2 = EnumC54032at.DRAFT;
                    if (c54022as.A02.get(threadSummary.A0i) == enumC54032at2) {
                        C54022as.A00(enumC54032at2, threadSummary, c54022as, i);
                    }
                }
            } else {
                String str = messageDraftA00.A03;
                C24750yX.A0C(str);
                if (!AbstractC18130li.A0Q(str) && str.length() >= 2) {
                    z2 = true;
                    if (C2P5.A0H(threadSummary)) {
                    }
                    if (!z) {
                    }
                }
            }
        }
        return false;
    }
}
