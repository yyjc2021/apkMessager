package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;

/* renamed from: X.AnA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22531AnA extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public FbUserSession A03;
    public C1GB A04;
    public GalleryMediaItem A05;
    public String A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C03R[] c03rArr;
        C1GB c1gbA0C;
        C24750yX.A0G(c479229a, 0);
        C03R[] c03rArrA1Q = AbstractC165647oU.A1Q();
        GalleryMediaItem galleryMediaItem = this.A05;
        int iA00 = AbstractC22359AkK.A00(c479229a, new C187248rS(this, 0), AnonymousClass001.A1Z(galleryMediaItem.A01));
        String str = (String) C2J4.A00(c479229a, new C22500Ame(iA00, 19, c479229a, this), new Object[]{galleryMediaItem.A09, Long.valueOf(galleryMediaItem.A03), Integer.valueOf(iA00), this.A06});
        Drawable drawable = (Drawable) AbstractC22357AkI.A0k(c479229a, this, AnonymousClass001.A1Z(this.A01), 11);
        if (galleryMediaItem.A0B) {
            C29Y c29y = C29X.A02;
            Integer num = C0RG.A01;
            C29X c29xA0R = AbstractC165637oT.A0R(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, "android.widget.Button", 0)), C0RG.A06, 2, true);
            if (str != null) {
                c29xA0R = AbstractC165637oT.A0U(c29xA0R, str, 0);
            }
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            c2h4A0V.A00(this.A04);
            Integer num2 = C0RG.A00;
            C29X c29xA0Q = AbstractC165637oT.A0Q(null, num2, 2030043135, 2);
            C2GD c2gd = C2GD.ABSOLUTE;
            Integer num3 = C0RG.A0Y;
            C29X c29xA0N = AbstractC22361AkM.A0N(C61692qy.A01(c29xA0Q, num3, c2gd, 1), c2h4A0V, num, this.A00, 1);
            C28u c28u = C28u.CENTER;
            C29X c29xA01 = C61692qy.A01(c29xA0N, num2, c28u, 1);
            C41681s6 c41681s62 = c2h4A0V.A00;
            AbstractC22353AkE.A1K(c41681s62, c2h4A0V, c29xA01);
            C29X c29xA0N2 = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0t(num2, c28u, 1), num3, c2gd, 1);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawable, c41681s63, 0);
            c49312FhA0g.A25(c2gd);
            AbstractC165607oQ.A1Q(c2h4A0V2, c49312FhA0g);
            C2IM c2imA05 = C2IK.A05(c41681s63, 0);
            c2imA05.A1A(C01882._name_removed__res_0x7f1900fc);
            c2imA05.A25(c2gd);
            c2imA05.A2o(this.A02);
            c2imA05.A2W();
            c2imA05.A34(String.valueOf(iA00));
            int i = C01882._name_removed__res_0x7f1900ab;
            if (iA00 > 99) {
                i = C01882._name_removed__res_0x7f190017;
            }
            c2imA05.A2t(i);
            c2imA05.A2v(C43911wQ.A01(c41681s63.A0C, C0RG.A0C));
            c2imA05.A39(false);
            c2imA05.A31(EnumC49722Gy.A03);
            c2imA05.A1K(C01882._name_removed__res_0x7f1900fc);
            AbstractC22358AkJ.A1C(c2imA05.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0N2);
            c03rArr = null;
            c1gbA0C = C2H5.A0C(c41681s6, c2h4A0V, c29xA0R);
        } else {
            c03rArr = null;
            C2GO c2goA00 = C2GL.A00(c479229a.A06);
            c2goA00.A2J(false);
            c2goA00.A28("android.widget.Button");
            c2goA00.A2L(str);
            c2goA00.A2P(this.A04);
            c1gbA0C = c2goA00.A2N();
        }
        return AbstractC22352AkD.A0V(c1gbA0C, c03rArrA1Q, c03rArr);
    }
}
