package p000X;

import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.graphql.executor.GraphQLResult;

/* loaded from: classes7.dex */
public final class ENZ extends C112265Nr {
    public final ViewerContext A00;
    public final EnumC94414bQ A01;
    public final GraphQLResult A02;
    public final C36791HdL A03;
    public final C152577Bs A04;

    public ENZ(ViewerContext viewerContext, EnumC94414bQ enumC94414bQ, GraphQLResult graphQLResult, C36791HdL c36791HdL, ENZ enz, C152577Bs c152577Bs, Throwable th, int i, int i2) {
        super(enz, graphQLResult != null ? ((AbstractC1519679d) graphQLResult).A03 : null, th, i, i2);
        this.A01 = enumC94414bQ;
        this.A02 = graphQLResult;
        this.A03 = c36791HdL;
        this.A04 = c152577Bs;
        this.A00 = viewerContext;
    }

    public static ENZ A00() {
        return new ENZ(null, EnumC94414bQ.A07, null, null, null, null, null, 0, 0);
    }

    @Override // p000X.C112265Nr
    public boolean A01() {
        GraphQLResult graphQLResult = this.A02;
        return (graphQLResult == null || ((AbstractC1519679d) graphQLResult).A03 == null) && this.A05 != null;
    }

    @Override // p000X.C112265Nr
    public boolean A02(boolean z) {
        C152577Bs c152577Bs;
        if (super.A02(z)) {
            return !z || (c152577Bs = this.A04) == null || c152577Bs.A02;
        }
        return false;
    }

    public String toString() {
        return AbstractC10760Rg.A0G(super.A02, super.toString(), " (state = ", ")");
    }
}
