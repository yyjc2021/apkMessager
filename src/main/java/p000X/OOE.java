package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OOE extends C0RQ implements Function0 {
    public static final OOE A00 = new OOE();

    public OOE() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
        C24750yX.A0G(interfaceC17960lNA0P, 2);
        C46851MSv c46851MSv = new C46851MSv();
        c46851MSv.A00 = 300000L;
        c46851MSv.A02 = interfaceC17960lNA0P;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46851MSv;
    }
}
