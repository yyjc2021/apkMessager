package p000X;

import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.pando.TreeJNI;
import com.google.common.base.Preconditions;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public final class O4W implements C4LW {
    public int A00;
    public long A01;
    public C4LW A02;
    public Class A03;
    public Class A04;
    public String A05;
    public String A06;
    public boolean A07;

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        this.A02.onFailure(th);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        GraphQLResult graphQLResult = (GraphQLResult) obj;
        TreeJNI treeJNI = (TreeJNI) ((AbstractC1519679d) graphQLResult).A03;
        Preconditions.checkNotNull(treeJNI);
        GraphServiceAsset graphServiceAsset = GraphServiceAsset.getInstance();
        Class cls = this.A04;
        long j = this.A01;
        int i = this.A00;
        com.facebook.graphservice.tree.TreeJNI treeJNIFromPando = com.facebook.graphservice.tree.TreeJNI.fromPando(graphServiceAsset, treeJNI, cls, j, i, this.A06);
        Preconditions.checkNotNull(treeJNIFromPando);
        String str = this.A05;
        com.facebook.graphservice.tree.TreeJNI treeList = treeJNIFromPando;
        if (str != null) {
            boolean z = this.A07;
            Class cls2 = this.A03;
            treeList = z ? treeJNIFromPando.getTreeList(str, cls2, i) : treeJNIFromPando.getTree(str, cls2, i);
        }
        EnumC94414bQ enumC94414bQ = ((AbstractC1519679d) graphQLResult).A01;
        long j2 = ((AbstractC1519679d) graphQLResult).A00;
        Set set = graphQLResult.A01;
        Map map = graphQLResult.A06;
        Map map2 = graphQLResult.A05;
        long j3 = graphQLResult.A09;
        long j4 = graphQLResult.A0A;
        boolean z2 = graphQLResult.A07;
        this.A02.onSuccess(new GraphQLResult(graphQLResult.A00, enumC94414bQ, ((AbstractC1519679d) graphQLResult).A02, treeList, graphQLResult.A03, graphQLResult.A02, graphQLResult.A04, map, map2, set, j2, j4, j3, z2));
    }
}
