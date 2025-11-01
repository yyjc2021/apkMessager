package p000X;

import com.facebook.fury.context.ReqContext;
import com.facebook.graphservice.interfaces.GraphQLService;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.tigon.TigonErrorException;

/* loaded from: classes9.dex */
public final class No4 implements GraphQLService.DataCallbacks {
    public GraphQLService.DataCallbacks A00;

    @Override // com.facebook.graphservice.interfaces.GraphQLService.DataCallbacks
    public void onError(TigonErrorException tigonErrorException, Summary summary) {
        ReqContext reqContextA04 = C03H.A04("GraphQLConsistency_onError", AbstractC44815L6u.A04(tigonErrorException));
        try {
            this.A00.onError(tigonErrorException, summary);
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(reqContextA04, th);
                throw th2;
            }
        }
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService.DataCallbacks
    public void onUpdate(Tree tree, Summary summary) {
        ReqContext reqContextA04 = C03H.A04("GraphQLConsistency_onUpdate", AbstractC44815L6u.A04(tree));
        try {
            this.A00.onUpdate(tree, summary);
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(reqContextA04, th);
                throw th2;
            }
        }
    }
}
