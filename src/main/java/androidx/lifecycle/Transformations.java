package androidx.lifecycle;

import kotlin.jvm.functions.Function1;
import p000X.C03G;
import p000X.C0BN;
import p000X.C0Es;
import p000X.C0SG;
import p000X.C24750yX;
import p000X.C30186ECd;
import p000X.C36153HGr;
import p000X.C44819L7a;

/* loaded from: classes4.dex */
public abstract class Transformations {
    public static final LiveData distinctUntilChanged(LiveData liveData) {
        MediatorLiveData mediatorLiveData;
        C24750yX.A0G(liveData, 0);
        C0BN c0bn = new C0BN();
        c0bn.element = true;
        if (liveData.mData != LiveData.NOT_SET) {
            c0bn.element = false;
            mediatorLiveData = new MediatorLiveData(liveData.getValue());
            mediatorLiveData.mSources = new C0SG();
        } else {
            mediatorLiveData = new MediatorLiveData();
        }
        mediatorLiveData.addSource(liveData, new C30186ECd(new C44819L7a(mediatorLiveData, c0bn, 1), 0));
        return mediatorLiveData;
    }

    public static final LiveData map(LiveData liveData, Function1 function1) {
        MediatorLiveData mediatorLiveData;
        C24750yX.A0G(liveData, 0);
        if (liveData.mData != LiveData.NOT_SET) {
            mediatorLiveData = new MediatorLiveData(function1.invoke(liveData.getValue()));
            mediatorLiveData.mSources = new C0SG();
        } else {
            mediatorLiveData = new MediatorLiveData();
        }
        mediatorLiveData.addSource(liveData, new C30186ECd(new C44819L7a(mediatorLiveData, function1, 0), 0));
        return mediatorLiveData;
    }

    public static final LiveData switchMap(LiveData liveData, final Function1 function1) {
        final MediatorLiveData mediatorLiveData;
        LiveData liveData2;
        C24750yX.A0G(liveData, 0);
        final C03G c03g = new C03G();
        Object obj = liveData.mData;
        Object obj2 = LiveData.NOT_SET;
        if (obj == obj2 || (liveData2 = (LiveData) function1.invoke(liveData.getValue())) == null || liveData2.mData == obj2) {
            mediatorLiveData = new MediatorLiveData();
        } else {
            mediatorLiveData = new MediatorLiveData(liveData2.getValue());
            mediatorLiveData.mSources = new C0SG();
        }
        mediatorLiveData.addSource(liveData, new C30186ECd(new Function1() { // from class: androidx.lifecycle.Transformations$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                Function1 function12 = function1;
                C03G c03g2 = c03g;
                MediatorLiveData mediatorLiveData2 = mediatorLiveData;
                LiveData liveData3 = (LiveData) function12.invoke(obj3);
                Object obj4 = c03g2.element;
                if (obj4 != liveData3) {
                    if (obj4 != null) {
                        mediatorLiveData2.removeSource((LiveData) obj4);
                    }
                    c03g2.element = liveData3;
                    if (liveData3 != null) {
                        mediatorLiveData2.addSource(liveData3, new C30186ECd(new C36153HGr(mediatorLiveData2, 0), 0));
                    }
                }
                return C0Es.A00;
            }
        }, 0));
        return mediatorLiveData;
    }
}
