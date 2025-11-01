package p000X;

import android.content.Context;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IPJ extends C1H4 {
    public static final long A04 = AbstractC165627oS.A0G();
    public static final long A05 = AbstractC165637oT.A0A(16.0f);
    public String A00;
    public List A01;
    public Set A02;
    public Function1 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        EnumC25949CKv enumC25949CKv = EnumC25949CKv.WRAP;
        C41681s6 c41681s6 = c479229a.A06;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String str = this.A00;
        Context contextA00 = C41681s6.A00(c41681s6);
        int iA02 = C41601rw.A02.A02(contextA00);
        Typeface typefaceA01 = C43911wQ.A01(contextA00, C0RG.A0C);
        long j = A05;
        C29Y c29y = C29X.A02;
        long j2 = A04;
        C29X c29xA0X = AbstractC22362AkN.A0X(null, AbstractC22354AkF.A0o(0, j2), 0, j2);
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s6, str, 0, iA02);
        C41731sB c41731sB = c41681s6.A0E;
        C24750yX.A0C(c41731sB);
        AbstractC165627oS.A1M(c2imA0Y, c41731sB, 0, j);
        AbstractC165647oU.A0t(typefaceA01, c2imA0Y, c41731sB, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC165647oU.A17(c2imA0Y, AbstractC36436HSr.A0C(c2imA0Y, c41731sB, jA04), true, false);
        AbstractC36440HSv.A17(c29xA0X, c2imA0Y, arrayListA0t);
        C28u c28u = C28u.FLEX_START;
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            Set set = this.A02;
            Function1 function1 = this.A03;
            long j3 = IP1.A03;
            AbstractC93764aE.A0j(1, strA0h, set, function1);
            IP1 ip1 = new IP1();
            ip1.A00 = strA0h;
            ip1.A01 = set;
            ip1.A02 = function1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t2.add(ip1);
        }
        arrayListA0t.add(new AnonymousClass271(null, c28u, null, enumC25949CKv, null, arrayListA0t2, false));
        return new C26T(null, null, null, enumC25949CKv, null, arrayListA0t, false);
    }
}
