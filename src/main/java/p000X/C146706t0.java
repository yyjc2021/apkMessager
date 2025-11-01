package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6t0 */
/* loaded from: classes4.dex */
public final class C146706t0 {
    public static final boolean A00(FbUserSession fbUserSession) {
        if (!C18N.A1X(C1CO.A0B(fbUserSession, 0), 36322976510594644L)) {
            if (!C18N.A1V(C1DO.A0A, C1CO.A08(), 36325300086790402L)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A01(FbUserSession fbUserSession, boolean z) {
        boolean zAcD;
        InterfaceC90164Io interfaceC90164IoA0B = C1CO.A0B(fbUserSession, 0);
        if (z) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA0B;
            if (!mobileConfigUnsafeContext.Ac4(36322976510987865L) && !mobileConfigUnsafeContext.Ac4(36322976513216109L)) {
                zAcD = mobileConfigUnsafeContext.Ac4(36325300086593791L);
                if (zAcD) {
                    return false;
                }
            }
        } else {
            C1DO c1do = C1DO.A0A;
            MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) interfaceC90164IoA0B;
            if (!mobileConfigUnsafeContext2.AcD(c1do, 36322976510987865L) && !mobileConfigUnsafeContext2.AcD(c1do, 36322976513216109L)) {
                zAcD = mobileConfigUnsafeContext2.AcD(c1do, 36325300086593791L);
                if (zAcD) {
                }
            }
        }
        return true;
    }

    public static final boolean A02(ThreadKey threadKey, boolean z) {
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        long j = (threadKey == null || !threadKey.A15()) ? 36322976511184475L : 36322976514199159L;
        if (z) {
            return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j);
        }
        return ((MobileConfigUnsafeContext) interfaceC90164IoA08).AcD(C1DO.A0A, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A03(ThreadKey threadKey, boolean z) {
        InterfaceC90164Io interfaceC90164IoA08;
        long j;
        InterfaceC90164Io interfaceC90164IoA082;
        long j2;
        boolean zA1D = threadKey.A1D();
        if (zA1D) {
            if (!z || zA1D) {
                return false;
            }
            if (threadKey.A15()) {
                interfaceC90164IoA08 = C1CO.A08();
                j = 36322976512429667L;
            } else if (threadKey.A16()) {
                interfaceC90164IoA08 = C1CO.A08();
                j = 36322976512560741L;
            } else if (threadKey.A1R()) {
                interfaceC90164IoA08 = C1CO.A08();
                j = 36322976512495204L;
            } else {
                boolean zA1H = threadKey.A1H();
                interfaceC90164IoA08 = C1CO.A08();
                j = zA1H ? 36322976512626278L : 36322976512691815L;
            }
            if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j)) {
                return false;
            }
        } else if (threadKey.A15()) {
            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322976508956234L)) {
                interfaceC90164IoA082 = C1CO.A08();
                j2 = 36325300086331643L;
                if (!((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j2)) {
                }
            }
        } else if (threadKey.A16()) {
            if (!C18N.A1X(C1CO.A08(), 36322976509939278L)) {
                interfaceC90164IoA082 = C1CO.A08();
                j2 = 36325300086397180L;
                if (!((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j2)) {
                }
            }
        } else if (!threadKey.A1R()) {
            boolean zA1H2 = threadKey.A1H();
            InterfaceC90164Io interfaceC90164IoA083 = C1CO.A08();
            if (zA1H2) {
                if (!C18N.A1X(interfaceC90164IoA083, 36322976510856791L)) {
                    interfaceC90164IoA082 = C1CO.A08();
                    j2 = 36325300086462717L;
                    if (!((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j2)) {
                    }
                }
            } else if (!C18N.A1X(interfaceC90164IoA083, 36322976510922328L)) {
                interfaceC90164IoA082 = C1CO.A08();
                j2 = 36325300086528254L;
                if (!((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j2)) {
                }
            }
        } else if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322976509021771L)) {
            interfaceC90164IoA082 = C1CO.A08();
            j2 = 36325300086266106L;
            if (!((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j2)) {
            }
        }
        return true;
    }
}
