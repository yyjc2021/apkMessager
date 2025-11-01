package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Random;
import java.util.Set;

/* renamed from: X.32b */
/* loaded from: classes2.dex */
public abstract class AbstractC670932b extends AbstractC878046y {
    public static final C1F2 A00() {
        C273418w c273418wA00 = C273518x.A00(98421);
        Random random = (Random) AbstractC272018e.A05(131137);
        C056302e c056302e = (C056302e) C272118f.A01(66309);
        C28501Ey c28501Ey = (C28501Ey) C272118f.A01(65549);
        Set setA0A = AbstractC272018e.A0A(61);
        C24750yX.A0C(setA0A);
        InterfaceC056402f interfaceC056402fA00 = c056302e.A00("analytics_flexible_sampling_policy");
        C272118f.A01(16485);
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA0H, null, 65552);
        C1F1 c1f1 = new C1F1(interfaceC056402fA00);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return new C1F2(c1f1, c28501Ey, interfaceC056402fA00, c273418wA00, random, setA0A, C18N.A1X(C1CO.A08(), 36310564057383366L));
    }
}
