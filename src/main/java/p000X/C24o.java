package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Set;

/* renamed from: X.24o */
/* loaded from: classes2.dex */
public final class C24o {
    public final C273418w A01 = C273518x.A00(67219);
    public final C273418w A02 = C273318u.A00(67914);
    public final C273418w A00 = C273518x.A00(67915);
    public final C273418w A03 = C273518x.A00(68228);

    public final boolean A00(FbUserSession fbUserSession, Set set) {
        C24750yX.A0G(fbUserSession, 0);
        C0M4 c0m4 = this.A02.A00;
        C22F c22f = (C22F) c0m4.get();
        if (!C22F.A03(c22f).Ac7(AbstractC462821t.A01(C22F.A01(c22f), C1DM.A7L), false) && C24750yX.areEqual(((C462121l) this.A00.A00.get()).A03(), true)) {
            this.A03.A00.get();
            if (!C469524r.A00() || !C18N.A1X(C1CO.A08(), 2342158735829313577L)) {
                InterfaceC90164Io interfaceC90164IoA06 = ((AnonymousClass223) this.A01.A00.get()).A06();
                C1DO c1do = C1DO.A07;
                C24750yX.A0D(c1do);
                if (((MobileConfigUnsafeContext) interfaceC90164IoA06).AcD(c1do, 36315726615554088L)) {
                    if (set == null || !set.contains(CLS.A0F)) {
                        return true;
                    }
                    ((C22F) c0m4.get()).A0G();
                    return false;
                }
            }
        }
        return false;
    }
}
