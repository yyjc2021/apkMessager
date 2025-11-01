package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public abstract class D0V {
    public static final C26T A00(C1GB c1gb, C1GB c1gb2, C479229a c479229a, MigColorScheme migColorScheme, Function1 function1) {
        C24750yX.A0G(migColorScheme, 1);
        C29Y c29y = C29X.A02;
        C29X c29xA0I = AbstractC22361AkM.A0I(AbstractC165637oT.A0V(C0RG.A00, AbstractC165607oQ.A0f(migColorScheme.BHB()), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c1gb, c41681s6);
        c2h4A0O.A00(A01(c2h4A0O, function1));
        return AbstractC165607oQ.A0Y(c1gb2, c41681s6, c2h4A0O, c29xA0I);
    }

    public static final C26T A01(InterfaceC881248q interfaceC881248q, Function1 function1) {
        C29Y c29y = C29X.A02;
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA0Q = AbstractC22362AkN.A0Q(AbstractC22361AkM.A0I(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c28u, 1))), AbstractC22354AkF.A00(), 0);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
        c22826AsKA05.A1o(c28u);
        C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        function1.invoke(c2h4A0V2);
        C22826AsK.A07(C2H5.A0B(c41681s6, c2h4A0V2, c29xA01), c2h4A0V, c22826AsKA05);
        return C2H5.A0F(c41681s6AgU, c2h4A0V, c29xA0Q);
    }
}
