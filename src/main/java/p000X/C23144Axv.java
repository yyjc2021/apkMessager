package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.List;

/* renamed from: X.Axv */
/* loaded from: classes6.dex */
public final class C23144Axv extends ViewModel {
    public EnumC198219Yb A00;
    public final LiveData A01;
    public final LiveData A02;
    public final MutableLiveData A03;
    public final MutableLiveData A04;

    public C23144Axv() {
        MutableLiveData mutableLiveDataA0B = AbstractC22352AkD.A0B(null);
        this.A04 = mutableLiveDataA0B;
        this.A02 = mutableLiveDataA0B;
        MutableLiveData mutableLiveDataA0B2 = AbstractC22352AkD.A0B(null);
        this.A03 = mutableLiveDataA0B2;
        this.A01 = mutableLiveDataA0B2;
        this.A00 = EnumC198219Yb.A04;
    }

    public final void A00(EnumC198219Yb enumC198219Yb) {
        List list;
        MutableLiveData mutableLiveData = this.A04;
        BTS bts = (BTS) mutableLiveData.getValue();
        if (bts == null || (list = (List) bts.A00) == null) {
            list = C17700kr.A00;
        }
        AbstractC22360AkL.A13(mutableLiveData, AbstractC26694Ci2.A00, new BTS(enumC198219Yb, list));
    }

    public final void A01(List list) {
        BTS bts;
        EnumC198219Yb enumC198219Yb;
        C24750yX.A0G(list, 0);
        MutableLiveData mutableLiveData = this.A04;
        BTS bts2 = (BTS) mutableLiveData.getValue();
        if (((bts2 != null ? bts2.A01 : null) == EnumC198219Yb.A02 && list.isEmpty()) || (bts = (BTS) mutableLiveData.getValue()) == null || (enumC198219Yb = (EnumC198219Yb) bts.A01) == null) {
            enumC198219Yb = EnumC198219Yb.A04;
        }
        AbstractC22360AkL.A13(mutableLiveData, AbstractC26694Ci2.A00, new BTS(enumC198219Yb, list));
    }
}
