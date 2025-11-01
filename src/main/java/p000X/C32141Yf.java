package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.1Yf */
/* loaded from: classes2.dex */
public final class C32141Yf {
    public static final C0SJ A03 = new C0SJ(0);
    public static final C0SJ A04 = new C0SJ(0);
    public final C32151Yg A02 = (C32151Yg) C272118f.A01(16640);
    public final C61612qq A00 = (C61612qq) AbstractC272018e.A05(16929);
    public final C61612qq A01 = (C61612qq) AbstractC272018e.A05(16930);

    public C32171Yi A00(EnumC32161Yh enumC32161Yh) {
        C32171Yi c32171Yi;
        C0SJ c0sj = A03;
        synchronized (c0sj) {
            if (!c0sj.containsKey(enumC32161Yh)) {
                AbstractC272018e.A0F(this.A00);
                try {
                    C32171Yi c32171Yi2 = new C32171Yi(enumC32161Yh);
                    AbstractC272018e.A0D();
                    c0sj.put(enumC32161Yh, c32171Yi2);
                } catch (Throwable th) {
                    AbstractC272018e.A0D();
                    throw th;
                }
            }
            c32171Yi = (C32171Yi) c0sj.get(enumC32161Yh);
            if (c32171Yi == null) {
                AnonymousClass066.A00(c32171Yi);
                throw C0RU.createAndThrow();
            }
        }
        return c32171Yi;
    }

    public C5JF A01(EnumC32161Yh enumC32161Yh) {
        C5JF c5jf;
        C0SJ c0sj = A04;
        synchronized (c0sj) {
            if (!c0sj.containsKey(enumC32161Yh)) {
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                c0sj.put(enumC32161Yh, this.A01.A05(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, this.A02.A00(enumC32161Yh), enumC32161Yh, A00(enumC32161Yh)));
            }
            c5jf = (C5JF) c0sj.get(enumC32161Yh);
            if (c5jf == null) {
                AnonymousClass066.A00(c5jf);
                throw C0RU.createAndThrow();
            }
        }
        return c5jf;
    }

    public String A02() {
        C1BN.A0B();
        String strA04 = A00(EnumC32161Yh.FBNS).A04();
        String strA042 = A00(EnumC32161Yh.FBNS_LITE).A04();
        String strA043 = A00(EnumC32161Yh.FCM).A04();
        C2L6 c2l6 = new C2L6(C38941mF.A00);
        c2l6.A0r("FBNS", strA04);
        c2l6.A0r("FBNS_LITE", strA042);
        c2l6.A0r("FCM", strA043);
        return c2l6.toString();
    }
}
