package p000X;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers$NonSerializableMemoizingSupplier;

/* loaded from: classes9.dex */
public final class LBK {
    public final Supplier A00;
    public final C4IN A01;
    public final C4IN A02;

    public LBK(int i) {
        this.A02 = new C31701Wa().A01(new LBD(this, 0));
        this.A01 = new C31701Wa().A01(new LBD(this, 1));
        this.A00 = new Suppliers$NonSerializableMemoizingSupplier(new RE8(this, 1));
    }

    public LBK() {
        this(0);
    }
}
