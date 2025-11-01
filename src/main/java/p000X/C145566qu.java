package p000X;

import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.6qu */
/* loaded from: classes4.dex */
public final class C145566qu {
    public final C1Ae A00;

    public C145566qu(C1Ae c1Ae) {
        this.A00 = c1Ae;
    }

    public static final int A00(C145566qu c145566qu) {
        MigColorScheme migColorScheme = ((ThreadViewColorScheme) AbstractC272018e.A09(c145566qu.A00.A00.A00, 66153)).A0E;
        C24750yX.A0C(migColorScheme);
        C33291be c33291be = new C33291be();
        c33291be.A01 = EnumC84453wE.A03;
        c33291be.A00 = EnumC84453wE.A02;
        Number number = (Number) AbstractC12100Xa.A0V(AbstractC84463wF.A00((EnumC84453wE) migColorScheme.CsK(c33291be.A00())));
        return number != null ? number.intValue() : migColorScheme.B8D();
    }
}
