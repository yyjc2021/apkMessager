package p000X;

import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.ViewModelStoreOwner;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2sg */
/* loaded from: classes2.dex */
public final class C62722sg implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f192$t;
    public final Object A00;

    public C62722sg(Object obj, int i) {
        this.f192$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f192$t) {
            case 0:
                return SavedStateHandleSupport.getSavedStateHandlesVM((ViewModelStoreOwner) this.A00);
            case 1:
                return C3D5.A00((C06T) this.A00).get("extra");
            case 2:
                return AbstractC272018e.A08(null, ((C472025r) this.A00).A02, 98344);
            default:
                C2IB c2ib = ((C459220a) this.A00).A00.A05.A02;
                return String.valueOf(c2ib != null ? c2ib.A00 : -1);
        }
    }
}
