package p000X;

import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bf0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24389Bf0 extends C1H4 {
    public FbUserSession A00;
    public C22685Apl A01;
    public AbstractC26204CYl A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C22685Apl c22685Apl = this.A01;
        BTP btp = (BTP) c22685Apl.A02;
        String str = btp.A02;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        Integer num2 = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(C61672qw.A00(c29xA0d, num2, 100.0f, 0), num, AbstractC165607oQ.A0f(AbstractC22353AkE.A03(AbstractC480329m.A00(c479229a), EnumC41571rt.A04)), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA00 = C61672qw.A00(null, num2, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        Uri uri = (Uri) ((BTR) btp.A01).A00;
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A05;
        C24971BoO c24971BoO = new C24971BoO();
        c24971BoO.A00 = uri;
        c24971BoO.A02 = null;
        c24971BoO.A03 = null;
        c24971BoO.A01 = interfaceC84623wX;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22358AkJ.A1E(c24971BoO, c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        long jA04 = AbstractC165617oR.A04();
        c2h4A0V.A00(new C24963BoG(GradientDrawable.Orientation.BOTTOM_TOP, AbstractC22352AkD.A0f(jA04), null, new int[]{0, c2h4A0V.BAl().A03(C01872._name_removed__res_0x7f180055)}));
        c2h4A0V.A00(new C24963BoG(GradientDrawable.Orientation.TOP_BOTTOM, null, AbstractC22352AkD.A0f(jA04), new int[]{0, c2h4A0V.BAl().A03(C01872._name_removed__res_0x7f180055), c2h4A0V.BAl().A03(C01872._name_removed__res_0x7f180058), -16777216}));
        c2h4A0V.A00(new C24946Bnz(Integer.valueOf(c22685Apl.A04 == num2 ? 2132034607 : 2132034605), new C29674DwT(this, 17), new C29674DwT(this, 18)));
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A03;
        AbstractC26204CYl abstractC26204CYl = this.A02;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme, 2);
        C24750yX.A0G(abstractC26204CYl, 4);
        C24945Bny c24945Bny = new C24945Bny();
        c24945Bny.A00 = fbUserSession;
        c24945Bny.A03 = migColorScheme;
        c24945Bny.A01 = btp;
        c24945Bny.A02 = abstractC26204CYl;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24945Bny);
        List list = (List) c22685Apl.A01;
        C24750yX.A0G(list, 2);
        C24246Bch c24246Bch = new C24246Bch();
        c24246Bch.A00 = btp;
        c24246Bch.A02 = list;
        c24246Bch.A01 = abstractC26204CYl;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24246Bch);
        C29X c29xA0V = AbstractC22362AkN.A0V(null, AbstractC22357AkI.A0c(), 1, jA04);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        if (str.length() == 0) {
            str = "MagicModImageSelectionScreen";
        }
        C25120Bqn c25120Bqn = new C25120Bqn(abstractC26204CYl, migColorScheme, null, (Integer) c22685Apl.A00, str, (List) c22685Apl.A03, 8.0f, false, false, c22685Apl.A05, false, true);
        AbstractC138016dJ.A01(c25120Bqn, str);
        AbstractC165627oS.A1H(c25120Bqn, c41681s62, c2h4A0V3, c2h4A0V, c29xA0V);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA01);
    }
}
