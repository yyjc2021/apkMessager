package p000X;

import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphservice.interfaces.Summary;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;

/* renamed from: X.Ldj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45425Ldj extends L8K {
    public InterfaceC93174Yd A00;
    public boolean A01;
    public final InterfaceC17960lN A02;
    public final C4LW A03;
    public final SettableFuture A04;
    public final String A05;
    public final Executor A06;
    public final /* synthetic */ C95214d3 A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C45425Ldj(InterfaceC17960lN interfaceC17960lN, C95214d3 c95214d3, InterfaceC93174Yd interfaceC93174Yd, C4LW c4lw, SettableFuture settableFuture, String str, Executor executor) {
        super(interfaceC93174Yd);
        this.A07 = c95214d3;
        this.A01 = true;
        this.A00 = interfaceC93174Yd;
        this.A03 = c4lw;
        this.A04 = settableFuture;
        this.A02 = interfaceC17960lN;
        this.A05 = str;
        this.A06 = executor;
    }

    @Override // p000X.L8K
    public void onError(Throwable th) {
        C18960nH.A0E(AbstractC93724aA.A00(714), th.getMessage());
        C95214d3 c95214d3 = this.A07;
        if (c95214d3.A00) {
            C95214d3.A03(null, c95214d3, this.A03, this.A05, th, this.A06);
        } else if (!this.A01) {
            this.A03.onFailure(th);
        } else {
            this.A01 = false;
            this.A04.setException(th);
        }
    }

    @Override // p000X.L8K
    public void onModelUpdate(Object obj, Summary summary) {
        GraphQLResult graphQLResult = new GraphQLResult(C30621Ot.A00(summary), summary, obj, this.A02.now());
        C95214d3 c95214d3 = this.A07;
        if (c95214d3.A00) {
            C95214d3.A03(graphQLResult, c95214d3, this.A03, this.A05, null, this.A06);
        } else if (!this.A01) {
            this.A03.onSuccess(graphQLResult);
        } else {
            this.A01 = false;
            this.A04.set(graphQLResult);
        }
    }
}
