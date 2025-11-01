package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.FtN, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33659FtN {
    public final InterfaceC164127ld A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    public C33659FtN(Context context, FbUserSession fbUserSession, CKX ckx, C22598AoH c22598AoH, String str) {
        C34728GeL c34728GeL;
        switch (str.hashCode()) {
            case 2394495:
                if (str.equals("Menu")) {
                    C34729GeM c34729GeM = new C34729GeM();
                    c34729GeM.A03 = C1Y9.A02;
                    c34729GeM.A00 = -1;
                    c34729GeM.A05 = C1YE.A01;
                    c34729GeM.A01 = context;
                    c34729GeM.A06 = c22598AoH;
                    c34729GeM.A02 = fbUserSession;
                    c34729GeM.A04 = ckx;
                    c34728GeL = c34729GeM;
                    break;
                }
                throw C18P.A0h(str);
            case 507120728:
                if (str.equals(AbstractC93724aA.A00(785))) {
                    EM0 em0 = new EM0();
                    em0.A03 = C1Y9.A02;
                    em0.A00 = -1;
                    em0.A05 = C1YE.A01;
                    em0.A01 = context;
                    em0.A06 = c22598AoH;
                    em0.A02 = fbUserSession;
                    em0.A04 = ckx;
                    c34728GeL = em0;
                    break;
                }
                throw C18P.A0h(str);
            case 1904729305:
                if (str.equals(AbstractC93724aA.A00(784))) {
                    C34728GeL c34728GeL2 = new C34728GeL();
                    c34728GeL2.A03 = C1Y9.A02;
                    c34728GeL2.A00 = -1;
                    c34728GeL2.A05 = C1YE.A01;
                    c34728GeL2.A01 = context;
                    c34728GeL2.A06 = c22598AoH;
                    c34728GeL2.A02 = fbUserSession;
                    c34728GeL2.A04 = ckx;
                    c34728GeL = c34728GeL2;
                    break;
                }
                throw C18P.A0h(str);
            default:
                throw C18P.A0h(str);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c34728GeL;
    }
}
