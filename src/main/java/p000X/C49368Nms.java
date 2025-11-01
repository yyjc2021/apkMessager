package p000X;

import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.tigon.TigonErrorException;
import com.google.common.base.Function;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Nms */
/* loaded from: classes9.dex */
public final class C49368Nms implements InterfaceC50456OTm {

    /* renamed from: $t */
    public final int f2885$t;
    public final Object A00;
    public final Object A01;

    public C49368Nms(Object obj, Object obj2, int i) {
        this.f2885$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.InterfaceC50456OTm
    public final void BUl(Throwable th) {
        AnonymousClass229 anonymousClass229;
        int i;
        Summary summary;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger;
        switch (this.f2885$t) {
            case 0:
                if (th instanceof LGD) {
                    anonymousClass229 = (AnonymousClass229) this.A00;
                    i = 1021646192;
                    LGD lgd = (LGD) th;
                    GraphQLError graphQLError = lgd.error;
                    C24750yX.A0B(graphQLError);
                    String str = graphQLError.summary;
                    if (str != null && (lightweightQuickPerformanceLogger = anonymousClass229.A05) != null) {
                        lightweightQuickPerformanceLogger.markerAnnotate(1021646192, "gql_error_detail", str);
                    }
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = anonymousClass229.A05;
                    if (lightweightQuickPerformanceLogger2 != null) {
                        lightweightQuickPerformanceLogger2.markerAnnotate(1021646192, C18M.A00(1367), "GRAPHQL_KERROR_DOMAIN");
                    }
                    summary = lgd.summary;
                } else {
                    if (!(th instanceof C123815sG)) {
                        boolean z = th instanceof TigonErrorException;
                        AnonymousClass229 anonymousClass2292 = (AnonymousClass229) this.A00;
                        if (z) {
                            AnonymousClass229.A01(anonymousClass2292, ((TigonErrorException) th).tigonError);
                        } else {
                            String string = th.toString();
                            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger3 = anonymousClass2292.A05;
                            if (lightweightQuickPerformanceLogger3 != null) {
                                lightweightQuickPerformanceLogger3.markerAnnotate(1021646192, "gql_error_detail", string);
                            }
                        }
                        AbstractC44811L6q.A1R("graphql error", (Function1) this.A01);
                        return;
                    }
                    anonymousClass229 = (AnonymousClass229) this.A00;
                    i = 1021646192;
                    C123815sG c123815sG = (C123815sG) th;
                    AnonymousClass229.A01(anonymousClass229, c123815sG.tigonError);
                    summary = c123815sG.summary;
                }
                AnonymousClass229.A00(anonymousClass229, summary, i);
                AbstractC44811L6q.A1R("graphql error", (Function1) this.A01);
                return;
            case 1:
                C273418w.A06(((MTX) this.A01).A02).softReport("attribution_sdk:GraphQLAttributionEventComplianceActionProvider", "GraphQL error", th);
                throw new NullPointerException("onFailure");
            case 2:
                ((C4LW) this.A01).onFailure(th);
                return;
            default:
                M7R m7r = (M7R) this.A00;
                m7r.A00 = N6Z.A01((Throwable) ((Function) this.A01).apply(th));
                ((AbstractC49868O1u) m7r).A00.notifyObservers(m7r.A00);
                return;
        }
    }
}
