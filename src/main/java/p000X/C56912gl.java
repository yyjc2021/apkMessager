package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Arrays;
import java.util.HashSet;

/* renamed from: X.2gl */
/* loaded from: classes2.dex */
public final class C56912gl {
    public C56982gs A00;
    public final C273418w A05 = C273518x.A00(131193);
    public final C273418w A04 = C273518x.A00(65777);
    public final C273418w A01 = C273518x.A00(65725);
    public final C273418w A02 = C273518x.A00(65824);
    public final C273418w A03 = C273318u.A00(16418);

    public final C56982gs A00() {
        C56982gs c56982gs = this.A00;
        if (c56982gs != null) {
            return c56982gs;
        }
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        long jAxI = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36594427032045778L);
        long jAxI2 = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36594427032504531L);
        String strBGD = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36875902009279112L);
        C24750yX.A0C(strBGD);
        HashSet hashSet = new HashSet();
        if (!strBGD.isEmpty()) {
            hashSet = new HashSet(Arrays.asList(strBGD.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1)));
        }
        C56952gp c56952gp = (C56952gp) this.A05.A00.get();
        C56962gq c56962gq = new C56962gq(hashSet, jAxI, jAxI2);
        if (contextA00 == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        C56982gs c56982gs2 = new C56982gs(contextA00, c56952gp, new C56972gr(contextA00, (Handler) this.A03.A00.get(), (C1GO) this.A01.A00.get(), (FbNetworkManager) this.A02.A00.get(), (L77) this.A04.A00.get()), c56962gq);
        this.A00 = c56982gs2;
        return c56982gs2;
    }
}
