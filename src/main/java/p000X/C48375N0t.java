package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.N0t */
/* loaded from: classes9.dex */
public final class C48375N0t {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final Context A05;
    public final Context A06;
    public final C65602y5 A07;

    public C48375N0t() {
        Context contextA00 = FbInjector.A00();
        this.A05 = contextA00;
        this.A02 = AbstractC93754aD.A0Q(131485);
        this.A03 = C273318u.A00(131486);
        this.A01 = ECF.A0Y();
        this.A04 = AbstractC93734aB.A0X();
        C65602y5 c65602y5A01 = C1O9.A01(contextA00);
        C24750yX.A0C(c65602y5A01);
        this.A07 = c65602y5A01;
        this.A00 = C273318u.A00(131487);
        this.A06 = FbInjector.A00();
    }

    public final C46882MUg A00() {
        Context context = this.A06;
        C24750yX.A0B(context);
        C46955MXx c46955MXx = (C46955MXx) C273418w.A0D(this.A02);
        C273418w.A0G(this.A00);
        C48092MtV c48092MtV = new C48092MtV();
        c48092MtV.A00 = context;
        c48092MtV.A01 = C273518x.A00(16414);
        c48092MtV.A02 = C273518x.A00(65727);
        c48092MtV.A03 = C273518x.A00(65648);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C273418w.A0G(this.A03);
        MTX mtx = new MTX();
        mtx.A00 = context;
        mtx.A01 = C273518x.A00(16414);
        mtx.A02 = C273518x.A00(65727);
        mtx.A03 = C273518x.A00(65648);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ExecutorService executorServiceA18 = ECH.A18(this.A01);
        InterfaceC12540aG interfaceC12540aGA03 = C273418w.A03(this.A04);
        C24750yX.A0G(interfaceC12540aGA03, 1);
        NCW ncw = new NCW();
        ncw.A00 = interfaceC12540aGA03;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C18O.A1M(c46955MXx, 1, executorServiceA18);
        C46882MUg c46882MUg = new C46882MUg();
        c46882MUg.A00 = c46955MXx;
        c46882MUg.A02 = c48092MtV;
        c46882MUg.A01 = mtx;
        c46882MUg.A03 = executorServiceA18;
        c46882MUg.A04 = ncw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46882MUg;
    }
}
