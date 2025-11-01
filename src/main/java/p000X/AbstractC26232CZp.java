package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import kotlin.jvm.functions.Function2;

/* renamed from: X.CZp */
/* loaded from: classes6.dex */
public abstract class AbstractC26232CZp {
    public static final MediatorLiveData A00(LiveData liveData, LiveData liveData2, Function2 function2) {
        boolean zA0V = C24750yX.A0V(liveData, liveData2);
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C22368AkU c22368AkU = new C22368AkU(5, liveData, mediatorLiveData, function2, liveData2);
        DGL.A01(liveData, mediatorLiveData, new C43769Kkr(c22368AkU, 28), zA0V ? 1 : 0);
        DGL.A01(liveData2, mediatorLiveData, new C43769Kkr(c22368AkU, 29), zA0V ? 1 : 0);
        return mediatorLiveData;
    }
}
