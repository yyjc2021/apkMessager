package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.21l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C462121l {
    public final C273418w A01 = C273518x.A00(65663);
    public final Set A02 = new LinkedHashSet();
    public final C273418w A00 = C273518x.A00(67929);

    private final C28061Ce A00() {
        String str = ((FbUserSessionImpl) ((C19p) C272118f.A01(66011)).A02()).A00;
        this.A00.A00.get();
        C28061Ce c28061Ce = C462221m.A01;
        if (str.equals(ConstantsKt.CAMERA_ID_FRONT)) {
            return null;
        }
        return C28061Ce.A01.A03(c28061Ce, str);
    }

    public final C21n A01() {
        int iAtr;
        C28061Ce c28061CeA00 = A00();
        if (c28061CeA00 == null || (iAtr = ((FbSharedPreferences) this.A01.A00.get()).Atr(c28061CeA00, -2)) == -2) {
            return null;
        }
        for (C21n c21n : C21n.A00) {
            if (c21n.status == iAtr) {
                return c21n;
            }
        }
        return C21n.A05;
    }

    public final Boolean A02() {
        int iOrdinal;
        C21n c21nA01 = A01();
        if (c21nA01 == null || (iOrdinal = c21nA01.ordinal()) == -1) {
            return null;
        }
        return Boolean.valueOf(iOrdinal == 2);
    }

    public final Boolean A03() {
        int iOrdinal;
        C21n c21nA01 = A01();
        if (c21nA01 == null || (iOrdinal = c21nA01.ordinal()) == -1) {
            return null;
        }
        return Boolean.valueOf(iOrdinal == 1);
    }

    public final void A04(C21n c21n) {
        C24750yX.A0G(c21n, 0);
        C28061Ce c28061CeA00 = A00();
        if (c28061CeA00 != null) {
            C48c c48cEdit = ((FbSharedPreferences) this.A01.A00.get()).edit();
            c48cEdit.Ck8(c28061CeA00, c21n.status);
            c48cEdit.commitImmediately();
        }
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            ((InterfaceC90874Lz) it.next()).CWP(c21n);
        }
    }
}
