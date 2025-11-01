package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.user.model.User;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1r9 */
/* loaded from: classes2.dex */
public final class C41201r9 {
    public final C273418w A03 = C273518x.A00(131091);
    public final C273418w A02 = C273518x.A00(131502);
    public final C273418w A00 = C273518x.A00(65663);
    public final C273418w A01 = C273518x.A00(66011);

    private final TriState A00(ThreadKey threadKey) {
        if (ThreadKey.A0q(threadKey)) {
            User userA02 = ((C1072752b) AbstractC29061Hl.A06(((C19p) this.A01.A00.get()).A02(), 49244)).A02(threadKey);
            if (userA02 == null) {
                return TriState.UNSET;
            }
            if (userA02.A0E()) {
                return TriState.YES;
            }
        }
        return TriState.NO;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0025, code lost:
    
        if (r0 == null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final TriState A01(ThreadKey threadKey, Runnable runnable) {
        User userA02 = ((C1072752b) AbstractC29061Hl.A06(((C19p) this.A01.A00.get()).A02(), 49244)).A02(threadKey);
        if (runnable != null) {
            if (userA02 == null) {
                runnable.run();
                return TriState.UNSET;
            }
            return userA02.A0D() ? TriState.YES : TriState.NO;
        }
    }

    public static final InterfaceC90164Io A02(C41201r9 c41201r9) {
        return (InterfaceC90164Io) c41201r9.A03.A00.get();
    }

    public static final C28061Ce A03(ThreadKey threadKey, C41201r9 c41201r9) {
        if (threadKey.A1W()) {
            return C3G7.A0B;
        }
        if (threadKey.A1P()) {
            return C3G7.A07;
        }
        if (threadKey.A06 == C2M9.A0S) {
            return C3G7.A0C;
        }
        if (threadKey.A1J()) {
            return C3G7.A00;
        }
        if (threadKey.A1V()) {
            return C3G7.A0A;
        }
        if (threadKey.A1U()) {
            return C3G7.A09;
        }
        if (threadKey.A1M()) {
            return C3G7.A05;
        }
        if (threadKey.A17()) {
            return C3G7.A04;
        }
        if (threadKey.A1I()) {
            return null;
        }
        if (threadKey.A1F()) {
            C272118f.A01(68133);
            if (C51682Qq.A01(C18O.A0g(threadKey))) {
                return C3G7.A03;
            }
        }
        TriState triStateA01 = c41201r9.A01(threadKey, null);
        TriState triState = TriState.YES;
        if (triStateA01 == triState) {
            return C3G7.A02;
        }
        if (C18P.A1O()) {
            return C3G7.A01;
        }
        if (c41201r9.A00(threadKey) == triState) {
            return C3G7.A06;
        }
        if (ThreadKey.A0q(threadKey)) {
            return C3G7.A08;
        }
        return null;
    }

    public static final boolean A04() {
        return ((Boolean) C272118f.A01(131145)).booleanValue() || TriState.YES == AbstractC272018e.A05(66263);
    }

    @NeverInline
    public static final boolean A05(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        return threadKey.A1W() || ThreadKey.A0q(threadKey) || threadKey.A06 == C2M9.A0Q || threadKey.A1M() || threadKey.A16();
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A06(ThreadKey threadKey, final C41201r9 c41201r9, C1DO c1do) {
        InterfaceC90164Io interfaceC90164IoA02;
        long j;
        TriState triState;
        C28061Ce c28061CeA03;
        if (threadKey.A1S()) {
            TriState triStateAcA = (!A04() || (c28061CeA03 = A03(threadKey, c41201r9)) == null) ? TriState.UNSET : C273418w.A0B(c41201r9.A00).AcA(c28061CeA03);
            if (triStateAcA != TriState.UNSET) {
                return triStateAcA.asBoolean();
            }
            if (((MobileConfigUnsafeContext) A02(c41201r9)).AcD(c1do, 36319897017401103L)) {
                return true;
            }
            if (threadKey.A1W()) {
                interfaceC90164IoA02 = A02(c41201r9);
                j = 36319897017597713L;
            } else if (threadKey.A1P()) {
                interfaceC90164IoA02 = A02(c41201r9);
                j = 36319897018187542L;
            } else if (threadKey.A1V()) {
                interfaceC90164IoA02 = A02(c41201r9);
                j = 36319897018449688L;
            } else if (threadKey.A1U()) {
                interfaceC90164IoA02 = A02(c41201r9);
                j = 36319897018580761L;
            } else {
                C2M9 c2m9 = threadKey.A06;
                if (c2m9 == C2M9.A0S) {
                    interfaceC90164IoA02 = A02(c41201r9);
                    j = 36319897019629348L;
                } else if (threadKey.A1J()) {
                    interfaceC90164IoA02 = A02(c41201r9);
                    j = 36319897019760421L;
                } else if (threadKey.A1L()) {
                    interfaceC90164IoA02 = A02(c41201r9);
                    j = 36319897017728786L;
                } else if (threadKey.A17()) {
                    interfaceC90164IoA02 = A02(c41201r9);
                    j = 36319897017794323L;
                } else if (!threadKey.A1I()) {
                    if (threadKey.A1F()) {
                        C272118f.A01(68133);
                        if (C51682Qq.A01(String.valueOf(threadKey.A0w()))) {
                            interfaceC90164IoA02 = A02(c41201r9);
                            j = 36319897020940080L;
                        } else if (((Boolean) AbstractC272018e.A05(98344)).booleanValue()) {
                            interfaceC90164IoA02 = A02(c41201r9);
                            j = 36319897020546861L;
                        } else {
                            if (c2m9 == C2M9.A0Q) {
                                return true;
                            }
                            TriState triStateA00 = c41201r9.A00(threadKey);
                            TriState triState2 = TriState.YES;
                            if (triStateA00 == triState2) {
                                interfaceC90164IoA02 = A02(c41201r9);
                                j = 36319897020677934L;
                            } else {
                                TriState triStateA01 = c41201r9.A01(threadKey, new Runnable() { // from class: X.2vx
                                    public static final String __redex_internal_original_name = "PlatypusGating$isEnabledForThreadWithMcOptions$isP2BThread$1";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C0M4 c0m4 = ((C47764Mno) C273418w.A0D(this.A00.A02)).A00.A00;
                                        ((LightweightQuickPerformanceLogger) c0m4.get()).markerStart(66586557);
                                        ((LightweightQuickPerformanceLogger) c0m4.get()).markerEnd(66586557, (short) 2);
                                    }
                                });
                                if (triStateA01 == triState2) {
                                    interfaceC90164IoA02 = A02(c41201r9);
                                    j = 36319897018122005L;
                                } else if (ThreadKey.A0q(threadKey) && triStateA00 == (triState = TriState.NO) && triStateA01 == triState) {
                                    interfaceC90164IoA02 = A02(c41201r9);
                                    j = 36319897017859860L;
                                } else {
                                    interfaceC90164IoA02 = A02(c41201r9);
                                    j = 36319897020809007L;
                                }
                            }
                        }
                    }
                }
            }
            return ((MobileConfigUnsafeContext) interfaceC90164IoA02).AcD(c1do, j);
        }
        return false;
    }

    public final boolean A07(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C1DO c1do = C1DO.A09;
        C24750yX.A0D(c1do);
        return A06(threadKey, this, c1do);
    }
}
