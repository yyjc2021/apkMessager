package p000X;

import android.content.res.Resources;
import android.graphics.Color;
import android.text.Spanned;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import java.util.List;

/* renamed from: X.Bet, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24382Bet extends C1H4 {
    public FbUserSession A00;
    public MemoryViewModel A01;
    public D9D A02;
    public MigColorScheme A03;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        int iA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0K = AbstractC165637oT.A0K(null, AbstractC165607oQ.A0s(C0RG.A1O, iA1b, AbstractC22358AkJ.A08()), iA1b, AbstractC22357AkI.A07());
        Object objA00 = C29680DwZ.A00(c479229a, this, new Object[iA1b], 37);
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA0K, num, objA00, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MemoryViewModel memoryViewModel = this.A01;
        String strA0w = memoryViewModel.A0G;
        if (strA0w.length() == 0) {
            List list = memoryViewModel.A0I;
            if (!list.isEmpty()) {
                strA0w = C18N.A0w(list, iA1b);
                String str = list.size() > 1 ? list.get(1) : "";
                Object obj = list.size() > 2 ? list.get(2) : "";
                int size = list.size();
                if (size != 1) {
                    if (size != 2) {
                        Resources resourcesA09 = AbstractC165607oQ.A09(c2h4A0V.A00);
                        if (size != 3) {
                            strA0w = resourcesA09.getQuantityString(R.plurals._name_removed__res_0x7f12010f, 2, C18O.A1a(strA0w, str, AbstractC22353AkE.A05(list, 2)));
                            C24750yX.A0F(strA0w);
                        } else {
                            strA0w = resourcesA09.getString(2132034251, strA0w, str, obj);
                        }
                    } else {
                        strA0w = AbstractC165607oQ.A09(c2h4A0V.A00).getQuantityString(R.plurals._name_removed__res_0x7f12010f, 1, strA0w, str);
                    }
                    C24750yX.A0C(strA0w);
                }
            }
        }
        C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        long jA06 = AbstractC165617oR.A06();
        Integer num2 = C0RG.A06;
        C29X c29xA0L = AbstractC165637oT.A0L(c29xA00, AbstractC165607oQ.A0s(num2, iA1b, jA06), iA1b, jA06);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C56812gb c56812gb = new C56812gb(this.A01.A0J, null);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A03;
        Float fValueOf = Float.valueOf(24.0f);
        int iArgb = Color.argb(1, iA1b, iA1b, iA1b);
        C28u c28u = C28u.CENTER;
        c2h4A0V3.A00(new C56822gc(fbUserSession, AbstractC22360AkL.A0U(AbstractC165637oT.A0R(C61692qy.A01(null, num, c28u, 1), C0RG.A0u, 2, iA1b), C0RG.A0C, 1), migColorScheme, c56812gb, fValueOf, null, null, null, 3, iArgb, true, true));
        C29X c29xA002 = C61682qx.A00(null, C0RG.A1G, iA1b, jA06);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        if (strA0w.length() > 0) {
            C41681s6 c41681s65 = c2h4A0V4.A00;
            C2HE c2heA05 = C2H9.A05(c41681s65, iA1b);
            c2heA05.A0T();
            Spanned spannedA00 = C0WA.A00(AbstractC165607oQ.A09(c41681s65), new String[]{strA0w}, 2132025544);
            C24750yX.A0C(spannedA00);
            c2heA05.A2q(spannedA00);
            c2heA05.A2g(2);
            c2heA05.A2Z();
            c2heA05.A2U();
            c2heA05.A0F();
            c2heA05.A2f(5.0f);
            c2heA05.A2l(C29W.A08);
            AbstractC22358AkJ.A1H(c2h4A0V4, this.A03, c2heA05);
        }
        C29X c29xA0P = AbstractC22362AkN.A0P(null, 0.0d, iA1b);
        C41681s6 c41681s66 = c2h4A0V4.A00;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s66);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C41681s6 c41681s67 = c2h4A0V5.A00;
        C2GG c2ggA05 = C2GF.A05(c41681s67);
        c2ggA05.A2T(c45761zkA0O.A09(EnumC34131dQ.A7J));
        AbstractC22354AkF.A1C(c2ggA05, this.A03);
        c2ggA05.A0a(24.0f);
        C2HE c2heA0e = AbstractC22353AkE.A0e(AbstractC165617oR.A0C(c2ggA05), c41681s67, c2h4A0V5, iA1b);
        c2heA0e.A0T();
        c2heA0e.A2q(AbstractC22354AkF.A0y(AbstractC22358AkJ.A0O(), num2, this.A01.A06));
        c2heA0e.A2g(1);
        c2heA0e.A2Z();
        c2heA0e.A2U();
        c2heA0e.A2f(5.0f);
        c2heA0e.A1o(c28u);
        AbstractC22358AkJ.A1H(c2h4A0V5, this.A03, c2heA0e);
        AbstractC165627oS.A1I(C2H5.A0Y(c41681s66, c2h4A0V5, c29xA0P), c41681s64, c2h4A0V4, c2h4A0V3, c29xA002);
        c2h4A0V2.A00(C2H5.A0T(c41681s63, c2h4A0V3));
        c2h4A0V.A00(C2H5.A05(c41681s62, c2h4A0V2, c29xA0L));
        FbUserSession fbUserSession2 = this.A00;
        MigColorScheme migColorScheme2 = this.A03;
        MemoryViewModel memoryViewModel2 = this.A01;
        D9D d9d = this.A02;
        long j = C25162BrT.A04;
        C24750yX.A0G(fbUserSession2, 1);
        C24750yX.A0G(migColorScheme2, 2);
        C18O.A1M(memoryViewModel2, 3, d9d);
        C25162BrT c25162BrT = new C25162BrT();
        c25162BrT.A00 = fbUserSession2;
        c25162BrT.A03 = migColorScheme2;
        c25162BrT.A01 = memoryViewModel2;
        c25162BrT.A02 = d9d;
        return AbstractC22358AkJ.A0S(c25162BrT, c41681s6, c2h4A0V, c29xA01);
    }
}
