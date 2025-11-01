package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.photos.editing.photolayer.PhotoLayer;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bf6, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24395Bf6 extends C1H4 {
    public FbUserSession A00;
    public C40659JNb A01;
    public PhotoLayer A02;
    public MigColorScheme A03;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C53C c53cA0E;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C22590Ao9(this, 16));
        C2JG c2jgA002 = C2JB.A00(c479229a, new C22590Ao9(this, 15));
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, new C22590Ao9(this, 14));
        long jA05 = AbstractC22352AkD.A05(AbstractC165627oS.A08(c2jgA002));
        Integer num = C0RG.A00;
        C29X c29xA0J = AbstractC165637oT.A0J(C61682qx.A00(null, num, 0, jA05), AbstractC165627oS.A08(c2jgA0T), 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A03;
        int iBOb = migColorScheme.BOb();
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 100.0f, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        PhotoLayer photoLayer = this.A02;
        List list = photoLayer.A09;
        Uri uri = (Uri) AbstractC12100Xa.A0a(list, AbstractC165627oS.A08(c2jgA00));
        photoLayer.A08 = uri;
        if (uri == null) {
            AbstractC22353AkE.A1N(c2jgA002, 344);
            AbstractC22353AkE.A1N(c2jgA0T, 262);
            FbUserSession fbUserSession = this.A00;
            C22590Ao9 c22590Ao9 = new C22590Ao9(this, 13);
            C24750yX.A0G(fbUserSession, 1);
            C24257Bcs c24257Bcs = new C24257Bcs();
            c24257Bcs.A00 = fbUserSession;
            c24257Bcs.A01 = migColorScheme;
            c24257Bcs.A02 = c22590Ao9;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c53cA0E = c24257Bcs;
        } else {
            C22667ApT c22667ApT = new C22667ApT(9, c2jgA002, c2h4A0V2, c2jgA0T);
            C53E c53eA06 = AbstractC22354AkF.A06(uri, c2h4A0V2.A00);
            c53eA06.A0q(100.0f);
            c53eA06.A0b(100.0f);
            c53eA06.A2Q(new C22713AqE(c22667ApT, 6));
            AbstractC22358AkJ.A19(c53eA06, AbstractC165607oQ.A0E(), C53U.A00(AbstractC165607oQ.A09(r9).getDimensionPixelSize(2132344901)));
            c53cA0E = AbstractC165617oR.A0E(c53eA06);
        }
        c2h4A0V2.A00(c53cA0E);
        if (list.size() > 1 && photoLayer.A0A) {
            EnumC34141dR enumC34141dR = EnumC34141dR.A1F;
            C2JK c2jk = C2JK.SIZE_36;
            String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132030464);
            C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C29974E3p.A00(c2jgA00, list, 32));
            int iAbh = migColorScheme.Abh();
            C2O6 c2o6 = new C2O6(iAbh, iAbh);
            int iBOd = migColorScheme.BOd();
            C2O6 c2o62 = new C2O6(iBOd, iBOd);
            C29X c29xA0g = AbstractC22362AkN.A0g(null, num2, true);
            C2GD c2gd = C2GD.ABSOLUTE;
            Integer num3 = C0RG.A0Y;
            C29X c29xA01 = C61692qy.A01(c29xA0g, num3, c2gd, 1);
            EnumC45451zD enumC45451zD = EnumC45451zD.A04;
            c2h4A0V2.A00(new C79043ls(enumC34141dR, c2jk, c49332FjA0b, null, C61682qx.A00(C61682qx.A00(c29xA01, C0RG.A0N, 1, C18O.A05(enumC45451zD)), num3, 1, C18O.A05(enumC45451zD)), c2o6, c2o62, EnumC45781zm.A0J, EnumC79033lr.A02, null, migColorScheme, strA08, true));
        }
        C26T c26tA0B = C2H5.A0B(c41681s62, c2h4A0V2, c29xA002);
        C24117Bac c24117Bac = new C24117Bac();
        c24117Bac.A00 = iBOb;
        c24117Bac.A01 = c26tA0B;
        return AbstractC22358AkJ.A0S(c24117Bac, c41681s6, c2h4A0V, c29xA0J);
    }
}
