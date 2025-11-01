package p000X;

import com.facebook.graphservice.interfaces.GraphQLService;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.tigon.TigonErrorException;

/* loaded from: classes9.dex */
public final class No6 implements GraphQLService.DataCallbacks {
    public final /* synthetic */ L8K A00;

    public No6(L8K l8k) {
        this.A00 = l8k;
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService.DataCallbacks
    public void onError(TigonErrorException tigonErrorException, Summary summary) {
        C24750yX.A0G(tigonErrorException, 0);
        this.A00.onError(tigonErrorException, summary);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService.DataCallbacks
    public void onUpdate(Tree tree, Summary summary) {
        C24750yX.A0G(tree, 0);
        this.A00.onUpdate(tree, summary);
    }
}
