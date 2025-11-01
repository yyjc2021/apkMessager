package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.interfaces.GraphQLService;
import com.facebook.graphservice.interfaces.PaginableList;
import java.util.concurrent.Executor;

/* renamed from: X.Nmn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49363Nmn implements C4FP {
    public Context A00;
    public FbUserSession A01;
    public ViewerContext A02;
    public PaginableList A03;
    public C0M4 A04;
    public C0M4 A05;

    public boolean A00(OWQ owq, String str, int i, int i2) {
        PaginableList paginableList = this.A03;
        GraphQLService graphQLServiceA01 = (GraphQLService) C1C7.A04(this.A01, 131257);
        if (this.A02 != null) {
            graphQLServiceA01 = ((C99584kx) this.A05.get()).A01(this, GraphServiceAsset.getDefaultConfigName());
        }
        C48022MsF c48022MsF = new C48022MsF();
        c48022MsF.A01 = i;
        c48022MsF.A00 = i2;
        c48022MsF.A02 = new No9(this, owq);
        Executor executorA14 = C18N.A14(this.A04);
        if (str == null) {
            str = "";
        }
        return paginableList.loadNextPageWithService(graphQLServiceA01, c48022MsF, executorA14, str) != null;
    }

    @Override // p000X.C4FP
    public ViewerContext BO7() {
        return this.A02;
    }
}
