package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;

/* renamed from: X.2ok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C60482ok implements InterfaceC76073eS, InterfaceC76063eR {
    public static final Object A02 = new Object();
    public volatile InterfaceC76073eS A00;
    public volatile Object A01 = A02;

    public C60482ok(InterfaceC76073eS interfaceC76073eS) {
        this.A00 = interfaceC76073eS;
    }

    @Override // p000X.InterfaceC76073eS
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
                    sbA0k.append("Scoped provider was invoked recursively returning different results: ");
                    sbA0k.append(obj3);
                    sbA0k.append(" & ");
                    sbA0k.append(objDNX);
                    throw AnonymousClass001.A0Q(AbstractC93724aA.A00(MinidumpReader.MODULE_FULL_SIZE), sbA0k);
                }
                this.A01 = objDNX;
                this.A00 = null;
            }
        }
        return objDNX;
    }
}
