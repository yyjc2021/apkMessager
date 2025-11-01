package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Lo */
/* loaded from: classes5.dex */
public final class C195939Lo extends C1H4 {
    public FbUserSession A00;
    public C273418w A01;
    public InterfaceC22207Ahi A02;
    public C206579qx A03;
    public ImmutableList A04;
    public boolean A05;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA0Y;
        String str;
        C24750yX.A0G(c479229a, 0);
        String strA08 = AbstractC480029j.A08(c479229a, 2132031396);
        ImmutableList immutableList = this.A04;
        String str2 = "";
        if (immutableList.isEmpty()) {
            strA0Y = "";
            str = str2;
        } else {
            strA0Y = AbstractC18140lj.A0Y(strA08, "#", ((Reaction) immutableList.get(0)).A01);
            int iA08 = AbstractC18130li.A08(strA08, "#", 0, false);
            Drawable drawableAlc = ((C2IP) C273418w.A0D(this.A01)).Alc(((Reaction) immutableList.get(0)).A01, AbstractC143086mX.A01);
            str = str2;
            str = str2;
            if (iA08 >= 0 && drawableAlc != null) {
                Context contextA00 = AbstractC480329m.A00(c479229a);
                SpannableString spannableString = new SpannableString(strA08);
                int iA02 = C0CS.A02(contextA00, 14.0f);
                drawableAlc.setBounds(0, 0, iA02, iA02);
                spannableString.setSpan(new ImageSpan(drawableAlc), iA08, iA08 + 1, 33);
                str = spannableString;
            }
        }
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        C41681s6 c41681s6 = c479229a.A06;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A07, 0, AbstractC165617oR.A0A(c41681s6.A0C).orientation == 1 ? AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190027) : AbstractC480029j.A05(c479229a, 0));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        InterfaceC22207Ahi interfaceC22207Ahi = this.A02;
        C206579qx c206579qx = this.A03;
        boolean z = this.A05;
        AbstractC165637oT.A11(1, fbUserSession, interfaceC22207Ahi, c206579qx);
        C24567Bhs c24567Bhs = new C24567Bhs();
        c24567Bhs.A00 = fbUserSession;
        c24567Bhs.A01 = interfaceC22207Ahi;
        c24567Bhs.A03 = immutableList;
        c24567Bhs.A02 = c206579qx;
        c24567Bhs.A04 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24567Bhs);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String strA082 = AbstractC480029j.A08(c2h4A0V2, 2132031397);
        long jA03 = AbstractC480029j.A03(c2h4A0V2);
        long jA032 = AbstractC480029j.A03(c2h4A0V2);
        Integer num = C0RG.A06;
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(null, num, 0, jA03), C0RG.A1O, 0, jA032);
        long jA0A = AbstractC165637oT.A0A(14.0f);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0h = AbstractC165607oQ.A0h(c2h4A0V2.A00, strA082, 0);
        c2imA0h.A2z(null);
        c2imA0h.A2o(-1);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0h, 0, jA0A);
        AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0h, jA04);
        c2imA0h.A30(null);
        AbstractC165647oU.A18(c2imA0h, false);
        AbstractC165647oU.A17(c2imA0h, AbstractC165627oS.A07(c2h4A0V2, c2imA0h, jA04), true, false);
        AbstractC165637oT.A14(null, c2h4A0V2, c29xA002, c2imA0h);
        c2h4A0V.A00(C2H5.A0V(c41681s62, c2h4A0V2));
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA0U = AbstractC165637oT.A0U(C61692qy.A01(AbstractC165637oT.A0K(null, AbstractC165607oQ.A0s(num, 0, AbstractC480029j.A03(c2h4A0V3)), 0, AbstractC480029j.A03(c2h4A0V3)), C0RG.A00, c28u, 1), strA0Y, 0);
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V3.A00, str, 0, -1);
        AbstractC165637oT.A1D(c2h4A0V3, c2imA0Y, 0, jA0A);
        AbstractC165647oU.A0r(typeface, c2h4A0V3, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V3, c2imA0Y, jA04), true, false);
        AbstractC165637oT.A14(null, c2h4A0V3, c29xA0U, c2imA0Y);
        return AbstractC165607oQ.A0a(C2H5.A0V(c41681s62, c2h4A0V3), c41681s6, c2h4A0V, c29xA00);
    }
}
