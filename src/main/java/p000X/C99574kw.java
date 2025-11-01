package p000X;

import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphservice.interfaces.Summary;
import java.util.concurrent.Executor;

/* renamed from: X.4kw */
/* loaded from: classes4.dex */
public final class C99574kw extends L8K {
    public final InterfaceC17960lN A00;
    public final InterfaceC50456OTm A01;
    public final InterfaceC162207iM A02;
    public final InterfaceC93174Yd A03;
    public final String A04;
    public final Executor A05;
    public final /* synthetic */ C95214d3 A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C99574kw(InterfaceC17960lN interfaceC17960lN, C95214d3 c95214d3, InterfaceC50456OTm interfaceC50456OTm, InterfaceC162207iM interfaceC162207iM, InterfaceC93174Yd interfaceC93174Yd, String str, Executor executor) {
        super(interfaceC93174Yd);
        this.A06 = c95214d3;
        this.A03 = interfaceC93174Yd;
        this.A02 = interfaceC162207iM;
        this.A01 = interfaceC50456OTm;
        this.A00 = interfaceC17960lN;
        this.A04 = str;
        this.A05 = executor;
    }

    @Override // p000X.L8K
    public void onError(Throwable th) {
        C95214d3 c95214d3 = this.A06;
        if (!c95214d3.A00) {
            C18960nH.A0E("GraphServiceObserverHolder", th.getMessage());
            this.A01.BUl(th);
        } else {
            String str = this.A04;
            C95214d3.A02(null, c95214d3, this.A01, this.A02, str, th, this.A05);
        }
    }

    @Override // p000X.L8K
    public void onModelUpdate(Object obj, Summary summary) {
        GraphQLResult graphQLResult = new GraphQLResult(C30621Ot.A00(summary), summary, obj, this.A00.now());
        C95214d3 c95214d3 = this.A06;
        if (!c95214d3.A00) {
            this.A02.BUf(graphQLResult);
            return;
        }
        String str = this.A04;
        C95214d3.A02(graphQLResult, c95214d3, this.A01, this.A02, str, null, this.A05);
    }
}
