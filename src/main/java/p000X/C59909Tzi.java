package p000X;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.Tzi */
/* loaded from: classes11.dex */
public final class C59909Tzi extends AtomicReference implements UAb {
    public static final long serialVersionUID = 2620149119579502636L;
    public UAb downstream;
    public C59905Tze parent;

    @Override // p000X.UAb
    public void BwM() {
        C59905Tze c59905Tze = this.parent;
        c59905Tze.active = false;
        c59905Tze.A00();
    }

    @Override // p000X.UAb
    public void CHa(Object obj) {
        this.downstream.CHa(obj);
    }

    @Override // p000X.UAb
    public void CXY(InterfaceC60122U8z interfaceC60122U8z) {
        Object obj;
        do {
            obj = get();
            if (obj == EnumC56292Rzk.A01) {
                if (interfaceC60122U8z != null) {
                    interfaceC60122U8z.dispose();
                    return;
                }
                return;
            }
        } while (!C1GT.A00(this, obj, interfaceC60122U8z));
    }

    @Override // p000X.UAb
    public void onError(Throwable th) {
        C59905Tze c59905Tze = this.parent;
        if (!TKI.A00(th, c59905Tze.error)) {
            AbstractC57730SuB.A00(th);
            return;
        }
        if (!c59905Tze.tillTheEnd) {
            c59905Tze.upstream.dispose();
        }
        c59905Tze.active = false;
        c59905Tze.A00();
    }
}
