package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;

/* renamed from: X.Ty6, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59814Ty6 implements InterfaceC12750aj, InterfaceC60112U8n {
    public static final Object A02 = AnonymousClass001.A0S();
    public volatile Object A00;
    public volatile InterfaceC12750aj A01;

    @Override // p000X.InterfaceC12750aj
    public Object get() {
        Object obj;
        Object obj2 = this.A00;
        Object obj3 = A02;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.A00;
            if (obj == obj3) {
                obj = this.A01.get();
                Object obj4 = this.A00;
                if (obj4 != obj3 && obj4 != obj) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(C18M.A00(145));
                    sbA0k.append(obj4);
                    sbA0k.append(" & ");
                    sbA0k.append(obj);
                    throw AnonymousClass001.A0Q(AbstractC93724aA.A00(MinidumpReader.MODULE_FULL_SIZE), sbA0k);
                }
                this.A00 = obj;
                this.A01 = null;
            }
        }
        return obj;
    }
}
