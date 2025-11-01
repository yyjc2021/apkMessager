package p000X;

import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphservice.interfaces.Summary;
import java.util.concurrent.Executor;

/* renamed from: X.Ldi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45424Ldi extends L8K {
    public final InterfaceC17960lN A00;
    public final C4LW A01;
    public final String A02;
    public final Executor A03;
    public final /* synthetic */ C95214d3 A04;

    public C45424Ldi(InterfaceC17960lN interfaceC17960lN, C95214d3 c95214d3, C4LW c4lw, String str, Executor executor) {
        this.A04 = c95214d3;
        super.A03 = false;
        super.A02 = null;
        super.A01 = null;
        this.A01 = c4lw;
        this.A00 = interfaceC17960lN;
        this.A02 = str;
        this.A03 = executor;
    }

    @Override // p000X.L8K
    public void onError(Throwable th) {
        C95214d3 c95214d3 = this.A04;
        if (!c95214d3.A00) {
            this.A01.onFailure(th);
        } else {
            C95214d3.A03(null, c95214d3, this.A01, this.A02, th, this.A03);
        }
    }

    @Override // p000X.L8K
    public /* bridge */ /* synthetic */ void onModelUpdate(Object obj, Summary summary) {
        GraphQLResult graphQLResult = new GraphQLResult(C30621Ot.A00(summary), summary, obj, this.A00.now());
        C95214d3 c95214d3 = this.A04;
        if (!c95214d3.A00) {
            this.A01.onSuccess(graphQLResult);
        } else {
            C95214d3.A03(graphQLResult, c95214d3, this.A01, this.A02, null, this.A03);
        }
    }
}
