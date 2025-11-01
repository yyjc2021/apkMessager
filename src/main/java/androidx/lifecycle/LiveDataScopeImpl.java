package androidx.lifecycle;

import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC42501to;
import p000X.AbstractC42631u1;
import p000X.AbstractC42681u7;
import p000X.AbstractC63382tr;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C18P;
import p000X.C42651u4;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC09530Lf;
import p000X.L74;

/* loaded from: classes9.dex */
public final class LiveDataScopeImpl implements LiveDataScope {
    public final InterfaceC09530Lf coroutineContext;
    public CoroutineLiveData target;

    @NeverInline
    public LiveDataScopeImpl(CoroutineLiveData coroutineLiveData, InterfaceC09530Lf interfaceC09530Lf) {
        C18P.A1I(coroutineLiveData, interfaceC09530Lf);
        this.target = coroutineLiveData;
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        this.coroutineContext = interfaceC09530Lf.plus(((C42651u4) AbstractC42631u1.A00).A01);
    }

    @Override // androidx.lifecycle.LiveDataScope
    public Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        Object objA00 = AbstractC42681u7.A00(interfaceC09350Kg, this.coroutineContext, new L74(this, obj, null, 23));
        return objA00 != C0AY.A02 ? C0Es.A00 : objA00;
    }
}
