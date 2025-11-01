package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.CfE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26530CfE {
    public static final C5BN A00(MigColorScheme migColorScheme, String str, boolean z) {
        C24750yX.A0G(migColorScheme, 1);
        C5BN c5bn = new C5BN(z);
        c5bn.A02 = z;
        c5bn.A00 = migColorScheme;
        c5bn.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5bn;
    }
}
