package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.5uo */
/* loaded from: classes4.dex */
public final class C125145uo implements C4H3 {
    public InterfaceC22341Ak2 A00;
    public final boolean A01;

    public C125145uo() {
        ((C29561Jx) C272118f.A01(67657)).A00.add(this);
        C273318u.A00(65912).get();
        this.A01 = true;
    }

    public final InterfaceC22341Ak2 A00() {
        synchronized (this) {
            if (this.A00 == null) {
                if (this.A01) {
                    Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    C24750yX.A0C(contextA00);
                    this.A00 = (C125165uq) AbstractC272018e.A07(contextA00, 66731);
                } else {
                    this.A00 = (AHW) AbstractC93754aD.A0l(66730);
                }
            }
        }
        InterfaceC22341Ak2 interfaceC22341Ak2 = this.A00;
        if (interfaceC22341Ak2 != null) {
            return interfaceC22341Ak2;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.C4H3
    public void AG0() {
        A00().CDJ();
    }
}
