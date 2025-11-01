package p000X;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class P30 extends R6L implements InterfaceC55822RqI, Handler.Callback {
    public static final int[] A0X = {0, 1, 2, 3, 4};
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public Handler A08;
    public C53456QIc A09;
    public C53627QTx A0A;
    public InterfaceC56158Rwx A0B;
    public Long A0C;
    public List A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public final Context A0H;
    public final ConditionVariable A0I;
    public final RAT A0J;
    public final R66 A0K;
    public final R6J A0L;
    public final AHN A0M;
    public final List A0N;
    public final AtomicInteger A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final InterfaceC55633Rlv A0R;
    public final QEM A0S;
    public final boolean A0T;
    public volatile Handler A0U;
    public volatile QjH A0V;
    public volatile boolean A0W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public P30(Context context, Handler handler, Handler handler2, InterfaceC55633Rlv interfaceC55633Rlv, QYK qyk, InterfaceC56158Rwx interfaceC56158Rwx, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        super(qyk);
        int iA1Z = AbstractC22357AkI.A1Z(context);
        this.A0H = context;
        this.A0Q = z;
        this.A0P = z2;
        this.A0R = interfaceC55633Rlv;
        this.A0B = interfaceC56158Rwx;
        ConditionVariable conditionVariable = z3 ? new ConditionVariable() : null;
        this.A0I = conditionVariable;
        R6J r6j = new R6J();
        r6j.A01 = qyk;
        r6j.A03 = AbstractC50863Ofy.A0U();
        r6j.A00 = 1.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0L = r6j;
        this.A0J = new RAT();
        this.A0M = new AHN();
        this.A0N = AnonymousClass001.A0t();
        if (z4) {
            z5 = Build.VERSION.SDK_INT >= 29;
        }
        this.A0T = z5;
        this.A0O = AbstractC50863Ofy.A18(0);
        this.A0F = iA1Z;
        this.A01 = 1.0f;
        QEM qem = new QEM(this);
        this.A0S = qem;
        ?? r4 = conditionVariable == null ? 0 : 1;
        R66 r66 = new R66();
        r66.A03 = qyk;
        r66.A07 = r4;
        r66.A02 = qem;
        QHG qhg = new QHG(r66);
        r66.A01 = qhg;
        boolean zA1X = AbstractC50864Ofz.A1X(r4);
        C54122Qpj c54122Qpj = new C54122Qpj();
        c54122Qpj.A0F = new C207259sZ[iA1Z];
        c54122Qpj.A06 = new C207259sZ();
        c54122Qpj.A04 = new ConditionVariable();
        c54122Qpj.A08 = new C174768Du(new R3X(c54122Qpj));
        c54122Qpj.A0A = new RunnableC54744RLo(c54122Qpj);
        c54122Qpj.A0B = new RunnableC54745RLp(c54122Qpj);
        c54122Qpj.A0C = new RunnableC54746RLq(c54122Qpj);
        c54122Qpj.A07 = qhg;
        c54122Qpj.A05 = handler2;
        c54122Qpj.A0D = zA1X;
        c54122Qpj.A0E = r4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r66.A00 = c54122Qpj;
        R6A r6a = new R6A();
        r6a.A04 = AbstractC50863Ofy.A0U();
        r6a.A01 = qyk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r66.A06 = r6a;
        R6A r6a2 = new R6A();
        r6a2.A04 = AbstractC50863Ofy.A0U();
        r6a2.A01 = qyk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r66.A05 = r6a2;
        r66.A04 = r4 == 0 ? new R6I(qyk, new C51793P2y(), new C51788P2t()) : null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0K = r66;
        RAT rat = this.A0J;
        RAU rau = new RAU(this);
        QWc qWc = rat.A01;
        qWc.A01[rau.B9m().ordinal()] = rau;
        QWc.A00(qWc);
        if (handler != null) {
            this.A08 = new Handler(handler.getLooper(), this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:207:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InterfaceC55999Ru2 A00(P30 p30, InterfaceC55999Ru2 interfaceC55999Ru2, InterfaceC55993Rtu interfaceC55993Rtu, boolean z) {
        R66 r66;
        C53554QNu c53554QNuBOC;
        R66 r662;
        InterfaceC55999Ru2 interfaceC55999Ru22 = interfaceC55999Ru2;
        boolean z2 = false;
        try {
            ConditionVariable conditionVariable = p30.A0I;
            if (conditionVariable != null && p30.A0F) {
                p30.A01(interfaceC55999Ru22);
                p30.A0F = false;
            }
            InterfaceC55999Ru2 interfaceC55999Ru2A01 = interfaceC55999Ru22;
            if (p30.A0W && (r662 = p30.A0K) != null) {
                C0T6.A01("PreProcessCpuFrames", 1133892587);
                C24750yX.A0G(interfaceC55999Ru22, 0);
                if (r662.A08) {
                    r662.A00.A00 = interfaceC55999Ru22.Ajq();
                    r662.A06.A02(interfaceC55999Ru22);
                    if (!r662.A07 && r662.A09) {
                        R6I r6i = r662.A04;
                        if (r6i == null) {
                            throw AnonymousClass001.A0O();
                        }
                        C54443R6b c54443R6b = r6i.A0A;
                        C24750yX.A0C(c54443R6b);
                        if (c54443R6b.A03 <= interfaceC55999Ru22.getTimestamp()) {
                            interfaceC55999Ru2A01 = c54443R6b;
                        }
                    }
                }
                C0T6.A00(1127416906);
            }
            if (conditionVariable != null) {
                try {
                    R66 r663 = p30.A0K;
                    if (r663 != null && r663.A08) {
                        conditionVariable.block();
                        conditionVariable.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    interfaceC55999Ru22 = interfaceC55999Ru2A01;
                    QjH qjH = p30.A0V;
                    if (qjH != null) {
                        C55178Rbr.A00(qjH, "GlProcessorGraph.processCpuAndGpuFrames() failed.", th);
                    }
                    return interfaceC55999Ru22;
                }
            }
            if (z) {
                interfaceC55999Ru2A01 = p30.A01(interfaceC55999Ru2A01);
            } else if (p30.A0P) {
                R6J r6j = p30.A0L;
                synchronized (r6j) {
                    try {
                        List list = r6j.A03.A00;
                        int iA0F = AbstractC50863Ofy.A0F(list);
                        for (int i = 0; i < iA0F; i++) {
                            R6K r6k = (R6K) list.get(i);
                            if (r6k instanceof InterfaceC55538Rk5) {
                                InterfaceC22245AiP interfaceC22245AiP = r6k.A03;
                                if (interfaceC22245AiP instanceof InterfaceC22340Ak1) {
                                    C24750yX.A0K(interfaceC22245AiP, "null cannot be cast to non-null type com.facebook.videocodec.effects.common.OutputAwareGLRenderer");
                                    if (((InterfaceC22340Ak1) interfaceC22245AiP).BZQ()) {
                                        List listAqH = interfaceC55993Rtu.AqH();
                                        int size = listAqH.size();
                                        int i2 = 0;
                                        do {
                                            int i3 = A0X[i2];
                                            InterfaceC55999Ru2 interfaceC55999Ru2A012 = null;
                                            for (int i4 = 0; i4 < size; i4++) {
                                                InterfaceC56016RuM interfaceC56016RuM = (InterfaceC56016RuM) listAqH.get(i4);
                                                int iB3q = interfaceC56016RuM.B3q();
                                                if (interfaceC56016RuM.BWu(interfaceC55999Ru2A01)) {
                                                    if (i3 == iB3q) {
                                                        if (interfaceC55999Ru2A012 == null) {
                                                            synchronized (r6j) {
                                                                try {
                                                                    List list2 = r6j.A03.A00;
                                                                    int iA0F2 = AbstractC50863Ofy.A0F(list2);
                                                                    for (int i5 = 0; i5 < iA0F2; i5++) {
                                                                        R6K r6k2 = (R6K) list2.get(i5);
                                                                        if (r6k2 instanceof InterfaceC55538Rk5) {
                                                                            C8DS c8ds = r6k2.A07;
                                                                            C8DT c8dt = i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? C8DT.A06 : C8DT.A05 : C8DT.A04 : C8DT.A03 : C8DT.A02;
                                                                            c8ds.A00 = c8dt;
                                                                            c8ds.A01 = AbstractC190678yO.A00(c8dt);
                                                                        }
                                                                    }
                                                                } finally {
                                                                }
                                                            }
                                                            interfaceC55999Ru2A012 = p30.A01(interfaceC55999Ru2A01);
                                                        }
                                                        ((C54448R6h) interfaceC55993Rtu).A07.A01(interfaceC55999Ru2A012, interfaceC56016RuM);
                                                    } else if (i3 == 0) {
                                                        if (iB3q != 5) {
                                                            continue;
                                                        }
                                                    } else if (i3 != 5 || iB3q != 0) {
                                                    }
                                                }
                                            }
                                            i2++;
                                        } while (i2 < 5);
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        interfaceC55999Ru2A01 = p30.A01(interfaceC55999Ru2A01);
                        z2 = true;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else {
                interfaceC55999Ru2A01 = p30.A01(interfaceC55999Ru2A01);
                z2 = true;
            }
            if (p30.A0W && (r66 = p30.A0K) != null) {
                C0T6.A01("PostProcessCpuFrames", 230955417);
                C24750yX.A0G(interfaceC55999Ru22, 0);
                if (r66.A08 && !r66.A07 && (c53554QNuBOC = interfaceC55999Ru22.BOC()) != null && c53554QNuBOC.A00()) {
                    R6I r6i2 = r66.A04;
                    if (r6i2 != null) {
                        r6i2.A02(c53554QNuBOC.A01, c53554QNuBOC.A00, interfaceC55999Ru22.Ajq());
                    }
                    r66.A05.A02(interfaceC55999Ru22);
                    r66.A09 = true;
                }
                C0T6.A00(-451066889);
            }
            if (z2) {
                interfaceC55993Rtu.CvN(interfaceC55999Ru2A01);
            }
            p30.A0O.incrementAndGet();
            RAT rat = p30.A0J;
            C190618yI c190618yI = C190618yI.A00;
            C24750yX.A0D(c190618yI);
            rat.CjN(c190618yI, null);
            return interfaceC55999Ru2A01;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private final InterfaceC55999Ru2 A01(InterfaceC55999Ru2 interfaceC55999Ru2) {
        int i;
        int i2;
        int i3;
        int i4;
        InterfaceC22245AiP interfaceC22245AiP;
        InterfaceC55999Ru2 interfaceC55999Ru22 = interfaceC55999Ru2;
        Handler handler = this.A08;
        if (this.A0W && BRv() && (handler == null || C24750yX.areEqual(Looper.myLooper(), handler.getLooper()) || !this.A0E)) {
            C0T6.A01("ProcessGlRenderer", -904925411);
            int iAjq = interfaceC55999Ru22.Ajq();
            if (iAjq != this.A02 || interfaceC55999Ru22.B3o() != this.A06) {
                this.A02 = iAjq;
                int iB3o = interfaceC55999Ru22.B3o();
                this.A06 = iB3o;
                if ((iAjq + iB3o) % 180 != 0) {
                    i = this.A05;
                    i2 = this.A07;
                } else {
                    i = this.A07;
                    i2 = this.A05;
                }
                RAT rat = this.A0J;
                rat.CjM(new AHT(i, i2, this.A00));
                if (this.A06 % 180 != 0) {
                    i3 = this.A03;
                    i4 = this.A04;
                } else {
                    i3 = this.A04;
                    i4 = this.A03;
                }
                rat.CjM(new AHR(i3, i4));
                rat.CjM(new AHS(this.A06 / 90, -this.A02));
            }
            RAT rat2 = this.A0J;
            C190638yK c190638yK = C190638yK.A00;
            C24750yX.A0D(c190638yK);
            rat2.CjN(c190638yK, null);
            R6J r6j = this.A0L;
            synchronized (r6j) {
                r6j.A04 = true;
                List list = r6j.A03.A00;
                int iA0F = AbstractC50863Ofy.A0F(list);
                for (int i5 = 0; i5 < iA0F; i5++) {
                    Object obj = list.get(i5);
                    R6K r6k = (R6K) obj;
                    long timestamp = interfaceC55999Ru22.getTimestamp() / 1000;
                    InterfaceC22245AiP interfaceC22245AiP2 = r6k.A03;
                    if (interfaceC22245AiP2 != null && interfaceC22245AiP2.isEnabled() && r6k.A05.BWs(timestamp)) {
                        QjH qjH = r6j.A02;
                        if (qjH == null) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("GlRenderChain.init() must be called before doFrame() with enabled ");
                            sbA0k.append(obj);
                            sbA0k.append(' ');
                            throw AbstractC50864Ofz.A0q(sbA0k);
                        }
                        C53554QNu c53554QNuBOC = interfaceC55999Ru22.BOC();
                        if (c53554QNuBOC != null && c53554QNuBOC.A00()) {
                            R6I r6iA00 = R6J.A00(r6j);
                            float f = c53554QNuBOC.A01;
                            float f2 = r6j.A00;
                            r6iA00.A02(AbstractC36435HSq.A0A(f, f2), AbstractC36435HSq.A0A(c53554QNuBOC.A00, f2), interfaceC55999Ru22.Ajq());
                        }
                        try {
                            R6K r6k2 = (R6K) obj;
                            InterfaceC55992Rtt interfaceC55992RttA01 = qjH.A01();
                            C24750yX.A0C(R6J.A00(r6j).A0A);
                            R6I r6iA002 = R6J.A00(r6j);
                            if (interfaceC55992RttA01 != null) {
                                synchronized (r6iA002) {
                                    QPw texture = interfaceC55999Ru22.getTexture();
                                    if (texture != null) {
                                        try {
                                            if (r6iA002.Bi2() == null) {
                                                C53554QNu c53554QNuDIe = r6iA002.DIe(interfaceC55999Ru22, r6iA002.A01);
                                                C53554QNu c53554QNuBOC2 = interfaceC55999Ru22.BOC();
                                                if (c53554QNuBOC2 != null && c53554QNuDIe != null && c53554QNuBOC2.A00() && c53554QNuDIe.A00()) {
                                                    r6k2.A06.A01(texture, c53554QNuBOC2.A03, c53554QNuDIe.A03, null, interfaceC55999Ru22.getTimestamp());
                                                    GLES20.glViewport(0, 0, c53554QNuDIe.A01, c53554QNuDIe.A00);
                                                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
                                                    GLES20.glClear(16640);
                                                    InterfaceC22245AiP interfaceC22245AiP3 = r6k2.A03;
                                                    if (interfaceC22245AiP3 != null) {
                                                        int i6 = r6k2.A01;
                                                        int i7 = c53554QNuDIe.A01;
                                                        if (i6 != i7 || r6k2.A00 != c53554QNuDIe.A00) {
                                                            r6k2.A01 = i7;
                                                            r6k2.A00 = c53554QNuDIe.A00;
                                                            interfaceC22245AiP3.CYY(r6k2.A01, r6k2.A00);
                                                        }
                                                    }
                                                    if (r6k2.A02 != null && (interfaceC22245AiP = r6k2.A03) != null && interfaceC22245AiP.isEnabled()) {
                                                        C8DF c8df = r6k2.A06;
                                                        long j = c8df.A00 / 1000;
                                                        if (!r6k2.A04) {
                                                            r6k2.A08.C24(c8df, j);
                                                        }
                                                        InterfaceC22245AiP interfaceC22245AiP4 = r6k2.A03;
                                                        if (interfaceC22245AiP4 instanceof InterfaceC22340Ak1) {
                                                            C24750yX.A0K(interfaceC22245AiP4, "null cannot be cast to non-null type com.facebook.videocodec.effects.common.OutputAwareGLRenderer");
                                                            ((InterfaceC22340Ak1) interfaceC22245AiP4).CyS(r6k2.A07);
                                                        }
                                                        InterfaceC22245AiP interfaceC22245AiP5 = r6k2.A03;
                                                        C24750yX.A0F(interfaceC22245AiP5);
                                                        if (interfaceC22245AiP5.C24(c8df, j)) {
                                                            r6iA002.swapBuffers();
                                                            interfaceC55992RttA01.makeCurrent();
                                                            AbstractC50863Ofy.A1Q(AnonymousClass001.A0Z(obj, "GL Error after renderFrame(): ", AnonymousClass001.A0k()));
                                                            interfaceC55999Ru22 = R6J.A00(r6j).A0A;
                                                            r6j.A04 = !r6j.A04;
                                                        }
                                                    }
                                                }
                                            }
                                            interfaceC55992RttA01.makeCurrent();
                                        } catch (Throwable th) {
                                            interfaceC55992RttA01.makeCurrent();
                                            throw th;
                                        }
                                    }
                                    AbstractC50863Ofy.A1Q(AnonymousClass001.A0Z(obj, "GL Error after skip renderFrame(): ", AnonymousClass001.A0k()));
                                }
                            } else {
                                AbstractC50863Ofy.A1Q(AnonymousClass001.A0Z(obj, "GL Error after skip renderFrame(): ", AnonymousClass001.A0k()));
                            }
                        } catch (Throwable th2) {
                            C55178Rbr.A00(qjH, "GlRenderChain.doFrame() error!", th2);
                        }
                    }
                }
            }
            C0T6.A00(-920525786);
            if (this.A0T) {
                QjH qjH2 = this.A0V;
                if (qjH2 == null) {
                    throw AnonymousClass001.A0O();
                }
                if (qjH2.A05.A01 >= 3) {
                    C0T6.A01("WaitForGpuCompletion", -60559716);
                    Long l = this.A0C;
                    if (l != null) {
                        GLES30.glClientWaitSync(l.longValue(), 1, 500000000L);
                        GLES30.glDeleteSync(l.longValue());
                        this.A0C = null;
                    }
                    this.A0C = Long.valueOf(GLES30.glFenceSync(37143, 0));
                    GLES20.glFlush();
                    C0T6.A00(-1498932802);
                    return interfaceC55999Ru22;
                }
            }
        }
        return interfaceC55999Ru22;
    }

    public static final void A02(P30 p30, InterfaceC55820RqG interfaceC55820RqG, InterfaceC55821RqH interfaceC55821RqH) {
        if (!interfaceC55820RqG.ANi()) {
            p30.A04(interfaceC55820RqG, interfaceC55821RqH);
            return;
        }
        if (p30.A0E && p30.A08 == null) {
            return;
        }
        Handler handler = p30.A08;
        if (handler == null) {
            throw AnonymousClass001.A0O();
        }
        handler.sendMessage(interfaceC55821RqH != null ? handler.obtainMessage(2, new Object[]{interfaceC55820RqG, interfaceC55821RqH}) : handler.obtainMessage(1, interfaceC55820RqG));
    }

    public static final void A03(P30 p30, List list) {
        InterfaceC55992Rtt interfaceC55992Rtt;
        if (p30.A0V == null) {
            p30.A0D = list;
            return;
        }
        List list2 = p30.A0N;
        ArrayList arrayListA0v = AnonymousClass001.A0v(list2);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        list2.clear();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            InterfaceC22245AiP interfaceC22245AiP = (InterfaceC22245AiP) list.get(i);
            list2.add(interfaceC22245AiP);
            if (!arrayListA0v.remove(interfaceC22245AiP)) {
                arrayListA0t.add(interfaceC22245AiP);
            }
            R6K r6kAIu = p30.A0R.AIu(i);
            InterfaceC22245AiP interfaceC22245AiP2 = r6kAIu.A03;
            if (interfaceC22245AiP2 != interfaceC22245AiP) {
                if (interfaceC22245AiP2 != null) {
                    interfaceC22245AiP2.CYe();
                }
                r6kAIu.A03 = interfaceC22245AiP;
                r6kAIu.A04 = interfaceC22245AiP instanceof InterfaceC22338Ajz;
                if (interfaceC22245AiP != null && (interfaceC55992Rtt = r6kAIu.A02) != null) {
                    interfaceC22245AiP.CYc(interfaceC55992Rtt.B7k());
                }
            }
            arrayListA0t2.add(r6kAIu);
        }
        int size2 = arrayListA0v.size();
        for (int i2 = 0; i2 < size2; i2++) {
            InterfaceC22245AiP interfaceC22245AiP3 = (InterfaceC22245AiP) arrayListA0v.get(i2);
            if (interfaceC22245AiP3 instanceof InterfaceC55821RqH) {
                ((InterfaceC55821RqH) interfaceC22245AiP3).D42(null);
            }
            if (interfaceC22245AiP3 instanceof C8DJ) {
                ((C8DJ) interfaceC22245AiP3).D10(null);
            }
        }
        RAT rat = p30.A0J;
        InterfaceC56158Rwx interfaceC56158Rwx = p30.A0B;
        int size3 = arrayListA0t.size();
        for (int i3 = 0; i3 < size3; i3++) {
            InterfaceC22245AiP interfaceC22245AiP4 = (InterfaceC22245AiP) arrayListA0t.get(i3);
            if (interfaceC22245AiP4 instanceof InterfaceC55821RqH) {
                ((InterfaceC55821RqH) interfaceC22245AiP4).D42(rat);
            }
            if (interfaceC22245AiP4 instanceof C8DJ) {
                ((C8DJ) interfaceC22245AiP4).D10(interfaceC56158Rwx);
            }
        }
        R6J r6j = p30.A0L;
        synchronized (r6j) {
            QjH qjH = r6j.A02;
            if (qjH == null) {
                throw AnonymousClass001.A0P("GlRenderChain.init() must be called before setGlRenderers()");
            }
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            ArrayList arrayListA0v2 = AnonymousClass001.A0v(arrayListA0t2);
            C8F9 c8f9 = r6j.A03;
            List list3 = c8f9.A00;
            int iA0F = AbstractC50863Ofy.A0F(list3);
            for (int i4 = 0; i4 < iA0F; i4++) {
                R6K r6k = (R6K) list3.get(i4);
                if (arrayListA0v2.remove(r6k)) {
                    arrayListA0t2.set(arrayListA0t2.indexOf(r6k), r6k);
                } else {
                    arrayListA0t3.add(r6k);
                }
            }
            int size4 = arrayListA0t3.size();
            for (int i5 = 0; i5 < size4; i5++) {
                R6K r6k2 = (R6K) arrayListA0t3.get(i5);
                if (r6k2 instanceof InterfaceC55910RsC) {
                    qjH.A04(r6k2);
                }
            }
            int size5 = arrayListA0v2.size();
            for (int i6 = 0; i6 < size5; i6++) {
                R6K r6k3 = (R6K) arrayListA0v2.get(i6);
                if (r6k3 instanceof InterfaceC55910RsC) {
                    qjH.A03(r6k3);
                }
            }
            c8f9.A00();
            synchronized (c8f9) {
                try {
                    if (!arrayListA0t2.isEmpty()) {
                        int size6 = arrayListA0t2.size();
                        ArrayList arrayListA1C = AbstractC50864Ofz.A1C(c8f9.A00, size6);
                        arrayListA1C.addAll(c8f9.A00);
                        boolean z = false;
                        for (int i7 = 0; i7 < size6; i7++) {
                            Object obj = arrayListA0t2.get(i7);
                            if (!c8f9.A00.contains(obj)) {
                                arrayListA1C.add(obj);
                                z = true;
                            }
                        }
                        if (z) {
                            c8f9.A00 = Collections.unmodifiableList(arrayListA1C);
                        }
                    }
                } catch (Throwable th) {
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x009b A[PHI: r1
      0x009b: PHI (r1v9 X.Qpj) = (r1v8 X.Qpj), (r1v11 X.Qpj) binds: [B:81:0x008e, B:86:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A04(InterfaceC55820RqG interfaceC55820RqG, InterfaceC55821RqH interfaceC55821RqH) {
        C53456QIc c53456QIc;
        C54122Qpj c54122Qpj;
        C8F8 c8f8BLR = interfaceC55820RqG.BLR();
        AbstractC201859i0 abstractC201859i0 = AbstractC201859i0.$redex_init_class;
        int iOrdinal = c8f8BLR.ordinal();
        if (iOrdinal == 34) {
            A03(this, ((RAN) interfaceC55820RqG).A00);
        } else if (iOrdinal == 40) {
            boolean z = ((RAM) interfaceC55820RqG).A00;
            this.A0G = z;
            RAT rat = this.A0J;
            AHG ahg = new AHG();
            ahg.A00 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            rat.CjM(ahg);
            R66 r66 = this.A0K;
            if (r66 != null) {
                boolean z2 = this.A0G;
                c54122Qpj = r66.A00;
                c54122Qpj.A0H = z2;
                if (!z2) {
                }
            }
        } else if (iOrdinal != 39) {
            if (interfaceC55820RqG.BLR() == C8F8.A0W) {
                this.A0O.set(0);
            }
            this.A0J.CjN(interfaceC55820RqG, interfaceC55821RqH);
        } else {
            R66 r662 = this.A0K;
            if (r662 != null) {
                c54122Qpj = r662.A00;
                if (c54122Qpj.A0H) {
                    C53777Qau c53777Qau = c54122Qpj.A09;
                    if (c53777Qau != null) {
                        c53777Qau.A0D = true;
                    }
                }
            }
        }
        if (interfaceC55820RqG.BLR() != C8F8.A0W || (c53456QIc = this.A09) == null) {
            return;
        }
        List<InterfaceC22245AiP> list = this.A0N;
        ArrayList arrayListA19 = AbstractC44812L6r.A19(list);
        for (InterfaceC22245AiP interfaceC22245AiP : list) {
            if ((interfaceC22245AiP instanceof C8DJ) && !(interfaceC22245AiP instanceof C8D8) && interfaceC22245AiP.isEnabled()) {
                C8DK c8dk = new C8DK();
                c8dk.A00 = ((C8DJ) interfaceC22245AiP).AxG();
                interfaceC22245AiP.isEnabled();
                arrayListA19.add(c8dk);
            }
        }
        Handler handlerAqv = c53456QIc.A02.Aqv("Lite-Controller-Thread");
        C24750yX.A0C(handlerAqv);
        handlerAqv.post(new ARL(c53456QIc.A01, arrayListA19));
    }

    public static final boolean A05(P30 p30) {
        if (!p30.A0E || p30.A0U == null) {
            return false;
        }
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = p30.A0U;
        return !C24750yX.areEqual(looperMyLooper, handler != null ? handler.getLooper() : null);
    }

    public final void A06(float f) {
        if (f == 0.0f) {
            super.A01.A00(PhV.A0S);
        }
        this.A01 = f;
        R6J r6j = this.A0L;
        if (f == 0.0f) {
            r6j.A01.A00(PhV.A0T);
        }
        r6j.A00 = f;
    }

    public final void A07(List list) {
        if (this.A08 == null) {
            this.A0D = list;
            return;
        }
        this.A0D = null;
        RAN ran = new RAN();
        ran.A00 = AnonymousClass001.A0v(list);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02(this, ran, null);
    }

    @Override // p000X.R6L, p000X.InterfaceC55910RsC
    public void BTP(QjH qjH) {
        C24750yX.A0G(qjH, 0);
        if (A05(this)) {
            return;
        }
        if (this.A0E && this.A0U == null) {
            return;
        }
        AbstractC53794QbQ.A01("GlProcessorGraph.init");
        this.A0V = qjH;
        qjH.A03(this.A0L);
        R66 r66 = this.A0K;
        if (r66 != null) {
            qjH.A03(r66);
        }
        Handler handler = this.A08;
        if (handler == null || !C24750yX.areEqual(handler.getLooper(), qjH.A00.getLooper())) {
            this.A08 = new Handler(qjH.A00.getLooper(), this);
        }
        List list = this.A0D;
        if (list != null) {
            RAN ran = new RAN();
            ran.A00 = AnonymousClass001.A0v(list);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A02(this, ran, null);
            this.A0D = null;
        }
        AbstractC53794QbQ.A00();
    }

    @Override // p000X.InterfaceC55822RqI
    public void CjM(InterfaceC55820RqG interfaceC55820RqG) {
        C24750yX.A0G(interfaceC55820RqG, 0);
        A02(this, interfaceC55820RqG, null);
    }

    @Override // p000X.InterfaceC55822RqI
    public void CjN(InterfaceC55820RqG interfaceC55820RqG, InterfaceC55821RqH interfaceC55821RqH) {
        C24750yX.A0G(interfaceC55820RqG, 0);
        A02(this, interfaceC55820RqG, interfaceC55821RqH);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        InterfaceC55820RqG interfaceC55820RqG;
        InterfaceC55821RqH interfaceC55821RqH;
        C24750yX.A0G(message, 0);
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                Object obj = message.obj;
                if (obj == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Object[] objArr = (Object[]) obj;
                Object obj2 = objArr[0];
                C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.videocodec.effects.renderers.common.RendererEvent");
                interfaceC55820RqG = (InterfaceC55820RqG) obj2;
                Object obj3 = objArr[1];
                C24750yX.A0K(obj3, "null cannot be cast to non-null type com.facebook.videocodec.effects.renderers.common.RendererEventListener");
                interfaceC55821RqH = (InterfaceC55821RqH) obj3;
            }
            return true;
        }
        Object obj4 = message.obj;
        if (obj4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        interfaceC55820RqG = (InterfaceC55820RqG) obj4;
        interfaceC55821RqH = null;
        A04(interfaceC55820RqG, interfaceC55821RqH);
        return true;
    }
}
