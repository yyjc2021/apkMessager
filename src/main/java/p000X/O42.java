package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;

/* loaded from: classes9.dex */
public final class O42 implements OVW {
    public static final Object A02 = AnonymousClass001.A0S();
    public volatile OVW A00;
    public volatile Object A01;

    @Override // p000X.OVW
    public final Object A3Z() {
        Object objA3Z;
        Object obj = this.A01;
        Object obj2 = A02;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            objA3Z = this.A01;
            if (objA3Z == obj2) {
                objA3Z = this.A00.A3Z();
                Object obj3 = this.A01;
                if (obj3 != obj2 && obj3 != objA3Z) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(C18M.A00(145));
                    sbA0k.append(obj3);
                    sbA0k.append(" & ");
                    sbA0k.append(objA3Z);
                    throw AnonymousClass001.A0P(AnonymousClass001.A0e(AbstractC93724aA.A00(MinidumpReader.MODULE_FULL_SIZE), sbA0k));
                }
                this.A01 = objA3Z;
                this.A00 = null;
            }
        }
        return objA3Z;
    }
}
