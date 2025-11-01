package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mrl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47995Mrl {
    public final MutableLiveData A00;
    public final LiveData A01;

    public C47995Mrl() {
        MZD mzd = new MZD();
        mzd.A00 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MutableLiveData mutableLiveDataA0B = AbstractC22352AkD.A0B(mzd);
        this.A00 = mutableLiveDataA0B;
        this.A01 = mutableLiveDataA0B;
    }
}
