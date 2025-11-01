package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.tabs.plugins.core.internaltabtoolbartitleshortcut.InternalTabToolbarTitleShortcutHandlerImplementation;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.MeQ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47217MeQ {
    /* JADX WARN: Removed duplicated region for block: B:35:0x0098 A[Catch: all -> 0x00cd, TRY_LEAVE, TryCatch #4 {all -> 0x00cd, blocks: (B:3:0x000f, B:5:0x0014, B:21:0x006e, B:32:0x008f, B:29:0x0083, B:44:0x00c5, B:45:0x00c8, B:33:0x0092, B:35:0x0098, B:37:0x00b3, B:41:0x00ba, B:6:0x0024, B:8:0x0028, B:10:0x002e, B:18:0x0048, B:20:0x0055, B:23:0x0075, B:24:0x0079, B:22:0x0072, B:11:0x0033, B:13:0x0039, B:15:0x003d, B:16:0x0042, B:26:0x007d, B:27:0x0081, B:36:0x00a0, B:39:0x00b8), top: B:55:0x000f, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(C47697Mmh c47697Mmh) {
        long j;
        int i;
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        C46884MUq c46884MUq = c47697Mmh.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c46884MUq.A04;
        c1ye.A05("messaging.navigation.home.tabs.tabtoolbartitleshortcut.TabToolbarTitleShortcutHandlerInterfaceSpec", "handleTitleShortcut");
        try {
            if (c46884MUq.A05 != null) {
                if (c46884MUq.A05 != C1Y5.A03) {
                }
                return;
            }
            atomicIntegerA15.getAndIncrement();
            C1YE c1ye2 = c46884MUq.A04;
            String strA00 = AbstractC165597oP.A00(174);
            c1ye2.A02("messaging.navigation.home.tabs.core.internaltabtoolbartitleshortcut.InternalTabToolbarTitleShortcutHandlerImplementation");
            try {
                try {
                    C4H2 c4h2 = c46884MUq.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i2 = C1Y5.A00;
                        zA00 = (AbstractC47581Mkl.A00 != i2 || (bool = AbstractC47581Mkl.A01) == null) ? AbstractC47581Mkl.A00(c1ye2, atomicIntegerA15, i2) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00 && AnonymousClass001.A1U(C272118f.A01(98454))) {
                        Context context = c46884MUq.A00;
                        FbUserSession fbUserSession = c46884MUq.A01;
                        C24750yX.A0H(context, 1, fbUserSession);
                        InternalTabToolbarTitleShortcutHandlerImplementation internalTabToolbarTitleShortcutHandlerImplementation = new InternalTabToolbarTitleShortcutHandlerImplementation();
                        internalTabToolbarTitleShortcutHandlerImplementation.A00 = context;
                        internalTabToolbarTitleShortcutHandlerImplementation.A01 = fbUserSession;
                        internalTabToolbarTitleShortcutHandlerImplementation.A02 = C273518x.A00(131288);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c46884MUq.A03 = internalTabToolbarTitleShortcutHandlerImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c46884MUq.A05 = obj;
                    C18P.A17(c1ye2);
                    if (c46884MUq.A05 != C1Y5.A03) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.navigation.home.tabs.core.internaltabtoolbartitleshortcut.InternalTabToolbarTitleShortcutHandlerImplementation", "handleTitleShortcut");
                        try {
                            try {
                                InternalTabToolbarTitleShortcutHandlerImplementation internalTabToolbarTitleShortcutHandlerImplementation2 = c46884MUq.A03;
                                ((NEV) C273418w.A0D(internalTabToolbarTitleShortcutHandlerImplementation2.A02)).A00(internalTabToolbarTitleShortcutHandlerImplementation2.A00, internalTabToolbarTitleShortcutHandlerImplementation2.A01, InternalTabToolbarTitleShortcutHandlerImplementation.A03);
                                C18P.A18(c1ye);
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = 820237276;
                        }
                    }
                    return;
                } catch (Exception e2) {
                    c46884MUq.A05 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th2) {
                th = th2;
                j = c1ye2.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = -1763805368;
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}
