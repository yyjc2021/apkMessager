package p000X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.common.util.TriState;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hyj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37844Hyj extends C4JS {

    /* renamed from: $t */
    public final int f2229$t;
    public final Object A00;

    @NeverInline
    public C37844Hyj(Object obj, int i) {
        this.f2229$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4JS
    public void A03(C4AG c4ag) throws Throwable {
        C32O c32o;
        String str;
        Uri uriA04;
        C2D5 c2d5;
        switch (this.f2229$t) {
            case 0:
                if (c4ag.BXc()) {
                    ((C39337InK) this.A00).A01.set(c4ag.BAr());
                    return;
                }
                return;
            case 1:
                if (c4ag.BXc() && c4ag.BRo()) {
                    ((C42351K4f) this.A00).A00();
                    return;
                }
                return;
            case 2:
                if (!AbstractC36438HSt.A1Y(c4ag)) {
                    return;
                }
                String strA00 = AbstractC50862Ofx.A00(62);
                C54342bY c54342bY = null;
                try {
                    C2D2 c2d2A0p = AbstractC36435HSq.A0p(c4ag);
                    if (c2d2A0p == null) {
                        C18960nH.A0E(strA00, "closeableReference is null");
                        ((InterfaceC44264Ktl) this.A00).BwR(null);
                        AbstractC27591Ad.A01(null);
                    } else {
                        C54342bY c54342bY2 = new C54342bY((InterfaceC76753fy) c2d2A0p.A09());
                        try {
                            ((InterfaceC44264Ktl) this.A00).BwR(c54342bY2);
                            AbstractC27591Ad.A01(c54342bY2);
                        } catch (Throwable th) {
                            th = th;
                            c54342bY = c54342bY2;
                            AbstractC27591Ad.A01(c54342bY);
                            c4ag.AGF();
                            throw th;
                        }
                    }
                    break;
                } catch (Throwable th2) {
                    th = th2;
                }
            case 3:
                C24750yX.A0G(c4ag, 0);
                C2D2 c2d2A0p2 = AbstractC36435HSq.A0p(c4ag);
                C4LQ c4lq = c2d2A0p2 != null ? (C4LQ) c2d2A0p2.A09() : null;
                if ((c4lq instanceof C32O) && (c32o = (C32O) c4lq) != null && (str = c32o.A00) != null && (uriA04 = C0C4.A04(str)) != null) {
                    ((C22I) this.A00).A05(uriA04);
                    break;
                } else {
                    ((C22I) this.A00).A03();
                    break;
                }
                break;
            case 4:
                if (AbstractC36438HSt.A1Y(c4ag)) {
                    C2D2 c2d2A0p3 = AbstractC36435HSq.A0p(c4ag);
                    C4LQ c4lq2 = null;
                    if (c2d2A0p3 != null) {
                        try {
                            c4lq2 = (C4LQ) c2d2A0p3.A09();
                        } finally {
                            C2D2.A04(c2d2A0p3);
                        }
                    }
                    if (!(c4lq2 instanceof C2D5) || (c2d5 = (C2D5) c4lq2) == null) {
                        ((SettableFuture) this.A00).setException(AnonymousClass001.A0L("Image is not a single bitmap"));
                    } else {
                        ((SettableFuture) this.A00).set(c2d5.A00());
                    }
                    return;
                }
                return;
            case 5:
                if (AbstractC36438HSt.A1Y(c4ag)) {
                    C2D2 c2d2A0p4 = AbstractC36435HSq.A0p(c4ag);
                    if (c2d2A0p4 == null) {
                        ((InterfaceC44437Kwf) this.A00).onFailure(new Throwable("Bitmap reference is null"));
                        return;
                    }
                    Bitmap bitmapA05 = ECJ.A05(c2d2A0p4);
                    C42363K4r c42363K4r = new C42363K4r();
                    c42363K4r.A00 = c2d2A0p4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C2D2 c2d2A00 = C2D2.A00(C2D2.A05, c42363K4r, bitmapA05);
                    C24750yX.A0C(c2d2A00);
                    try {
                        ((InterfaceC44437Kwf) this.A00).CXh(c2d2A00);
                        return;
                    } finally {
                        c2d2A00.close();
                    }
                }
                return;
            default:
                if (AbstractC36438HSt.A1Y(c4ag)) {
                    ((C2JG) this.A00).A03(AbstractC22359AkK.A1Y(c4ag.BAr()) ? TriState.YES : TriState.NO);
                    return;
                }
                return;
        }
        c4ag.AGF();
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) {
        switch (this.f2229$t) {
            case 0:
                Throwable thAnr = c4ag.Anr();
                if (thAnr == null) {
                    thAnr = AnonymousClass001.A0T("DataSourceFailed");
                }
                ((C39337InK) this.A00).A01.setException(thAnr);
                break;
            case 2:
                C18960nH.A0E(AbstractC50862Ofx.A00(62), "fetchEncodedAttachment failed");
                ((InterfaceC44264Ktl) this.A00).BwR(null);
                break;
            case 3:
                C24750yX.A0G(c4ag, 0);
                ((C22I) this.A00).A03();
                c4ag.AGF();
                break;
            case 4:
                C24750yX.A0G(c4ag, 0);
                AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A00;
                Throwable thAnr2 = c4ag.Anr();
                if (thAnr2 == null) {
                    thAnr2 = new Throwable("Unknown error");
                }
                abstractC62992t9.setException(thAnr2);
                break;
            case 5:
                C24750yX.A0G(c4ag, 0);
                InterfaceC44437Kwf interfaceC44437Kwf = (InterfaceC44437Kwf) this.A00;
                Throwable thAnr3 = c4ag.Anr();
                if (thAnr3 == null) {
                    thAnr3 = new Throwable("onFailureImpl callback with null failureCause");
                }
                interfaceC44437Kwf.onFailure(thAnr3);
                break;
        }
    }
}
