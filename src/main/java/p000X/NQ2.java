package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.litho.sections.p019fb.fragment.LoggingConfiguration;
import com.google.common.base.Platform;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes9.dex */
public final class NQ2 {
    public static final Handler A0K = AnonymousClass001.A09();
    public long A00;
    public C49N A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public LoggingConfiguration A08;
    public C48708NLv A09;
    public AbstractC120455m1 A0A;
    public C45183LWd A0B;
    public boolean A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public InterfaceC140006gt A0H;
    public InterfaceC164137le A0I;
    public C144726pI A0J;

    private String A00(String str) {
        StringBuilder sbA0o = AnonymousClass001.A0o(str);
        sbA0o.append("\n");
        sbA0o.append("SurfaceHelper Internal");
        sbA0o.append("\n");
        sbA0o.append("onCreateCount: ");
        sbA0o.append(this.A0D);
        sbA0o.append("\n");
        sbA0o.append("onCreateViewCount: ");
        sbA0o.append(this.A0E);
        sbA0o.append("\n");
        sbA0o.append("onDestroyViewCount: ");
        sbA0o.append(this.A0G);
        sbA0o.append("\n");
        sbA0o.append("onDestroyCount: ");
        sbA0o.append(this.A0F);
        return AnonymousClass001.A0e("\n", sbA0o);
    }

    private void A01(Context context) {
        InterfaceC164137le interfaceC164137leA00;
        C23205Ayx c23205Ayx;
        LoggingConfiguration loggingConfiguration = this.A08;
        if (loggingConfiguration != null) {
            if (this.A0J != null) {
                AbstractC44812L6r.A1F(context);
                C4A5 c4a5A03 = C1CO.A03();
                c23205Ayx = (C23205Ayx) C28231Dh.A01(context, 83184);
                C144726pI c144726pI = this.A0J;
                Set set = c23205Ayx.A00;
                if ((set != null && !set.isEmpty() && c23205Ayx.A00.contains(c144726pI)) || !C18N.A1X(c4a5A03, 72342955961165147L)) {
                    return;
                }
            } else {
                if (Platform.stringIsNullOrEmpty(loggingConfiguration.A03)) {
                    return;
                }
                int i = loggingConfiguration.A02;
                Object obj = this.A02.get();
                if (i == -1) {
                    Context context2 = this.A09.A02().A0C;
                    LoggingConfiguration loggingConfiguration2 = this.A08;
                    interfaceC164137leA00 = ((C145596qx) obj).A00(context2, loggingConfiguration2.A03, 15990790, loggingConfiguration2.A07);
                } else {
                    Context context3 = this.A09.A02().A0C;
                    LoggingConfiguration loggingConfiguration3 = this.A08;
                    interfaceC164137leA00 = ((C145596qx) obj).A00(context3, loggingConfiguration3.A03, loggingConfiguration3.A02, loggingConfiguration3.A07);
                }
                this.A0I = interfaceC164137leA00;
                this.A0J = new C144726pI(interfaceC164137leA00, true);
                c23205Ayx = (C23205Ayx) C28231Dh.A01(context, 83184);
            }
            C144726pI c144726pI2 = this.A0J;
            Set setA0x = c23205Ayx.A00;
            if (setA0x == null) {
                setA0x = AnonymousClass001.A0x();
                c23205Ayx.A00 = setA0x;
            }
            setA0x.add(c144726pI2);
        }
    }

    public static void A02(Context context) {
        Set set = ((C23205Ayx) C28231Dh.A01(context, 83184)).A00;
        if (set != null) {
            set.clear();
        }
    }

    public static void A03(Context context, LoggingConfiguration loggingConfiguration, AbstractC120455m1 abstractC120455m1, NQ2 nq2) {
        nq2.A0D++;
        nq2.A08 = loggingConfiguration;
        nq2.A01(context);
        ((C96114ek) nq2.A03.get()).A04(abstractC120455m1);
        nq2.A0A = abstractC120455m1;
    }

    public static void A04(Context context, NQ2 nq2) {
        if (nq2.A04.get() == C02P.A0D) {
            C23205Ayx c23205Ayx = (C23205Ayx) C28231Dh.A01(context, 83184);
            Object obj = nq2.A07.get();
            Set setA0x = c23205Ayx.A00;
            if (setA0x == null) {
                setA0x = AnonymousClass001.A0x();
                c23205Ayx.A00 = setA0x;
            }
            setA0x.add(obj);
        }
        if (nq2.A08 != null) {
            nq2.A01(context);
        }
    }

    public static void A05(InterfaceC140006gt interfaceC140006gt, NQ2 nq2) {
        nq2.A0H = interfaceC140006gt;
        if (nq2.A0C || interfaceC140006gt == null) {
            return;
        }
        long j = nq2.A00;
        if (j != -1) {
            interfaceC140006gt.Bim("surface_delegate_creation", j);
        }
        nq2.A0C = true;
    }

    public static void A06(NQ2 nq2) {
        nq2.A0F++;
        try {
            C48708NLv c48708NLv = nq2.A09;
            AtomicReference atomicReference = c48708NLv.A08;
            O0T o0t = (O0T) atomicReference.get();
            if (o0t == null) {
                throw AnonymousClass001.A0P("mSurfaceManager is null in onDestroy(); did you call onDestroy() twice, or without calling onCreate()?");
            }
            o0t.A04();
            atomicReference.set(null);
            c48708NLv.A07.C01(c48708NLv.A04);
        } catch (IllegalStateException e) {
            throw AnonymousClass001.A0L(nq2.A00(e.getMessage()));
        }
    }

    public static void A07(NQ2 nq2) {
        ComponentTree componentTree;
        nq2.A0G++;
        C48708NLv c48708NLv = nq2.A09;
        LithoView lithoView = c48708NLv.A03;
        if (lithoView != null && (componentTree = lithoView.A00) != null && componentTree.A08 != null) {
            A08(nq2, C0RG.A0C);
        }
        try {
            O0T o0t = (O0T) c48708NLv.A08.get();
            if (o0t == null) {
                throw AnonymousClass001.A0P("mSurfaceManager is null in onDestroyView(); did you call onDestroy() without calling onCreate()?");
            }
            o0t.A05();
            LithoView lithoView2 = c48708NLv.A03;
            if (lithoView2 != null) {
                lithoView2.A0y();
            }
            c48708NLv.A03 = null;
        } catch (IllegalStateException e) {
            throw AnonymousClass001.A0L(nq2.A00(e.getMessage()));
        }
    }

    public static void A08(NQ2 nq2, Integer num) {
        ComponentTree componentTree;
        LithoView lithoView = nq2.A09.A03;
        InterfaceC78153k7 interfaceC78153k7 = null;
        if (lithoView != null && (componentTree = lithoView.A00) != null) {
            interfaceC78153k7 = componentTree.A08;
        }
        if (AbstractC42311tU.A01()) {
            interfaceC78153k7.Bki(num);
        } else {
            A0K.post(new OED(interfaceC78153k7, nq2, num));
        }
    }

    public static void A09(NQ2 nq2, String str) {
        if (nq2.A0H != null) {
            C139996gs c139996gs = (C139996gs) nq2.A05.get();
            InterfaceC140006gt interfaceC140006gt = nq2.A0H;
            interfaceC140006gt.Bdj(str);
            synchronized (c139996gs) {
                int markerId = interfaceC140006gt.getMarkerId();
                AnonymousClass033 anonymousClass033 = c139996gs.A00;
                long j = markerId;
                if (((InterfaceC140006gt) anonymousClass033.A06(j)) == interfaceC140006gt) {
                    anonymousClass033.A0B(j);
                }
            }
        }
        nq2.A05.get();
        AbstractC120455m1 abstractC120455m1 = nq2.A0A;
        if (abstractC120455m1 != null) {
            abstractC120455m1.A02(AbstractC93724aA.A00(635));
        }
    }

    public LithoView A0A(Context context) {
        this.A0E++;
        try {
            C48708NLv c48708NLv = this.A09;
            O0T o0t = (O0T) c48708NLv.A08.get();
            if (o0t == null) {
                throw AnonymousClass001.A0P("mSurfaceManager is null in onCreateView(); did you forget to call onCreate()?");
            }
            o0t.A04.AQK(o0t.A0R, "SurfaceManager_postOnCreateView");
            if (!o0t.A0U && !o0t.A0T) {
                o0t.A0T = true;
                boolean z = o0t.A0X;
                Object obj = o0t.A0I.get();
                if ((obj == null || ((obj instanceof C112265Nr) && !((C112265Nr) obj).A02(z))) && o0t.A0G.get() == null && AbstractC44812L6r.A1Y(o0t.A0D)) {
                    o0t.A08.Chr(o0t.A0B, "SurfaceManager_createInitialComponent");
                }
                o0t.A05.A00();
            } else if (!o0t.A0T) {
                o0t.A0T = true;
                o0t.A0U = false;
                o0t.A08.Chr(o0t.A0A, "SurfaceManager_postOnCreateView");
            }
            return C48708NLv.A00(context, c48708NLv);
        } catch (IllegalStateException e) {
            throw AnonymousClass001.A0L(A00(e.getMessage()));
        }
    }

    public void A0B() {
        ComponentTree componentTree;
        C48708NLv c48708NLv = this.A09;
        O0T o0t = (O0T) c48708NLv.A08.get();
        if (o0t != null) {
            O0T o0t2 = (O0T) c48708NLv.A08.get();
            if (o0t2 != null) {
                int i = o0t2.A0P;
                int i2 = o0t2.A0O;
                if (c48708NLv.A01 != i || c48708NLv.A00 != i2) {
                    c48708NLv.A01 = i;
                    c48708NLv.A00 = i2;
                    AbstractC120455m1 abstractC120455m1 = c48708NLv.A04;
                    C48612NCg c48612NCg = C48612NCg.A01;
                    String strA0Y = AnonymousClass001.A0Y(abstractC120455m1);
                    C47853MpO c47853MpO = c48612NCg.A00;
                    Map mapA0w = c47853MpO.A00;
                    if (mapA0w == null) {
                        mapA0w = AnonymousClass001.A0w();
                        c47853MpO.A00 = mapA0w;
                    }
                    mapA0w.put(strA0Y, new C82663sU(Integer.valueOf(i), Integer.valueOf(i2)));
                }
            }
            o0t.A08.Chr(new O92(o0t), "SurfaceManager_stop");
        }
        LithoView lithoView = c48708NLv.A03;
        if (lithoView == null || (componentTree = lithoView.A00) == null || componentTree.A08 == null) {
            return;
        }
        A08(this, C0RG.A01);
    }

    public void A0C() {
        C48708NLv c48708NLv = this.A09;
        if (c48708NLv.A08.get() == null || c48708NLv.A03 == null) {
            return;
        }
        O0T o0t = this.A09.A02().A02;
        if (o0t == null) {
            throw AnonymousClass001.A0P(AbstractC93724aA.A00(858));
        }
        o0t.A0S.ATL(1);
    }

    public void A0D() {
        ComponentTree componentTree;
        C48708NLv c48708NLv = this.A09;
        O0T o0t = (O0T) c48708NLv.A08.get();
        if (o0t != null) {
            o0t.A08.Chr(new O91(o0t), "SurfaceManager_start");
        }
        LithoView lithoView = c48708NLv.A03;
        if (lithoView == null || (componentTree = lithoView.A00) == null || componentTree.A08 == null) {
            return;
        }
        A08(this, C0RG.A00);
    }

    public void A0E(C62082rd c62082rd, LoggingConfiguration loggingConfiguration, AbstractC120455m1 abstractC120455m1) {
        this.A09.A03(c62082rd.A1Q(), c62082rd.mArguments, abstractC120455m1, abstractC120455m1.A00);
        A05(((C139996gs) this.A05.get()).A02(abstractC120455m1), this);
        c62082rd.A1T(this.A0B);
        A03(c62082rd.requireContext(), loggingConfiguration, abstractC120455m1, this);
    }
}
