package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.7rw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC167237rw {
    /* JADX WARN: Removed duplicated region for block: B:6:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(final C140626hx c140626hx) {
        boolean z;
        C272118f.A01(68559);
        C149536xs c149536xs = new C149536xs(new C186698qT(4, new C149536xs(new C186578qG(c140626hx, 1)), c140626hx));
        C149256xQ c149256xQ = (C149256xQ) c140626hx.A07;
        MigColorScheme migColorSchemeAf6 = c149256xQ.Af6();
        ThreadKey threadKeyBIw = c140626hx.BIw();
        if (!threadKeyBIw.A1R()) {
            z = threadKeyBIw.A15();
        }
        C0K4 c0k4B8k = c149256xQ.B8k();
        C24750yX.A0G(c149256xQ.A0W.Ao4(), 0);
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340851426269194L);
        C24750yX.A0G(migColorSchemeAf6, 1);
        C24750yX.A0G(c0k4B8k, 4);
        if (z) {
            final C167247rx c167247rx = (C167247rx) AbstractC29061Hl.A06(c140626hx.Ao4(), 68557);
            InterfaceC22072Af8 interfaceC22072Af8 = new InterfaceC22072Af8() { // from class: X.7ry
                @Override // p000X.InterfaceC22072Af8
                public void BuD(BTN btn) {
                    C167247rx c167247rx2 = c167247rx;
                    InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) btn.A00;
                    C140626hx c140626hx2 = c140626hx;
                    c167247rx2.A00(c140626hx2.BIw(), c140626hx2.Adn(), interfaceC164647mX, btn.A01);
                }
            };
            c140626hx.A09(new C22413AlD(3, c149536xs, c0k4B8k, migColorSchemeAf6, c140626hx, interfaceC22072Af8, zAc4));
            c140626hx.A0A(new C22413AlD(4, c149536xs, c0k4B8k, migColorSchemeAf6, c140626hx, interfaceC22072Af8, zAc4));
        }
    }
}
