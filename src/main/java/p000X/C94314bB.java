package p000X;

import com.facebook.graphql.error.GraphServicesExceptionMigrationAdapter;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.tigon.TigonError;

/* renamed from: X.4bB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C94314bB extends L8K {
    public final InterfaceC17960lN A00;
    public final InterfaceC50456OTm A01;
    public final InterfaceC162207iM A02;
    public final InterfaceC93174Yd A03;
    public final C30631Ou A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;

    public C94314bB(InterfaceC17960lN interfaceC17960lN, InterfaceC50456OTm interfaceC50456OTm, InterfaceC162207iM interfaceC162207iM, InterfaceC93174Yd interfaceC93174Yd, C30631Ou c30631Ou, boolean z, boolean z2, boolean z3) {
        super(interfaceC93174Yd);
        this.A02 = interfaceC162207iM;
        this.A01 = interfaceC50456OTm;
        this.A07 = z;
        this.A03 = interfaceC93174Yd;
        this.A00 = interfaceC17960lN;
        this.A04 = c30631Ou;
        this.A06 = z2;
        this.A05 = z3;
    }

    @Override // p000X.L8K
    public void onError(Throwable th) {
        C18960nH.A0Q("GraphServiceQueryExecutor", th, "query error");
        this.A01.BUl(th);
        TigonError tigonErrorFromException = GraphServicesExceptionMigrationAdapter.getTigonErrorFromException(th);
        if (tigonErrorFromException == null || tigonErrorFromException.domainErrorCode != 401) {
            return;
        }
        this.A04.A08(null, null);
    }

    @Override // p000X.L8K
    public void onModelUpdate(Object obj, Summary summary) {
        EnumC94414bQ enumC94414bQA00 = C30621Ot.A00(summary);
        if ((this.A06 && summary != null && summary.source.equals("network")) || this.A05 || this.A07 || summary == null || summary.isNetworkComplete) {
            this.A02.BUf(new GraphQLResult(enumC94414bQA00, summary, obj, this.A00.now()));
        }
    }
}
