package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.emoji.model.EmojiSet;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bk9 */
/* loaded from: classes6.dex */
public final class C24708Bk9 extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public FbUserSession A03;
    public EmojiSet A04;
    public C4H5 A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int iA00 = AbstractC22359AkK.A00(c479229a, C29675DwU.A00(this, 44), AbstractC22352AkD.A1b(c479229a));
        int i = this.A01;
        Integer numValueOf = Integer.valueOf(i);
        List list = (List) C2J4.A00(c479229a, new C22457Alx(iA00, 27, this), new Object[]{numValueOf, this.A04.A03.A01});
        int iA002 = AbstractC22359AkK.A00(c479229a, new C187348rc(8, c479229a, list, this), AnonymousClass001.A1a(numValueOf, list.size()));
        Function0 function0A00 = AbstractC76923hg.A00(c479229a, C29675DwU.A00(this, 43));
        C28u c28u = C28u.FLEX_START;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(AbstractC165637oT.A0P(null, C0RG.A00, 0), C0RG.A15, 0, AbstractC22352AkD.A05(iA002));
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s62 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120895ms c120895ms = new C120895ms(c41681s62);
        C120895ms.A04(c120895ms, list, C29942E2j.A00, new C36627Hac(3, function0A00, this));
        c2h4A0V.A00(new C120995n2(c4fk, null, null, null, null, c29xA00, null, AnonymousClass657.A03(c41681s62, c77983jn, null, null, null, 1, Integer.MIN_VALUE, AbstractC165617oR.A02(c2h4A0V, jA04), i, z, true), c120895ms.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false));
        return C2H5.A0P(c41681s6, c2h4A0V, c28u);
    }
}
