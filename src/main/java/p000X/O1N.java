package p000X;

import androidx.lifecycle.MutableLiveData;

/* loaded from: classes9.dex */
public final class O1N implements OX8 {
    public final /* synthetic */ MutableLiveData A00;

    public O1N(MutableLiveData mutableLiveData) {
        this.A00 = mutableLiveData;
    }

    @Override // p000X.OX8
    public void CN8(Throwable th) {
        C24750yX.A0G(th, 0);
        this.A00.setValue(NPO.A03(null, th));
    }

    @Override // p000X.OX8
    public void CN9(String str) {
        this.A00.setValue(NPO.A02(str));
    }
}
