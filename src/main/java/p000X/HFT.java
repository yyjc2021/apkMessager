package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes7.dex */
public final class HFT implements Runnable {
    public static final String __redex_internal_original_name = "GQLGroupContextHelper$fetchGroupContextItems$critPathTask$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C84793wt A02;
    public final /* synthetic */ C34651Gd3 A03;
    public final /* synthetic */ ThreadSummary A04;
    public final /* synthetic */ ImmutableList A05;
    public final /* synthetic */ SettableFuture A06;
    public final /* synthetic */ String A07;

    public HFT(FbUserSession fbUserSession, C84793wt c84793wt, C34651Gd3 c34651Gd3, ThreadSummary threadSummary, ImmutableList immutableList, SettableFuture settableFuture, String str, int i) {
        this.A06 = settableFuture;
        this.A03 = c34651Gd3;
        this.A01 = fbUserSession;
        this.A02 = c84793wt;
        this.A07 = str;
        this.A00 = i;
        this.A04 = threadSummary;
        this.A05 = immutableList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SettableFuture settableFuture = this.A06;
        C34651Gd3 c34651Gd3 = this.A03;
        FbUserSession fbUserSession = this.A01;
        C84793wt c84793wt = this.A02;
        String str = this.A07;
        int i = this.A00;
        ThreadSummary threadSummary = this.A04;
        ImmutableList immutableList = this.A05;
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(c34651Gd3.A00);
        c84793wt.A0C(86400L);
        c0m4A0I.get();
        c84793wt.A0B(86400L);
        c84793wt.A01 = AbstractC93744aC.A0C(c34651Gd3);
        SettableFuture settableFutureA06 = ((C1OB) AbstractC29061Hl.A06(fbUserSession, 16586)).A06(c84793wt);
        settableFuture.setFuture(ECJ.A0Z(c34651Gd3.A02, new H7A(c34651Gd3, threadSummary, immutableList, str, i), settableFutureA06));
    }
}
