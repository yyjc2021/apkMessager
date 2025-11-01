package p000X;

import android.content.Context;
import android.view.TextureView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.mediapipeline.dataproviders.framebrightness.interfaces.FrameBrightnessDataProviderConfig;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* renamed from: X.QiY */
/* loaded from: classes10.dex */
public final class C53916QiY {
    public Context A00;
    public TextureView A01;
    public FbUserSession A02;
    public C174378Ce A03;
    public R2F A04;
    public C52528Pov A05;
    public C9CC A06;
    public C2D2 A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public C273418w A0I;
    public C273418w A0J;
    public QNB A0K;
    public QF0 A0L;
    public QXU A0M;
    public C174978Eu A0N;
    public C174978Eu A0O;
    public InterfaceC56158Rwx A0P;
    public String A0Q;
    public boolean A0R;
    public boolean A0S;

    private final C174978Eu A00(FbUserSession fbUserSession) {
        C8ES c8es = new C8ES((C8ER) C273418w.A0D(this.A0H));
        c8es.A01 = fbUserSession;
        C8EY c8eyA02 = ((C8EV) C273418w.A0D(this.A0B)).A02();
        String str = this.A0Q;
        InterfaceC56158Rwx interfaceC56158Rwx = this.A0P;
        String strB7g = interfaceC56158Rwx != null ? interfaceC56158Rwx.B7g() : null;
        C174838Ec c174838Ec = (C174838Ec) C273418w.A0D(this.A0A);
        C8Ea c8Ea = (C8Ea) C273418w.A0D(this.A0E);
        C273418w.A0G(this.A0B);
        c8es.A01(new C174888Ek(C8EV.A00(), C8EV.A01((C8EV) C273418w.A0D(this.A0B), 1, true, false), new FrameBrightnessDataProviderConfig(0, 0, 0, 7, null), c174838Ec, c8Ea, C273418w.A06(this.A0C), str, strB7g), c8eyA02);
        return c8es.A00();
    }

    public static final void A01(FbUserSession fbUserSession, C53916QiY c53916QiY) {
        if (c53916QiY.A04 == null) {
            AtomicLong atomicLong = C174388Cf.A03;
            C174388Cf c174388Cf = new C174388Cf(new AFO(c53916QiY, fbUserSession, 1), c53916QiY.A0Q, C18O.A0e(), false);
            c53916QiY.A0P = c174388Cf;
            R24 r24 = new R24(c53916QiY);
            C207279sb c207279sb = (C207279sb) C273418w.A0D(c53916QiY.A0J);
            C174548Cy c174548Cy = c207279sb.A01;
            ExecutorService executorService = c207279sb.A02;
            C174348Cb c174348Cb = c207279sb.A00;
            Context context = c174548Cy.A00;
            C1BC c1bc = c174548Cy.A03;
            C174558Cz c174558Cz = c174548Cy.A02;
            C8D2 c8d2 = new C8D2(context, c174548Cy.A01, c1bc.A02(AbstractC165597oP.A00(364), EnumC275419y.A07.androidThreadPriority), r24, c174558Cz, c174348Cb, c174388Cf, executorService, 0, true);
            R2F r2f = new R2F();
            r2f.A06 = new RAR(r2f);
            r2f.A02 = c8d2;
            r2f.A05 = c174388Cf;
            c8d2.A0F();
            c8d2.A0G = C0RG.A0C;
            r2f.A07 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c53916QiY.A04 = r2f;
            C8D2 c8d22 = r2f.A02;
            Context context2 = c53916QiY.A00;
            InterfaceC56158Rwx interfaceC56158Rwx = c53916QiY.A0P;
            if (interfaceC56158Rwx == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C1BC c1bc2 = (C1BC) C273418w.A0D(c53916QiY.A0G);
            C52528Pov c52528Pov = new C52528Pov();
            c52528Pov.A00 = c8d22;
            c52528Pov.A02 = c1bc2;
            C52636Pqi c52636Pqi = new C52636Pqi();
            c52636Pqi.A00 = context2;
            c52636Pqi.A04 = interfaceC56158Rwx;
            c52636Pqi.A01 = AnonymousClass001.A09();
            c52636Pqi.A02 = new C174348Cb(new C90R(), false);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c52528Pov.A01 = c52636Pqi;
            c53916QiY.A05 = c52528Pov;
            c53916QiY.A0O = c53916QiY.A00(fbUserSession);
            c53916QiY.A0N = c53916QiY.A00(fbUserSession);
            C273418w.A0G(c53916QiY.A0D);
            C53388QEz c53388QEz = new C53388QEz(c53916QiY);
            QMU qmu = new QMU(c53916QiY);
            C174978Eu c174978Eu = c53916QiY.A0O;
            if (c174978Eu == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C24750yX.A0G(context2, 1);
            QXU qxu = new QXU();
            qxu.A00 = context2;
            qxu.A01 = fbUserSession;
            qxu.A08 = c53388QEz;
            qxu.A09 = qmu;
            qxu.A0C = c174978Eu;
            qxu.A03 = C273318u.A01(context2, 100816);
            qxu.A04 = C273318u.A01(context2, 100775);
            qxu.A06 = C273318u.A01(context2, 16396);
            qxu.A05 = C273518x.A00(16421);
            qxu.A02 = C273518x.A00(16406);
            qxu.A0A = new R5M(qxu);
            C273418w.A0G(qxu.A04);
            QWQ qwq = new QWQ(fbUserSession, qxu);
            C52532Poz c52532Poz = new C52532Poz();
            c52532Poz.A00 = context2;
            c52532Poz.A02 = qwq;
            c52532Poz.A01 = C273318u.A00(100770);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            qxu.A07 = c52532Poz;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c53916QiY.A0M = qxu;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C174978Eu c174978Eu2 = c53916QiY.A0O;
            if (c174978Eu2 != null) {
                arrayListA0t.add(new C8DG(c174978Eu2));
            }
            C174978Eu c174978Eu3 = c53916QiY.A0N;
            if (c174978Eu3 != null) {
                arrayListA0t.add(new C8DG(c174978Eu3));
            }
            R2F r2f2 = c53916QiY.A04;
            if (r2f2 != null) {
                r2f2.Cyg(arrayListA0t);
            }
        }
    }

    public static final void A02(FbUserSession fbUserSession, C53916QiY c53916QiY, C209529xi c209529xi, AbstractC201739hl abstractC201739hl) {
        C8D2 c8d2;
        if (c53916QiY.A0M != null) {
            if (c209529xi != null) {
                A2S a2s = new A2S(c209529xi);
                NjK njK = ((NiS) AbstractC29061Hl.A04(c53916QiY.A00, fbUserSession, 131779)).A01.A08;
                a2s.A03 = njK == null ? new Ni8() : new Ni9(njK);
                c209529xi = new C209529xi(a2s);
            }
            AHP ahp = new AHP(c209529xi, abstractC201739hl);
            R2F r2f = c53916QiY.A04;
            if (r2f == null || (c8d2 = r2f.A02) == null) {
                return;
            }
            C174978Eu c174978Eu = c53916QiY.A0O;
            if (c174978Eu == null) {
                throw AnonymousClass001.A0O();
            }
            c8d2.A0O(ahp, c174978Eu);
        }
    }

    public final void A03() {
        TextureView textureView;
        R2F r2f = this.A04;
        if (r2f == null || (textureView = this.A01) == null) {
            return;
        }
        r2f.A01(textureView);
        this.A01 = null;
    }

    public final void A04(FbUserSession fbUserSession) {
        C8D2 c8d2;
        A01(fbUserSession, this);
        A03();
        if (this.A06 == null) {
            C9CC c9cc = new C9CC((C174558Cz) C273418w.A0D(this.A0F));
            this.A06 = c9cc;
            c9cc.A02 = 8;
            c9cc.A01 = 8;
            c9cc.A09 = false;
            R2F r2f = this.A04;
            if (r2f == null || (c8d2 = r2f.A02) == null) {
                return;
            }
            c8d2.A0M(c9cc);
        }
    }
}
