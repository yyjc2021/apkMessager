package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ncw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48900Ncw implements ViewModelProvider.Factory {
    public Context A00;
    public NND A01;
    public NND A02;
    public MXW A03;
    public N2K A04;
    public N0O A05;
    public NCU A06;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.LLm, androidx.lifecycle.ViewModel] */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.LLo, X.LZv, androidx.lifecycle.ViewModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.lifecycle.ViewModel] */
    /* JADX WARN: Type inference failed for: r4v7, types: [X.LLp, androidx.lifecycle.ViewModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        MediatorLiveData mediatorLiveData;
        LiveData liveDataSwitchMap;
        int i;
        ?? c45044LLm;
        if (cls.equals(C45047LLp.class)) {
            N2K n2k = this.A04;
            LLs lLs = new LLs(this.A00, this.A02, n2k, this.A05, this.A06);
            c45044LLm = new C45047LLp();
            MediatorLiveData mediatorLiveData2 = new MediatorLiveData();
            c45044LLm.A03 = mediatorLiveData2;
            MediatorLiveData mediatorLiveData3 = new MediatorLiveData();
            c45044LLm.A02 = mediatorLiveData3;
            c45044LLm.A04 = new MutableLiveData();
            c45044LLm.A05 = new MutableLiveData();
            c45044LLm.A06 = lLs;
            LiveData liveDataA01 = n2k.A01();
            c45044LLm.A01 = liveDataA01;
            mediatorLiveData2.addSource(liveDataA01, LBf.A00(LBf.A00(c45044LLm, 52), 58));
            LiveData[] liveDataArr = {liveDataA01, lLs.A03, lLs.A02, lLs.A01};
            C48897Nct c48897Nct = new C48897Nct(mediatorLiveData3, liveDataArr, 13);
            int i2 = 0;
            do {
                mediatorLiveData3.addSource(liveDataArr[i2], c48897Nct);
                i2++;
            } while (i2 < 4);
        } else {
            if (cls.equals(LLr.class)) {
                Context context = this.A00;
                N2K n2k2 = this.A04;
                LLr lLr = new LLr();
                lLr.A03 = new MediatorLiveData();
                mediatorLiveData = new MediatorLiveData();
                lLr.A04 = mediatorLiveData;
                MediatorLiveData mediatorLiveData4 = new MediatorLiveData();
                lLr.A02 = mediatorLiveData4;
                lLr.A05 = new MutableLiveData();
                MutableLiveData mutableLiveData = new MutableLiveData();
                lLr.A06 = mutableLiveData;
                lLr.A07 = n2k2;
                lLr.A00 = context;
                liveDataSwitchMap = Transformations.switchMap(mutableLiveData, new C50238OHy(lLr, 7));
                mediatorLiveData4.addSource(liveDataSwitchMap, LBf.A00(lLr, 32));
                liveDataSwitchMap.observeForever(new C48897Nct(liveDataSwitchMap, (Observer) LBf.A00(lLr, 33), 15));
                i = 34;
                c45044LLm = lLr;
            } else if (cls.equals(C45211LZv.class)) {
                NND nnd = this.A02;
                C24750yX.A0G(nnd, 1);
                c45044LLm = new C45211LZv();
                c45044LLm.A00 = nnd;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                MutableLiveData mutableLiveData2 = new MutableLiveData();
                c45044LLm.A01 = mutableLiveData2;
                c45044LLm.A00 = Transformations.switchMap(mutableLiveData2, new C50238OHy(c45044LLm, 2));
            } else {
                if (cls.equals(C45210LZu.class)) {
                    NND nnd2 = this.A02;
                    C24750yX.A0G(nnd2, 1);
                    C45210LZu c45210LZu = new C45210LZu();
                    c45210LZu.A00 = nnd2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c45210LZu;
                }
                if (cls.equals(C45046LLo.class)) {
                    NND nnd3 = this.A02;
                    C24750yX.A0G(nnd3, 1);
                    C45046LLo c45046LLo = new C45046LLo();
                    c45046LLo.A00 = nnd3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c45046LLo;
                }
                if (cls.equals(C45043LLl.class)) {
                    NND nnd4 = this.A01;
                    MXW mxw = this.A03;
                    NCU ncu = this.A06;
                    C45043LLl c45043LLl = new C45043LLl();
                    c45043LLl.A03 = ncu;
                    c45043LLl.A00 = nnd4;
                    c45043LLl.A01 = mxw;
                    return c45043LLl;
                }
                if (cls.equals(C45044LLm.class)) {
                    N2K n2k3 = this.A04;
                    c45044LLm = new C45044LLm();
                    c45044LLm.A00 = new MediatorLiveData();
                    c45044LLm.A02 = new MutableLiveData();
                    c45044LLm.A01 = new MutableLiveData();
                    c45044LLm.A03 = n2k3;
                } else {
                    if (!cls.equals(LLt.class)) {
                        if (!cls.equals(LLs.class)) {
                            throw AnonymousClass002.A05(cls, "Not aware about view model :", AnonymousClass001.A0k());
                        }
                        Context context2 = this.A00;
                        NCU ncu2 = this.A06;
                        return new LLs(context2, this.A02, this.A04, this.A05, ncu2);
                    }
                    Context context3 = this.A00;
                    N2K n2k4 = this.A04;
                    LLt lLt = new LLt();
                    lLt.A03 = new MediatorLiveData();
                    mediatorLiveData = new MediatorLiveData();
                    lLt.A04 = mediatorLiveData;
                    MediatorLiveData mediatorLiveData5 = new MediatorLiveData();
                    lLt.A02 = mediatorLiveData5;
                    lLt.A05 = new MutableLiveData();
                    MutableLiveData mutableLiveData3 = new MutableLiveData();
                    lLt.A06 = mutableLiveData3;
                    lLt.A07 = n2k4;
                    lLt.A00 = context3;
                    liveDataSwitchMap = Transformations.switchMap(mutableLiveData3, new C50238OHy(lLt, 8));
                    mediatorLiveData5.addSource(liveDataSwitchMap, LBf.A00(lLt, 39));
                    liveDataSwitchMap.observeForever(new C48897Nct(liveDataSwitchMap, (Observer) LBf.A00(lLt, 40), 15));
                    i = 41;
                    c45044LLm = lLt;
                }
            }
            mediatorLiveData.addSource(liveDataSwitchMap, LBf.A00(c45044LLm, i));
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c45044LLm;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }
}
