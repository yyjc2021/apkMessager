package p000X;

/* renamed from: X.HbU */
/* loaded from: classes8.dex */
public abstract class AbstractC36681HbU {
    public static Object A00(C36624HaZ c36624HaZ, C44871L9k c44871L9k, InterfaceC44543KyP interfaceC44543KyP) {
        ThreadLocal threadLocal;
        C36682HbV c36682HbV;
        boolean z;
        if (interfaceC44543KyP instanceof HY9) {
            if (AbstractC40851qU.A01.Bc3()) {
                AbstractC40851qU.A01("Parse script");
            }
            HY9 hy9 = (HY9) interfaceC44543KyP;
            try {
                hy9.A02();
                if (AbstractC40851qU.A01.Bc3()) {
                    AbstractC40851qU.A00();
                }
                interfaceC44543KyP = hy9.A01();
            } catch (Throwable th) {
                AbstractC36438HSt.A11();
                throw th;
            }
        }
        try {
            C36685HbY c36685HbY = (C36685HbY) interfaceC44543KyP;
            C24750yX.A0G(c36685HbY, 0);
            ThreadLocal threadLocal2 = AbstractC36684HbX.A01;
            if (threadLocal2.get() == null) {
                z = true;
                threadLocal2.set(true);
                c36682HbV = new C36682HbV();
                threadLocal = AbstractC36684HbX.A00;
                threadLocal.set(c36682HbV);
            } else {
                threadLocal = AbstractC36684HbX.A00;
                Object obj = threadLocal.get();
                if (obj == null) {
                    C24750yX.A0F(obj);
                }
                c36682HbV = (C36682HbV) obj;
                z = false;
            }
            try {
                try {
                    return AbstractC36684HbX.A0A(c36624HaZ, c44871L9k, c36682HbV, c36685HbY, -1);
                } catch (C39383Io4 e) {
                    if (z) {
                        throw new C43276Kc6(e);
                    }
                    throw e;
                }
            } finally {
                if (z) {
                    threadLocal2.remove();
                    threadLocal.remove();
                }
            }
        } catch (C43276Kc6 e2) {
            throw new C43276Kc6(interfaceC44543KyP.BEt(), e2);
        }
    }
}
