package p000X;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.20F */
/* loaded from: classes2.dex */
public final class C20F {
    public static final AtomicInteger A09 = new AtomicInteger(0);
    public final int A00;
    public final C49K A01;
    public final InterfaceC89364Et A02;
    public final C4BP A03;
    public final C20T A04;
    public final AtomicReference A05;
    public final boolean A06;
    public final InterfaceC880648j A07;
    public final InterfaceC879247s A08;

    public C20F(InterfaceC880648j interfaceC880648j, C49K c49k, InterfaceC89364Et interfaceC89364Et, C4BP c4bp, C4BC c4bc, InterfaceC879247s interfaceC879247s, int i) {
        C24750yX.A0G(interfaceC89364Et, 4);
        C24750yX.A0G(c49k, 6);
        this.A00 = i;
        this.A03 = c4bp;
        this.A02 = interfaceC89364Et;
        this.A07 = interfaceC880648j;
        this.A01 = c49k;
        this.A08 = interfaceC879247s;
        boolean z = AnonymousClass050.defaultInstance.A0N;
        this.A06 = z;
        this.A04 = new C20T(c4bc, i, z);
        this.A05 = new AtomicReference();
    }
}
