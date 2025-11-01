package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.2d0 */
/* loaded from: classes2.dex */
public final class C55062d0 {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;

    public C55062d0(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A04 = C273318u.A00(67933);
        this.A02 = C273518x.A00(67500);
        this.A07 = C273518x.A00(67818);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 67406);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 66117);
        this.A05 = C273318u.A00(68418);
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 68243);
        this.A03 = C273518x.A00(68262);
    }

    public static final int A00(ImmutableList immutableList) {
        int i = 0;
        if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                if (((C2SJ) it.next()).A00 == 0 && (i = i + 1) < 0) {
                    AbstractC16250gj.A1K();
                    throw C0RU.createAndThrow();
                }
            }
        }
        return i;
    }
}
