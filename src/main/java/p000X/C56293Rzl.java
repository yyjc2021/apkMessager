package p000X;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.Rzl, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56293Rzl extends AtomicReference implements UAb, InterfaceC60122U8z {
    public static final long serialVersionUID = 8094547886072529208L;
    public final UAb downstream;
    public final AtomicReference upstream = new AtomicReference();

    public C56293Rzl(UAb uAb) {
        this.downstream = uAb;
    }

    @Override // p000X.UAb
    public void BwM() {
        this.downstream.BwM();
    }

    @Override // p000X.UAb
    public void CHa(Object obj) {
        this.downstream.CHa(obj);
    }

    @Override // p000X.UAb
    public void CXY(InterfaceC60122U8z interfaceC60122U8z) {
        EnumC56292Rzk.A00(interfaceC60122U8z, this.upstream);
    }

    @Override // p000X.InterfaceC60122U8z
    public void dispose() {
        EnumC56292Rzk.A01(this.upstream);
        EnumC56292Rzk.A01(this);
    }

    @Override // p000X.UAb
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }
}
