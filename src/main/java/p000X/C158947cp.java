package p000X;

import java.util.List;

/* renamed from: X.7cp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158947cp implements InterfaceC164237lo {
    public C122895qT A00;
    public Object A01;

    @Override // p000X.InterfaceC164237lo
    public void A54(String str, Object obj) {
        C24750yX.A0G(str, 0);
        synchronized (this.A01) {
            this.A00.A54(str, obj);
        }
    }

    @Override // p000X.InterfaceC164237lo
    public List CuH(String str) {
        List listCuH;
        synchronized (this.A01) {
            listCuH = this.A00.CuH(str);
        }
        return listCuH;
    }

    @Override // p000X.InterfaceC164237lo
    public void clear() {
        synchronized (this.A01) {
            this.A00.clear();
        }
    }
}
