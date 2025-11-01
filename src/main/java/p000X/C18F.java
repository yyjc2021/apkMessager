package p000X;

import android.app.Application;
import android.content.Intent;
import android.os.Message;
import com.facebook.aborthooks.AbortHooks;
import com.facebook.breakpad.BreakpadManager;
import com.facebook.breakpad.UnwindstackStreamManager;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.errorreporting.lacrima.detector.broadcast.SecureShutdownBootBroadcastReceiver;
import java.io.File;
import java.lang.reflect.Method;
import java.util.HashSet;

/* renamed from: X.18F */
/* loaded from: classes.dex */
public final class C18F implements InterfaceC20950qp {

    /* renamed from: $t */
    public final int f81$t;

    public C18F(int i) {
        this.f81$t = i;
    }

    @Override // p000X.InterfaceC20950qp
    public EnumC20980qs B1U() {
        switch (this.f81$t) {
            case 0:
                return EnumC20980qs.A01;
            case 1:
                return EnumC20980qs.A0F;
            case 2:
                return EnumC20980qs.A0H;
            case 3:
                return EnumC20980qs.A0G;
            case 4:
                return EnumC20980qs.A0J;
            case 5:
                return EnumC20980qs.A0N;
            case 6:
                return EnumC20980qs.A0E;
            case 7:
                return EnumC20980qs.A0B;
            case 8:
                return EnumC20980qs.A0j;
            case 9:
                return EnumC20980qs.A0l;
            default:
                return EnumC20980qs.A12;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x000a, code lost:
    
        if (p000X.AbstractC20300pb.A03 != false) goto L20;
     */
    @Override // p000X.InterfaceC20950qp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Integer BOa() {
        switch (this.f81$t) {
            case 2:
                return C0RG.A0N;
            case 8:
                break;
            case 10:
                break;
            default:
                return C0RG.A0C;
        }
        return C0RG.A01;
    }

    @Override // p000X.InterfaceC20950qp
    public void BTN(C21070r1 c21070r1) throws Throwable {
        int i;
        int i2;
        switch (this.f81$t) {
            case 0:
                AbstractC11170Te.A02("AbortHooks.init", 1977171003);
                try {
                    if (!AbortHooks.sInstalled) {
                        synchronized (AbortHooks.class) {
                            if (!AbortHooks.sInstalled) {
                                AbortHooks.sInstalled = true;
                                AbortHooks.install(0);
                                AbortHooks.hookAbort();
                                AbortHooks.hookAndroidLogAssert();
                                AbortHooks.setGlogFatalHandler();
                                AbortHooks.hookAndroidSetAbortMessage();
                            }
                        }
                    }
                    i = 1336127813;
                } catch (Throwable th) {
                    try {
                        InterfaceC22950uI.A00(AbstractC23000uN.A02("lacrima", "Unable to install abort hooks", th), EnumC20980qs.A01, th);
                        i = -1212103041;
                    } catch (Throwable th2) {
                        th = th2;
                        i2 = -985673631;
                        AbstractC11170Te.A00(i2);
                        throw th;
                    }
                }
                AbstractC11170Te.A00(i);
                return;
            case 1:
                if (InterfaceC12750aj.A02(c21070r1)) {
                    AbstractC11170Te.A02("ActivityThreadMessageListenerConfig.start", -1426659495);
                    final C22800u2 c22800u2A0C = AnonymousClass001.A0C(c21070r1.A04());
                    if (c22800u2A0C != null) {
                        try {
                            if (C22420tK.A00 == null) {
                                final C22420tK c22420tK = new C22420tK();
                                final HashSet hashSetA0x = AnonymousClass001.A0x();
                                AnonymousClass001.A1J(hashSetA0x, 113);
                                AnonymousClass001.A1J(hashSetA0x, 114);
                                AnonymousClass001.A1J(hashSetA0x, 115);
                                AnonymousClass001.A1J(hashSetA0x, 116);
                                AnonymousClass001.A1J(hashSetA0x, 121);
                                AnonymousClass001.A1J(hashSetA0x, 122);
                                AnonymousClass001.A1J(hashSetA0x, 146);
                                AnonymousClass001.A1J(hashSetA0x, 159);
                                AnonymousClass001.A1J(hashSetA0x, 160);
                                AbstractC057302p.A01(new C0N1() { // from class: X.0tJ
                                    @Override // p000X.C0N1, p000X.C0LE
                                    public boolean CEw(Message message, C09970Np c09970Np, String str) {
                                        if (!hashSetA0x.contains(Integer.valueOf(message.what))) {
                                            return false;
                                        }
                                        C22800u2 c22800u2 = c22800u2A0C;
                                        int i3 = message.what;
                                        C20650qH c20650qH = c22800u2.A0C;
                                        if (c20650qH == null) {
                                            return false;
                                        }
                                        synchronized (c20650qH) {
                                            if (i3 > 255) {
                                                i3 = 255;
                                            }
                                            C20650qH.A02(c20650qH, C0RG.A0G, (byte) i3);
                                        }
                                        return false;
                                    }
                                });
                                AbstractC09950Nn.A00();
                                C22420tK.A00 = c22420tK;
                            }
                            i = 161421229;
                        } catch (Throwable th3) {
                            try {
                                C18960nH.A0R("lacrima", th3, "Unable to install ActivityThread message detector");
                                InterfaceC22950uI.A00(AbstractC23000uN.A00(), EnumC20980qs.A0F, th3);
                                i = 880801217;
                            } catch (Throwable th4) {
                                th = th4;
                                i2 = 397373246;
                                AbstractC11170Te.A00(i2);
                                throw th;
                            }
                        }
                    } else {
                        i = 161421229;
                    }
                    AbstractC11170Te.A00(i);
                    return;
                }
                return;
            case 2:
                new SecureShutdownBootBroadcastReceiver().A06(c21070r1.A08, c21070r1.A05());
                return;
            case 3:
                if (InterfaceC12750aj.A02(c21070r1)) {
                    AbstractC11170Te.A02("SystemBinderDiedDetector.start", -1234298290);
                    try {
                        C0v3 c0v3A05 = c21070r1.A05();
                        if (C04P.A01 == null) {
                            C04P.A01 = new C04P(c0v3A05);
                        }
                        i = -890202028;
                    } catch (Throwable th5) {
                        try {
                            C18960nH.A0R("lacrima", th5, "Unable to install system binder died detector");
                            InterfaceC22950uI.A00(AbstractC23000uN.A00(), EnumC20980qs.A0G, th5);
                            i = -1564860395;
                        } catch (Throwable th6) {
                            th = th6;
                            i2 = 2037560976;
                            AbstractC11170Te.A00(i2);
                            throw th;
                        }
                    }
                    AbstractC11170Te.A00(i);
                    return;
                }
                return;
            case 4:
                if (InterfaceC12750aj.A02(c21070r1)) {
                    AbstractC11170Te.A02("ContentProviderDiedDetector.start", -61665159);
                    try {
                        Application application = c21070r1.A08;
                        C0v3 c0v3A052 = c21070r1.A05();
                        if (C04R.A04 == null) {
                            C04R.A04 = new C04R(application, c0v3A052);
                        }
                        i = 76220347;
                    } catch (Throwable th7) {
                        try {
                            C18960nH.A0R("lacrima", th7, "Unable to install content provider died detector");
                            InterfaceC22950uI.A00(AbstractC23000uN.A00(), EnumC20980qs.A0J, th7);
                            i = 1126381980;
                        } catch (Throwable th8) {
                            th = th8;
                            i2 = 1839861800;
                            AbstractC11170Te.A00(i2);
                            throw th;
                        }
                    }
                    AbstractC11170Te.A00(i);
                    return;
                }
                return;
            case 5:
                if (InterfaceC12750aj.A02(c21070r1)) {
                    AbstractC11170Te.A02("ApplicationThreadDataConfig.start", -148106752);
                    C22800u2 c22800u2A0C2 = AnonymousClass001.A0C(AnonymousClass001.A0B(c21070r1));
                    try {
                        C0v3 c0v3A0D = AnonymousClass001.A0D(c21070r1);
                        if (C04U.A03 == null) {
                            C04U.A03 = new C04U(c22800u2A0C2, c0v3A0D);
                        }
                        i = -1214019094;
                        AbstractC11170Te.A00(i);
                        return;
                    } catch (Throwable th9) {
                        th = th9;
                        i2 = 1662623364;
                        AbstractC11170Te.A00(i2);
                        throw th;
                    }
                }
                return;
            case 6:
                if (InterfaceC12750aj.A02(c21070r1)) {
                    AbstractC11170Te.A02("ActivityManagerRequestConfig.start", 1624018974);
                    final C22800u2 c22800u2A0C3 = AnonymousClass001.A0C(c21070r1.A04());
                    if (c22800u2A0C3 != null) {
                        try {
                            if (C22490tR.A00 == null) {
                                final C22490tR c22490tR = new C22490tR();
                                AbstractC057302p.A01(new C0N1() { // from class: X.0tQ
                                    @Override // p000X.C0N1, p000X.C0LE
                                    public C03V AdB(C03F c03f, String str, Method method, Object[] objArr) {
                                        C20650qH c20650qH;
                                        if (str.equals("activity") || str.equals("activity_task")) {
                                            String name = method.getName();
                                            if (name.startsWith("startActivity")) {
                                                Class<?>[] parameterTypes = method.getParameterTypes();
                                                int length = parameterTypes.length;
                                                int i3 = 0;
                                                int i4 = 0;
                                                while (true) {
                                                    if (i3 >= length) {
                                                        break;
                                                    }
                                                    if (parameterTypes[i3] != Intent.class) {
                                                        i4++;
                                                        i3++;
                                                    } else if (i4 != -1 && (c20650qH = c22800u2A0C3.A0C) != null) {
                                                        synchronized (c20650qH) {
                                                            AnonymousClass001.A18(c20650qH, C0RG.A0E);
                                                        }
                                                    }
                                                }
                                                return null;
                                            }
                                            if (name.startsWith("finishActivity")) {
                                                Class<?>[] parameterTypes2 = method.getParameterTypes();
                                                int length2 = parameterTypes2.length;
                                                int i5 = 0;
                                                int i6 = 0;
                                                while (true) {
                                                    if (i5 >= length2) {
                                                        break;
                                                    }
                                                    if (parameterTypes2[i5] != Intent.class) {
                                                        i6++;
                                                        i5++;
                                                    } else if (i6 != -1 && (c20650qH = c22800u2A0C3.A0C) != null) {
                                                        synchronized (c20650qH) {
                                                            AnonymousClass001.A18(c20650qH, C0RG.A0F);
                                                        }
                                                    }
                                                }
                                                return null;
                                            }
                                        }
                                        return null;
                                    }
                                });
                                AbstractC057302p.A02("activity");
                                AbstractC057302p.A02("activity_task");
                                C22490tR.A00 = c22490tR;
                            }
                            i = 753670059;
                        } catch (Throwable th10) {
                            try {
                                C18960nH.A0R("lacrima", th10, "Unable to install ActivityManager request detector");
                                InterfaceC22950uI.A00(AbstractC23000uN.A00(), EnumC20980qs.A0E, th10);
                                i = 1882017464;
                            } catch (Throwable th11) {
                                th = th11;
                                i2 = 2122729954;
                                AbstractC11170Te.A00(i2);
                                throw th;
                            }
                        }
                    } else {
                        i = 753670059;
                    }
                    AbstractC11170Te.A00(i);
                    return;
                }
                return;
            case 7:
                C17000jT.A00();
                return;
            case 8:
                AbstractC11170Te.A02("UnwindstackStreamManager.register", 1218832210);
                try {
                    UnwindstackStreamManager.register();
                    BreakpadManager.ensureLoadLibrary();
                    long jNativeGetMinidumpFlags = BreakpadManager.nativeGetMinidumpFlags() | OdexSchemeArtXdex.STATE_DEX2OAT_CLASSPATH_SET;
                    BreakpadManager.ensureLoadLibrary();
                    BreakpadManager.nativeSetMinidumpFlags(jNativeGetMinidumpFlags);
                    i = -2031520395;
                    AbstractC11170Te.A00(i);
                    return;
                } catch (Throwable th12) {
                    th = th12;
                    i2 = 2139534134;
                    AbstractC11170Te.A00(i2);
                    throw th;
                }
            case 9:
                AbstractC11170Te.A02("NativeJvmStreamConfig.jvmStreamEnabled", 41172878);
                try {
                    try {
                        BreakpadManager.setJvmStreamEnabled(true);
                        i = 145825200;
                    } catch (Exception | UnsatisfiedLinkError e) {
                        InterfaceC22950uI.A00(AbstractC23000uN.A02("lacrima", "Error enabling jvm stream", e), EnumC20980qs.A0l, e);
                        i = 251195631;
                    }
                    AbstractC11170Te.A00(i);
                    return;
                } catch (Throwable th13) {
                    th = th13;
                    i2 = 1254664743;
                    AbstractC11170Te.A00(i2);
                    throw th;
                }
            default:
                if (C20800qY.A00 == C20800qY.A03) {
                    C0v3 c0v3A0D2 = AnonymousClass001.A0D(c21070r1);
                    File fileA02 = c0v3A0D2.A05;
                    if (fileA02 == null) {
                        fileA02 = c0v3A0D2.A02();
                    }
                    AbstractC20710qO abstractC20710qOA00 = C21670s2.A00(fileA02);
                    if (abstractC20710qOA00 != null) {
                        C20800qY.A00(abstractC20710qOA00);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
