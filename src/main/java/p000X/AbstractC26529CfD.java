package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.CfD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26529CfD {
    public static final C5BL A00(E8P e8p, MigColorScheme migColorScheme, String str, int i, boolean z) {
        C24750yX.A0G(migColorScheme, 0);
        C5BL c5bl = new C5BL(z);
        c5bl.A02 = migColorScheme;
        c5bl.A04 = z;
        c5bl.A03 = str;
        c5bl.A00 = i;
        c5bl.A01 = e8p;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5bl;
    }
}
