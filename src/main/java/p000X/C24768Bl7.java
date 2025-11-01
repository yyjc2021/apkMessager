package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bl7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24768Bl7 extends C1H4 {
    public int A00;
    public Drawable A01;
    public FbUserSession A02;
    public C23937BRo A03;
    public CXs A04;
    public MigColorScheme A05;
    public InterfaceC22548AnS A06;
    public String A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        C29X c29xA01;
        C1GB c24869Bmk;
        C24750yX.A0G(c479229a, 0);
        C272118f.A01(68070);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        Integer num2 = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 100.0f, 0);
        FbUserSession fbUserSession = this.A02;
        if (C18N.A1X(C1CO.A0A(fbUserSession), 36325175532214462L)) {
            i = 2;
            c29xA01 = C61692qy.A01(c29xA00, num2, AbstractC165607oQ.A0f(this.A00), 2);
        } else {
            i = 2;
            c29xA01 = C61692qy.A01(c29xA00, num2, this.A01, 2);
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA002 = C61672qw.A00(null, num, 0.0f, 1);
        Integer num3 = C0RG.A0C;
        C29X c29xA003 = C61672qw.A00(c29xA002, num3, 0.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession2 = this.A02;
        MigColorScheme migColorScheme = this.A05;
        int i2 = this.A00;
        CXs cXs = this.A04;
        boolean z = this.A03.A05;
        String str = this.A07;
        C24750yX.A0G(fbUserSession2, 1);
        C18O.A1M(migColorScheme, i, cXs);
        C24621Bik c24621Bik = new C24621Bik();
        c24621Bik.A01 = fbUserSession2;
        c24621Bik.A03 = migColorScheme;
        c24621Bik.A00 = i2;
        c24621Bik.A02 = cXs;
        c24621Bik.A05 = z;
        c24621Bik.A04 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(c24621Bik, c41681s62, c2h4A0V2, c2h4A0V, c29xA003);
        C29X c29xA004 = C61672qw.A00(null, num, 1.0f, 1);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C23937BRo c23937BRo = this.A03;
        if (c23937BRo.A08) {
            c24869Bmk = new C24869Bmk();
        } else {
            FbUserSession fbUserSession3 = this.A02;
            InterfaceC22548AnS interfaceC22548AnS = this.A06;
            CXs cXs2 = this.A04;
            AbstractC93764aE.A0k(1, fbUserSession3, interfaceC22548AnS, cXs2);
            C25270BtQ c25270BtQ = new C25270BtQ();
            c25270BtQ.A00 = fbUserSession3;
            c25270BtQ.A01 = c23937BRo;
            c25270BtQ.A03 = interfaceC22548AnS;
            c25270BtQ.A02 = cXs2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c24869Bmk = c25270BtQ;
        }
        AbstractC22358AkJ.A1C(c24869Bmk, c41681s62, c2h4A0V3, c2h4A0V, c29xA004);
        boolean zA1X = C18N.A1X(C1CO.A0A(fbUserSession), 36325175532214462L);
        C29X c29xA0Q = AbstractC165647oU.A0Q(null, num, num3, 0.0f, 1);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        C23937BRo c23937BRo2 = this.A03;
        CharSequence charSequence = c23937BRo2.A01;
        if (charSequence != null) {
            MigColorScheme migColorScheme2 = this.A05;
            CXs cXs3 = this.A04;
            C24750yX.A0G(migColorScheme2, 1);
            C24750yX.A0G(cXs3, i);
            C24253Bco c24253Bco = new C24253Bco();
            c24253Bco.A01 = migColorScheme2;
            c24253Bco.A00 = cXs3;
            c24253Bco.A02 = charSequence;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V4.A00(c24253Bco);
        }
        if (this.A08) {
            FbUserSession fbUserSession4 = this.A02;
            MigColorScheme migColorScheme3 = this.A05;
            List list = c23937BRo2.A03;
            boolean z2 = c23937BRo2.A07;
            InterfaceC22548AnS interfaceC22548AnS2 = this.A06;
            int iCsH = interfaceC22548AnS2.CsH(zA1X ? C0RG.A0Y : C0RG.A0J);
            c2h4A0V4.A00(new C196509Nt(fbUserSession4, migColorScheme3, list, C29388Drp.A00, C22595AoE.A00(this, 9), 12, 4, interfaceC22548AnS2.CsH(zA1X ? C0RG.A0L : C0RG.A0Q), iCsH, z2, false, false, false, false));
        }
        FbUserSession fbUserSession5 = this.A02;
        MigColorScheme migColorScheme4 = this.A05;
        boolean z3 = c23937BRo2.A06;
        CJV cjv = c23937BRo2.A00;
        String str2 = c23937BRo2.A02;
        CXs cXs4 = this.A04;
        C24750yX.A0G(fbUserSession5, 1);
        C18O.A1M(migColorScheme4, i, cjv);
        C24750yX.A0G(cXs4, 6);
        C24622Bil c24622Bil = new C24622Bil();
        c24622Bil.A00 = fbUserSession5;
        c24622Bil.A03 = migColorScheme4;
        c24622Bil.A05 = z3;
        c24622Bil.A01 = cjv;
        c24622Bil.A04 = str2;
        c24622Bil.A02 = cXs4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(c24622Bil, c41681s62, c2h4A0V4, c2h4A0V, c29xA0Q);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA01);
    }
}
