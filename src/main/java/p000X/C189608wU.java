package p000X;

import java.util.List;

/* renamed from: X.8wU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C189608wU implements InterfaceC21885Ac4, InterfaceC21886Ac5 {
    public C8US A00;
    public final int A01;
    public volatile boolean A06 = true;
    public final C06A A05 = new C06A(0);
    public final C06A A04 = new C06A(0);
    public final C06A A02 = new C06A(0);
    public final C06A A03 = new C06A(0);

    public C189608wU(int i) {
        this.A01 = i;
    }

    public static final void A00(InterfaceC21885Ac4 interfaceC21885Ac4, C80023nd c80023nd, Object obj) {
        if ((interfaceC21885Ac4 instanceof C189608wU) || (interfaceC21885Ac4 instanceof C8NZ)) {
            throw AnonymousClass001.A0P("nested GranularSubscribers not supported");
        }
        if (interfaceC21885Ac4 instanceof InterfaceC22333Aju) {
            ((InterfaceC22333Aju) interfaceC21885Ac4).BUi(c80023nd, obj);
        } else if (interfaceC21885Ac4 instanceof InterfaceC22334Ajv) {
            ((InterfaceC22334Ajv) interfaceC21885Ac4).BUj(c80023nd, null, obj);
        } else {
            if (!(interfaceC21885Ac4 instanceof C8US)) {
                throw C18N.A16();
            }
            ((C8US) interfaceC21885Ac4).BUh(c80023nd);
        }
    }

    public static void A01(C189608wU c189608wU, Object obj, Object obj2, Object obj3) {
        C07260Aa.A04(obj2, 1);
        ((List) obj).add(obj2);
        C06A c06a = c189608wU.A05;
        C07260Aa.A04(obj2, 1);
        c06a.put(obj2, obj3);
    }
}
