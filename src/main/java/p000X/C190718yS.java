package p000X;

import com.google.common.base.Function;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* renamed from: X.8yS */
/* loaded from: classes5.dex */
public final class C190718yS implements C4AA {

    /* renamed from: $t */
    public final int f583$t;
    public final Object A00;
    public final Object A01;

    public C190718yS(Object obj, Object obj2, int i) {
        this.f583$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.C4AA
    public final ListenableFuture ADF() {
        switch (this.f583$t) {
            case 0:
                return C2AA.A00((InterfaceC878647k) this.A00, ((C125165uq) this.A01).A01, C1E5.A01);
            case 1:
                return C2AA.A01((Function) this.A00, ((C125165uq) this.A01).A01);
            default:
                return C1E6.A09(((Callable) this.A01).call());
        }
    }

    public String toString() {
        return 2 - this.f583$t != 0 ? super.toString() : this.A01.toString();
    }
}
