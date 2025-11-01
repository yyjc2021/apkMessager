package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BsC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25200BsC extends C1H4 {
    public static final CallerContext A0G = CallerContext.A0B("AiBotPickerChatHistoryItemComponent");
    public int A00;
    public int A01;
    public long A02;
    public Uri A03;
    public C2ON A04;
    public CNF A05;
    public FbUserSession A06;
    public CZN A07;
    public MigColorScheme A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;

    private final C2H9 A05(InterfaceC881248q interfaceC881248q, C29V c29v, C29T c29t, String str) {
        if (str == null) {
            return null;
        }
        C2HE c2heA0X = AbstractC22364AkP.A0X(interfaceC881248q);
        c2heA0X.A2p(this.A08);
        c2heA0X.A2q(str);
        c2heA0X.A2o(c29t);
        c2heA0X.A2n(c29v);
        c2heA0X.A0G();
        c2heA0X.A2g(1);
        c2heA0X.A0e(70.0f);
        c2heA0X.A2R();
        AbstractC165617oR.A1G(c2heA0X, EnumC45451zD.A09);
        return c2heA0X.A2N();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA00 = C273318u.A00(82349);
        C29Y c29y = C29X.A02;
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC22360AkL.A0W(AbstractC22363AkO.A0Q(C61692qy.A01(AbstractC22363AkO.A0I(AbstractC165637oT.A0V(num, c28u, 1), EnumC45451zD.A03, 0), C0RG.A0C, false, 2), num, 100.0f, 0), C22403Al3.A02(this, c273418wA00, 15), 2), num, C22403Al3.A02(this, c273418wA00, 16));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C53F c53fA0C = AbstractC22362AkN.A0C();
        C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V);
        c53eA0L.A2P(this.A03);
        c53eA0L.A0L();
        c53eA0L.A0V(1.0f);
        c53eA0L.A2R(c53fA0C);
        c53eA0L.A2T(A0G);
        c53eA0L.A0a(70.0f);
        c53eA0L.A0p(70.0f);
        c53eA0L.A1o(c28u);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        AbstractC165617oR.A1E(c53eA0L, enumC45451zD);
        AbstractC165617oR.A1I(c53eA0L, enumC45451zD);
        AbstractC165627oS.A1E(c53eA0L, c2h4A0V);
        c2h4A0V.A00(A05(c2h4A0V, C29V.A09, C29T.A03, this.A0F));
        return AbstractC165607oQ.A0Y(A05(c2h4A0V, C29V.A0B, C29T.A04, this.A0A), c41681s6, c2h4A0V, c29xA0Y);
    }
}
