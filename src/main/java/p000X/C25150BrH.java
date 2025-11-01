package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$dimen.C01882;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BrH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25150BrH extends C1H4 {
    public static final CallerContext A02 = CallerContext.A0B("AvatarQuickRepliesComponent");
    public final List A00;
    public final Function1 A01;

    public C25150BrH(List list, Function1 function1) {
        C18P.A1I(list, function1);
        this.A00 = list;
        this.A01 = function1;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C53F c53fA0G;
        C24750yX.A0G(c479229a, 0);
        List<C22642Ap4> list = this.A00;
        if (list.isEmpty()) {
            return null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        int i = (int) ((-AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f190084)) * 0.2d);
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strA0Z = AbstractC10760Rg.A0Z("AvatarQuickReply", ((C22642Ap4) it.next()).A02.A07);
            EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
            C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, strA0Z);
            AbstractC22352AkD.A1L(c51932RwA00);
            c51932RwA00.A01(0.0f);
            AbstractC165607oQ.A1R(c51932RwA00, 200);
            C51932Rw c51932RwA0L = AbstractC22357AkI.A0L(enumC51922Rv, strA0Z);
            c51932RwA0L.A04(new C125505vU(C0RG.A01, i));
            c51932RwA0L.A02 = new C51912Ru(150.0d, 8.0d);
            arrayListA1R.add(AbstractC22357AkI.A0K(c51932RwA00, c51932RwA0L));
        }
        C2S4[] c2s4Arr = (C2S4[]) arrayListA1R.toArray(new C2S4[0]);
        C2S1.A00(c479229a, new C123295rH((AbstractC51872Rq[]) Arrays.copyOf(c2s4Arr, c2s4Arr.length), 75));
        C29Y c29y = C29X.A02;
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA0a = AbstractC22362AkN.A0a(null, AbstractC165607oQ.A0t(num, c28u, 1), num, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        for (C22642Ap4 c22642Ap4 : list) {
            Uri uri = c22642Ap4.A00;
            if (uri != null) {
                C53G c53gA0E = AbstractC165607oQ.A0E();
                c53gA0E.A0J = true;
                c53fA0G = AbstractC22352AkD.A0G(c53gA0E);
            } else {
                uri = c22642Ap4.A01;
                c53fA0G = C53F.A0P;
            }
            C29X c29xA0K = AbstractC22361AkM.A0K(AbstractC22362AkN.A0e(AbstractC22362AkN.A0Z(null, AbstractC22353AkE.A0n(0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f19001f)), 0, AbstractC480029j.A02(c2h4A0V)), c2h4A0V, C01882._name_removed__res_0x7f190084, 0), 0);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C22641Ap3 c22641Ap3 = c22642Ap4.A02;
            C29X c29xA0P = AbstractC22361AkM.A0P(AbstractC165627oS.A0X(c41681s62, c29xA0K, EnumC51922Rv.LOCAL, AbstractC10760Rg.A0Z("AvatarQuickReply", c22641Ap3.A07)), C22660ApM.A00(c22642Ap4, this, 17));
            String str = c22641Ap3.A05.A01;
            if (str == null) {
                str = "";
            }
            C29X c29xA0U = AbstractC165637oT.A0U(c29xA0P, AbstractC480029j.A09(c2h4A0V, str, 2132018996), 0);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V2);
            c53eA0L.A2P(uri);
            c53eA0L.A2R(c53fA0G);
            c53eA0L.A2T(A02);
            c53eA0L.A0K();
            AbstractC22358AkJ.A1C(AbstractC22352AkD.A0F(c53eA0L), c41681s62, c2h4A0V2, c2h4A0V, c29xA0U);
        }
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA0a);
    }
}
