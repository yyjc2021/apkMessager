package p000X;

import com.facebook.graphservice.interfaces.GraphQLService;
import com.facebook.tigon.TigonErrorException;

/* loaded from: classes9.dex */
public final class No8 implements GraphQLService.OperationCallbacks {
    public final /* synthetic */ C48631NDf A00;

    public No8(C48631NDf c48631NDf) {
        this.A00 = c48631NDf;
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService.OperationCallbacks
    public void onError(TigonErrorException tigonErrorException) {
        C48631NDf.A00(EnumC46569MFw.DOWNLOAD_ERROR, this.A00, tigonErrorException);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService.OperationCallbacks
    public void onSuccess() {
        C48631NDf.A00(EnumC46569MFw.IDLE_STATE, this.A00, null);
    }
}
