package p000X;

import com.facebook.graphql.error.GraphQLError;

/* renamed from: X.MdK, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47156MdK {
    public static C79183m8 A00(GraphQLError graphQLError) {
        GraphQLError graphQLError2 = new GraphQLError(graphQLError.sentryBlockUserInfo, null, graphQLError.description, null, graphQLError.debugInfo, graphQLError.severity, graphQLError.code, -1, graphQLError.helpCenterId, false, false, false);
        int i = graphQLError.code;
        return (i == 102 || i == 190) ? new C32L(graphQLError2) : i != 1675007 ? i != 1675013 ? new LGD(graphQLError, null) : new C79213mC(graphQLError2) : new C3mB(graphQLError2);
    }
}
