package p000X;

import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.5R7 */
/* loaded from: classes4.dex */
public final class C5R7 {
    public final Random A00 = (Random) AbstractC272018e.A05(131137);

    public C32985Fgi A00(InterfaceC36361HPm interfaceC36361HPm, long j, long j2) {
        Random random = this.A00;
        C32985Fgi c32985Fgi = new C32985Fgi();
        c32985Fgi.A05 = new AtomicBoolean();
        c32985Fgi.A06 = new AtomicBoolean();
        c32985Fgi.A02 = 20L;
        c32985Fgi.A01 = j;
        c32985Fgi.A00 = j2;
        c32985Fgi.A03 = interfaceC36361HPm;
        c32985Fgi.A04 = random;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32985Fgi;
    }
}
