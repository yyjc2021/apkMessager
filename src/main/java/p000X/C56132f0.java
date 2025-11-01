package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.facebook.analytics.dsp.point.FbPointContextProvider;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.meta.analytics.dsp.correlation.p126fb.impl.FbDspCorrelationManagerImpl;
import java.util.List;

/* renamed from: X.2f0 */
/* loaded from: classes2.dex */
public final class C56132f0 {
    public final Handler A00;
    public final C56152f2 A01;
    public final FbPointContextProvider A02;
    public final C56182f6 A03;
    public final C0Js A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final InterfaceC12750aj A0E;
    public final InterfaceC12750aj A0F;

    public C56132f0(Context context) {
        String strBGU;
        String strBGU2;
        boolean zAcD;
        boolean zAcD2;
        String strBGU3;
        boolean zAcD3;
        boolean zAcD4;
        boolean zAcD5;
        boolean zAcD6;
        boolean zAcD7;
        boolean zAcD8;
        boolean zAcD9;
        boolean zAcD10;
        boolean zAcD11;
        C24750yX.A0G(context, 1);
        this.A0D = C273518x.A00(66003);
        this.A0A = C273518x.A00(16795);
        this.A05 = C273518x.A00(65725);
        this.A08 = C273518x.A00(66150);
        this.A09 = C273518x.A00(66151);
        this.A0B = C273518x.A00(66005);
        this.A0C = C273518x.A00(67636);
        this.A07 = C273518x.A00(16518);
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
        C24750yX.A0C(awakeTimeSinceBootClock);
        this.A04 = awakeTimeSinceBootClock;
        C1GO c1go = (C1GO) this.A05.A00.get();
        C56102ex c56102ex = (C56102ex) this.A0D.A00.get();
        C24750yX.A0G(c56102ex, 0);
        if (c56102ex.A0V) {
            strBGU = c56102ex.A06;
        } else {
            strBGU = ((MobileConfigUnsafeContext) c56102ex.A1c).BGU(C1DO.A09, 36877830451233607L);
            c56102ex.A06 = strBGU;
            c56102ex.A0V = true;
        }
        List listA00 = AbstractC56112ey.A00(strBGU);
        if (c56102ex.A0Z) {
            strBGU2 = c56102ex.A0A;
        } else {
            strBGU2 = ((MobileConfigUnsafeContext) c56102ex.A1c).BGU(C1DO.A09, 36877830451299144L);
            c56102ex.A0A = strBGU2;
            c56102ex.A0Z = true;
        }
        this.A01 = new C56152f2(new C56142f1(listA00, AbstractC56112ey.A00(strBGU2)), c1go);
        C1GO c1go2 = (C1GO) this.A05.A00.get();
        C56102ex c56102ex2 = (C56102ex) this.A0D.A00.get();
        C24750yX.A0G(c56102ex2, 0);
        if (c56102ex2.A1P) {
            zAcD = c56102ex2.A1O;
        } else {
            zAcD = ((MobileConfigUnsafeContext) c56102ex2.A1c).AcD(C1DO.A09, 2342157889709810621L);
            c56102ex2.A1O = zAcD;
            c56102ex2.A1P = true;
        }
        if (c56102ex2.A0I) {
            zAcD2 = c56102ex2.A0H;
        } else {
            zAcD2 = ((MobileConfigUnsafeContext) c56102ex2.A1c).AcD(C1DO.A09, 36314880499131358L);
            c56102ex2.A0H = zAcD2;
            c56102ex2.A0I = true;
        }
        if (c56102ex2.A0J) {
            strBGU3 = c56102ex2.A03;
        } else {
            strBGU3 = ((MobileConfigUnsafeContext) c56102ex2.A1c).BGU(C1DO.A09, 36877830452609867L);
            c56102ex2.A03 = strBGU3;
            c56102ex2.A0J = true;
        }
        List listA002 = AbstractC56112ey.A00(strBGU3);
        if (c56102ex2.A1J) {
            zAcD3 = c56102ex2.A1I;
        } else {
            zAcD3 = ((MobileConfigUnsafeContext) c56102ex2.A1c).AcD(C1DO.A09, 36314880501621756L);
            c56102ex2.A1I = zAcD3;
            c56102ex2.A1J = true;
        }
        if (c56102ex2.A1H) {
            zAcD4 = c56102ex2.A1G;
        } else {
            zAcD4 = ((MobileConfigUnsafeContext) c56102ex2.A1c).AcD(C1DO.A09, 36314880501294071L);
            c56102ex2.A1G = zAcD4;
            c56102ex2.A1H = true;
        }
        if (c56102ex2.A0q) {
            zAcD5 = c56102ex2.A0p;
        } else {
            zAcD5 = ((MobileConfigUnsafeContext) c56102ex2.A1c).AcD(C1DO.A09, 36314880501490682L);
            c56102ex2.A0p = zAcD5;
            c56102ex2.A0q = true;
        }
        if (c56102ex2.A15) {
            zAcD6 = c56102ex2.A14;
        } else {
            zAcD6 = ((MobileConfigUnsafeContext) c56102ex2.A1c).AcD(C1DO.A09, 36314880503522326L);
            c56102ex2.A14 = zAcD6;
            c56102ex2.A15 = true;
        }
        if (c56102ex2.A19) {
            zAcD7 = c56102ex2.A18;
        } else {
            zAcD7 = ((MobileConfigUnsafeContext) c56102ex2.A1c).AcD(C1DO.A09, 36314880503587863L);
            c56102ex2.A18 = zAcD7;
            c56102ex2.A19 = true;
        }
        if (c56102ex2.A1B) {
            zAcD8 = c56102ex2.A1A;
        } else {
            zAcD8 = ((MobileConfigUnsafeContext) c56102ex2.A1c).AcD(C1DO.A09, 36314880503653400L);
            c56102ex2.A1A = zAcD8;
            c56102ex2.A1B = true;
        }
        if (!c56102ex2.A1K) {
            ((MobileConfigUnsafeContext) c56102ex2.A1c).AcD(C1DO.A09, 2342157889717937184L);
            c56102ex2.A1K = true;
        }
        if (!c56102ex2.A1L) {
            ((MobileConfigUnsafeContext) c56102ex2.A1c).AcD(C1DO.A09, 2342157889718002721L);
            c56102ex2.A1L = true;
        }
        boolean z = zAcD2;
        this.A02 = new FbPointContextProvider(new C56162f3(listA002, z, zAcD, zAcD5, zAcD6, zAcD7, zAcD8, zAcD4, zAcD3), c1go2);
        this.A00 = new Handler(Looper.getMainLooper());
        this.A06 = C273318u.A00(16425);
        this.A0E = new C62302s0(this, 1);
        C62302s0 c62302s0 = new C62302s0(context, 2);
        this.A0F = c62302s0;
        C56172f5 c56172f5 = new C56172f5((InterfaceC12540aG) this.A07.A00.get());
        C1PG c1pg = (C1PG) this.A08.A00.get();
        if (c1pg.A05) {
            zAcD9 = c1pg.A04;
        } else {
            zAcD9 = ((MobileConfigUnsafeContext) c1pg.A0C).AcD(C1DO.A09, 36319119628385211L);
            c1pg.A04 = zAcD9;
            c1pg.A05 = true;
        }
        FbDspCorrelationManagerImpl fbDspCorrelationManagerImpl = zAcD9 ? (FbDspCorrelationManagerImpl) C273418w.A0D(this.A09) : null;
        C1PN c1pn = (C1PN) this.A0B.A00.get();
        if (c1pn.A05) {
            zAcD10 = c1pn.A04;
        } else {
            zAcD10 = ((MobileConfigUnsafeContext) c1pn.A0A).AcD(C1DO.A09, 36318462498453388L);
            c1pn.A04 = zAcD10;
            c1pn.A05 = true;
        }
        C1PO c1po = zAcD10 ? (C1PO) this.A0C.A00.get() : null;
        C56102ex c56102ex3 = (C56102ex) this.A0D.A00.get();
        if (c56102ex3.A17) {
            zAcD11 = c56102ex3.A16;
        } else {
            zAcD11 = ((MobileConfigUnsafeContext) c56102ex3.A1c).AcD(C1DO.A09, 36314880503129105L);
            c56102ex3.A16 = zAcD11;
            c56102ex3.A17 = true;
        }
        this.A03 = new C56182f6(c1po, c56172f5, fbDspCorrelationManagerImpl, c62302s0, zAcD11);
    }
}
