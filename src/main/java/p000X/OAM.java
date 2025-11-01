package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OAM implements Runnable {
    public static final String __redex_internal_original_name = "DataFetchActionHandler$fetchPaymentEntries$1";
    public final /* synthetic */ Observer A00;
    public final /* synthetic */ NG9 A01;

    public OAM(Observer observer, NG9 ng9) {
        this.A01 = ng9;
        this.A00 = observer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MutableLiveData mutableLiveDataA01;
        NG9 ng9 = this.A01;
        C99434ki c99434ki = ng9.A0J;
        C48213Mw2 c48213Mw2 = ng9.A07;
        AbstractC99534ks.A01(EnumC99524kr.A06, c99434ki, c48213Mw2.A03.A03);
        LifecycleOwner lifecycleOwner = ng9.A03;
        if (lifecycleOwner != null) {
            C48372N0p c48372N0p = ng9.A0O;
            if (c48372N0p == null) {
                C99424kh c99424kh = ng9.A0D;
                Context context = ng9.A00;
                C18O.A1M(c99424kh, 2, context);
                c48372N0p = new C48372N0p();
                c48372N0p.A04 = c48213Mw2;
                c48372N0p.A05 = c99424kh;
                c48372N0p.A01 = lifecycleOwner;
                c48372N0p.A00 = context;
                c48372N0p.A02 = new MutableLiveData();
                c48372N0p.A03 = LBf.A00(c48372N0p, 59);
                C48372N0p.A00(c48372N0p);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            ng9.A0O = c48372N0p;
            if (c48372N0p == null || (mutableLiveDataA01 = c48372N0p.A01()) == null) {
                return;
            }
            Observer observer = this.A00;
            mutableLiveDataA01.removeObserver(observer);
            mutableLiveDataA01.observe(lifecycleOwner, observer);
        }
    }
}
