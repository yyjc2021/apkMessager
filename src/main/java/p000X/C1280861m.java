package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.TimeUnit;

/* renamed from: X.61m */
/* loaded from: classes4.dex */
public final class C1280861m {
    public final C273418w A00 = C273518x.A00(67957);
    public final C273418w A01 = C273518x.A00(83159);

    @NeverInline
    private final C22551AnW A00() {
        return (C22551AnW) this.A01.A00.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0011  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A01(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        boolean z;
        boolean z2;
        C24750yX.A0G(fbUserSession, 1);
        if (!threadKey.A1R()) {
            z = threadKey.A15();
        }
        C0M4 c0m4 = this.A00.A00;
        c0m4.get();
        if (AbstractC31971Xk.A00(context) || !((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341255153195702L)) {
            z2 = true;
        } else {
            long jA06 = A00().A06();
            c0m4.get();
            if (!(jA06 >= ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72622730130621566L))) {
                long jA04 = A00().A04();
                c0m4.get();
                if (jA04 < ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72622730130490492L)) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - A00().A05();
                    TimeUnit timeUnit = TimeUnit.DAYS;
                    c0m4.get();
                    if (jCurrentTimeMillis >= timeUnit.toMillis(((MobileConfigUnsafeContext) C1CO.A03()).AxI(72622730130687103L))) {
                        long jA07 = A00().A07();
                        c0m4.get();
                        if (jA07 >= ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72622730130556029L)) {
                            if (A00().A0C()) {
                                if (System.currentTimeMillis() - A00().A05() >= timeUnit.toMillis(C18N.A0B(C1CO.A04(c0m4), 72622730130359419L))) {
                                    long jA062 = A00().A06();
                                    A00().A08();
                                    A00().A09();
                                    A00().A0A(jA062 + 1);
                                }
                            }
                        }
                        z2 = false;
                    }
                    z2 = true;
                } else {
                    c0m4.get();
                    if (!AbstractC31971Xk.A00(context) && C18N.A1X(C1CO.A03(), 72341255154047671L)) {
                        C22551AnW c22551AnWA00 = A00();
                        if (!C22551AnW.A01(c22551AnWA00).Ac7(C22551AnW.A02(c22551AnWA00).A00(AbstractC22351AkC.A00(633)), false)) {
                            A00().A0B(fbUserSession);
                            z2 = false;
                        }
                    }
                    z2 = true;
                }
            }
        }
        return z && !z2;
    }
}
