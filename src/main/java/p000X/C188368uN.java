package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.util.TriState;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.video.exoserviceclient.FbVpsController;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.io.File;
import java.util.Scanner;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.8uN */
/* loaded from: classes5.dex */
public final class C188368uN {
    public Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0M;
    public final C273418w A0O;
    public final C273418w A0P;
    public final C273418w A0Q;
    public final C115155bM A0R;
    public final Context A0S;
    public final Looper A0T;
    public final InterfaceC44587Kz7 A0U;
    public final C273418w A0V;
    public final C273418w A0W;
    public final C273418w A0X;
    public final C273418w A0Y;
    public final C103434sb A0Z;
    public final C6JG A0a;
    public final C6JJ A0b;
    public final FbVpsController A0c;
    public final C6JS A0d;
    public final InterfaceC51007OiR A0e;
    public final C6G0 A0f;
    public final C1071251k A0g;
    public final C273418w A0N = C273518x.A00(66885);
    public final C273418w A08 = C273518x.A00(69275);
    public final C273418w A0J = C273518x.A00(66680);
    public final C273418w A0K = C273518x.A00(66677);
    public final C273418w A0L = C273518x.A00(49274);

    public C188368uN() {
        C273418w c273418wA00 = C273518x.A00(67668);
        this.A0W = C273518x.A00(66887);
        this.A0G = C273518x.A00(67301);
        this.A0D = C273518x.A00(65754);
        this.A02 = AbstractC93734aB.A0W();
        this.A0X = C273518x.A00(49511);
        this.A0V = C273518x.A00(65995);
        this.A0Y = C273518x.A00(147582);
        this.A0H = C273518x.A00(49514);
        this.A01 = C273518x.A00(49320);
        this.A0E = C273518x.A00(67168);
        this.A0F = C273518x.A00(16431);
        this.A09 = C273518x.A00(66520);
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        this.A05 = C273318u.A01(contextA0H, 98486);
        Context contextA0H2 = C18P.A0H();
        this.A00 = contextA0H2;
        C24750yX.A0B(contextA0H2);
        this.A0A = C27791Ba.A00(contextA0H2, 69276);
        this.A06 = C273518x.A00(66688);
        this.A03 = C273518x.A00(66685);
        Context contextA0H3 = C18P.A0H();
        C24750yX.A0C(contextA0H3);
        this.A0M = C273318u.A01(contextA0H3, 69070);
        this.A0B = C273318u.A00(49515);
        this.A07 = C273318u.A00(49513);
        this.A04 = C273518x.A00(16567);
        this.A0P = C273518x.A00(66678);
        this.A0I = C273518x.A00(69304);
        this.A0O = C273518x.A00(67593);
        this.A0U = (InterfaceC44587Kz7) C272118f.A01(114774);
        this.A0Q = C273518x.A00(147516);
        this.A0C = C273318u.A00(98507);
        this.A0g = C1071251k.A00();
        FbVpsController fbVpsController = (FbVpsController) C272118f.A01(49291);
        C6JE c6je = (C6JE) C272118f.A01(69277);
        C103434sb c103434sb = (C103434sb) C272118f.A01(147566);
        C6JG c6jg = (C6JG) C272118f.A01(147574);
        Context contextA0H4 = C18P.A0H();
        C115155bM c115155bM = (C115155bM) C272118f.A01(147563);
        this.A0R = c115155bM;
        this.A0c = fbVpsController;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        this.A0T = c6je.A01(C1BN.A06(interfaceC90234Iy), c115155bM);
        this.A0b = new C6JJ(c273418wA00);
        this.A0Z = c103434sb;
        this.A0a = c6jg;
        this.A0S = contextA0H4;
        this.A0f = ((C131306Fz) C273418w.A0D(this.A0I)).A00();
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        final C188928vJ c188928vJ = (C188928vJ) C273418w.A0D(this.A0A);
        C24750yX.A0G(fbUserSessionA06, 0);
        AtomicReference atomicReference = c188928vJ.A02;
        atomicReference.set(this);
        c188928vJ.A03.set(new C63012tB(new C21300AGg(c188928vJ, 5), "android.intent.action.HDMI_PLUGGED"));
        if (atomicReference.get() == null) {
            C18960nH.A0F("HDMIConnectionListenerGroot", "FbGrootPlayerManager is uninitialized.");
        } else {
            C273418w.A0E(c188928vJ.A01).execute(new Runnable() { // from class: X.8vK
                public static final String __redex_internal_original_name = "HDMIConnectionListenerGroot$registerHDMIPlugReceiver$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C188928vJ c188928vJ2 = c188928vJ;
                    C03Z.A00((BroadcastReceiver) c188928vJ2.A03.get(), c188928vJ2.A00, new IntentFilter("android.intent.action.HDMI_PLUGGED"));
                }
            });
        }
        C273418w.A0E(c188928vJ.A01).execute(new Runnable() { // from class: X.8vL
            public static final String __redex_internal_original_name = "HDMIConnectionListenerGroot$initialize$2";

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                File file;
                Scanner scanner;
                C131746Ic c131746IcA00 = C131746Ic.A00();
                C02M.A05("HDMIConnectionListenerImpl.isHDMIConnected", -1577879587);
                boolean z = false;
                try {
                    try {
                        file = new File("/sys/devices/virtual/switch/hdmi/state");
                    } catch (Exception e) {
                        C18960nH.A0O("HDMIConnectionListenerGroot", "Failed to get HDMI status. Exception : %s", e.toString());
                        i = -1408595715;
                    }
                    try {
                        if (!file.exists()) {
                            file = new File("/sys/class/switch/hdmi/state");
                            if (!file.exists()) {
                                i = 1512692938;
                                C02M.A00(i);
                                c131746IcA00.A00.set(z);
                                return;
                            }
                        }
                        int iNextInt = scanner.nextInt();
                        scanner.close();
                        boolean z2 = iNextInt > 0;
                        C02M.A00(-688315710);
                        z = z2;
                        c131746IcA00.A00.set(z);
                        return;
                    } catch (Throwable th) {
                        scanner.close();
                        throw th;
                    }
                    scanner = new Scanner(file);
                } catch (Throwable th2) {
                    C02M.A00(1330276772);
                    throw th2;
                }
            }
        });
        C273418w.A0G(this.A03);
        this.A0e = (InterfaceC51007OiR) C272118f.A01(49510);
        C115415bo c115415bo = FbVpsController.A01(fbVpsController).loggerSDKConfig;
        C24750yX.A0B(c115415bo);
        this.A0d = new C6JS(new C50935OhH(AbstractC93754aD.A0z(this.A0F)), c115415bo);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C167327sI A00(FbUserSession fbUserSession, C82513sD c82513sD, CallerContext callerContext, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean zA1V;
        C24750yX.A0G(c82513sD, 1);
        ((MobileConfigUnsafeContext) this.A0R.A00).Ac5(36323938583335840L, false);
        if (!C273418w.A0K(this.A05)) {
            z4 = ((TriState) AbstractC272018e.A05(66263)).asBoolean(false);
        }
        C1734988i c1734988i = (C1734988i) AbstractC165607oQ.A13(C18P.A0H(), 66889);
        C188998vQ c188998vQ = (C188998vQ) C273418w.A0D(this.A06);
        if (c188998vQ.A02) {
            zA1V = c188998vQ.A01;
        } else {
            zA1V = C18N.A1V(C1DO.A09, c188998vQ.A06, 36310894792083100L);
            c188998vQ.A01 = zA1V;
            c188998vQ.A02 = true;
        }
        C206419qh c206419qh = zA1V ? (C206419qh) C273418w.A0D(this.A08) : null;
        FbVpsController fbVpsController = this.A0c;
        C6JN c6jnA09 = fbVpsController.A09();
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 65831);
        C131276Fw c131276Fw = (C131276Fw) C273418w.A0D(this.A0N);
        Looper looper = this.A0T;
        HeroPlayerSetting heroPlayerSettingA01 = FbVpsController.A01(fbVpsController);
        C103434sb c103434sb = this.A0Z;
        C6JG c6jg = this.A0a;
        C115545c3 c115545c3 = (C115545c3) C273418w.A0D(this.A0J);
        C143506nH c143506nH = (C143506nH) C273418w.A0D(this.A0K);
        C52R c52r = (C52R) C273418w.A0D(this.A0L);
        C6JJ c6jj = this.A0b;
        C0Js c0Js = (C0Js) C273418w.A0D(this.A0D);
        C273418w c273418w = this.A0Y;
        C6G0 c6g0 = this.A0f;
        C1CI c1ciA07 = C273418w.A07(this.A02);
        C273418w c273418w2 = this.A0W;
        C6JB c6jb = ((C6JA) C273418w.A0D(this.A0H)).A00;
        C6JC c6jc = (C6JC) C273418w.A0D(this.A01);
        C188958vM c188958vM = (C188958vM) C273418w.A0D(this.A0E);
        ScheduledExecutorService scheduledExecutorServiceA0z = AbstractC93754aD.A0z(this.A0F);
        C273418w c273418w3 = this.A0X;
        C119055j4 c119055j4 = (C119055j4) C273418w.A0D(this.A09);
        Context context = this.A0S;
        InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
        C188968vN c188968vN = (C188968vN) C273418w.A0D(this.A0M);
        C6JO c6jo = (C6JO) C273418w.A0D(this.A0B);
        C188978vO c188978vO = (C188978vO) C273418w.A0D(this.A07);
        C113595Um c113595Um = (C113595Um) C273418w.A0D(this.A0G);
        C273418w c273418w4 = this.A0V;
        C206419qh c206419qh2 = c206419qh;
        C167327sI c167327sI = new C167327sI(context, looper, interfaceC12540aGA0K, (C30041Ly) C273418w.A0D(this.A04), c82513sD, callerContext, c1ciA07, c0Js, c113595Um, this.A0U, c273418w, c273418w2, c273418w3, c273418w4, c273418wA02, c103434sb, c6jg, c119055j4, c188978vO, c6jo, c6jb, c52r, c6jc, c6jj, c115545c3, c143506nH, (C132036Jg) C273418w.A0D(this.A0P), c206419qh2, c1734988i, c131276Fw, this.A0d, this.A0e, c6jnA09, heroPlayerSettingA01, c188958vM, c188968vN, c6g0, this.A0g, scheduledExecutorServiceA0z, C188328uJ.A00((C188328uJ) C273418w.A0D(this.A0O)), z4, z, z2, z3, C273418w.A0K(this.A0C));
        C273418w.A0G(this.A0Q);
        return c167327sI;
    }
}
