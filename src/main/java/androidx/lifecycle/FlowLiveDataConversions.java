package androidx.lifecycle;

import com.facebook.proxygen.LigerSamplePolicy;
import p000X.AbstractC42501to;
import p000X.AbstractC42631u1;
import p000X.AbstractC42831uN;
import p000X.AbstractC63382tr;
import p000X.C0AQ;
import p000X.C0B4;
import p000X.C0G6;
import p000X.C0RG;
import p000X.C0SC;
import p000X.C0WF;
import p000X.C24750yX;
import p000X.C42451tj;
import p000X.C42651u4;
import p000X.C43081up;
import p000X.C50233OHt;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC09530Lf;
import p000X.InterfaceC17500kW;
import p000X.InterfaceC880948m;
import p000X.L74;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class FlowLiveDataConversions {
    public static final InterfaceC17500kW asFlow(LiveData liveData) {
        C24750yX.A0G(liveData, 0);
        return C0B4.A00(C0RG.A00, C0G6.A00(new L74((InterfaceC09350Kg) null, liveData, 21)), -1);
    }

    public static final LiveData asLiveData(InterfaceC17500kW interfaceC17500kW, InterfaceC09530Lf interfaceC09530Lf, long j) {
        C24750yX.A0I(interfaceC17500kW, interfaceC09530Lf);
        L74 l74 = new L74((InterfaceC09350Kg) null, interfaceC17500kW, 22);
        CoroutineLiveData coroutineLiveData = new CoroutineLiveData();
        C42451tj c42451tj = new C42451tj((InterfaceC880948m) interfaceC09530Lf.get(InterfaceC880948m.A00));
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        C43081up c43081upA02 = AbstractC42831uN.A02(C0AQ.A02(((C42651u4) AbstractC42631u1.A00).A01, interfaceC09530Lf).plus(c42451tj));
        C50233OHt c50233OHt = new C50233OHt(coroutineLiveData, 0);
        BlockRunner blockRunner = new BlockRunner();
        blockRunner.liveData = coroutineLiveData;
        blockRunner.block = l74;
        blockRunner.timeoutInMs = LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
        blockRunner.scope = c43081upA02;
        blockRunner.onDone = c50233OHt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        coroutineLiveData.blockRunner = blockRunner;
        if (interfaceC17500kW instanceof C0WF) {
            boolean zA03 = C0SC.A00().A03();
            Object value = ((C0WF) interfaceC17500kW).getValue();
            if (!zA03) {
                coroutineLiveData.postValue(value);
                return coroutineLiveData;
            }
            coroutineLiveData.setValue(value);
        }
        return coroutineLiveData;
    }
}
