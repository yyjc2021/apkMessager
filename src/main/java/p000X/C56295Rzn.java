package p000X;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.Rzn */
/* loaded from: classes11.dex */
public final class C56295Rzn extends AtomicReference implements UAb {
    public static final long serialVersionUID = -7449079488798789337L;
    public final UAb downstream;
    public final C56294Rzm parent;

    public C56295Rzn(UAb uAb, C56294Rzm c56294Rzm) {
        this.downstream = uAb;
        this.parent = c56294Rzm;
    }

    @Override // p000X.UAb
    public void BwM() {
        C56294Rzm c56294Rzm = this.parent;
        c56294Rzm.active = false;
        C56294Rzm.A00(c56294Rzm);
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
        this.parent.dispose();
        this.downstream.onError(th);
    }
}
