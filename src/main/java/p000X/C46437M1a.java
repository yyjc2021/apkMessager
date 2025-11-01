package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.storage.cask.fbapps.FBCask;
import java.io.File;
import java.util.UUID;

/* renamed from: X.M1a, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46437M1a extends C52I {
    public C273418w A00;
    public C273418w A01;
    public FBCask A02;

    public final File A01(FbUserSession fbUserSession, int i) {
        C24750yX.A0G(fbUserSession, 1);
        C273418w.A0G(this.A00);
        C1S3 c1s3A02 = C1S2.A02(i);
        if (c1s3A02 != null && c1s3A02.A02) {
            C32441Zx c32441Zx = C32441Zx.A00;
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA00 = C32411Zu.A00((C32411Zu) C273418w.A0D(this.A01));
            String strA03 = C1S2.A03(i);
            if (strA03 == null) {
                throw AnonymousClass001.A0O();
            }
            c32441Zx.A00(fbUserSession, lightweightQuickPerformanceLoggerA00, ((C32461a0) C272118f.A01(67164)).A00, "FBTempFileProvider", strA03);
        }
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        return A00(new C32471a2(fbUserSessionImpl.A02, fbUserSessionImpl.A01), C24750yX.A03(UUID.randomUUID()), i);
    }

    public final File A02(FbUserSession fbUserSession, String str, int i) {
        C18P.A1I(fbUserSession, str);
        C273418w.A0G(this.A00);
        C1S3 c1s3A02 = C1S2.A02(i);
        if (c1s3A02 != null && c1s3A02.A02) {
            C32441Zx c32441Zx = C32441Zx.A00;
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA00 = C32411Zu.A00((C32411Zu) C273418w.A0D(this.A01));
            String strA03 = C1S2.A03(i);
            if (strA03 == null) {
                throw AnonymousClass001.A0O();
            }
            c32441Zx.A00(fbUserSession, lightweightQuickPerformanceLoggerA00, ((C32461a0) C272118f.A01(67164)).A00, "FBTempFileProvider", strA03);
        }
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        return A00(new C32471a2(fbUserSessionImpl.A02, fbUserSessionImpl.A01), str, i);
    }

    public final File A03(FbUserSession fbUserSession, String str, int i) {
        C18P.A1I(fbUserSession, str);
        C273418w.A0G(this.A00);
        C1S3 c1s3A02 = C1S2.A02(i);
        if (c1s3A02 != null && c1s3A02.A02) {
            C32441Zx c32441Zx = C32441Zx.A00;
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA00 = C32411Zu.A00((C32411Zu) C273418w.A0D(this.A01));
            String strA03 = C1S2.A03(i);
            if (strA03 == null) {
                throw AnonymousClass001.A0O();
            }
            c32441Zx.A00(fbUserSession, lightweightQuickPerformanceLoggerA00, ((C32461a0) C272118f.A01(67164)).A00, "FBTempFileProvider", strA03);
        }
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        C32471a2 c32471a2 = new C32471a2(fbUserSessionImpl.A02, fbUserSessionImpl.A01);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(UUID.randomUUID());
        return A00(c32471a2, AnonymousClass001.A0e(str, sbA0k), i);
    }
}
