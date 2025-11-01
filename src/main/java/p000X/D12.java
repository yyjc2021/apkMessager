package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class D12 {
    public static final C5BJ A00(MigColorScheme migColorScheme, String str, String str2, boolean z) {
        C24750yX.A0H(str, 1, migColorScheme);
        C5BJ c5bj = new C5BJ(z);
        c5bj.A04 = z;
        c5bj.A03 = true;
        c5bj.A02 = str;
        c5bj.A00 = migColorScheme;
        c5bj.A01 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5bj;
    }

    public static final C5BJ A01(MigColorScheme migColorScheme, String str, String str2, boolean z, boolean z2) {
        C24750yX.A0J(str, migColorScheme);
        C5BJ c5bj = new C5BJ(z);
        c5bj.A04 = z;
        c5bj.A03 = z2;
        c5bj.A02 = str;
        c5bj.A00 = migColorScheme;
        c5bj.A01 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5bj;
    }
}
