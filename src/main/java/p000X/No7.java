package p000X;

import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.graphservice.interfaces.GraphQLService;
import com.facebook.tigon.TigonErrorException;

/* loaded from: classes9.dex */
public final class No7 implements GraphQLService.OperationCallbacks {
    public ReqContext A00;
    public GraphQLService.OperationCallbacks A01;

    @Override // com.facebook.graphservice.interfaces.GraphQLService.OperationCallbacks
    public void onError(TigonErrorException tigonErrorException) {
        int iA04 = AbstractC44815L6u.A04(tigonErrorException);
        ReqContext reqContext = this.A00;
        ReqContext reqContextA02 = C03H.A02(reqContext, reqContext.getTag(), iA04);
        try {
            this.A01.onError(tigonErrorException);
        } finally {
        }
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService.OperationCallbacks
    public void onSuccess() {
        int iResolveName = ReqContextTypeResolver.resolveName("graphql_java");
        ReqContext reqContext = this.A00;
        ReqContext reqContextA02 = C03H.A02(reqContext, reqContext.getTag(), iResolveName);
        try {
            this.A01.onSuccess();
        } finally {
        }
    }
}
