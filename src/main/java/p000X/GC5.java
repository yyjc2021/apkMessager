package p000X;

import android.util.Log;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.util.TriState;

/* loaded from: classes7.dex */
public final class GC5 {
    public final C5R6 A00 = (C5R6) C272118f.A01(49660);

    public void A00(CallerContext callerContext, Exception exc, long j, long j2, boolean z) {
        C2R7 c2r7A0H = ECF.A0H("messages_handle_deltas");
        if (callerContext != null) {
            c2r7A0H.A0E("caller_context", callerContext.toString());
        }
        c2r7A0H.A0E("exception", ((exc instanceof UnsupportedOperationException) || (exc instanceof NullPointerException) || (exc instanceof IllegalArgumentException)) ? Log.getStackTraceString(exc) : exc.toString());
        c2r7A0H.A0G("is_in_cache", z);
        StringBuilder sb = new StringBuilder(20);
        if (j == j2) {
            sb.append(j);
        } else {
            sb.append(j);
            sb.append("-");
            sb.append(j2);
        }
        c2r7A0H.A0E("sequence_ids", sb.toString());
        this.A00.A00(c2r7A0H, FLP.MESSAGES_QUEUE_TYPE);
    }

    public void A01(C35827H3r c35827H3r, String str, long j) {
        C2R7 c2r7A0H = ECF.A0H("deltas_sync");
        if (TriState.YES.equals(AbstractC272018e.A05(66263))) {
            c2r7A0H.A0A(c35827H3r, "thread_key");
            c2r7A0H.A0D("sequence_id", j);
        }
        c2r7A0H.A0E("message_id", str);
        this.A00.A00(c2r7A0H, FLP.MESSAGES_QUEUE_TYPE);
    }
}
