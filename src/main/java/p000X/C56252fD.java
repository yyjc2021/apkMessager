package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.2fD */
/* loaded from: classes2.dex */
public final class C56252fD {
    public final LightweightQuickPerformanceLogger A00;
    public final Set A01;
    public final CopyOnWriteArraySet A02;
    public final int[] A03;
    public final int[] A04;

    public C56252fD(C56242fC c56242fC, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger) {
        C24750yX.A0G(lightweightQuickPerformanceLogger, 1);
        C24750yX.A0G(c56242fC, 2);
        this.A00 = lightweightQuickPerformanceLogger;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        String strBGD = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36877645765477176L);
        C24750yX.A0C(strBGD);
        this.A04 = C56242fC.A00(c56242fC, strBGD).A00();
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(contextA002, null, 65552));
        String strBGD2 = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36877645765542713L);
        C24750yX.A0C(strBGD2);
        this.A03 = C56242fC.A00(c56242fC, strBGD2).A00();
        this.A02 = new CopyOnWriteArraySet();
        this.A01 = new HashSet();
    }
}
