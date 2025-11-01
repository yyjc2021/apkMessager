package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* renamed from: X.IMz */
/* loaded from: classes8.dex */
public final class C38480IMz extends C1H4 {
    public Context A00;
    public C273418w A01;
    public String A02;
    public String A03;
    public String A04;
    public List A05;

    /* JADX WARN: Removed duplicated region for block: B:87:0x0089  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        String strA06;
        C24750yX.A0G(c479229a, 0);
        String str = this.A03;
        C40602JKt c40602JKt = null;
        if (str.length() != 0) {
            String str2 = this.A02;
            if (str2.length() != 0) {
                C70473Ld c70473Ld = (C70473Ld) AbstractC272018e.A05(131570);
                C03G c03gA0x = AbstractC22352AkD.A0x();
                c03gA0x.element = "";
                C03G c03gA0x2 = AbstractC22352AkD.A0x();
                for (C78023jr c78023jr : this.A05) {
                    if (c78023jr.A00.equals(str) && c78023jr.A01.equals(str2)) {
                        c03gA0x2.element = c78023jr;
                        long jA00 = c78023jr.A00();
                        int i = (int) ((jA00 >>> 48) & 63);
                        if (i == 0) {
                            strA06 = c70473Ld.A06(jA00);
                            C24750yX.A0C(strA06);
                            c03gA0x.element = strA06;
                        } else {
                            if (i == 1) {
                                strA06 = String.valueOf(c70473Ld.A08(jA00));
                            } else if (i == 2) {
                                strA06 = String.valueOf(c70473Ld.A04(jA00));
                            } else if (i != 3 && i == 4) {
                                strA06 = String.valueOf(c70473Ld.A02(jA00));
                            }
                            c03gA0x.element = strA06;
                        }
                    }
                }
                C2JG c2jgA00 = C2JB.A00(c479229a, new C55321RfK(c03gA0x2, 41));
                C2JG c2jgA002 = C2JB.A00(c479229a, new HTR(12, c03gA0x, this));
                C41681s6 c41681s6 = c479229a.A06;
                FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                C41681s6 c41681s62 = c2h4A0V.A00;
                I1F i1fA00 = JCK.A00(c41681s62);
                i1fA00.A0u(str2);
                i1fA00.A0t(AbstractC10760Rg.A0Z("Expected: ", this.A04));
                i1fA00.A0v(AbstractC165627oS.A1Y(c2jgA002) ? null : !AbstractC165627oS.A1Y(c2jgA00) ? "Unknown MC" : AbstractC10760Rg.A0Z("Current: ", (String) c03gA0x.element));
                C41550JjS c41550JjS = C41550JjS.A00;
                SY2 sy2 = !AbstractC165627oS.A1Y(c2jgA00) ? SY2.A59 : AbstractC165627oS.A1Y(c2jgA002) ? SY2.A5E : SY2.A6c;
                EnumC41571rt enumC41571rt = !AbstractC165627oS.A1Y(c2jgA00) ? EnumC41571rt.A2T : AbstractC165627oS.A1Y(c2jgA002) ? EnumC41571rt.A1G : EnumC41571rt.A0z;
                C24750yX.A0G(c41550JjS, 1);
                AbstractC42040JuP.A0F(sy2, i1fA00, enumC41571rt, c41681s62);
                if (AbstractC165627oS.A1Y(c2jgA00) && !AbstractC165627oS.A1Y(c2jgA002)) {
                    I0O i0oA04 = AbstractC42040JuP.A04(c41681s62);
                    i0oA04.A0t("Override");
                    AbstractC42040JuP.A0H(i0oA04, new C22419AlJ(2, this, fbUserSessionA0G, c03gA0x2, c2jgA002, c70473Ld));
                    c40602JKt = new C40602JKt(i0oA04);
                }
                i1fA00.A05 = c40602JKt;
                AbstractC42040JuP.A0C(JIO.A00, i1fA00, c2h4A0V);
                return C2H5.A03(c41681s6, c2h4A0V);
            }
        }
        return null;
    }
}
