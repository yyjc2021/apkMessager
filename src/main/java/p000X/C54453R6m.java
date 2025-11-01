package p000X;

import android.os.Handler;
import android.view.TextureView;
import android.view.View;
import java.util.List;

/* renamed from: X.R6m */
/* loaded from: classes10.dex */
public final class C54453R6m implements InterfaceC55933Rsk {

    /* renamed from: $t */
    public final int f3171$t;
    public final Object A00;

    public C54453R6m(Object obj, int i) {
        this.f3171$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC55933Rsk
    public void CMB(C53777Qau c53777Qau) {
        switch (this.f3171$t) {
            case 1:
                C51678OxX c51678OxX = (C51678OxX) this.A00;
                boolean z = c51678OxX.A0m;
                c51678OxX.A0m = true;
                if (!c51678OxX.A0T && c51678OxX.A0S && z) {
                    if (((InterfaceC56152Rwr) ((R5S) c51678OxX).A00.AfJ(InterfaceC56152Rwr.A00)).ClM()) {
                        C51678OxX.A03(c51678OxX);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            case 5:
            case 6:
            default:
                return;
            case 3:
                if (c53777Qau.A00() != null) {
                    List list = ((C51666OxJ) this.A00).A03.A00;
                    if (0 < AbstractC50863Ofy.A0F(list)) {
                        list.get(0);
                        throw AnonymousClass001.A0R("onSurfaceCreated");
                    }
                    return;
                }
                return;
            case 4:
                OxR oxR = (OxR) this.A00;
                oxR.A09 = c53777Qau;
                if (!oxR.A0C) {
                    oxR.A00 = 0;
                }
                c53777Qau.A09 = 1;
                c53777Qau.A08 = 1;
                oxR.A7B(c53777Qau);
                oxR.A01.post(new RunnableC54741RLl(oxR));
                return;
            case 7:
                C51775P2g.A04((C51775P2g) this.A00, c53777Qau);
                return;
            case 8:
                C51774P2f.A05((C51774P2f) this.A00, c53777Qau);
                return;
        }
    }

    @Override // p000X.InterfaceC55933Rsk
    public void CMC(C53777Qau c53777Qau) {
        switch (this.f3171$t) {
            case 1:
                ((C51678OxX) this.A00).A0m = false;
                return;
            case 2:
            case 5:
            case 6:
            default:
                return;
            case 3:
                if (c53777Qau.A00() != null) {
                    List list = ((C51666OxJ) this.A00).A03.A00;
                    if (0 < AbstractC50863Ofy.A0F(list)) {
                        list.get(0);
                        throw AnonymousClass001.A0R("onSurfaceDestroyed");
                    }
                    return;
                }
                return;
            case 4:
                OxR oxR = (OxR) this.A00;
                oxR.A09 = null;
                oxR.CpK(c53777Qau);
                return;
            case 7:
                C51775P2g.A04((C51775P2g) this.A00, null);
                return;
            case 8:
                C51774P2f.A05((C51774P2f) this.A00, null);
                return;
        }
    }

    @Override // p000X.InterfaceC55933Rsk
    public void CMD(C53777Qau c53777Qau, int i, int i2) {
        Handler handler;
        Runnable rt9;
        switch (this.f3171$t) {
            case 0:
                return;
            case 1:
                C51678OxX c51678OxX = (C51678OxX) this.A00;
                c51678OxX.A03 = i;
                c51678OxX.A01 = i2;
                C51678OxX.A05(c51678OxX, c51678OxX.A0O);
                return;
            case 2:
                P2U p2u = (P2U) this.A00;
                int iA00 = P2U.A00(p2u);
                if (p2u.A01 != iA00) {
                    p2u.A01 = iA00;
                    List list = p2u.A04.A00;
                    int iA0F = AbstractC50863Ofy.A0F(list);
                    for (int i3 = 0; i3 < iA0F; i3++) {
                        ((InterfaceC55632Rlu) list.get(i3)).CIk(p2u.A01, p2u.A00);
                    }
                    return;
                }
                return;
            case 3:
                C24750yX.A0G(c53777Qau, 0);
                if (c53777Qau.A00() != null) {
                    List list2 = ((C51666OxJ) this.A00).A03.A00;
                    if (0 < AbstractC50863Ofy.A0F(list2)) {
                        list2.get(0);
                        throw AnonymousClass001.A0R("onSurfaceChanged");
                    }
                    return;
                }
                return;
            case 4:
                OxR oxR = (OxR) this.A00;
                handler = oxR.A01;
                rt9 = new RT9(oxR, i, i2);
                break;
            case 5:
                C52730PsO c52730PsO = (C52730PsO) this.A00;
                c52730PsO.A03 = i;
                c52730PsO.A02 = i2;
                R6E r6e = new R6E();
                r6e.A06 = new C54447R6f(c52730PsO, 1);
                int i4 = c52730PsO.A03;
                int i5 = c52730PsO.A02;
                r6e.A01 = i4;
                r6e.A00 = i5;
                R6E.A00(r6e);
                R6E.A01(r6e);
                InterfaceC56149Rwo interfaceC56149Rwo = c52730PsO.A0A;
                interfaceC56149Rwo.AyT().D04(new R6B(new QYK(), null, r6e, false, false), 0);
                C53554QNu c53554QNuA02 = r6e.A02(c52730PsO.A03, c52730PsO.A02, 0);
                C24750yX.A0C(c53554QNuA02);
                c52730PsO.A0I.DBf(new C54454R6n(c52730PsO, 1));
                interfaceC56149Rwo.DIl(0, c53554QNuA02.A01, c53554QNuA02.A00, c52730PsO.A03, c52730PsO.A02, AnonymousClass001.A1P(c52730PsO.A00, 1));
                return;
            case 6:
                ((P2Y) this.A00).A03.CxA(i, i2);
                return;
            case 7:
                C51775P2g c51775P2g = (C51775P2g) this.A00;
                c51775P2g.A05 = i;
                c51775P2g.A04 = i2;
                handler = c51775P2g.A0M;
                rt9 = new Runnable() { // from class: X.RMp
                    public static final String __redex_internal_original_name = "BasicSurfacePipeComponent$4$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C51775P2g.A03((C51775P2g) this.A00.A00);
                    }
                };
                break;
            default:
                handler = ((C51774P2f) this.A00).A07;
                rt9 = new Runnable() { // from class: X.RMw
                    public static final String __redex_internal_original_name = "RtcSurfacePipeComponent$1$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C51774P2f.A04((C51774P2f) this.A00.A00);
                    }
                };
                break;
        }
        handler.post(rt9);
    }

    @Override // p000X.InterfaceC55933Rsk
    public void CME() {
        int i;
        if (4 - this.f3171$t == 0) {
            OxR oxR = (OxR) this.A00;
            if (oxR.A0C || (i = oxR.A00) >= 4 || !oxR.A0D) {
                return;
            }
            oxR.A00 = i + 1;
        }
    }

    @Override // p000X.InterfaceC55933Rsk
    public void CMH(View view) {
        switch (this.f3171$t) {
            case 0:
                ((QRD) this.A00).A00();
                break;
            case 1:
                boolean z = view instanceof TextureView;
                C51678OxX c51678OxX = (C51678OxX) this.A00;
                if (z) {
                    c51678OxX.A05 = (TextureView) view;
                } else {
                    c51678OxX.A05 = null;
                }
                c51678OxX.A04 = null;
                break;
            case 6:
                if (view != null) {
                    ((P2Y) this.A00).A03.D6b(view);
                    break;
                }
                break;
        }
    }
}
