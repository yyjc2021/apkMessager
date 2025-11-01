package p000X;

import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.QIn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53464QIn {
    public final C273418w A00;
    public final C273418w A01;
    public final C52441PnR A02;

    public C53464QIn() {
        C273418w c273418wA0X = AbstractC93734aB.A0X();
        this.A01 = c273418wA0X;
        this.A00 = C273518x.A00(16414);
        InterfaceC12540aG interfaceC12540aGA03 = C273418w.A03(c273418wA0X);
        Executor executorA0E = C273418w.A0E(this.A00);
        C52441PnR c52441PnR = new C52441PnR();
        c52441PnR.A00 = interfaceC12540aGA03;
        c52441PnR.A01 = executorA0E;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c52441PnR;
    }
}
