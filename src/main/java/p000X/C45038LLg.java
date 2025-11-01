package p000X;

import androidx.lifecycle.MutableLiveData;
import redex.C$StoreFenceHelper;

/* renamed from: X.LLg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45038LLg extends MutableLiveData {
    public final /* synthetic */ NE0 A00;

    public C45038LLg(NE0 ne0) {
        this.A00 = ne0;
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        NE0 ne0 = this.A00;
        synchronized (ne0) {
            ne0.A02.getPackageName();
            MutableLiveData mutableLiveData = ne0.A03;
            Throwable thA1I = ECF.A1I("Package name could not be found.");
            C46812MRc c46812MRc = new C46812MRc();
            c46812MRc.A00 = null;
            c46812MRc.A01 = thA1I;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            mutableLiveData.postValue(c46812MRc);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void onInactive() {
        synchronized (this.A00) {
        }
    }
}
