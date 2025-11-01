package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.mobileconfig.factory.MobileConfigUpdateConfigsCallback;

/* loaded from: classes7.dex */
public final class GwV implements MobileConfigUpdateConfigsCallback {
    public final /* synthetic */ MutableLiveData A00;
    public final /* synthetic */ C34077G3o A01;

    public GwV(MutableLiveData mutableLiveData, C34077G3o c34077G3o) {
        this.A01 = c34077G3o;
        this.A00 = mutableLiveData;
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUpdateConfigsCallback
    public final void onNetworkComplete(boolean z) {
        AbstractC22357AkI.A0G(this.A01.A03).A00(this.A00, Boolean.valueOf(z));
    }
}
