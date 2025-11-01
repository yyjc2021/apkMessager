package p000X;

import com.facebook.graphql.executor.GraphQLResult;
import java.util.concurrent.Executor;

/* renamed from: X.O4h, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49922O4h implements C4LW {
    public final C4LW A00;
    public final String A01;
    public final Executor A02;
    public final /* synthetic */ C95214d3 A03;

    public C49922O4h(C95214d3 c95214d3, C4LW c4lw, String str, Executor executor) {
        this.A03 = c95214d3;
        this.A00 = c4lw;
        this.A02 = executor;
        this.A01 = str;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C95214d3 c95214d3 = this.A03;
        if (!c95214d3.A00) {
            this.A00.onFailure(th);
        } else {
            C95214d3.A03(null, c95214d3, this.A00, this.A01, th, this.A02);
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        GraphQLResult graphQLResult = (GraphQLResult) ((InterfaceC50532OXf) obj);
        C95214d3 c95214d3 = this.A03;
        if (!c95214d3.A00) {
            this.A00.onSuccess(graphQLResult);
        } else {
            C95214d3.A03(graphQLResult, c95214d3, this.A00, this.A01, null, this.A02);
        }
    }
}
