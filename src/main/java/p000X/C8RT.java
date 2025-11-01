package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.8RT */
/* loaded from: classes5.dex */
public final class C8RT {
    public static final C8RT A00 = new C8RT();
    public static final C4D0 A01;

    static {
        C42451tj c42451tj = new C42451tj(null);
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        A01 = AbstractC42831uN.A02(c42451tj.plus(C8RU.A01));
    }

    public final void A00() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C4A5 c4a5A03 = C1CO.A03();
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321954306738629L);
        if (zAc4) {
            AbstractC42681u7.A02(null, null, new C8q4(1, null), A01, 3);
        }
        C02M.A05("OrcaRsys.SoLoader", 406353114);
        C20050pB.loadLibrary("jniperflogger");
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
        if (mobileConfigUnsafeContext.Ac4(72339928008101483L)) {
            try {
                C20050pB.loadLibrary("boxedallocalignedmalloc");
            } catch (UnsatisfiedLinkError e) {
                C18P.A0O().softReport("OrcaRsysNative", "SoLoader boxedallocalignedmalloc library exception:", e);
            }
        }
        if (mobileConfigUnsafeContext.Ac4(72339928008167020L)) {
            try {
                C20050pB.loadLibrary("boxedallocencodedimage");
            } catch (UnsatisfiedLinkError e2) {
                C18P.A0O().softReport("OrcaRsysNative", "SoLoader boxedallocencodedimage library exception:", e2);
            }
        }
        if (mobileConfigUnsafeContext.Ac4(72339928008232557L)) {
            try {
                C20050pB.loadLibrary("boxedallocbuffer");
            } catch (UnsatisfiedLinkError e3) {
                C18P.A0O().softReport("OrcaRsysNative", "SoLoader boxedallocbuffer library exception:", e3);
            }
        }
        C8RY c8ry = (C8RY) C8RY.A01.A00.get();
        if (c8ry.A01()) {
            C20050pB.loadLibrary("orcarsysjniStaging");
        } else if (((C186268pi) c8ry.A00.getValue()).A00) {
            try {
                C20050pB.loadLibrary("orcarsysjniLatest");
            } catch (UnsatisfiedLinkError unused) {
                C20050pB.loadLibrary("orcarsysjni");
            }
        } else {
            try {
                C20050pB.loadLibrary("orcarsysjni");
            } catch (UnsatisfiedLinkError unused2) {
                C20050pB.loadLibrary("orcarsysjniLatest");
            }
        }
        if (!zAc4) {
            try {
                C20050pB.loadLibrary("dynamic_pytorch_impl", 16);
                C20050pB.loadLibrary("torch-code-gen", 16);
            } catch (UnsatisfiedLinkError e4) {
                C18P.A0O().softReport("OrcaRsysNative", "SoLoader pytorch library exception:", e4);
            }
        }
        C02M.A00(-1801298791);
    }
}
