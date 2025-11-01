package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphservice.interfaces.Summary;

/* renamed from: X.ENa */
/* loaded from: classes7.dex */
public final class C30437ENa extends C45I {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C84793wt A01;
    public final /* synthetic */ C152567Br A02;
    public final /* synthetic */ C152577Bs A03;
    public final /* synthetic */ C139956go A04;
    public final /* synthetic */ boolean A05;

    public C30437ENa(FbUserSession fbUserSession, C84793wt c84793wt, C152567Br c152567Br, C152577Bs c152577Bs, C139956go c139956go, boolean z) {
        this.A04 = c139956go;
        this.A03 = c152577Bs;
        this.A05 = z;
        this.A00 = fbUserSession;
        this.A02 = c152567Br;
        this.A01 = c84793wt;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x000f  */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        boolean z;
        C152577Bs c152577Bs;
        GraphQLResult graphQLResult = (GraphQLResult) obj;
        if (graphQLResult != null) {
            C152577Bs c152577Bs2 = this.A03;
            Summary summary = ((AbstractC1519679d) graphQLResult).A02;
            if (summary != null) {
                z = summary.elasticEnabled;
                c152577Bs2.A01 |= z;
            }
        } else {
            z = false;
        }
        if (!this.A05) {
            if (!z) {
                c152577Bs = this.A03;
            }
            C139956go c139956go = this.A04;
            FbUserSession fbUserSession = this.A00;
            C152577Bs c152577Bs3 = this.A03;
            C139956go.A02(fbUserSession, graphQLResult, this.A02, c152577Bs3, c139956go);
            C139956go.A04(C139956go.A00(this.A01.A00, graphQLResult, c152577Bs3, c139956go, null), c139956go);
            AnonymousClass066.A00(graphQLResult);
        }
        c152577Bs = this.A03;
        Summary summary2 = ((AbstractC1519679d) graphQLResult).A02;
        boolean z2 = summary2 != null && summary2.isNetworkComplete;
        c152577Bs.A02 = z2;
        C139956go c139956go2 = this.A04;
        FbUserSession fbUserSession2 = this.A00;
        C152577Bs c152577Bs32 = this.A03;
        C139956go.A02(fbUserSession2, graphQLResult, this.A02, c152577Bs32, c139956go2);
        C139956go.A04(C139956go.A00(this.A01.A00, graphQLResult, c152577Bs32, c139956go2, null), c139956go2);
        AnonymousClass066.A00(graphQLResult);
        c152577Bs.A02 = z2;
        C139956go c139956go22 = this.A04;
        FbUserSession fbUserSession22 = this.A00;
        C152577Bs c152577Bs322 = this.A03;
        C139956go.A02(fbUserSession22, graphQLResult, this.A02, c152577Bs322, c139956go22);
        C139956go.A04(C139956go.A00(this.A01.A00, graphQLResult, c152577Bs322, c139956go22, null), c139956go22);
        AnonymousClass066.A00(graphQLResult);
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        C152577Bs c152577Bs = this.A03;
        c152577Bs.A02 = true;
        C139956go c139956go = this.A04;
        C139956go.A02(this.A00, null, this.A02, c152577Bs, c139956go);
        C139956go.A04(C139956go.A00(this.A01.A00, null, c152577Bs, c139956go, th), c139956go);
    }
}
