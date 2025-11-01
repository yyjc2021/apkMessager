package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class Cf0 {
    public static final C109765Ct A00(MigColorScheme migColorScheme, boolean z) {
        C24750yX.A0G(migColorScheme, 0);
        C109765Ct c109765Ct = new C109765Ct(z);
        c109765Ct.A00 = migColorScheme;
        c109765Ct.A02 = z;
        c109765Ct.A03 = true;
        c109765Ct.A01 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c109765Ct;
    }
}
