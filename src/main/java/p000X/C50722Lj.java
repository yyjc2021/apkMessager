package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.stash.core.FileStash;
import com.facebook.stash.core.Stash;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;

/* renamed from: X.2Lj */
/* loaded from: classes2.dex */
public final class C50722Lj extends C45O implements InterfaceC89584Fv {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;

    public C50722Lj() {
        super((InterfaceC884049y) C272118f.A01(131136), (C1HD) AbstractC272018e.A05(131135), (C32411Zu) C272118f.A01(67163));
        this.A04 = C273518x.A00(68464);
        this.A03 = C273518x.A00(148229);
        this.A01 = C273518x.A00(68470);
        this.A02 = C273518x.A00(131091);
        this.A00 = C273518x.A00(131134);
    }

    @Override // p000X.C45O
    public C2OS A06(File file) {
        C2OS c2os = new C2OS(super.A02, file);
        c2os.A00 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A02.A00.get())).Ac4(36312312108946298L);
        return c2os;
    }

    @NeverInline
    public final FileStash A09(FbUserSession fbUserSession, int i) {
        C24750yX.A0G(fbUserSession, 1);
        return A0B(fbUserSession, null, i);
    }

    public final FileStash A0A(FbUserSession fbUserSession, int i) {
        this.A00.A00.get();
        C1S3 c1s3A02 = C1S2.A02(i);
        if (c1s3A02 != null && c1s3A02.A02) {
            C32441Zx c32441Zx = C32441Zx.A00;
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = super.A00;
            String strA03 = C1S2.A03(i);
            if (strA03 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            c32441Zx.A00(fbUserSession, lightweightQuickPerformanceLogger, ((C32461a0) C272118f.A01(67164)).A00, "FBStashFactory", strA03);
        }
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        return A08(null, new C32471a2(fbUserSessionImpl.A02, fbUserSessionImpl.A01), i);
    }

    public final FileStash A0B(FbUserSession fbUserSession, C50712Li c50712Li, int i) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00.A00.get();
        C1S3 c1s3A02 = C1S2.A02(i);
        if (c1s3A02 != null && c1s3A02.A02) {
            C32441Zx c32441Zx = C32441Zx.A00;
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = super.A00;
            String strA03 = C1S2.A03(i);
            if (strA03 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            c32441Zx.A00(fbUserSession, lightweightQuickPerformanceLogger, ((C32461a0) C272118f.A01(67164)).A00, "FBStashFactory", strA03);
        }
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        return A08(c50712Li, new C32471a2(fbUserSessionImpl.A02, fbUserSessionImpl.A01), i);
    }

    @NeverInline
    public final Stash A0C(FbUserSession fbUserSession, int i) {
        C24750yX.A0G(fbUserSession, 1);
        return A0A(fbUserSession, i);
    }

    public final C52232Tc A0D(FbUserSession fbUserSession, C50712Li c50712Li, int i) {
        FileStash fileStashA0B = A0B(fbUserSession, c50712Li, i);
        File baseStoragePath_ForInternalUse = fileStashA0B.getBaseStoragePath_ForInternalUse();
        if (baseStoragePath_ForInternalUse == null) {
            throw new IllegalArgumentException("Cannot create extras for stash with no base path");
        }
        String strA03 = C1S2.A03(i);
        if (strA03 != null) {
            return new C52232Tc(fileStashA0B, new C2SU((C37621jq) super.A02.A01.A00.get(), baseStoragePath_ForInternalUse, strA03));
        }
        throw new IllegalStateException("Required value was null.");
    }
}
