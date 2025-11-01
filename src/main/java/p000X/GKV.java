package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes7.dex */
public final class GKV {
    public static final AtomicLong A0D = new AtomicLong(20001);
    public final int A00;
    public final long A01 = A0D.getAndIncrement();
    public final long A02;
    public final FbUserSession A03;
    public final CallerContext A04;
    public final ThreadKey A05;
    public final FKI A06;
    public final ImmutableList A07;
    public final String A08;
    public final String A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;

    public GKV(G5r g5r) {
        this.A05 = g5r.A04;
        this.A0C = g5r.A0B;
        this.A06 = g5r.A05;
        this.A00 = g5r.A00;
        this.A0A = g5r.A09;
        this.A07 = g5r.A06;
        this.A04 = g5r.A03;
        this.A08 = g5r.A07;
        this.A0B = g5r.A0A;
        this.A02 = g5r.A01;
        this.A09 = g5r.A08;
        this.A03 = g5r.A02;
    }

    public String toString() {
        return StringFormatUtil.formatStrLocaleSafe("Params threadKey=%s, loadType=%s, numToFetch=%d, isForceUpdate=%s, loadWasFromUserAction=%s, callerContext=%s, messageIdToFetch=%s, isLoadMoreRecentMessages=%s, timestampOfMessageToFetch=%d, threadViewSource=%s, taskId=%d", this.A05, this.A06, Integer.valueOf(this.A00), Boolean.valueOf(this.A0A), Boolean.valueOf(this.A0C), this.A04, this.A08, Boolean.valueOf(this.A0B), Long.valueOf(this.A02), this.A09, Long.valueOf(this.A01));
    }
}
