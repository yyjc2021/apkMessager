package p000X;

import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.executor.GraphQLResult;
import java.util.List;

/* renamed from: X.Gzg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35713Gzg implements U8N {
    public final /* synthetic */ C1279360w A00;

    public C35713Gzg(C1279360w c1279360w) {
        this.A00 = c1279360w;
    }

    @Override // p000X.U8N
    public /* bridge */ /* synthetic */ Object DFj(Object obj) {
        List listA0d;
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4A0N;
        ENZ enz = (ENZ) obj;
        C24750yX.A0G(enz, 1);
        GraphQLResult graphQLResult = enz.A02;
        if (graphQLResult == null || (ht4 = (HT4) ((AbstractC1519679d) graphQLResult).A03) == null || (ht4A0J = C18N.A0J(ht4, C30791Ec2.class, 1089017719, 1758180931)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, C30790Ec1.class, -1618015780, 1705015570)) == null || (ht4A0N = AbstractC22360AkL.A0N(ht4A0J2, C30789Ec0.class, 1097546742, -905568683)) == null) {
            listA0d = C17700kr.A00;
        } else {
            listA0d = ht4A0N.A0d(GraphQLStringDefUtil.A00(), "GraphQLMAIdentitySyncField", 2058212512);
            C24750yX.A0C(listA0d);
        }
        return new BTJ(2, Boolean.valueOf(listA0d.contains("PROFILE_PHOTO")), enz.A05, ((C112265Nr) enz).A02 != 2);
    }
}
