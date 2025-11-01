package p000X;

import com.facebook.graphql.model.GraphQLPage;
import com.facebook.graphql.modelutil.BaseModelWithTree;

/* renamed from: X.JcQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41117JcQ {
    public static final C56521SCc A00(C6J9 c6j9) {
        C56521SCc c56521SCc;
        GraphQLPage graphQLPageA0W;
        if (c6j9 != null) {
            c6j9.A02("GraphQLStoryProps");
            BaseModelWithTree baseModelWithTree = (BaseModelWithTree) c6j9.A02("GraphQLMedia");
            if (baseModelWithTree != null && (c56521SCc = (C56521SCc) baseModelWithTree.A0M(C56521SCc.class, -1296179635, -658347018)) != null && c56521SCc.A0K(1307399345) != null && (graphQLPageA0W = c56521SCc.A0W()) != null && graphQLPageA0W.A0W() != null && graphQLPageA0W.A0S() != null) {
                return c56521SCc;
            }
        }
        return null;
    }

    public static final boolean A01(C56521SCc c56521SCc) {
        C56521SCc c56521SCcA0W;
        if (!c56521SCc.A0V(1181857858)) {
            return false;
        }
        GraphQLPage graphQLPageA0W = c56521SCc.A0W();
        return graphQLPageA0W == null || (c56521SCcA0W = graphQLPageA0W.A0W()) == null || !c56521SCcA0W.A0V(1876747116);
    }
}
