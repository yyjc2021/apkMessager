package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BfD */
/* loaded from: classes6.dex */
public final class C24402BfD extends C1H4 {
    public FbUserSession A00;
    public C57162hE A01;
    public MigColorScheme A02;
    public Function1 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        List list = (List) C2J4.A00(c479229a, C29421DsM.A00, AbstractC22352AkD.A1b(c479229a));
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        long jA08 = AbstractC22359AkK.A08(enumC45451zD);
        Integer num = C0RG.A06;
        C29X c29xA0F = AbstractC22362AkN.A0F(C61682qx.A00(null, num, 0, jA08));
        long jA0A = AbstractC22357AkI.A0A();
        Integer num2 = C0RG.A1O;
        C29X c29xA00 = C61682qx.A00(c29xA0F, num2, 0, jA0A);
        Integer num3 = C0RG.A00;
        C29X c29xA002 = C61672qw.A00(c29xA00, num3, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C6G4 c6g4A05 = C6G3.A05(c41681s62);
        c6g4A05.A0q(100.0f);
        MigColorScheme migColorScheme = this.A02;
        c6g4A05.A2X(migColorScheme.BHB());
        AbstractC22355AkG.A1Q(c6g4A05, migColorScheme);
        c6g4A05.A2U(AbstractC165607oQ.A02(enumC45451zD));
        c6g4A05.A2S(24.0f);
        FbUserSession fbUserSession = this.A00;
        C57162hE c57162hE = this.A01;
        User userA0Y = C18P.A0Y();
        long jA07 = AbstractC22359AkK.A07();
        long jA05 = C18O.A05(EnumC45451zD.A04);
        long jA0E = AbstractC165627oS.A0E();
        C29X c29xA003 = C61682qx.A00(C61682qx.A00(null, num, 0, jA07), num2, 0, jA05);
        Integer num4 = C0RG.A03;
        C29X c29xA0M = AbstractC22361AkM.A0M(c29xA003, AbstractC165607oQ.A0s(num4, 0, jA0E), num3, 100.0f, 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA004 = C61672qw.A00(AbstractC22362AkN.A0c(null, EnumC45451zD.A07, num4, 0), num3, 100.0f, 0);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        String strA06 = userA0Y.A06();
        if (strA06 == null) {
            strA06 = "";
        }
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(strA06);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C53E c53eA06 = AbstractC22354AkF.A06(uriA04, c41681s64);
        AbstractC22357AkI.A1D(c53eA06);
        C53G c53gA0Q = AbstractC165627oS.A0Q();
        c53gA0Q.A04(c45761zkA0O.A04(EnumC34131dQ.A02));
        AbstractC22358AkJ.A19(c53eA06, c53gA0Q, C53V.A05);
        AbstractC22354AkF.A1F(c53eA06, "PromptAddResponseCardComponent");
        C18O.A13(c53eA06, enumC45451zD, AnonymousClass277.END);
        AbstractC165627oS.A1E(c53eA06, c2h4A0V3);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s64, false);
        c2heA0o.A2q(userA0Y.A0a.displayName);
        c2heA0o.A2p(this.A02);
        AbstractC22352AkD.A1O(c2heA0o);
        c2heA0o.A2U();
        AbstractC93744aC.A1H(c2h4A0V3, c2heA0o);
        c2h4A0V2.A00(C2H5.A0f(c41681s63, c2h4A0V3, c29xA004));
        C24073BZu c24073BZuA06 = C24073BZu.A06(fbUserSession, c41681s63);
        c24073BZuA06.A2X(this.A02);
        c24073BZuA06.A2a(list);
        C25502Bxe c25502Bxe = c24073BZuA06.A01;
        c25502Bxe.A02 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
        c25502Bxe.A01 = 6;
        c24073BZuA06.A2R(2);
        c24073BZuA06.A2Q(4);
        c24073BZuA06.A2b(true);
        c24073BZuA06.A2Z(AbstractC480029j.A08(c2h4A0V2, 2132031119));
        c24073BZuA06.A2P(140);
        c24073BZuA06.A0q(100.0f);
        c24073BZuA06.A1m(c57162hE);
        c24073BZuA06.A1c(AbstractC165607oQ.A0b(new C22667ApT(13, c2h4A0V2, this, c57162hE)));
        C24073BZu.A0B(c24073BZuA06, C22404Al4.A0B(this, 37));
        c2h4A0V2.A00(c24073BZuA06.A2N());
        c6g4A05.A2d(C2H5.A06(c41681s62, c2h4A0V2, c29xA0M));
        return AbstractC165607oQ.A0Y(c6g4A05.A2N(), c41681s6, c2h4A0V, c29xA002);
    }
}
