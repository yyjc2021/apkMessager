package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaFederatedAnalyticsWorker;

/* loaded from: classes7.dex */
public final class G1F {
    public Context A00;
    public C273418w A01;

    public static final boolean A00(FbUserSession fbUserSession, InterfaceC36428HSi interfaceC36428HSi, G1F g1f, C34415GQg c34415GQg, C34403GPs c34403GPs, String str) throws NumberFormatException {
        Context context = g1f.A00;
        if (!GLz.A02(context) || !GLz.A01(context) || !interfaceC36428HSi.BYT()) {
            return false;
        }
        String str2 = ((FbUserSessionImpl) fbUserSession).A00;
        String str3 = c34415GQg.A06;
        C24750yX.A0C(str3);
        GQA gqa = (GQA) C273418w.A0D(g1f.A01);
        long j = Long.parseLong(str2);
        A22 a22 = A22.A01;
        Integer num = C0RG.A00;
        gqa.A02(a22.A01(num), str3, str, AnonymousClass001.A15(), (str.equals("com.facebook.katana") || str.equals("com.facebook.lite")) ? new String[]{"com.facebook.katana", "com.facebook.lite"} : new String[0], j);
        c34403GPs.A02 = true;
        c34403GPs.A06 = str3;
        c34403GPs.A0B = MessengerPapayaFederatedAnalyticsWorker.POPULATION_NAME;
        c34403GPs.A0A = c34415GQg.A03;
        c34403GPs.A07 = c34415GQg.A00;
        c34403GPs.A08 = c34415GQg.A01;
        c34403GPs.A09 = str3;
        c34403GPs.A0C = c34415GQg.A05;
        c34403GPs.A03 = 268435456;
        c34403GPs.A0D = a22.A01(num);
        C34403GPs.A01(c34403GPs);
        return true;
    }
}
