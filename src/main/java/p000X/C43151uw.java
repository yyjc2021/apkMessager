package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1uw */
/* loaded from: classes2.dex */
public final class C43151uw extends AbstractC63412tu implements InterfaceC43091uq, C4KY {
    public final InterfaceC43091uq A00;

    public C43151uw(InterfaceC09530Lf interfaceC09530Lf, InterfaceC43091uq interfaceC43091uq) {
        super(interfaceC09530Lf, true);
        this.A00 = interfaceC43091uq;
    }

    @Override // p000X.AbstractC879847y
    @NeverInline
    public void A0N(Throwable th) {
        CancellationException cancellationExceptionA05 = AbstractC879847y.A05(null, th, this);
        this.A00.ADv(cancellationExceptionA05);
        A0T(cancellationExceptionA05);
    }

    @Override // p000X.AbstractC63412tu
    public /* bridge */ /* synthetic */ void A0Z(Object obj) {
        this.A00.AGG(null);
    }

    @Override // p000X.AbstractC879847y, p000X.InterfaceC880948m, p000X.C4CZ
    public final void ADv(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new C76993hn(A0G(), null, this);
        }
        A0N(cancellationException);
    }

    @Override // p000X.InterfaceC89424Fb
    public boolean AGG(Throwable th) {
        return this.A00.AGG(th);
    }

    @Override // p000X.C4CZ
    public C126905yS B3G() {
        return this.A00.B3G();
    }

    @Override // p000X.C4CZ
    public C126905yS B3H() {
        return this.A00.B3H();
    }

    @Override // p000X.InterfaceC89424Fb
    public void BUt(Function1 function1) {
        this.A00.BUt(function1);
    }

    @Override // p000X.InterfaceC89424Fb
    public boolean BVu() {
        return this.A00.BVu();
    }

    @Override // p000X.C4CZ
    public C43161ux Bcq() {
        return this.A00.Bcq();
    }

    @Override // p000X.C4CZ
    public Object ClB(InterfaceC09350Kg interfaceC09350Kg) {
        return this.A00.ClB(interfaceC09350Kg);
    }

    @Override // p000X.C4CZ
    public Object ClE(InterfaceC09350Kg interfaceC09350Kg) {
        return this.A00.ClE(interfaceC09350Kg);
    }

    @Override // p000X.InterfaceC89424Fb
    public Object Cuo(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return this.A00.Cuo(obj, interfaceC09350Kg);
    }

    @Override // p000X.C4CZ
    public Object DG8() {
        return this.A00.DG8();
    }

    @Override // p000X.InterfaceC89424Fb
    public Object DGA(Object obj) {
        return this.A00.DGA(obj);
    }
}
