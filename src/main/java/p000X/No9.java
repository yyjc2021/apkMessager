package p000X;

import com.facebook.graphservice.interfaces.GraphQLService;
import com.facebook.tigon.TigonErrorException;

/* loaded from: classes9.dex */
public final class No9 implements GraphQLService.OperationCallbacks {
    public final /* synthetic */ C49363Nmn A00;
    public final /* synthetic */ OWQ A01;

    public No9(C49363Nmn c49363Nmn, OWQ owq) {
        this.A00 = c49363Nmn;
        this.A01 = owq;
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService.OperationCallbacks
    public void onError(TigonErrorException tigonErrorException) {
        this.A01.onFailure(tigonErrorException);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService.OperationCallbacks
    public void onSuccess() {
        this.A01.onSuccess();
    }
}
