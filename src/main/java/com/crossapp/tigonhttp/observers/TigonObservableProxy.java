package com.crossapp.tigonhttp.observers;

import com.facebook.tigon.TigonXplatService;
import com.facebook.tigon.tigonobserver.TigonObservable;
import java.util.concurrent.Executor;
import p000X.C24750yX;
import p000X.InterfaceC76253eq;
import p000X.InterfaceC76483fP;

/* loaded from: classes2.dex */
public final class TigonObservableProxy {
    public TigonObservable tigonObservableBackingField;

    public final void addTigonDebugObserver(InterfaceC76253eq interfaceC76253eq) {
        C24750yX.A0G(interfaceC76253eq, 0);
        TigonObservable tigonObservable = this.tigonObservableBackingField;
        if (tigonObservable != null) {
            synchronized (tigonObservable) {
                tigonObservable.mDebugObservers.add(interfaceC76253eq);
            }
        }
    }

    public final void addTigonObserver(InterfaceC76483fP interfaceC76483fP) {
        C24750yX.A0G(interfaceC76483fP, 0);
        TigonObservable tigonObservable = this.tigonObservableBackingField;
        if (tigonObservable != null) {
            synchronized (tigonObservable) {
                tigonObservable.mObservers.add(interfaceC76483fP);
            }
        }
    }

    public final void setTigonObservable(TigonXplatService tigonXplatService, Executor executor, InterfaceC76483fP[] interfaceC76483fPArr, InterfaceC76253eq[] interfaceC76253eqArr) {
        boolean zA0Q = C24750yX.A0Q(0, tigonXplatService, executor);
        C24750yX.A0J(interfaceC76483fPArr, interfaceC76253eqArr);
        this.tigonObservableBackingField = new TigonObservable(tigonXplatService, zA0Q, false, executor, interfaceC76483fPArr, interfaceC76253eqArr);
    }
}
