package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.mediapipeline.dataproviders.framebrightness.interfaces.FrameBrightnessDataProviderConfig;
import redex.C$StoreFenceHelper;

/* renamed from: X.OoZ */
/* loaded from: classes10.dex */
public final class C51252OoZ implements InterfaceC55936Rsn {

    /* renamed from: $t */
    public final int f3088$t;
    public final Object A00;

    public C51252OoZ(Object obj, int i) {
        this.f3088$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC55936Rsn
    public void Bdu(InterfaceC56103Rvt interfaceC56103Rvt, QND qnd) {
        C52363Pm1 c52363Pm1;
        InterfaceC56160Rwz c51663OxG;
        switch (this.f3088$t) {
            case 0:
                C24750yX.A0I(interfaceC56103Rvt, qnd);
                C51678OxX c51678OxX = new C51678OxX(interfaceC56103Rvt);
                InterfaceC55699Rn0 interfaceC55699Rn0 = (InterfaceC55699Rn0) this.A00;
                c51663OxG = c51678OxX;
                if (interfaceC55699Rn0 != null) {
                    c51678OxX.A0M = interfaceC55699Rn0;
                    c51663OxG = c51678OxX;
                    break;
                }
                break;
            case 1:
                boolean zA0Q = C24750yX.A0Q(0, interfaceC56103Rvt, qnd);
                qnd.A00(new C51665OxI(interfaceC56103Rvt));
                QHC qhc = (QHC) this.A00;
                if (qhc != null) {
                    c52363Pm1 = new C52363Pm1();
                    c52363Pm1.A00 = qhc;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    c52363Pm1 = null;
                }
                C51774P2f c51774P2f = new C51774P2f(interfaceC56103Rvt);
                c51774P2f.A0F = AbstractC50863Ofy.A0U();
                c51774P2f.A0I = AnonymousClass001.A0S();
                c51774P2f.A00 = 0;
                c51774P2f.A0K = false;
                QSt qSt = InterfaceC56062RvB.A00;
                QYK qyk = new QYK();
                InterfaceC56103Rvt interfaceC56103Rvt2 = ((P38) c51774P2f).A00;
                c51774P2f.A0A = (QYK) InterfaceC56103Rvt.A03(qSt, interfaceC56103Rvt2, qyk);
                c51774P2f.A07 = AbstractC52943Pw5.A00(interfaceC56103Rvt);
                c51774P2f.A06 = InterfaceC56103Rvt.A00(interfaceC56103Rvt2, InterfaceC56157Rww.A00);
                c51774P2f.A0E = new R8N(c51774P2f);
                c51774P2f.A0J = zA0Q;
                c51774P2f.A0L = zA0Q;
                c51774P2f.A08 = c52363Pm1;
                c51774P2f.A0G = AnonymousClass001.A1U(InterfaceC56103Rvt.A03(InterfaceC56058Rv6.A02, interfaceC56103Rvt2, false)) ? new R84() : new R83();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                qnd.A00(c51774P2f);
                qnd.A00(new C51772P2d(interfaceC56103Rvt));
                qnd.A00(new C51769P2a(interfaceC56103Rvt));
                qnd.A00(new P2N(interfaceC56103Rvt));
                qnd.A00(new C51771P2c(interfaceC56103Rvt));
                C51666OxJ c51666OxJ = new C51666OxJ(interfaceC56103Rvt);
                c51666OxJ.A03 = AbstractC50863Ofy.A0U();
                c51666OxJ.A04 = AnonymousClass001.A0w();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                qnd.A00(c51666OxJ);
                qnd.A00(new P2U(interfaceC56103Rvt));
                c51663OxG = new C51663OxG(interfaceC56103Rvt);
                break;
            case 2:
                boolean zA0Q2 = C24750yX.A0Q(0, interfaceC56103Rvt, qnd);
                C51773P2e c51773P2e = new C51773P2e(interfaceC56103Rvt);
                c51773P2e.D5E(30);
                qnd.A00(c51773P2e);
                qnd.A00(new C51775P2g(interfaceC56103Rvt, zA0Q2, false));
                qnd.A00(new C51665OxI(interfaceC56103Rvt));
                qnd.A00(new C51769P2a(interfaceC56103Rvt));
                qnd.A00(new P2N(interfaceC56103Rvt));
                qnd.A00(new C51661OxE(interfaceC56103Rvt));
                qnd.A00(new P2X(interfaceC56103Rvt));
                P2Q p2q = new P2Q(interfaceC56103Rvt);
                InterfaceC56103Rvt interfaceC56103Rvt3 = ((P38) p2q).A00;
                Context context = interfaceC56103Rvt3.getContext();
                C24750yX.A0C(context);
                p2q.A03 = C273318u.A01(context, 66331);
                p2q.A04 = C273318u.A00(68403);
                p2q.A00 = C273518x.A00(66471);
                p2q.A02 = C273318u.A00(67667);
                p2q.A01 = AbstractC165607oQ.A0O();
                FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(interfaceC56103Rvt3.getContext());
                ((C8EV) C273418w.A0D(p2q.A04)).A02().A00 = zA0Q2;
                C8ES c8es = new C8ES((C8ER) C273418w.A0D(p2q.A03));
                c8es.A01 = fbUserSessionA0G;
                C8EY c8eyA02 = ((C8EV) C273418w.A0D(p2q.A04)).A02();
                String str = (String) p2q.A0E(QWL.A02);
                C174838Ec c174838Ec = (C174838Ec) C273418w.A0D(p2q.A00);
                C8Ea c8Ea = (C8Ea) C273418w.A0D(p2q.A02);
                C273418w.A0G(p2q.A04);
                c8es.A01(new C174888Ek(C8EV.A00(), C8EV.A01((C8EV) C273418w.A0D(p2q.A04), 0, false, false), new FrameBrightnessDataProviderConfig(0, 0, 0, 7, null), c174838Ec, c8Ea, C273418w.A06(p2q.A01), str, null), c8eyA02);
                p2q.A05 = c8es.A00();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                qnd.A00(p2q);
                C175138Fk c175138Fk = (C175138Fk) C273418w.A0D((C273418w) this.A00);
                C24750yX.A0G(c175138Fk, 2);
                C51777P2i c51777P2i = new C51777P2i(interfaceC56103Rvt);
                c51777P2i.A01 = interfaceC56103Rvt;
                c51777P2i.A00 = c175138Fk;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                qnd.A00(c51777P2i);
                P2S p2s = new P2S(interfaceC56103Rvt);
                Context context2 = ((P38) p2s).A00.getContext();
                C24750yX.A0C(context2);
                p2s.A01 = C273318u.A01(context2, 65552);
                p2s.A02 = AnonymousClass016.A00(C0RG.A0C, new C55321RfK(p2s, 14));
                p2s.A00 = new R2V(p2s);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                qnd.A00(p2s);
                C51778P2j c51778P2j = new C51778P2j(interfaceC56103Rvt);
                c51778P2j.A00 = (InterfaceC22331Ajs) ((P38) c51778P2j).A00.AfK(InterfaceC22331Ajs.A00);
                c51663OxG = c51778P2j;
                break;
            default:
                return;
        }
        qnd.A00(c51663OxG);
    }

    @Override // p000X.InterfaceC55936Rsn
    public /* synthetic */ void Bdv(InterfaceC56103Rvt interfaceC56103Rvt, QNE qne) {
        if (2 - this.f3088$t == 0) {
            C24750yX.A0I(interfaceC56103Rvt, qne);
            qne.A00(new P2H(interfaceC56103Rvt));
            qne.A00(new P2L(interfaceC56103Rvt));
            qne.A00(new P2G(interfaceC56103Rvt));
        }
    }

    @Override // p000X.InterfaceC55936Rsn
    public /* synthetic */ void Bdw(InterfaceC56103Rvt interfaceC56103Rvt, QNF qnf) {
    }

    @Override // p000X.InterfaceC55936Rsn
    public /* synthetic */ void Bdx(InterfaceC56103Rvt interfaceC56103Rvt, QNG qng) {
        if (2 - this.f3088$t == 0) {
            C24750yX.A0I(interfaceC56103Rvt, qng);
            qng.A00(new P3I(interfaceC56103Rvt));
            P3H p3h = new P3H(interfaceC56103Rvt);
            p3h.A00 = interfaceC56103Rvt;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            qng.A00(p3h);
            qng.A00(new P3K(interfaceC56103Rvt));
        }
    }

    @Override // p000X.InterfaceC55936Rsn
    public /* synthetic */ void Bdy(InterfaceC56103Rvt interfaceC56103Rvt, C52870Puq c52870Puq) {
    }
}
