package p000X;

import com.facebook.base.activity.FbFragmentActivity;

/* loaded from: classes6.dex */
public final class DI4 implements InterfaceC78143k6 {

    /* renamed from: $t */
    public final int f1223$t;
    public final Object A00;

    public DI4(Object obj, int i) {
        this.f1223$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC78143k6
    public final boolean CHg() {
        ((FbFragmentActivity) this.A00).finish();
        return true;
    }
}
