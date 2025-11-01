package p000X;

import com.facebook.fury.context.ReqContext;
import com.facebook.graphservice.interfaces.GraphQLService;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.tigon.TigonErrorException;

/* renamed from: X.No5, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49433No5 implements GraphQLService.DataCallbacks {
    public ReqContext A00;
    public GraphQLService.DataCallbacks A01;

    @Override // com.facebook.graphservice.interfaces.GraphQLService.DataCallbacks
    public void onError(TigonErrorException tigonErrorException, Summary summary) {
        int iA04 = AbstractC44815L6u.A04(tigonErrorException);
        ReqContext reqContext = this.A00;
        ReqContext reqContextA02 = C03H.A02(reqContext, reqContext.getTag(), iA04);
        try {
            this.A01.onError(tigonErrorException, summary);
        } finally {
        }
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService.DataCallbacks
    public void onUpdate(Tree tree, Summary summary) {
        int iA04 = AbstractC44815L6u.A04(tree);
        ReqContext reqContext = this.A00;
        ReqContext reqContextA02 = C03H.A02(reqContext, reqContext.getTag(), iA04);
        try {
            this.A01.onUpdate(tree, summary);
        } finally {
        }
    }
}
