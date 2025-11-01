package p000X;

import androidx.lifecycle.MutableLiveData;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DIf */
/* loaded from: classes6.dex */
public final class C28008DIf implements InterfaceC50456OTm {

    /* renamed from: $t */
    public final int f1228$t;
    public final Object A00;
    public final Object A01;

    public C28008DIf(Object obj, Object obj2, int i) {
        this.f1228$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC50456OTm
    public final void BUl(Throwable th) {
        C22G c22gA0G;
        MutableLiveData mutableLiveData;
        Object objA0g;
        switch (this.f1228$t) {
            case 0:
                c22gA0G = AbstractC22357AkI.A0G(((C26145CUa) this.A01).A03);
                mutableLiveData = (MutableLiveData) this.A00;
                objA0g = C18N.A0g();
                break;
            case 1:
                c22gA0G = AbstractC22357AkI.A0G(((C26169CVr) this.A01).A03);
                mutableLiveData = (MutableLiveData) this.A00;
                objA0g = C5N.A00;
                break;
            default:
                Function1 function1 = (Function1) this.A01;
                C24750yX.A0F(th);
                function1.invoke(th);
                ((InterfaceC89424Fb) this.A00).AGG(th);
                return;
        }
        c22gA0G.A00(mutableLiveData, objA0g);
    }
}
