package p000X;

import com.facebook.graphql.error.GraphQLError;
import redex.C$StoreFenceHelper;

/* renamed from: X.FqA, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33471FqA {
    public static final C31727ErS A00(Throwable th) {
        LGD lgd;
        GraphQLError graphQLError;
        C24750yX.A0G(th, 0);
        if (!(th instanceof LGD) || (lgd = (LGD) th) == null || (graphQLError = lgd.error) == null) {
            return null;
        }
        String str = graphQLError.summary;
        C24750yX.A0B(str);
        String str2 = graphQLError.description;
        C24750yX.A0B(str2);
        C31727ErS c31727ErS = new C31727ErS();
        c31727ErS.A01 = str;
        c31727ErS.A00 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31727ErS;
    }
}
