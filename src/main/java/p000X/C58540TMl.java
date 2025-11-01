package p000X;

import com.facebook.messaging.montage.forked.model.viewer.PollVoteResults;
import com.facebook.messaging.montage.forked.model.viewer.ViewerPollVoteInfo;
import com.google.common.collect.ImmutableList;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.TMl */
/* loaded from: classes11.dex */
public final class C58540TMl {
    public boolean A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final Map A07;
    public final Map A08;
    public final Map A09;
    public final Map A0A;
    public final Runnable A0B;

    public C58540TMl() {
        Map mapA1D = AbstractC44812L6r.A1D();
        C24750yX.A0C(mapA1D);
        this.A0A = mapA1D;
        Map mapA1D2 = AbstractC44812L6r.A1D();
        C24750yX.A0C(mapA1D2);
        this.A09 = mapA1D2;
        Map mapA1D3 = AbstractC44812L6r.A1D();
        C24750yX.A0C(mapA1D3);
        this.A08 = mapA1D3;
        Map mapA1D4 = AbstractC44812L6r.A1D();
        C24750yX.A0C(mapA1D4);
        this.A07 = mapA1D4;
        C273418w c273418wA00 = C273318u.A00(16417);
        this.A01 = c273418wA00;
        this.A04 = C18N.A0L();
        this.A05 = C273318u.A00(98420);
        this.A03 = AbstractC165607oQ.A0O();
        this.A02 = C273518x.A00(131160);
        this.A06 = C273318u.A00(101129);
        this.A0B = new TtL(this);
        ((ScheduledExecutorService) C273418w.A0D(c273418wA00)).schedule(new TtK(this), 10L, TimeUnit.SECONDS);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.TMl) */
    public static final synchronized void A00(C58540TMl c58540TMl) {
        synchronized (c58540TMl) {
            if (!c58540TMl.A00) {
                ((ScheduledExecutorService) C273418w.A0D(c58540TMl.A01)).schedule(c58540TMl.A0B, 10L, TimeUnit.SECONDS);
                c58540TMl.A00 = true;
            }
        }
    }

    public final ViewerPollVoteInfo A01(String str) {
        Object obj = this.A09.get(str);
        if (obj != null) {
            return (ViewerPollVoteInfo) obj;
        }
        throw AnonymousClass001.A0O();
    }

    public final void A02(ImmutableList immutableList, String str, long j) {
        int iA00;
        if (str != null) {
            int iA002 = AbstractC34428GQz.A00(immutableList);
            Map map = this.A08;
            if (!map.containsKey(str) || map.get(str) == null) {
                iA00 = 0;
            } else {
                Object obj = map.get(str);
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                ImmutableList immutableList2 = ((PollVoteResults) obj).A01;
                C24750yX.A0C(immutableList2);
                iA00 = AbstractC34428GQz.A00(immutableList2);
            }
            if (iA002 >= iA00) {
                ImmutableList.m410of();
                C2N6.A07(immutableList, AbstractC50862Ofx.A00(268));
                map.put(str, new PollVoteResults(immutableList, str, j));
                A00(this);
            }
        }
    }
}
