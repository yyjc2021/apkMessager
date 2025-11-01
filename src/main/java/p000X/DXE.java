package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DXE implements InterfaceC164487mG {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public InterfaceC161447h8 A0A;
    public InterfaceC161457h9 A0B;
    public EBB A0C;
    public C28368DWn A0D;
    public CR8 A0E;
    public C28372DWx A0F;
    public Capabilities A0G;
    public C147136ti A0H;
    public C0K4 A0I;

    @Override // p000X.InterfaceC164487mG
    public void A6C(InterfaceC1518978u interfaceC1518978u) {
        C24750yX.A0G(interfaceC1518978u, 0);
        interfaceC1518978u.Cw5(new C70D(ImmutableList.m410of(), ImmutableList.m410of(), 0, false, false, false, false), new C70E(), new AnonymousClass705(null, AnonymousClass001.A0x(), false, false));
        DX8 dx8 = new DX8();
        dx8.A02 = false;
        dx8.A00 = null;
        dx8.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC1518978u.Cvj(dx8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x006c  */
    @Override // p000X.InterfaceC164487mG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A7H(C146856tG c146856tG) {
        C147136ti c147136ti;
        C147136ti c147136ti2;
        C24750yX.A0G(c146856tG, 0);
        InterfaceC90164Io interfaceC90164IoA0L = AbstractC93744aC.A0L(this.A08);
        C1DO c1do = C1DO.A0A;
        if (C18N.A1V(c1do, interfaceC90164IoA0L, 36316765986303504L)) {
            C147786uo c147786uo = new C147786uo();
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession != null) {
                c147786uo.A00 = fbUserSession;
                C147796up c147796up = (C147796up) C273418w.A0D(this.A07);
                c147136ti2 = c147796up;
                if (c147796up != 0) {
                    c147786uo.A01 = c147796up;
                    c147786uo.A03 = new C147806uq(fbUserSession, (BlueServiceOperationFactory) C273418w.A0D(this.A03), (ExecutorService) C273418w.A0D(this.A05), C18N.A1X(AbstractC93744aC.A0L(this.A08), 36323255681831023L));
                    c146856tG.A00.add((Object) new C147826us(c147786uo));
                    C147446uF c147446uF = new C147446uF();
                    c147136ti = this.A0H;
                    c147136ti2 = c147136ti;
                    if (c147136ti != null) {
                        c147446uF.A06 = c147136ti;
                        fbUserSession = this.A01;
                        if (fbUserSession != null) {
                            c147446uF.A01 = fbUserSession;
                            C147466uH c147466uH = new C147466uH(c147446uF);
                            ImmutableList.Builder builder = c146856tG.A00;
                            builder.add((Object) c147466uH);
                            C28372DWx c28372DWx = this.A0F;
                            Preconditions.checkNotNull(c28372DWx);
                            DZ3 dz3 = new DZ3();
                            Preconditions.checkNotNull(c28372DWx);
                            dz3.A00 = c28372DWx;
                            dz3.A01 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder.add((Object) dz3);
                            EBB ebb = this.A0C;
                            Preconditions.checkNotNull(ebb);
                            InterfaceC161447h8 interfaceC161447h8 = this.A0A;
                            int iA04 = AbstractC93754aD.A04(ebb, interfaceC161447h8, 1);
                            DZX dzx = new DZX();
                            dzx.A01 = ebb;
                            dzx.A00 = interfaceC161447h8;
                            dzx.A02 = true;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C28385DYw c28385DYw = new C28385DYw();
                            c28385DYw.A01 = dzx;
                            c28385DYw.A00 = ebb;
                            c28385DYw.A04 = true;
                            c28385DYw.A02 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder.add((Object) c28385DYw);
                            if (((C181618gk) C273418w.A0D(this.A02)).A01(fbUserSession) && AbstractC22358AkJ.A04(this.A00) != iA04) {
                                C27296CsB c27296CsB = new C27296CsB();
                                c27296CsB.A00 = fbUserSession;
                                Integer num = !C18N.A1V(c1do, AbstractC93744aC.A0L(this.A08), 2342164826081806511L) ? 144 : null;
                                DZX dzx2 = new DZX();
                                dzx2.A01 = ebb;
                                dzx2.A00 = interfaceC161447h8;
                                dzx2.A02 = false;
                                if (num != null) {
                                    ((OneLineComposerView) ((C136726b0) ebb).A00.A0B).A03 = num.intValue();
                                }
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c27296CsB.A03 = dzx2;
                                C26141CTs c26141CTs = (C26141CTs) C273418w.A0D(this.A09);
                                Preconditions.checkNotNull(c26141CTs);
                                c27296CsB.A01 = c26141CTs;
                                c27296CsB.A02 = c28372DWx;
                                builder.add((Object) new DZI(c27296CsB));
                            }
                            if (((C181618gk) C273418w.A0D(this.A02)).A01(fbUserSession) && AbstractC22358AkJ.A04(this.A00) != iA04) {
                                C27226Cqv c27226Cqv = new C27226Cqv();
                                C273418w.A0G(this.A09);
                                c27226Cqv.A02 = AbstractC93744aC.A0R(new ImmutableMap.Builder());
                                c27226Cqv.A01 = c28372DWx;
                                builder.add((Object) new DZH(c27226Cqv));
                            }
                            C28381DYs c28381DYs = new C28381DYs();
                            c28381DYs.A01 = interfaceC161447h8;
                            c28381DYs.A00 = fbUserSession;
                            c28381DYs.A02 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder.add((Object) c28381DYs);
                            C28377DYo c28377DYo = new C28377DYo();
                            c28377DYo.A00 = ebb;
                            c28377DYo.A01 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder.add((Object) c28377DYo);
                            CR8 cr8 = this.A0E;
                            Preconditions.checkNotNull(cr8);
                            C28378DYp c28378DYp = new C28378DYp();
                            Preconditions.checkNotNull(cr8);
                            c28378DYp.A00 = cr8;
                            c28378DYp.A01 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder.add((Object) c28378DYp);
                            C28376DYn c28376DYn = new C28376DYn();
                            c28376DYn.A00 = ebb;
                            c28376DYn.A01 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder.add((Object) c28376DYn);
                            C148306vn c148306vn = new C148306vn();
                            c148306vn.A02((C148316vo) C273418w.A0D(this.A04));
                            c148306vn.A00(fbUserSession);
                            AbstractC272018e.A05(69436);
                            Context context = this.A00;
                            NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("PENDING_THREAD");
                            C28372DWx c28372DWx2 = this.A0F;
                            C28368DWn c28368DWn = this.A0D;
                            C24750yX.A0G(context, 0);
                            c148306vn.A01(DWu.A01(context, navigationTriggerA03, new C149996yd(fbUserSession, context), c28368DWn, c28372DWx2, new InterfaceC30102E8o[0]));
                            c148306vn.A06 = new C148686wR(new InterfaceC163907lG[0]);
                            c148306vn.A07 = c28372DWx;
                            builder.add((Object) new C148726wV(c148306vn));
                            AbstractC272018e.A05(68500);
                            C1722282o c1722282o = new C1722282o(fbUserSession, null);
                            A0Q a0q = (A0Q) C273418w.A0D(this.A06);
                            Preconditions.checkNotNull(a0q);
                            InterfaceC161457h9 interfaceC161457h9 = this.A0B;
                            Preconditions.checkNotNull(interfaceC161457h9);
                            DZX dzx3 = new DZX();
                            dzx3.A01 = ebb;
                            dzx3.A00 = interfaceC161447h8;
                            dzx3.A02 = true;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            DZJ dzj = new DZJ();
                            Preconditions.checkNotNull(interfaceC161457h9);
                            dzj.A01 = interfaceC161457h9;
                            Preconditions.checkNotNull(a0q);
                            dzj.A03 = a0q;
                            dzj.A04 = c1722282o;
                            dzj.A05 = dzx3;
                            dzj.A00 = fbUserSession;
                            dzj.A02 = ebb;
                            dzj.A06 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder.add((Object) dzj);
                            return;
                        }
                    }
                }
                Preconditions.checkNotNull(c147136ti2);
            }
            Preconditions.checkNotNull(fbUserSession);
        } else {
            C147446uF c147446uF2 = new C147446uF();
            c147136ti = this.A0H;
            c147136ti2 = c147136ti;
            if (c147136ti != null) {
            }
            Preconditions.checkNotNull(c147136ti2);
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC164487mG
    public Capabilities Ae2() {
        return this.A0G;
    }

    @Override // p000X.InterfaceC164487mG
    public InterfaceC163917lH B9i() {
        return (InterfaceC163917lH) this.A0I.getValue();
    }
}
