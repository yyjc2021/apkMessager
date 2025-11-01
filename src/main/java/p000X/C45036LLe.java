package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import redex.C$StoreFenceHelper;

/* renamed from: X.LLe */
/* loaded from: classes9.dex */
public final class C45036LLe extends MediatorLiveData implements OVF {
    public LiveData A00;
    public OXD A01;
    public final /* synthetic */ NKp A02;

    public C45036LLe(NKp nKp) {
        this.A02 = nKp;
    }

    @Override // p000X.OVF
    public /* bridge */ /* synthetic */ void CcJ(Object obj) {
        MX4 mx4 = (MX4) obj;
        Integer num = C0RG.A00;
        NPO npo = new NPO();
        npo.A00 = num;
        npo.A01 = null;
        npo.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LiveData liveData = this.A00;
        if (liveData != null) {
            removeSource(liveData);
        }
        this.A00 = null;
        this.A02.A02.A00.A02.execute(new OCX(mx4, this));
    }

    @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.LiveData
    public void onActive() {
        super.onActive();
        OXD oxd = this.A01;
        if (oxd != null) {
            oxd.A6q(this);
        }
    }

    @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.LiveData
    public void onInactive() {
        super.onInactive();
        OXD oxd = this.A01;
        if (oxd != null) {
            oxd.ANd(this);
        }
    }
}
