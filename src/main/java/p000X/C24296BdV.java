package p000X;

import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.BitSet;

/* renamed from: X.BdV */
/* loaded from: classes6.dex */
public final class C24296BdV extends C1H4 {
    public View.OnClickListener A00;
    public View.OnClickListener A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        AbstractC165637oT.A12(c41681s6.A0C);
        C03R[] c03rArrA1b = AbstractC93754aD.A1b(C2Y9.A00(C53582a8.class), new C53582a8(ConstantsKt.CAMERA_ID_FRONT));
        BYP bypA05 = C25469Bx7.A05(c41681s6);
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0H, 0, C18O.A05(enumC45451zD));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A02;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s62, false);
        c2heA0o.A2h(2132031149);
        c2heA0o.A2X();
        c2heA0o.A2p(migColorScheme);
        c2heA0o.A2R();
        c2heA0o.A2g(1);
        c2heA0o.A2Q();
        c2heA0o.A2U();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0o);
        C29X c29xA0U = AbstractC22360AkL.A0U(null, C0RG.A0C, 1);
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA0U, num, c28u, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V2, 0);
        c49312FhA0V.A0p(100.0f);
        c49312FhA0V.A0a(100.0f);
        c49312FhA0V.A2R(C01892.messaging_commerce_illustrations_messenger_confirm);
        AbstractC165627oS.A1I(c49312FhA0V.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
        C29X c29xA0N = AbstractC165637oT.A0N(null, AbstractC22355AkG.A0d(C0RG.A01), num, c28u, 1);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s63, false);
        c2heA0o2.A2h(2132031150);
        c2heA0o2.A2Z();
        c2heA0o2.A2U();
        AbstractC22358AkJ.A1H(c2h4A0V3, migColorScheme, c2heA0o2);
        C2HE c2heA0o3 = AbstractC165607oQ.A0o(c41681s63, false);
        c2heA0o3.A2h(2132018016);
        c2heA0o3.A2Z();
        c2heA0o3.A2U();
        c2heA0o3.A2p(migColorScheme);
        AbstractC22361AkM.A1E(c41681s62, c2h4A0V3, c2h4A0V, c29xA0N, c2heA0o3);
        View.OnClickListener onClickListener = this.A00;
        C22935Au7 c22935Au7A05 = C22936Au8.A05(c41681s62);
        c22935Au7A05.A2P(2132017986);
        AbstractC93744aC.A1E(c22935Au7A05, enumC45451zD);
        c22935Au7A05.A2Q(migColorScheme);
        c22935Au7A05.A01.A01 = DSI.A01(onClickListener, 100);
        c2h4A0V.A00(c22935Au7A05.A2N());
        View.OnClickListener onClickListener2 = this.A01;
        C22978Aup c22978AupA05 = C22977Auo.A05(c41681s62);
        c22978AupA05.A2P(2132021611);
        c22978AupA05.A2Q(migColorScheme);
        c22978AupA05.A01.A00 = onClickListener2;
        C26T c26tA0Y = AbstractC165607oQ.A0Y(c22978AupA05.A2N(), c41681s6, c2h4A0V, c29xA00);
        bypA05.A01.A00 = c26tA0Y.makeShallowCopy();
        BitSet bitSet = bypA05.A02;
        bitSet.set(0);
        bypA05.A01.A01 = migColorScheme;
        bitSet.set(1);
        AbstractC88894Cm.A00(bitSet, bypA05.A03);
        bypA05.A0D();
        C25469Bx7 c25469Bx7 = bypA05.A01;
        C24750yX.A0C(c25469Bx7);
        return AbstractC22352AkD.A0V(c25469Bx7, null, c03rArrA1b);
    }
}
