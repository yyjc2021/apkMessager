package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1qq */
/* loaded from: classes2.dex */
public final class C41061qq {
    public static final C41061qq A00 = new C41061qq();

    /* JADX WARN: Removed duplicated region for block: B:41:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Integer A00() throws Throwable {
        int i;
        boolean z;
        C41071qr c41071qr = (C41071qr) C272118f.A01(67733);
        C02M.A05("MdsNonLatinTextOptimizationGatingConfig.shouldBoldCtasIfArabicScript", 802886177);
        try {
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343398341683119L)) {
                boolean z2 = ((Boolean) c41071qr.A00.getValue()).booleanValue();
                C02M.A00(-1335740325);
                if (z2) {
                    return C0RG.A0C;
                }
                C02M.A05("MdsNonLatinTextOptimizationGatingConfig.shouldBoldCtasAndH3IfArabicScript", 1816356417);
                try {
                    C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                    if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343398341748656L)) {
                        z = ((Boolean) c41071qr.A00.getValue()).booleanValue();
                    }
                    C02M.A00(-2011844537);
                    return z ? C0RG.A0N : C0RG.A01;
                } catch (Throwable th) {
                    th = th;
                    i = 2063318907;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            i = 1868678672;
        }
        C02M.A00(i);
        throw th;
    }
}
