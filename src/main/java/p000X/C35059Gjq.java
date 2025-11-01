package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;

/* renamed from: X.Gjq */
/* loaded from: classes7.dex */
public final class C35059Gjq implements InterfaceC36284HMk {
    public final /* synthetic */ EVc A00;

    public C35059Gjq(EVc eVc) {
        this.A00 = eVc;
    }

    @Override // p000X.InterfaceC36284HMk
    public final void DIQ(LiveData liveData) {
        C32805FcN c32805FcN = this.A00.A04;
        C24750yX.A0F(c32805FcN);
        C24750yX.A0G(liveData, 0);
        MediatorLiveData mediatorLiveData = c32805FcN.A01;
        mediatorLiveData.removeSource(liveData);
        mediatorLiveData.addSource(liveData, new C34570Gbh(c32805FcN, 1));
    }
}
