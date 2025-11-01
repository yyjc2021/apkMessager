package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.BitSet;

/* renamed from: X.8Ww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC177768Ww {
    public static final C1GB A00(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6, C6Xc c6Xc, InterfaceC22081AfH interfaceC22081AfH, String str, final String str2) {
        boolean zAcD;
        boolean zAcD2;
        C24750yX.A0G(c6Xc, 3);
        C48522Bt c48522Bt = (C48522Bt) C272118f.A01(65888);
        if (c48522Bt.A0H) {
            zAcD = c48522Bt.A0G;
        } else {
            zAcD = ((MobileConfigUnsafeContext) c48522Bt.A0M).AcD(C1DO.A09, 36314846142342030L);
            c48522Bt.A0G = zAcD;
            c48522Bt.A0H = true;
        }
        C8Wz c8Wz = zAcD ? new C8Wz(new C177788Wy(AbstractC16250gj.A1H(0, 50, 100), AbstractC16250gj.A1H(50, 100)), new C177778Wx(C18170lm.A00, true, false, false, true)) : null;
        InterfaceC21943Ad2 interfaceC21943Ad2 = new InterfaceC21943Ad2(str2) { // from class: X.8X0
            public final String A00;

            {
                this.A00 = str2;
            }

            @Override // p000X.InterfaceC21943Ad2
            public String BLr() {
                return this.A00;
            }
        };
        C8X7 c8x7 = new C8X7(c41681s6, new C8X6());
        C8X6 c8x6 = c8x7.A01;
        c8x6.A01 = fbUserSession;
        BitSet bitSet = c8x7.A02;
        bitSet.set(1);
        c8x6.A02 = c1gb == null ? null : c1gb.makeShallowCopy();
        c8x6.A03 = interfaceC21943Ad2;
        bitSet.set(3);
        c8x6.A09 = new C8X8[0];
        bitSet.set(0);
        c8x6.A06 = interfaceC22081AfH;
        c8x6.A07 = str;
        c8x6.A04 = c6Xc;
        bitSet.set(2);
        if (c8Wz == null) {
            c8Wz = new C8Wz(new C177788Wy(AbstractC16250gj.A1H(0, 50, 100), AbstractC16250gj.A1H(50, 100)), new C177778Wx(C18170lm.A00, false, true, true, false));
        }
        c8x6.A05 = c8Wz;
        AbstractC88894Cm.A05(bitSet, c8x7.A03, 4);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c8x7.A0D();
        }
        boolean zAc7 = ((FbSharedPreferences) C272118f.A01(65663)).Ac7(AbstractC29191Ia.A0w, false);
        C48522Bt c48522Bt2 = (C48522Bt) C272118f.A01(65888);
        if (c48522Bt2.A0J) {
            zAcD2 = c48522Bt2.A0I;
        } else {
            zAcD2 = ((MobileConfigUnsafeContext) c48522Bt2.A0M).AcD(C1DO.A09, 36314846138278765L);
            c48522Bt2.A0I = zAcD2;
            c48522Bt2.A0J = true;
        }
        return (zAcD2 && zAc7) ? new C9OW(fbUserSession, c8x6, interfaceC21943Ad2, c6Xc) : c8x6;
    }
}
