package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class Ca8 {
    public static final C5DA A00(E7D e7d, EnumC41021qm enumC41021qm, C42271tO c42271tO, MigColorScheme migColorScheme, int i, long j) {
        C18Q.A0W(c42271tO, migColorScheme, enumC41021qm);
        C5DA c5da = new C5DA(e7d);
        c5da.A04 = c42271tO;
        c5da.A05 = migColorScheme;
        c5da.A03 = enumC41021qm;
        c5da.A00 = i;
        c5da.A01 = j;
        c5da.A02 = 9221401712017801216L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5da;
    }
}
