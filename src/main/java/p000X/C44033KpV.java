package p000X;

import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.KpV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C44033KpV extends C0RQ implements Function2 {
    public static final C44033KpV A00 = new C44033KpV();

    public C44033KpV() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj;
        AbstractC22352AkD.A1P(obj2);
        interfaceC10960Sg.DCf(813998513);
        UBY uby = C41641Jkx.A0N.A02(interfaceC10960Sg).A0K;
        K2E k2e = new K2E();
        k2e.A01 = uby;
        k2e.A00 = 32;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC10960Sg.ARQ();
        return k2e;
    }
}
