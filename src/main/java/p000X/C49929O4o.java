package p000X;

import com.facebook.graphql.executor.GraphQLResult;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;

/* renamed from: X.O4o, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49929O4o implements C4LW {
    public boolean A00 = true;
    public final C4LW A01;
    public final SettableFuture A02;
    public final String A03;
    public final Executor A04;
    public final /* synthetic */ C95214d3 A05;

    public C49929O4o(C95214d3 c95214d3, C4LW c4lw, SettableFuture settableFuture, String str, Executor executor) {
        this.A05 = c95214d3;
        this.A01 = c4lw;
        this.A02 = settableFuture;
        this.A04 = executor;
        this.A03 = str;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C95214d3 c95214d3 = this.A05;
        if (c95214d3.A00) {
            C95214d3.A03(null, c95214d3, this.A01, this.A03, th, this.A04);
        } else if (!this.A00) {
            this.A01.onFailure(th);
        } else {
            this.A02.setException(th);
            this.A00 = false;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        GraphQLResult graphQLResult = (GraphQLResult) ((InterfaceC50532OXf) obj);
        C95214d3 c95214d3 = this.A05;
        if (c95214d3.A00) {
            C95214d3.A03(graphQLResult, c95214d3, this.A01, this.A03, null, this.A04);
        } else if (!this.A00) {
            this.A01.onSuccess(graphQLResult);
        } else {
            this.A02.set(graphQLResult);
            this.A00 = false;
        }
    }
}
