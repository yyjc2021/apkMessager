package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bix */
/* loaded from: classes6.dex */
public final class C24634Bix extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C29X A02;
    public C26993Cmv A03;
    public MigColorScheme A04;
    public String[] A05;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA0Y;
        String str;
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A01;
        C24750yX.A0G(fbUserSession, 1);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 66588);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC22355AkG.A0q(c479229a, 66204);
        C0M4 c0m4 = ((C169507w4) C272118f.A01(68152)).A01.A00;
        Object obj = c0m4.get();
        C02P c02p = C02P.A0Q;
        String str2 = "";
        if (C18O.A1W(obj, c02p)) {
            String strA08 = AbstractC480029j.A08(c479229a, 2132021245);
            String[] strArr = this.A05;
            strA0Y = AbstractC18140lj.A0Y(strA08, "#", strArr[0]);
            int iA08 = AbstractC18130li.A08(strA08, "#", 0, false);
            Drawable drawableB8g = ((InterfaceC22346Ak7) c29931LmA0L.get()).B8g(AbstractC480329m.A00(c479229a), new Reaction(strArr[0], C0RG.A00));
            str = str2;
            str = str2;
            if (iA08 >= 0 && drawableB8g != null) {
                Context contextA00 = AbstractC480329m.A00(c479229a);
                SpannableString spannableString = new SpannableString(strA08);
                int iA02 = C0CS.A02(contextA00, 14.0f);
                drawableB8g.setBounds(0, 0, iA02, iA02);
                spannableString.setSpan(new ImageSpan(drawableB8g), iA08, iA08 + 1, 33);
                str = spannableString;
            }
        } else {
            strA0Y = "";
            str = str2;
        }
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        C41681s6 c41681s6 = c479229a.A06;
        C29X c29xA00 = AbstractC22362AkN.A0N(null, AbstractC22358AkJ.A04(c41681s6.A0C) == 1 ? 60 : 0, 0).A00(this.A02);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C25437Bwb c25437Bwb = new C25437Bwb();
        C24019BXs c24019BXs = new C24019BXs(c25437Bwb, c41681s62, 0, 0);
        String[] strArr2 = {"colorScheme", "fbUserSession", "listener", "reactions", "selectedReaction"};
        c24019BXs.A03 = strArr2;
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c24019BXs.A02 = bitSetA1D;
        c24019BXs.A01 = c25437Bwb;
        c24019BXs.A00 = c41681s62;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25437Bwb.A01 = fbUserSession;
        bitSetA1D.set(1);
        c25437Bwb.A03 = this.A04;
        bitSetA1D.set(0);
        c25437Bwb.A04 = this.A05;
        bitSetA1D.set(3);
        c25437Bwb.A00 = this.A00;
        bitSetA1D.set(4);
        c25437Bwb.A02 = this.A03;
        AbstractC93744aC.A1G(c24019BXs, bitSetA1D, strArr2, 2, 5);
        c2h4A0V.A00(c24019BXs.A01);
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132021244);
        C29T c29t = C29T.A05;
        C29V c29v = C29V.A09;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
        long jA06 = AbstractC165617oR.A06();
        Integer num2 = C0RG.A06;
        C29X c29xA0W = AbstractC22362AkN.A0W(c29xA01, AbstractC165607oQ.A0s(num2, 0, jA06), 0, jA06);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA0W, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA082, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        return AbstractC165607oQ.A0a(c0m4.get() == c02p ? new C2H1(alignment, truncateAt, interfaceC90634Ku, null, AbstractC165637oT.A0K(C61692qy.A01(null, num, c28u, 1), AbstractC165607oQ.A0s(num2, 0, jA06), 0, jA06), null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str, null, strA0Y, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false) : null, c41681s6, c2h4A0V, c29xA00);
    }
}
