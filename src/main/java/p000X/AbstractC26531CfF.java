package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.CfF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26531CfF {
    public static final C109585Cb A00(MigColorScheme migColorScheme, boolean z) {
        C24750yX.A0G(migColorScheme, 1);
        C109585Cb c109585Cb = new C109585Cb(z);
        c109585Cb.A02 = z;
        c109585Cb.A00 = migColorScheme;
        c109585Cb.A01 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c109585Cb;
    }
}
