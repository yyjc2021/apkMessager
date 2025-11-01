package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.concurrent.CountDownLatch;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class Q6K {
    /* JADX WARN: Multi-variable type inference failed */
    public static R8F A00(Context context, Handler handler, EnumC52151Pdb enumC52151Pdb, boolean z) {
        R8G r8g;
        C53768Qag c53768Qag;
        R8G r8g2;
        EnumC52151Pdb enumC52151Pdb2 = EnumC52151Pdb.CAMERA1;
        AbstractC54007Qlg.A01("CameraServiceFactory", AbstractC10760Rg.A0k("Creating a camera service backed by the Android Camera", enumC52151Pdb == enumC52151Pdb2 ? ConstantsKt.CAMERA_ID_BACK : "2", " API"));
        if (enumC52151Pdb == enumC52151Pdb2) {
            if (R8H.A0h == null) {
                synchronized (R8H.class) {
                    if (R8H.A0h == null) {
                        Context applicationContext = context.getApplicationContext();
                        R8H r8h = new R8H();
                        r8h.A0F = AbstractC50863Ofy.A0U();
                        r8h.A0P = AbstractC36435HSq.A1K(false);
                        r8h.A0Q = AbstractC36435HSq.A1K(false);
                        QMY qmy = new QMY();
                        qmy.A00 = AbstractC50863Ofy.A19(new CountDownLatch(0));
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r8h.A0C = qmy;
                        r8h.A0R = AbstractC36435HSq.A1K(false);
                        r8h.A0T = true;
                        r8h.A0G = AbstractC50863Ofy.A0U();
                        r8h.A0H = AbstractC50863Ofy.A0U();
                        r8h.A04 = applicationContext;
                        C53786QbC c53786QbC = new C53786QbC();
                        r8h.A0L = c53786QbC;
                        C53768Qag c53768Qag2 = new C53768Qag();
                        c53768Qag2.A03 = "";
                        c53768Qag2.A01 = AbstractC50863Ofy.A0U();
                        c53768Qag2.A02 = c53786QbC;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r8h.A0K = c53768Qag2;
                        PackageManager packageManager = applicationContext.getPackageManager();
                        C53984QkP c53984QkP = new C53984QkP();
                        c53984QkP.A02 = c53786QbC;
                        c53984QkP.A01 = c53768Qag2;
                        c53984QkP.A00 = packageManager;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r8h.A08 = c53984QkP;
                        C52865Pul c52865Pul = new C52865Pul();
                        c52865Pul.A00 = AbstractC36435HSq.A0f();
                        c52865Pul.A01 = AbstractC36435HSq.A0f();
                        c52865Pul.A02 = AbstractC36435HSq.A0f();
                        c52865Pul.A03 = c53984QkP;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r8h.A0E = c52865Pul;
                        r8h.A0A = new C53556QNw();
                        QpY qpY = new QpY();
                        qpY.A06 = AbstractC50863Ofy.A0U();
                        qpY.A04 = new Handler(Looper.getMainLooper(), new C54133Qpw(qpY, 0));
                        qpY.A08 = new RYD(qpY, 11);
                        qpY.A05 = c52865Pul;
                        qpY.A07 = c53786QbC;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r8h.A0D = qpY;
                        QRE qre = new QRE();
                        qre.A05 = c53786QbC;
                        qre.A04 = c52865Pul;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r8h.A09 = qre;
                        r8h.A03 = Math.round(TypedValue.applyDimension(1, 30.0f, C18O.A08(applicationContext)));
                        r8h.A0B = new QRC();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        R8H.A0h = r8h;
                    }
                }
            }
            R8H r8h2 = R8H.A0h;
            c53768Qag = r8h2.A0K;
            r8g2 = r8h2;
        } else {
            if (enumC52151Pdb != EnumC52151Pdb.CAMERA2) {
                throw AnonymousClass001.A0T(AnonymousClass001.A0Z(enumC52151Pdb, "Invalid Camera API: ", AnonymousClass001.A0k()));
            }
            if (context == null) {
                throw AnonymousClass001.A0R("Context must be provided for Camera2.");
            }
            if (z) {
                if (R8G.A0x == null) {
                    synchronized (R8G.class) {
                        if (R8G.A0x == null) {
                            R8G.A0x = new R8G(context);
                        }
                    }
                }
                r8g = R8G.A0x;
            } else {
                if (R8G.A0w == null) {
                    synchronized (R8G.class) {
                        if (R8G.A0w == null) {
                            R8G.A0w = new R8G(context);
                        }
                    }
                }
                r8g = R8G.A0w;
            }
            c53768Qag = r8g.A0a;
            r8g2 = r8g;
        }
        R8F r8f = new R8F();
        r8f.A02 = new R7S(r8f);
        r8f.A00 = handler;
        r8f.A04 = r8g2;
        r8f.A05 = c53768Qag;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return r8f;
    }
}
