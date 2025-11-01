package p000X;

import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RB9 implements InterfaceC55726RnR {
    @Override // p000X.InterfaceC55726RnR
    public InterfaceC56022RuS AJM(InterfaceC56077RvR interfaceC56077RvR, InterfaceC55877RrW interfaceC55877RrW, QSX qsx, int i, boolean z) {
        AbstractC93764aE.A13(interfaceC56077RvR, interfaceC55877RrW, qsx);
        RB8 rb8 = new RB8();
        rb8.A06 = interfaceC56077RvR;
        rb8.A0C = qsx;
        rb8.A0H = z;
        rb8.A01 = i;
        rb8.A07 = new C51764P1g(TimeUnit.MICROSECONDS, -1L, -1L);
        rb8.A0F = AnonymousClass001.A0w();
        rb8.A03 = Long.MAX_VALUE;
        rb8.A09 = interfaceC55877RrW;
        rb8.A05 = new QR4();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rb8;
    }
}
