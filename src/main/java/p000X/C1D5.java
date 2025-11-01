package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers$NonSerializableMemoizingSupplier;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.1D5 */
/* loaded from: classes2.dex */
public final class C1D5 {
    public final C0M4 A00;
    public final Supplier A01;
    public final Supplier A02;
    public final Supplier A03;
    public final C0M4 A04;

    public C1D5(int i) {
        this.A03 = new Suppliers$NonSerializableMemoizingSupplier(new C62532sN(this, 2));
        this.A01 = new Suppliers$NonSerializableMemoizingSupplier(new C62532sN(this, 0));
        this.A02 = new Suppliers$NonSerializableMemoizingSupplier(new C62532sN(this, 1));
    }

    public ImmutableSet A00() {
        this.A00.get();
        C1F6 c1f6 = new C1F6();
        c1f6.A07(C1FC.A03);
        C1FC c1fc = (C1FC) this.A04.get();
        C1F6 c1f62 = new C1F6();
        InterfaceC88924Cq interfaceC88924Cq = (InterfaceC88924Cq) c1fc.A00.get();
        c1fc.A01.get();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC88924Cq;
        if (mobileConfigUnsafeContext.Ac4(36316267770424302L)) {
            c1f62.A08("bg");
        }
        if (mobileConfigUnsafeContext.Ac4(36316267770293228L)) {
            c1f62.A08("fa");
        }
        if (mobileConfigUnsafeContext.Ac4(36316267770031080L)) {
            c1f62.A08("fb");
        }
        if (mobileConfigUnsafeContext.Ac4(36316267770162154L)) {
            c1f62.A08("iw");
            c1f62.A08("he");
        }
        if (mobileConfigUnsafeContext.Ac4(36316267770555376L)) {
            c1f62.A08("km");
        }
        if (mobileConfigUnsafeContext.Ac4(36316267770227691L)) {
            c1f62.A08("my");
        }
        if (mobileConfigUnsafeContext.Ac4(36316267770489839L)) {
            c1f62.A08("ro");
        }
        if (mobileConfigUnsafeContext.Ac4(36316267770358765L)) {
            c1f62.A08("sr");
        }
        c1f6.A07(c1f62.build());
        return c1f6.build();
    }

    public C1D5() {
        this(0);
        this.A00 = new C271918d(65800);
        this.A04 = new C271818c(16488);
    }
}
