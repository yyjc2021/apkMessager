package p000X;

import android.content.Context;
import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bjw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24695Bjw extends C1H4 {
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public ThreadKey A02;
    public S2B A03;
    public Function0 A04;
    public boolean A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C22540AnK.A01(this, 34));
        boolean z = this.A06;
        C2JG c2jgA00 = C2JB.A00(c479229a, C22605AoO.A01(c479229a, z ? 17 : 18));
        if (z) {
            Context contextA00 = C41681s6.A00(c479229a.A06);
            ThreadKey threadKey = this.A02;
            if (threadKey != null) {
                ((C27647CzI) AbstractC272018e.A07(contextA00, 81979)).A05(threadKey, new C22538AnI(37, c2jgA00, c479229a));
            }
        }
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A07, 0, C18O.A05(EnumC45451zD.A07));
        C28u c28u = C28u.FLEX_END;
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA00, num, c28u, 1);
        long jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190040);
        Integer num2 = C0RG.A0B;
        C29X c29xA0Y = AbstractC165627oS.A0Y(C61682qx.A00(c29xA01, num2, 0, jA05), C0RG.A0Y, function1A01);
        C29X c29xA0P = AbstractC22361AkM.A0P(this.A05 ? AbstractC22361AkM.A0N(C61692qy.A01(c29xA0Y, num, c28u, 1), c479229a, num2, C01882._name_removed__res_0x7f190009, 0) : C61682qx.A00(C61692qy.A01(c29xA0Y, num, C28u.FLEX_START, 1), C0RG.A09, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190043)), C22540AnK.A01(this, 33));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int iBOV = this.A01.BOV();
        String strA0q = AbstractC22352AkD.A0q(c2jgA00);
        long jA052 = AbstractC480029j.A05(c2h4A0V, AbstractC49822Hj.A03(C29T.A05).textSizeResId);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V.A00, strA0q, 0, iBOV);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 1, jA052);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V, c2imA0Y, jA04), true, false);
        AbstractC165627oS.A1K(c2h4A0V, c2imA0Y);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0P);
    }
}
