package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.BtQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25270BtQ extends C4DG {
    public FbUserSession A00;
    public C23937BRo A01;
    public CXs A02;
    public InterfaceC22548AnS A03;

    public static final C2Q6 A05(Drawable drawable, FbUserSession fbUserSession, BTO bto, InterfaceC881248q interfaceC881248q, C25270BtQ c25270BtQ, float[] fArr) {
        C23042Avv c23042Avv = new C23042Avv();
        C23044Avx c23044Avx = new C23044Avx(c23042Avv);
        c23044Avx.A00 = c23042Avv;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
        C29Y c29y = C29X.A02;
        C29X c29xA0Y = AbstractC165627oS.A0Y(null, C0RG.A0Y, C29974E3p.A00(c25270BtQ, bto, 3));
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(50.0d);
        C22595AoE c22595AoEA00 = C22595AoE.A00(c23044Avx, 10);
        long jA04 = AbstractC165617oR.A04();
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(null, C0RG.A15, drawable, 2), C0RG.A03, C29974E3p.A00(c25270BtQ, bto, 2), 2);
        int iCsH = c25270BtQ.A03.CsH(C0RG.A0L);
        C44101wk c44101wk = new C44101wk(c2h4A0V.A00);
        Capabilities capabilities = Capabilities.A02;
        String str = bto.A01;
        int iCsH2 = c25270BtQ.A03.CsH(C0RG.A0l);
        return AbstractC22354AkF.A0d(AbstractC22354AkF.A0b(new C22828AsM(new C169417vu(new C169377vq(fbUserSession, new C169367vp(fbUserSession, C6BA.A01, null, null, capabilities, null, null, null, null, false, false, null, null, Integer.valueOf(C01882._name_removed__res_0x7f1900b7), Integer.valueOf(C01882._name_removed__res_0x7f190031), null, null, str, iCsH2, Integer.MAX_VALUE, true, false, false, false, false, false, false), c44101wk, new AMM(), String.valueOf(str.hashCode()), C17700kr.A00, iCsH, 255), c29xA01, fArr), null, null, null, c22595AoEA00, null, jDoubleToRawLongBits, jA04, false, false, true, false, true, true), c41681s6AgU, c2h4A0V, c29xA0Y), c2q5A0X);
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        Object objA00 = C2J4.A00(c49352Fl, new C187108rC(c49352Fl, 20), AbstractC22352AkD.A1b(c49352Fl));
        Object objA002 = C2J4.A00(c49352Fl, C22398Aky.A04(objA00, this, 29), new Object[0]);
        Object objA003 = C2J4.A00(c49352Fl, new C187108rC(c49352Fl, 19), new Object[0]);
        C29Y c29y = C29X.A02;
        return AbstractC22361AkM.A0E(c49352Fl, AbstractC93754aD.A0S(C0RG.A01, 100.0f, 0), AbstractC22358AkJ.A0p(new C28317DUl(this), false), new DVZ(0, 0), new C22419AlJ(22, this, objA00, objA003, objA002, c49352Fl));
    }
}
