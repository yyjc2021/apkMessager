package p000X;

import android.content.Context;
import android.graphics.Typeface;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BnJ */
/* loaded from: classes6.dex */
public final class C24904BnJ extends C1H4 {
    public final String A00;
    public final String A01;
    public final Function1 A02;

    public C24904BnJ(String str, String str2, Function1 function1) {
        C24750yX.A0G(str, 1);
        this.A00 = str;
        this.A01 = str2;
        this.A02 = function1;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.FLEX_START;
        EnumC25949CKv enumC25949CKv = EnumC25949CKv.WRAP;
        C41681s6 c41681s6 = c479229a.A06;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String strA0Z = AbstractC10760Rg.A0Z(this.A00, ": ");
        Context context = c41681s6.A0C;
        C41611rx c41611rx = C41601rw.A02;
        int iA02 = c41611rx.A02(context);
        Typeface typefaceA01 = C43911wQ.A01(context, C0RG.A0N);
        long j = AbstractC26703CiB.A02;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s6, strA0Z, 0, iA02);
        C41731sB c41731sB = c41681s6.A0E;
        C24750yX.A0C(c41731sB);
        AbstractC165627oS.A1M(c2imA0Y, c41731sB, 0, j);
        AbstractC165647oU.A0t(typefaceA01, c2imA0Y, c41731sB, jA04);
        c2imA0Y.A30(null);
        AbstractC22364AkP.A14(c2imA0Y, true);
        c2imA0Y.A32(null);
        AbstractC165647oU.A17(c2imA0Y, C2H6.A00(c41731sB, jA04), true, false);
        arrayListA0t.add(AbstractC165607oQ.A0i(null, c2imA0Y));
        String str = this.A01;
        int iA022 = c41611rx.A02(context);
        C29Y c29y = C29X.A02;
        C29X c29xA0P = AbstractC22361AkM.A0P(null, this.A02);
        Typeface typeface = Typeface.DEFAULT;
        C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s6, str, 0, iA022);
        AbstractC165627oS.A1M(c2imA0Y2, c41731sB, 0, j);
        AbstractC165647oU.A0t(typeface, c2imA0Y2, c41731sB, jA04);
        c2imA0Y2.A30(null);
        AbstractC165647oU.A18(c2imA0Y2, false);
        c2imA0Y2.A32(null);
        AbstractC165647oU.A17(c2imA0Y2, C2H6.A00(c41731sB, jA04), true, false);
        arrayListA0t.add(AbstractC165627oS.A0Z(c29xA0P, c2imA0Y2));
        return new AnonymousClass271(null, c28u, null, enumC25949CKv, null, arrayListA0t, false);
    }
}
