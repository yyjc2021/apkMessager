package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.List;
import kotlin.Deprecated;

/* renamed from: X.7sn */
/* loaded from: classes5.dex */
public final class C167597sn {
    public final C273418w A00 = C273318u.A00(66737);
    public final C273418w A01 = C273518x.A00(68070);

    public static final C146706t0 A00(C167597sn c167597sn) {
        return (C146706t0) c167597sn.A01.A00.get();
    }

    public static final List A01(Context context) {
        return AbstractC16950jO.A1N(AbstractC16250gj.A1H(context.getString(2132023559), context.getString(2132023558), context.getString(2132023560), context.getString(2132023561), context.getString(2132023562)));
    }

    public static final boolean A02(C167597sn c167597sn, String str) {
        int size;
        InterfaceC90164Io interfaceC90164IoA08;
        long j;
        A00(c167597sn);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322976511446622L)) {
            size = str.length();
            A00(c167597sn);
            interfaceC90164IoA08 = C1CO.A08();
            j = 36604451488210101L;
        } else {
            size = A1e.A00((A1e) C273418w.A0D(c167597sn.A00), str).size();
            A00(c167597sn);
            interfaceC90164IoA08 = C1CO.A08();
            j = 36604451486112945L;
        }
        return size >= ((int) ((MobileConfigUnsafeContext) interfaceC90164IoA08).AxI(j));
    }

    public final boolean A03(FbUserSession fbUserSession, ThreadKey threadKey, C70z c70z, String str) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(fbUserSession, 2);
        if (c70z != C70z.A0B) {
            if (c70z != C70z.A0A) {
                A00(this);
                if (!C146706t0.A02(threadKey, false)) {
                    A00(this);
                    if (threadKey == null || !threadKey.A15()) {
                        if (((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36322976511250012L)) {
                        }
                    }
                }
                if (!A02(this, str)) {
                }
            }
            return true;
        }
        return false;
    }

    @Deprecated(message = "Used only by legacy thread view, planning to disable it")
    public final boolean A04(FbUserSession fbUserSession, ThreadKey threadKey, String str, C200209db[] c200209dbArr) {
        C18P.A1J(str, fbUserSession);
        for (C200209db c200209db : c200209dbArr) {
            if (c200209db.A00 == C0RG.A0u || c200209db.A00 == C0RG.A0j) {
                return false;
            }
        }
        if (threadKey == null || threadKey.A16() || !A00(this).A03(threadKey, false) || !A02(this, str)) {
            return false;
        }
        A00(this);
        return !C18N.A1X(C1CO.A08(), 36322976514133622L);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A05(AnonymousClass710 anonymousClass710, C70z c70z, C1509270l c1509270l, String str, boolean z) {
        C18O.A1O(c1509270l, 2, str);
        if (A06(c70z) && anonymousClass710 != null && anonymousClass710.A09) {
            if (!anonymousClass710.A04) {
                boolean zA02 = A02(this, str);
                List listA1H = AbstractC16250gj.A1H(C70z.A05, C70z.A08);
                List listA1H2 = AbstractC16250gj.A1H(C70z.A04, C70z.A06, C70z.A09);
                if (((!listA1H.contains(c70z) || !zA02) && (!listA1H2.contains(c70z) || zA02)) || z) {
                    if (!c1509270l.A03 || !anonymousClass710.A03) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean A06(C70z c70z) {
        InterfaceC90164Io interfaceC90164IoA08;
        long j;
        switch (c70z.ordinal()) {
            case 0:
            case 1:
            case 2:
                A00(this);
                if (C18N.A1X(C1CO.A08(), 2342165985728745084L)) {
                    return true;
                }
                A00(this);
                if (C18N.A1X(C1CO.A08(), 36322976515116669L)) {
                    return true;
                }
            case 3:
            case 4:
            case 5:
            default:
                return false;
            case 6:
            case 7:
                A00(this);
                interfaceC90164IoA08 = C1CO.A08();
                j = 36322976514854521L;
                break;
            case 8:
            case 9:
                A00(this);
                interfaceC90164IoA08 = C1CO.A08();
                j = 36322976514920058L;
                break;
        }
        return C18N.A1X(interfaceC90164IoA08, j);
    }
}
