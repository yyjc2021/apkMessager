package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function3;

/* loaded from: classes8.dex */
public final class K59 implements AnonymousClass495 {
    public long A00;
    public J73 A01;
    public C37127Hiy A02;
    public Executor A03;
    public Function3 A04;

    @Override // p000X.AnonymousClass495
    public void BtJ(C4AG c4ag) {
    }

    @Override // p000X.AnonymousClass495
    public void C4U(C4AG c4ag) throws Resources.NotFoundException, IOException {
        C1075753k c1075753k;
        C37952I1w c37952I1w;
        C41970Jsh c41970Jsh;
        C24750yX.A0G(c4ag, 0);
        long j = this.A00;
        C37127Hiy c37127Hiy = this.A02;
        if (j != c37127Hiy.A00 || (c1075753k = c37127Hiy.A02) == null) {
            return;
        }
        C41970Jsh c41970Jsh2 = c37127Hiy.A0L;
        Resources resources = c1075753k.A00;
        C53F c53f = c1075753k.A03;
        C24750yX.A0G(c41970Jsh2, 0);
        AbstractC40272J7r abstractC40272J7rA01 = AbstractC41814Jo7.A01(resources, c53f.A09, c53f.A0H, c53f.A00);
        if (abstractC40272J7rA01 == null) {
            c41970Jsh2.A03(true);
        } else {
            InterfaceC84623wX interfaceC84623wX = c53f.A0D;
            C40714JPh c40714JPh = interfaceC84623wX != null ? new C40714JPh(c53f.A06, interfaceC84623wX) : null;
            C41970Jsh.A01(c41970Jsh2.A01, c41970Jsh2.A02, c41970Jsh2, c40714JPh, c41970Jsh2.A03, c41970Jsh2.A04, abstractC40272J7rA01);
        }
        if (c4ag.BXc() && (c41970Jsh = c37127Hiy.A05) != null) {
            c41970Jsh.A03(true);
        }
        if (c4ag.BXc()) {
            Closeable closeable = (Closeable) c4ag.BAr();
            try {
                C2D2 c2d2 = (C2D2) closeable;
                C5LU c5lu = c37127Hiy.A0J;
                AbstractC40272J7r abstractC40272J7r = c41970Jsh2.A05;
                Drawable drawable = null;
                if ((abstractC40272J7r instanceof C37952I1w) && (c37952I1w = (C37952I1w) abstractC40272J7r) != null) {
                    drawable = c37952I1w.A02;
                }
                c5lu.C4n(drawable, AbstractC41552JjU.A00(c2d2, c4ag, c37127Hiy), c1075753k, c4ag.Anr(), j);
                if (closeable != null) {
                    closeable.close();
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    C0GM.A00(closeable, th);
                    throw th2;
                }
            }
        } else {
            c37127Hiy.A0J.C9u(c1075753k, c4ag.Anr(), j);
        }
        c37127Hiy.A0I.C8n(c37127Hiy);
        Executor executor = this.A03;
        if (executor != null) {
            executor.execute(new KR7(c37127Hiy));
        } else {
            c37127Hiy.invalidateSelf();
        }
        J73 j73 = this.A01;
        if (j73 != null) {
            j73.A00(c37127Hiy);
        }
    }

    @Override // p000X.AnonymousClass495
    public void CHJ(C4AG c4ag) throws Resources.NotFoundException, IOException {
        C1075753k c1075753k;
        C41970Jsh c41970Jsh;
        C24750yX.A0G(c4ag, 0);
        long j = this.A00;
        C37127Hiy c37127Hiy = this.A02;
        if (j != c37127Hiy.A00 || (c1075753k = c37127Hiy.A02) == null) {
            return;
        }
        C2D2 c2d2A0p = AbstractC36435HSq.A0p(c4ag);
        if (c2d2A0p == null || !c2d2A0p.A0A()) {
            C4U(c4ag);
            if (c2d2A0p != null) {
                c2d2A0p.close();
                return;
            }
            return;
        }
        c37127Hiy.A0H.D61(c2d2A0p, C37127Hiy.A0W[1]);
        C4LQ c4lq = (C4LQ) c2d2A0p.A09();
        AbstractC40406JCx.A00(c1075753k.A00, c37127Hiy.A0L, c1075753k.A03, c4lq, this.A04);
        Executor executor = this.A03;
        if (executor != null) {
            executor.execute(new KUI(c1075753k, this));
        }
        if (c4ag.BXc() && (c41970Jsh = c37127Hiy.A05) != null) {
            c41970Jsh.A03(true);
        }
        C4LF c4lfAsR = c4lq.AsR();
        if (c4ag.BXc()) {
            c37127Hiy.A0J.C5j(c37127Hiy.AXc(), AbstractC41552JjU.A00(c2d2A0p, c4ag, c37127Hiy), c1075753k, c4lfAsR, 1, j);
        } else {
            c37127Hiy.A0J.C9x(c1075753k, c4lfAsR, j);
        }
        Executor executor2 = this.A03;
        if (executor2 != null) {
            executor2.execute(new KR7(c37127Hiy));
        } else {
            c37127Hiy.invalidateSelf();
        }
        J73 j73 = this.A01;
        if (j73 != null) {
            j73.A00(c37127Hiy);
        }
    }

    @Override // p000X.AnonymousClass495
    public void CN0(C4AG c4ag) {
        C37952I1w c37952I1w;
        Drawable drawable;
        C24750yX.A0G(c4ag, 0);
        C37127Hiy c37127Hiy = this.A02;
        C24750yX.A0G(c37127Hiy, 0);
        C41970Jsh c41970Jsh = c37127Hiy.A05;
        AbstractC40272J7r abstractC40272J7r = c41970Jsh != null ? c41970Jsh.A05 : null;
        if ((abstractC40272J7r instanceof C37952I1w) && (c37952I1w = (C37952I1w) abstractC40272J7r) != null && (drawable = c37952I1w.A02) != null && !c4ag.BXc()) {
            AbstractC40407JCy.A00(drawable, c4ag.B7m());
        }
        J73 j73 = this.A01;
        if (j73 != null) {
            j73.A00(c37127Hiy);
        }
    }
}
