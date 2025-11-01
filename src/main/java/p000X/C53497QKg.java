package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.QKg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53497QKg {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C0K4 A06;
    public C0K4 A07;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C53692QXa A00(C53497QKg c53497QKg, C53734QZx c53734QZx, InterfaceC55970RtT interfaceC55970RtT, C54044Qmv c54044Qmv, boolean z) {
        C51853P6k c51853P6k;
        C53692QXa c53692QXa = new C53692QXa();
        c53692QXa.A08 = c53734QZx;
        c53692QXa.A0A = c54044Qmv;
        c53692QXa.A09 = interfaceC55970RtT;
        C24750yX.A0C(c53497QKg.A07.getValue());
        if (!C18N.A1X(C1CO.A08(), 36319085268581280L)) {
            C24750yX.A0C(c53497QKg.A07.getValue());
            if (C18N.A1X(C1CO.A08(), 36319085268646817L)) {
                Object value = c53497QKg.A07.getValue();
                C24750yX.A0C(value);
                C52739PsZ c52739PsZ = (C52739PsZ) value;
                C24750yX.A0G(c52739PsZ, 1);
                c51853P6k = new C51853P6k();
                c51853P6k.A00 = c52739PsZ;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                c51853P6k = null;
            }
        }
        c53692QXa.A0D = c51853P6k;
        if (z) {
            c53692QXa.A0K = true;
            return c53692QXa;
        }
        C53862QhZ c53862QhZ = new C53862QhZ(64000, 2, 44100);
        c53692QXa.A0U = true;
        c53692QXa.A0E = c53862QhZ;
        return c53692QXa;
    }
}
