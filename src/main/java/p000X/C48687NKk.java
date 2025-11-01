package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Random;
import redex.C$StoreFenceHelper;

/* renamed from: X.NKk */
/* loaded from: classes9.dex */
public final class C48687NKk {
    public static final String A02 = C48687NKk.class.getName();
    public final C273418w A00 = ECF.A0Y();
    public final C273418w A01 = AbstractC165607oQ.A0L();

    public static final O6C A00(double d, boolean z) {
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        O6C o6c = new O6C();
        o6c.shouldCloakingSampleText = false;
        o6c.shouldCloakingSampleImages = false;
        o6c.shouldPhishingSampleText = false;
        o6c.shouldPhishingSampleImages = false;
        o6c.shouldCaptureProactiveSignals = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        if (!mobileConfigUnsafeContext.Ac4(36310314945413352L)) {
            return o6c;
        }
        double dAkJ = mobileConfigUnsafeContext.AkJ(37154739876462642L);
        double dAkJ2 = mobileConfigUnsafeContext.AkJ(37154739876397105L);
        double dAkJ3 = mobileConfigUnsafeContext.AkJ(37154739880722493L);
        double dAkJ4 = mobileConfigUnsafeContext.AkJ(37154739880656956L);
        double dNextDouble = new Random().nextDouble();
        double d2 = dAkJ2 * d;
        double d3 = dAkJ3 * d;
        double d4 = dAkJ4 * d;
        boolean z2 = true;
        boolean z3 = dNextDouble <= dAkJ * d;
        boolean z4 = dNextDouble <= d2;
        boolean z5 = dNextDouble <= d3;
        boolean z6 = dNextDouble <= d4;
        if (((int) d) != 2 && !z) {
            z2 = false;
        }
        O6C o6c2 = new O6C();
        o6c2.shouldCloakingSampleText = z3;
        o6c2.shouldCloakingSampleImages = z4;
        o6c2.shouldPhishingSampleText = z5;
        o6c2.shouldPhishingSampleImages = z6;
        o6c2.shouldCaptureProactiveSignals = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return o6c2;
    }
}
