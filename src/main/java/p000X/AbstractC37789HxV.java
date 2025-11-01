package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.model.art.EffectItem;
import java.util.concurrent.ScheduledFuture;

/* renamed from: X.HxV */
/* loaded from: classes8.dex */
public abstract class AbstractC37789HxV extends C62082rd implements InterfaceC44639Kzy {
    public static final String __redex_internal_original_name = "CanvasBaseCameraFragment";
    public int A00;
    public J8Q A01;
    public C41976Jt4 A02;
    public String A03;
    public ScheduledFuture A04;
    public boolean A05;
    public boolean A08;
    public final C40760JRf A09 = new C40760JRf();
    public final JY3 A0A = new JY3();
    public final JNK A0C = new JNK();
    public final JNL A0D = new JNL();
    public final JNM A0E = new JNM();
    public final C40761JRg A0B = new C40761JRg();
    public boolean A06 = true;
    public boolean A07 = true;

    public void A1X() {
        IYw iYw = (IYw) this;
        if (iYw.A1a()) {
            ScheduledFuture scheduledFuture = ((AbstractC37789HxV) iYw).A04;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                ((AbstractC37789HxV) iYw).A04 = null;
            }
            J3K j3k = iYw.A02;
            if (j3k != null) {
                if (iYw.A00 == null) {
                    throw AnonymousClass001.A0O();
                }
                j3k.A00.A04(false);
                C24750yX.A0F(iYw.A02);
            }
        }
    }

    public void A1Y() {
        C42349K4c c42349K4c;
        C42016Jtr c42016Jtr;
        IYw iYw = (IYw) this;
        if (iYw.A1a()) {
            J8Q j8q = ((AbstractC37789HxV) iYw).A01;
            if (j8q == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (!j8q.A01.A0F || ((AbstractC37789HxV) iYw).A05 || EnumC39799Iv6.A05 == KD2.A00(j8q).A00 || ((AbstractC37789HxV) iYw).A0C.A00 != 0) {
                return;
            }
            C273418w.A0G(iYw.A07);
            FbUserSession fbUserSession = iYw.A00;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (((C49W) C1C7.A05(fbUserSession, 65713)).BYq()) {
                J3K j3k = iYw.A02;
                if (j3k != null) {
                    j3k.A00.A03();
                }
                C41976Jt4 c41976Jt4 = ((AbstractC37789HxV) iYw).A02;
                if (c41976Jt4 == null || (c42016Jtr = (c42349K4c = c41976Jt4.A00).A18) == null) {
                    return;
                }
                c42016Jtr.A07();
                c42349K4c.A1L.A03();
                return;
            }
            if (!iYw.A1a() || iYw.A02 == null) {
                return;
            }
            AbstractC186918qp.A00(iYw.A0A).markerPoint(5505156, "CAMERA_VIEW_READY");
            J3K j3k2 = iYw.A02;
            if (j3k2 != null) {
                j3k2.A00.A02();
            }
            if (((AbstractC37789HxV) iYw).A01 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        }
    }

    public void A1Z(EnumC39923Ix6 enumC39923Ix6) {
        R3N r3n;
        C24750yX.A0G(enumC39923Ix6, 0);
        J3K j3k = ((IYw) this).A02;
        if (j3k != null) {
            C41793Jng c41793Jng = j3k.A00;
            if (c41793Jng.A0T == null || !c41793Jng.A0n || (r3n = c41793Jng.A0M) == null) {
                return;
            }
            int i = enumC39923Ix6.degrees - c41793Jng.A0L.degrees;
            C41694Jlv c41694Jlv = r3n.A0B;
            c41694Jlv.A00 = i;
            C43961wV c43961wV = c41694Jlv.A03;
            if (c43961wV.A05()) {
                c43961wV.A01().setRotation(-i);
            }
        }
    }

    public boolean A1a() {
        IYw iYw = (IYw) this;
        return (iYw.A02 == null || ((AbstractC37789HxV) iYw).A01 == null) ? false : true;
    }

    @Override // p000X.InterfaceC44639Kzy
    public EnumC131566Hd Adw() {
        return EnumC131566Hd.A03;
    }

    @Override // p000X.InterfaceC44639Kzy
    public C6HZ Adx() {
        return C6HZ.A02;
    }

    @Override // p000X.InterfaceC44639Kzy
    public boolean Bqr() {
        if (A1a() && this.A05) {
            J8Q j8q = this.A01;
            if (j8q == null) {
                throw AnonymousClass001.A0O();
            }
            JZM jzmA00 = KD2.A00(j8q);
            EnumC39799Iv6 enumC39799Iv6 = jzmA00.A00;
            EnumC39851Ivw enumC39851Ivw = jzmA00.A01;
            if ((enumC39799Iv6 == EnumC39799Iv6.A02 || enumC39799Iv6 == EnumC39799Iv6.A03) && !AbstractC061004r.A0I(enumC39851Ivw, new EnumC39851Ivw[]{EnumC39851Ivw.A0Q, EnumC39851Ivw.A0G, EnumC39851Ivw.A06, EnumC39851Ivw.A09, EnumC39851Ivw.A08, EnumC39851Ivw.A07, EnumC39851Ivw.A0M, EnumC39851Ivw.A02, EnumC39851Ivw.A0L, EnumC39851Ivw.A0K, EnumC39851Ivw.A0H}) && !AbstractC061004r.A0I(enumC39851Ivw, new EnumC39851Ivw[]{EnumC39851Ivw.A0C, EnumC39851Ivw.A0D}) && A1a()) {
                A1X();
                this.A00 = 0;
                return false;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC44639Kzy
    public void BtO() {
        C41999JtV c41999JtV;
        JXS jxs;
        C40287J8i c40287J8i;
        A1Y();
        C41976Jt4 c41976Jt4 = this.A02;
        if (c41976Jt4 != null) {
            C42349K4c c42349K4c = c41976Jt4.A00;
            CallerContext callerContext = C42349K4c.A1j;
            ((C470925g) c42349K4c.A17.A01.get()).A00();
            C37791HxX c37791HxX = c42349K4c.A13;
            if (c37791HxX != null && (c41999JtV = c37791HxX.A03) != null && (jxs = c41999JtV.A0S) != null && (c40287J8i = jxs.A0B) != null) {
                c40287J8i.A00();
            }
            if (c42349K4c.A1f) {
                c42349K4c.A1L.D9g();
            }
            KDA kda = c42349K4c.A1L;
            kda.A03();
            AbstractC37789HxV abstractC37789HxVA00 = C41910JrZ.A00(c42349K4c);
            if (AbstractC36435HSq.A0v(c42349K4c.A0Z).A07()) {
                InterfaceC12750aj interfaceC12750aj = c42349K4c.A1e;
                EnumC39923Ix6 enumC39923Ix6 = ((C40265J7g) interfaceC12750aj.get()).A03;
                if (enumC39923Ix6 == null) {
                    enumC39923Ix6 = ((C40265J7g) interfaceC12750aj.get()).A04;
                }
                abstractC37789HxVA00.A1Z(enumC39923Ix6);
            }
            KD5 kd5 = kda.A0K;
            EffectItem effectItem = kd5.A0E;
            if (effectItem != null) {
                KD5.A00(kd5.A03, C9YP.SYSTEM, kd5, effectItem, 0, false);
            }
        }
    }

    @Override // p000X.InterfaceC44639Kzy
    public void Bwv(EnumC39741IuA enumC39741IuA) {
        C24750yX.A0G(enumC39741IuA, 0);
        A1Y();
    }

    @Override // p000X.InterfaceC44639Kzy
    public void Bww(boolean z) {
        if (z) {
            A1Y();
        } else if (A1a()) {
            A1X();
            this.A00 = 0;
        }
    }
}
