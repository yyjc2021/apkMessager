package p000X;

/* renamed from: X.7eV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159867eV implements InterfaceC163317kF {
    public static final Object A02 = new Object();
    public volatile InterfaceC163317kF A00;
    public volatile Object A01;

    @Override // p000X.InterfaceC163317kF
    public final Object DNX() {
        Object objDNX;
        Object obj = this.A01;
        Object obj2 = A02;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            objDNX = this.A01;
            if (objDNX == obj2) {
                objDNX = this.A00.DNX();
                Object obj3 = this.A01;
                if (obj3 != obj2 && obj3 != objDNX) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(C18M.A00(145));
                    sbA0k.append(obj3);
                    sbA0k.append(" & ");
                    sbA0k.append(objDNX);
                    throw AnonymousClass001.A0Q(". This is likely due to a circular dependency.", sbA0k);
                }
                this.A01 = objDNX;
                this.A00 = null;
            }
        }
        return objDNX;
    }
}
