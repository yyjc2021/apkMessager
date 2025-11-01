package p000X;

import com.google.common.base.Supplier;

/* loaded from: classes10.dex */
public final class RE5 implements Supplier {

    /* renamed from: $t */
    public final int f3184$t;

    public RE5(int i) {
        this.f3184$t = i;
    }

    @Override // com.google.common.base.Supplier
    public final Object get() {
        switch (this.f3184$t) {
            case 0:
                return new C54251Qz3();
            case 1:
            case 2:
            case 3:
                return C18O.A0Z();
            default:
                return null;
        }
    }
}
