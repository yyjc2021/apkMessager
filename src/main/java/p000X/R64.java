package p000X;

import android.content.Context;
import android.opengl.EGL14;
import com.facebook.common.dextricks.Constants;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R64 implements InterfaceC55681Rmi {
    @Override // p000X.InterfaceC55681Rmi
    public InterfaceC55992Rtt AJI(Context context, C8DN c8dn, C8DN c8dn2, QH2 qh2, QjH qjH) {
        C51737Ozf c51737OzfA03;
        C18P.A1I(context, qh2);
        R63 r63 = new R63();
        r63.A03 = qh2;
        r63.A00 = c8dn;
        Q67 q67 = QH2.A03;
        Boolean boolA0g = C18N.A0g();
        int iA00 = AnonymousClass001.A1U(AbstractC50864Ofz.A0t(qh2, q67, boolA0g)) ? 37 : 5;
        if (AnonymousClass001.A1U(AbstractC50864Ofz.A0t(qh2, QH2.A04, boolA0g))) {
            iA00 |= Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
        }
        if (AnonymousClass001.A1U(AbstractC50864Ofz.A0t(qh2, QH2.A05, boolA0g))) {
            iA00 |= 4096;
        }
        if (c8dn2 != null) {
            int i = c8dn2.A00;
            if ((i & 256) != 0) {
                iA00 |= 256;
            }
            if ((i & 32) != 0) {
                iA00 = PxD.A00(c8dn2, iA00 | 32);
                if ((i & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
                    iA00 |= Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                }
            }
            c8dn.A0C(c8dn2, iA00);
        } else {
            c8dn.A0B(EGL14.EGL_NO_CONTEXT, iA00);
        }
        r63.A02 = new C8D5(context.getResources());
        Object obj = c8dn.A07;
        if (obj != null) {
            synchronized (obj) {
                c51737OzfA03 = C8DN.A03(c8dn);
            }
        } else {
            c51737OzfA03 = C8DN.A03(c8dn);
        }
        r63.A01 = c51737OzfA03;
        c51737OzfA03.A05();
        r63.A04 = new R6S();
        C53584QPs c53584QPs = new C53584QPs(qh2, qjH);
        r63.A05 = c53584QPs;
        C52453Pnd c52453Pnd = new C52453Pnd();
        c52453Pnd.A00 = r63;
        C53429QGy c53429QGy = new C53429QGy();
        c53429QGy.A00 = c52453Pnd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c52453Pnd.A01 = c53429QGy;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r63.A06 = c52453Pnd;
        c53584QPs.A00 = r63;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return r63;
    }
}
