package p000X;

import androidx.compose.runtime.C0001x4c2ade6a;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.Tz9 */
/* loaded from: classes11.dex */
public final class C59877Tz9 implements C4D0, UA7 {
    public static final InterfaceC09530Lf A04 = new C59843Tya();
    public Object A00;
    public InterfaceC09530Lf A01;
    public InterfaceC09530Lf A02;
    public volatile InterfaceC09530Lf A03;

    private final void A00() {
        synchronized (this.A00) {
            InterfaceC09530Lf interfaceC09530Lf = this.A03;
            if (interfaceC09530Lf == null) {
                this.A03 = A04;
            } else {
                AbstractC42901uW.A03(new S5E(), interfaceC09530Lf);
            }
        }
    }

    @Override // p000X.C4D0
    public InterfaceC09530Lf getCoroutineContext() {
        InterfaceC09530Lf interfaceC09530LfPlus = this.A03;
        if (interfaceC09530LfPlus == null || interfaceC09530LfPlus == A04) {
            InterfaceC09530Lf interfaceC09530Lf = this.A02;
            C59844Tyb c59844Tyb = (C59844Tyb) interfaceC09530Lf.get(C59844Tyb.A01);
            InterfaceC09530Lf c0001x4c2ade6a = c59844Tyb != null ? new C0001x4c2ade6a(CoroutineExceptionHandler.Key, c59844Tyb, this) : C0AR.A00;
            synchronized (this.A00) {
                interfaceC09530LfPlus = this.A03;
                if (interfaceC09530LfPlus == null) {
                    interfaceC09530LfPlus = interfaceC09530Lf.plus(new C2tq((InterfaceC880948m) interfaceC09530Lf.get(InterfaceC880948m.A00))).plus(this.A01).plus(c0001x4c2ade6a);
                } else if (interfaceC09530LfPlus == A04) {
                    C2tq c2tq = new C2tq((InterfaceC880948m) interfaceC09530Lf.get(InterfaceC880948m.A00));
                    c2tq.ADv(new S5E());
                    interfaceC09530LfPlus = interfaceC09530Lf.plus(c2tq).plus(this.A01).plus(c0001x4c2ade6a);
                }
                this.A03 = interfaceC09530LfPlus;
            }
        }
        C24750yX.A0F(interfaceC09530LfPlus);
        return interfaceC09530LfPlus;
    }

    @Override // p000X.UA7
    public void onAbandoned() {
        A00();
    }

    @Override // p000X.UA7
    public void onForgotten() {
        A00();
    }

    @Override // p000X.UA7
    public void onRemembered() {
    }
}
