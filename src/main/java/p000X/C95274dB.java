package p000X;

/* renamed from: X.4dB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95274dB implements InterfaceC12750aj {
    public volatile InterfaceC12750aj A00;
    public volatile boolean A01;
    public volatile Object A02;

    public static InterfaceC12750aj A00(InterfaceC12750aj interfaceC12750aj) {
        if (interfaceC12750aj instanceof C95274dB) {
            return interfaceC12750aj;
        }
        C95274dB c95274dB = new C95274dB();
        C06D.A02(interfaceC12750aj);
        c95274dB.A00 = interfaceC12750aj;
        c95274dB.A01 = false;
        return c95274dB;
    }

    @Override // p000X.InterfaceC12750aj
    public Object get() {
        Object obj;
        Object obj2 = this.A02;
        if (this.A01) {
            return obj2;
        }
        synchronized (this) {
            obj = this.A02;
            if (!this.A01) {
                InterfaceC12750aj interfaceC12750aj = this.A00;
                C06D.A02(interfaceC12750aj);
                obj = interfaceC12750aj.get();
                Object obj3 = this.A02;
                if (obj3 != null && obj3 != obj) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Provider was invoked recursively returning different results: ");
                    sbA0k.append(obj3);
                    sbA0k.append(" & ");
                    sbA0k.append(obj);
                    throw AnonymousClass001.A0Q(". This is likely due to a circular dependency.", sbA0k);
                }
                this.A02 = obj;
                this.A01 = true;
                this.A00 = null;
            }
        }
        return obj;
    }
}
