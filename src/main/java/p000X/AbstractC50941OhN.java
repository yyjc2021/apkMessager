package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.io.File;
import redex.C$StoreFenceHelper;

/* renamed from: X.OhN */
/* loaded from: classes10.dex */
public abstract class AbstractC50941OhN {
    public static final Context A00;

    static {
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        A00 = contextA0H;
    }

    public static final C50942OhO A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C4GJ c4gj = (C4GJ) C1C7.A05(fbUserSession, 16585);
        C1S1 c1s1 = (C1S1) C272118f.A01(68031);
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
        C273418w c273418wA0b = AbstractC93734aB.A0b();
        C4A5 c4a5A03 = C1CO.A03();
        Context context = A00;
        String str = ((FbUserSessionImpl) fbUserSession).A02;
        File fileA00 = c1s1.A00();
        C0M4 c0m4 = c273418wA0b.A00;
        boolean zA1X = C18N.A1X((InterfaceC90164Io) c0m4.get(), 36322495485529094L);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(72343209363580633L);
        C18O.A1M(c4gj, 2, fileA00);
        C53711QYs c53711QYs = new C53711QYs();
        c53711QYs.A00 = context;
        c53711QYs.A01 = c4gj;
        c53711QYs.A04 = str;
        c53711QYs.A03 = fileA00;
        c53711QYs.A08 = zA1X;
        c53711QYs.A07 = zAc4;
        c53711QYs.A02 = quickPerformanceLogger;
        c53711QYs.A05 = C18N.A10();
        c53711QYs.A06 = C18N.A10();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int iA08 = C18N.A08((InterfaceC90164Io) c0m4.get(), 36604472962194642L);
        int iA082 = C18N.A08((InterfaceC90164Io) c0m4.get(), 36604472962260179L);
        int iA083 = C18N.A08((InterfaceC90164Io) c0m4.get(), 36604472962325716L);
        int iA084 = C18N.A08((InterfaceC90164Io) c0m4.get(), 36604472962456789L);
        int iAxI = (int) mobileConfigUnsafeContext.AxI(72622554037879898L);
        boolean zA1X2 = C18N.A1X((InterfaceC90164Io) c0m4.get(), 36322997984382642L);
        boolean zA1X3 = C18N.A1X((InterfaceC90164Io) c0m4.get(), 36322495485332483L);
        boolean zA1X4 = C18N.A1X((InterfaceC90164Io) c0m4.get(), 36322495485463557L);
        C50942OhO c50942OhO = new C50942OhO(new C53223Q7w(), c53711QYs, zA1X2);
        c50942OhO.A02 = iA08;
        c50942OhO.A01 = iA082;
        c50942OhO.A03 = iA083;
        c50942OhO.A04 = iA084;
        c50942OhO.A00 = iAxI;
        c50942OhO.A06 = zA1X3;
        c50942OhO.A05 = zA1X4;
        return c50942OhO;
    }
}
