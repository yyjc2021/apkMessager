package p000X;

import java.util.concurrent.ConcurrentMap;

/* loaded from: classes9.dex */
public abstract class ME2 extends C4IG implements InterfaceC50553OYf {
    public InterfaceC50553OYf A02() {
        return ((ME0) this).A02;
    }

    @Override // p000X.InterfaceC50553OYf
    public ConcurrentMap AA9() {
        return A02().AA9();
    }

    @Override // p000X.InterfaceC50553OYf
    public Object AsH(Object key) {
        return A02().AsH(key);
    }

    @Override // p000X.InterfaceC50553OYf
    public void BUV(Object key) {
        A02().BUV(key);
    }

    @Override // p000X.InterfaceC50553OYf
    public void BUX() {
        A02().BUX();
    }

    @Override // p000X.InterfaceC50553OYf
    public void Cju(Object key, Object value) {
        A02().Cju(key, value);
    }

    @Override // p000X.InterfaceC50553OYf
    public long size() {
        return A02().size();
    }
}
