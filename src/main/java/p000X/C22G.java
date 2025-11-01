package p000X;

import androidx.lifecycle.MutableLiveData;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.22G, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C22G {
    public final C273418w A00 = C273518x.A00(16424);

    public final void A00(MutableLiveData mutableLiveData, Object obj) {
        C24750yX.A0G(mutableLiveData, 0);
        if (((C1CI) this.A00.A00.get()).A0A()) {
            mutableLiveData.setValue(obj);
        } else {
            mutableLiveData.postValue(obj);
        }
    }

    @NeverInline
    public final void A01(C23J c23j, Object obj) {
        C24750yX.A0G(c23j, 0);
        if (C273418w.A07(this.A00).A0A()) {
            c23j.setValue(obj);
        } else {
            c23j.postValue(obj);
        }
    }
}
