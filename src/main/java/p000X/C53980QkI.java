package p000X;

import android.content.Context;
import com.facebook.common.callercontext.CallerContext;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.QkI, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53980QkI {
    public Context A00;
    public Q8B A01;
    public InterfaceC55716RnH A02;
    public InterfaceC56077RvR A03;
    public InterfaceC55726RnR A04;
    public InterfaceC55877RrW A05;

    public C53980QkI(Context context, Q8B q8b, InterfaceC55716RnH interfaceC55716RnH, InterfaceC56077RvR interfaceC56077RvR, InterfaceC55726RnR interfaceC55726RnR, InterfaceC55877RrW interfaceC55877RrW) {
        AbstractC93764aE.A0k(2, interfaceC55726RnR, interfaceC56077RvR, interfaceC55877RrW);
        this.A00 = context;
        this.A04 = interfaceC55726RnR;
        this.A03 = interfaceC56077RvR;
        this.A05 = interfaceC55877RrW;
        this.A02 = interfaceC55716RnH;
        this.A01 = q8b;
    }

    public static final C54587RBw A00(QZ6 qz6, InterfaceC55826RqM interfaceC55826RqM, C53980QkI c53980QkI, ExecutorService executorService) {
        Context context = c53980QkI.A00;
        if (c53980QkI.A01 == null) {
            throw AnonymousClass001.A0O();
        }
        C53581QPn c53581QPn = new C53581QPn();
        C54587RBw c54587RBw = new C54587RBw();
        c54587RBw.A04 = context;
        c54587RBw.A07 = c53581QPn;
        c54587RBw.A0C = executorService;
        c54587RBw.A09 = qz6;
        c54587RBw.A0A = interfaceC55826RqM;
        c54587RBw.A01 = -1;
        c54587RBw.A02 = -1;
        c54587RBw.A03 = QVD.A00;
        c54587RBw.A0B = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54587RBw;
    }

    public static final C54586RBv A01(QZ6 qz6, InterfaceC55826RqM interfaceC55826RqM, C53980QkI c53980QkI) {
        InterfaceC55716RnH interfaceC55716RnH = c53980QkI.A02;
        if (interfaceC55716RnH == null) {
            throw AnonymousClass001.A0P("ImageLoaderFactory is null");
        }
        Context context = c53980QkI.A00;
        InterfaceC55819RqF interfaceC55819RqFAJ1 = interfaceC55716RnH.AJ1();
        C54586RBv c54586RBv = new C54586RBv();
        c54586RBv.A03 = context;
        c54586RBv.A06 = interfaceC55819RqFAJ1;
        c54586RBv.A08 = qz6;
        c54586RBv.A09 = interfaceC55826RqM;
        c54586RBv.A04 = CallerContext.A0B("PhotoDemuxDecodeWrapper");
        c54586RBv.A00 = -1;
        c54586RBv.A01 = QVD.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54586RBv;
    }

    public static final C54590RBz A02(C53926Qj3 c53926Qj3, QZ6 qz6, InterfaceC55826RqM interfaceC55826RqM, C53980QkI c53980QkI, ExecutorService executorService, long j, boolean z, boolean z2) {
        Context context = c53980QkI.A00;
        InterfaceC55726RnR interfaceC55726RnR = c53980QkI.A04;
        InterfaceC56077RvR interfaceC56077RvR = c53980QkI.A03;
        InterfaceC55877RrW interfaceC55877RrW = c53980QkI.A05;
        C54590RBz c54590RBz = new C54590RBz();
        c54590RBz.A06 = context;
        c54590RBz.A0G = executorService;
        c54590RBz.A0C = qz6;
        c54590RBz.A0A = interfaceC55726RnR;
        c54590RBz.A08 = interfaceC56077RvR;
        c54590RBz.A0B = interfaceC55877RrW;
        c54590RBz.A09 = c53926Qj3;
        c54590RBz.A0E = interfaceC55826RqM;
        c54590RBz.A0K = z;
        c54590RBz.A0L = z2;
        c54590RBz.A00 = (int) TimeUnit.MILLISECONDS.toMicros(z ? 10L : 250L);
        c54590RBz.A0P = -1L;
        QSX qsx = qz6.A0E;
        c54590RBz.A0H = qsx.A1Y();
        c54590RBz.A0I = qsx.A1Z();
        c54590RBz.A0J = qsx.A1d();
        c54590RBz.A03 = qsx.A1O();
        boolean zA1e = qsx.A1e();
        C55245RdH c55245RdH = new C55245RdH();
        c55245RdH.isEnabled = zA1e;
        c54590RBz.A0F = c55245RdH;
        c54590RBz.A0V = true;
        c54590RBz.A0O = -1L;
        c54590RBz.A04 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54590RBz;
    }

    public final InterfaceC56028RuZ A03(C53926Qj3 c53926Qj3, C52891PvD c52891PvD, QZ6 qz6, InterfaceC55826RqM interfaceC55826RqM, ExecutorService executorService, long j, boolean z, boolean z2) {
        C24750yX.A0G(c52891PvD, 0);
        boolean zA2I = qz6.A0E.A2I();
        if (c52891PvD.A02()) {
            throw AnonymousClass001.A0O();
        }
        if (c52891PvD.A03(zA2I)) {
            if (this.A01 != null) {
                return A00(qz6, interfaceC55826RqM, this, executorService);
            }
            throw AnonymousClass001.A0P("AnimatedImageLoaderFactory is null");
        }
        if (c52891PvD.A04(zA2I)) {
            return A01(qz6, interfaceC55826RqM, this);
        }
        PeT peT = c52891PvD.A04.A00;
        if (peT != PeT.A02 && peT != PeT.A04) {
            return A02(c53926Qj3, qz6, interfaceC55826RqM, this, executorService, j, z, z2);
        }
        Context context = this.A00;
        C54585RBu c54585RBu = new C54585RBu();
        c54585RBu.A01 = context;
        c54585RBu.A02 = qz6;
        c54585RBu.A03 = interfaceC55826RqM;
        c54585RBu.A00 = -1L;
        return c54585RBu;
    }
}
