package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.litecamera.embodiedsticker.messenger.ardelivery.C0090x33e0d907;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PaC extends AbstractC22836AsU {
    public C49307Nlm A00;
    public QE1 A01;
    public C49305Nlk A02;
    public C53457QId A03;

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ View A0O(Context context) {
        return AbstractC22364AkP.A0D(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0207  */
    @Override // p000X.AbstractC22836AsU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object A0Q(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        View viewB7A;
        ViewGroup viewGroup = (ViewGroup) view;
        boolean zA0Q = C24750yX.A0Q(0, viewGroup, c118825ig);
        C24750yX.A0G(htz, 2);
        String strA0E = htz.A0E();
        if (strA0E == null) {
            strA0E = "";
        }
        C53457QId c53457QId = new C53457QId();
        this.A03 = c53457QId;
        QE1 qe1 = new QE1();
        this.A01 = qe1;
        String str = "es";
        qe1.A00 = c53457QId;
        c53457QId.A00 = qe1;
        FbUserSession fbUserSessionA00 = AbstractC36939Hfp.A00(c118825ig);
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        C24750yX.A0G(fbUserSessionA00, 0);
        P1v p1v = new P1v(c53457QId, zA0Q ? 1 : 0);
        R35 r35 = c53457QId.A02;
        C24750yX.A0G(r35, 2);
        R5U r5uA00 = P35.A00(context, new QMV("messenger_embodied_sticker"));
        r5uA00.A01(new C51678OxX(r5uA00), L6K.A00);
        r5uA00.A01(new C51775P2g(r5uA00, false, zA0Q), InterfaceC56152Rwr.A00);
        P3F p3f = InterfaceC56151Rwq.A00;
        C51673OxQ c51673OxQ = new C51673OxQ(r5uA00);
        c51673OxQ.A01 = new TextureViewSurfaceTextureListenerC54161QxQ(c51673OxQ, 0);
        c51673OxQ.A00 = ((R5S) c51673OxQ).A00.getContext();
        c51673OxQ.A02 = AbstractC50863Ofy.A0U();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r5uA00.A01(c51673OxQ, p3f);
        AtomicLong atomicLong = C174388Cf.A03;
        r5uA00.A02(new C174388Cf(r5uA00, new C54421R5d()));
        r5uA00.A01(new C51667OxK(r5uA00), L6J.A01);
        r5uA00.A01(new C51665OxI(r5uA00), InterfaceC56149Rwo.A01);
        P3F p3fA00 = C51769P2a.A00(r5uA00, new C51772P2d(r5uA00), InterfaceC56145Rwk.A00);
        r5uA00.A01(new C51661OxE(r5uA00), InterfaceC56142Rwh.A01);
        NiS niS = (NiS) C1C7.A02(null, fbUserSessionA00, 131779);
        C174978Eu c174978EuA00 = ((C208509vS) C272118f.A01(67305)).A00(context, "messenger_embodied_sticker");
        C51706OyZ c51706OyZ = new C51706OyZ();
        C52944Pw6 c52944Pw6 = (C52944Pw6) C272118f.A01(82018);
        C51698OyQ c51698OyQ = r35.A00;
        C24750yX.A0G(c51698OyQ, 4);
        QOQ qoq = new QOQ(context, fbUserSessionA00, c52944Pw6, c51698OyQ, c51706OyZ, p1v, "messenger_embodied_sticker");
        C18O.A1L(c174978EuA00, 2, niS);
        C51662OxF c51662OxF = new C51662OxF(r5uA00);
        c51662OxF.A00 = niS;
        c51662OxF.A01 = qoq;
        ArrayList arrayListA0u = AnonymousClass001.A0u(zA0Q ? 1 : 0);
        c51662OxF.A02 = arrayListA0u;
        arrayListA0u.add(c174978EuA00);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r5uA00.A01(c51662OxF, InterfaceC56144Rwj.A00);
        r5uA00.A01(c51662OxF, InterfaceC56139Rwe.A00);
        ((InterfaceC56148Rwn) r5uA00.AfJ(p3fA00)).CzT(c174978EuA00);
        R7L r7l = new R7L(r5uA00);
        c53457QId.A01 = r7l;
        viewGroup.addView(r7l.A04());
        R7L r7l2 = c53457QId.A01;
        if (r7l2 != null) {
            r7l2.A07(zA0Q ? 1 : 0);
            R7L r7l3 = c53457QId.A01;
            if (r7l3 == null) {
                C24750yX.A0O("liteCameraController");
            } else {
                InterfaceC56151Rwq interfaceC56151Rwq = (InterfaceC56151Rwq) R7L.A02(r7l3, p3f);
                if (interfaceC56151Rwq != null && (viewB7A = interfaceC56151Rwq.B7A()) != null) {
                    viewB7A.setVisibility(4);
                }
                R7L r7l4 = c53457QId.A01;
                if (r7l4 != null) {
                    r7l4.resume();
                    C48168MvA c48168MvAA00 = NG2.A00("messenger_embodied_sticker");
                    D34 d34 = (D34) C273418w.A0D(C273518x.A00(83269));
                    C24750yX.A0F(c48168MvAA00);
                    R2X r2x = new R2X(c53457QId, c48168MvAA00, strA0E);
                    C0090x33e0d907 c0090x33e0d907 = new C0090x33e0d907(CoroutineExceptionHandler.Key, r2x);
                    FbUserSession fbUserSession = C19p.A07;
                    AbstractC42681u7.A02(null, C0AQ.A02(AbstractC43031uk.A01(), c0090x33e0d907), new C29052DmE(d34, C273418w.A04(d34.A02), r2x, c48168MvAA00, strA0E, (InterfaceC09350Kg) null, 0), AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00)), 2);
                    C49307Nlm c49307Nlm = (C49307Nlm) AbstractC272018e.A07(context, 132615);
                    this.A00 = c49307Nlm;
                    if (c49307Nlm == null) {
                        str = "avatarCaptureSubscriber";
                    } else {
                        C53457QId c53457QId2 = this.A03;
                        if (c53457QId2 != null) {
                            c49307Nlm.A00 = c53457QId2;
                            c49307Nlm.A03 = htz;
                            ((C476427v) C273418w.A0D(c49307Nlm.A02)).A01(c49307Nlm);
                            C49305Nlk c49305Nlk = (C49305Nlk) AbstractC272018e.A05(132616);
                            this.A02 = c49305Nlk;
                            if (c49305Nlk == null) {
                                str = "eventForEffectEventSubscriber";
                            } else {
                                C53457QId c53457QId3 = this.A03;
                                if (c53457QId3 != null) {
                                    c49305Nlk.A00 = c53457QId3;
                                    ((C476427v) C273418w.A0D(c49305Nlk.A01)).A01(c49305Nlk);
                                    return C0Es.A00;
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str);
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ void A0R(View view, C118825ig c118825ig, HTZ htz) {
        AbstractC93764aE.A13(view, c118825ig, htz);
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ void A0S(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        QE1 qe1 = this.A01;
        if (qe1 != null) {
            qe1.A00 = null;
        }
        C49307Nlm c49307Nlm = this.A00;
        if (c49307Nlm != null) {
            c49307Nlm.A00 = null;
            c49307Nlm.A03 = null;
            ((C476427v) C273418w.A0D(c49307Nlm.A02)).A02(c49307Nlm);
        }
        C49305Nlk c49305Nlk = this.A02;
        if (c49305Nlk != null) {
            c49305Nlk.A00 = null;
            ((C476427v) C273418w.A0D(c49305Nlk.A01)).A02(c49305Nlk);
        }
        C53457QId c53457QId = this.A03;
        if (c53457QId != null) {
            R7L r7l = c53457QId.A01;
            if (r7l == null) {
                C24750yX.A0O("liteCameraController");
                throw C0RU.createAndThrow();
            }
            r7l.destroy();
        }
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        return AbstractC22364AkP.A0D(context);
    }
}
