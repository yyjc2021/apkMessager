package p000X;

import com.facebook.graphservice.interfaces.Summary;

/* loaded from: classes9.dex */
public final class LAM extends L8K {
    public final C118805ie A00;

    public LAM(C118805ie c118805ie) {
        super(c118805ie.A01.getQuery());
        this.A00 = c118805ie;
    }

    @Override // p000X.L8K
    public void onError(Throwable th) {
        this.A00.onFailure(th);
    }

    @Override // p000X.L8K
    public void onModelUpdate(Object obj, Summary summary) {
        if (obj != null) {
            this.A00.onSuccess(obj);
        }
    }
}
