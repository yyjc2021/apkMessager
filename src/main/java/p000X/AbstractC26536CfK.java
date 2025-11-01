package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.CfK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26536CfK {
    public static C109625Cf A00(EnumC34141dR enumC34141dR, U9Q u9q, U9Q u9q2, MigColorScheme migColorScheme, Integer num, int i) {
        C109625Cf c109625Cf = new C109625Cf();
        c109625Cf.A01 = enumC34141dR;
        c109625Cf.A05 = num;
        c109625Cf.A04 = migColorScheme;
        c109625Cf.A03 = u9q2;
        c109625Cf.A02 = u9q;
        c109625Cf.A06 = "";
        c109625Cf.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c109625Cf;
    }
}
