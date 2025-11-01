package p000X;

import android.net.Uri;
import com.facebook.assistant.stella.ipc.common.model.StellaContact;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class EUF extends StellaContact {
    public final /* synthetic */ ThreadSummary A00;
    public final /* synthetic */ F4u A01;
    public final /* synthetic */ C34336GIs A02;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034 A[PHI: r3 r4
      0x0034: PHI (r3v3 java.lang.Long) = (r3v2 java.lang.Long), (r3v4 java.lang.Long) binds: [B:23:0x0066, B:11:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r4v2 java.util.HashMap) = (r4v1 java.util.HashMap), (r4v3 java.util.HashMap) binds: [B:23:0x0066, B:11:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EUF(ThreadSummary threadSummary, F4u f4u, C34336GIs c34336GIs, boolean z) {
        Uri uri;
        this.A01 = f4u;
        this.A00 = threadSummary;
        this.A02 = c34336GIs;
        this.isGroup = true;
        String str = threadSummary.A1s;
        this.fullName = str == null ? "" : str;
        ThreadKey threadKey = threadSummary.A0i;
        boolean zA15 = threadKey.A15();
        this.isE2ee = zA15;
        long jA0w = zA15 ? threadKey.A01 : threadKey.A0w();
        this.threadId = String.valueOf(jA0w);
        if (zA15) {
            HashMap map = c34336GIs.A00;
            Long lValueOf = Long.valueOf(jA0w);
            if (map.containsKey(lValueOf)) {
                String strA17 = AbstractC93734aB.A17(lValueOf, map);
                CallerContext callerContext = F4u.A06;
                this.fullName = strA17;
            } else {
                if (!this.isE2ee) {
                    map = c34336GIs.A01;
                    lValueOf = Long.valueOf(jA0w);
                    if (map.containsKey(lValueOf)) {
                    }
                }
                CallerContext callerContext2 = F4u.A06;
                C18960nH.A0C(F4u.class, "Raw group name lookup failed for thread id %s. Will keep %s as name %d %d", this.threadId, this.fullName, Integer.valueOf(c34336GIs.A00.size()), Integer.valueOf(c34336GIs.A01.size()));
            }
        }
        this.groupChatParticipant = AnonymousClass001.A0t();
        this.userRank = threadSummary.A00;
        if (z && (uri = threadSummary.A0S) != null) {
            this.profilePictureSquareUrl = uri.toString();
        }
        this.relationship = null;
        this.nickName = null;
    }
}
