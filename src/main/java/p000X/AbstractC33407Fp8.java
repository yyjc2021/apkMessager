package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.bubbles.plugins.core.threadviewsurfaceoptions.BubblesThreadViewUpButtonHandler;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fp8, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33407Fp8 {
    public static final boolean A00(Context context, FbUserSession fbUserSession, String str) {
        long j;
        int i;
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        C24750yX.A0G(fbUserSession, 1);
        if (str == null) {
            return false;
        }
        C33686Fto c33686Fto = (C33686Fto) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_surfaceoptions_ThreadViewSurfaceOptionsInterfaceSpec", "All", new Object[]{context, fbUserSession});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C32727FaC c32727FaC = c33686Fto.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c32727FaC.A03;
        c1ye.A05("messaging.threadview.surfaceoptions.ThreadViewSurfaceOptionsInterfaceSpec", "onUpButtonClicked");
        try {
            if (str.equals("BUBBLES_THREAD_VIEW_UP_BUTTON_HANDLER")) {
                if (c32727FaC.A04 == null) {
                    atomicIntegerA15.getAndIncrement();
                    C1YE c1ye2 = c32727FaC.A03;
                    String strA00 = AbstractC165597oP.A00(79);
                    c1ye2.A02("messaging.bubbles.core.threadviewsurfaceoptions.BubblesThreadViewUpButtonHandler");
                    try {
                        try {
                            C4H2 c4h2 = c32727FaC.A02;
                            if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                                int i2 = C1Y5.A00;
                                zA00 = (AbstractC33567Frl.A00 != i2 || (bool = AbstractC33567Frl.A01) == null) ? AbstractC33567Frl.A00(c1ye2, atomicIntegerA15, i2) : bool.booleanValue();
                            } else {
                                zA00 = boolBZU.booleanValue();
                            }
                            if (zA00) {
                                Context context2 = c32727FaC.A00;
                                C24750yX.A0G(context2, 1);
                                if (((C48202Ak) AbstractC272018e.A07(context2, 67037)).A01()) {
                                    obj = C1Y5.A02;
                                }
                                c32727FaC.A04 = obj;
                                C18P.A17(c1ye2);
                            }
                            obj = C1Y5.A03;
                            c32727FaC.A04 = obj;
                            C18P.A17(c1ye2);
                        } catch (Exception e) {
                            c32727FaC.A04 = C1Y5.A03;
                            throw e;
                        }
                    } catch (Throwable th) {
                        th = th;
                        j = c1ye2.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = -1763805368;
                        C0CT.A00(j, i);
                        throw th;
                    }
                }
                if (c32727FaC.A04 != C1Y5.A03) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.bubbles.core.threadviewsurfaceoptions.BubblesThreadViewUpButtonHandler", "onUpButtonClicked");
                    try {
                        try {
                            boolean zA002 = BubblesThreadViewUpButtonHandler.A00(c32727FaC.A00, c32727FaC.A01);
                            C18P.A18(c1ye);
                            return zA002;
                        } catch (Exception e2) {
                            throw e2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = 820237276;
                        C0CT.A00(j, i);
                        throw th;
                    }
                }
            }
            return false;
        } finally {
            c1ye.A00();
        }
    }
}
