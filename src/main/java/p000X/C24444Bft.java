package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bft */
/* loaded from: classes6.dex */
public final class C24444Bft extends C1H4 {
    public Uri A00;
    public FbUserSession A01;
    public Function0 A02;
    public Function0 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Uri uri = this.A00;
        if (uri == null) {
            return null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6, 66203);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        long jA0B = AbstractC165627oS.A0B();
        C29X c29xA0P = AbstractC165637oT.A0P(AbstractC22362AkN.A0M(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(0, jA0B), 0, jA0B), 56.0d, 0), C0RG.A00, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C22884AtG c22884AtG = new C22884AtG(c41681s62, new C22885AtH());
        FbUserSession fbUserSession = this.A01;
        C22885AtH c22885AtH = c22884AtG.A01;
        c22885AtH.A00 = fbUserSession;
        BitSet bitSet = c22884AtG.A02;
        bitSet.set(1);
        c22885AtH.A01 = C29T.A08;
        bitSet.set(2);
        c22885AtH.A02 = C29T.A0C;
        bitSet.set(3);
        c22885AtH.A03 = migColorSchemeA0d;
        bitSet.set(0);
        c22885AtH.A04 = AbstractC22352AkD.A0p(c22884AtG, 2132033523);
        bitSet.set(4);
        c2h4A0V.A00(c22884AtG.A2N());
        C53E c53eA06 = C53C.A06(c41681s62);
        c53eA06.A0e(256.0f);
        c53eA06.A0c(256.0f);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A01(InterfaceC84623wX.A02);
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        c53eA06.A0y(40.0f);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(uri.toString());
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c53eA06.A2P(uriA04);
        c53eA06.A28("android.widget.ImageView");
        c53eA06.A17(2132033523);
        AbstractC22356AkH.A1B(c53eA06, c2h4A0V);
        C22935Au7 c22935Au7A05 = C22936Au8.A05(c41681s62);
        c22935Au7A05.A2Q(migColorSchemeA0d);
        c22935Au7A05.A2P(2132020697);
        c22935Au7A05.A1o(c28u);
        c22935Au7A05.A01.A01 = new DS1(this, 6);
        c22935Au7A05.A1o(c28u);
        c22935Au7A05.A0y(40.0f);
        c22935Au7A05.A0x(4.0f);
        c2h4A0V.A00(c22935Au7A05.A2N());
        C22934Au6 c22934Au6A05 = C22933Au5.A05(c41681s62);
        c22934Au6A05.A2R(migColorSchemeA0d);
        c22934Au6A05.A2P(2132019765);
        c22934Au6A05.A1o(c28u);
        c22934Au6A05.A2Q(new ViewOnClickListenerC27913DEm(this, 15));
        c22934Au6A05.A1o(c28u);
        c22934Au6A05.A0z(4.0f);
        return AbstractC165607oQ.A0Z(c22934Au6A05.A2N(), c41681s6, c2h4A0V, c29xA0P);
    }
}
