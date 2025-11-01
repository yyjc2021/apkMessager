package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.9XC, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9XC extends AbstractC188148tm {
    public MigColorScheme A00;
    public InterfaceC875945w A01;
    public InterfaceC22078AfE A02;

    @NeverInline
    public C9XC(MigColorScheme migColorScheme, InterfaceC875945w interfaceC875945w, InterfaceC22078AfE interfaceC22078AfE) {
        C18Q.A0W(migColorScheme, interfaceC22078AfE, interfaceC875945w);
        this.A00 = migColorScheme;
        this.A02 = interfaceC22078AfE;
        this.A01 = interfaceC875945w;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
