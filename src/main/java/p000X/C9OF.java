package p000X;

import android.graphics.Color;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.text.SimpleDateFormat;
import java.util.Date;
import redex.C$StoreFenceHelper;

/* renamed from: X.9OF */
/* loaded from: classes5.dex */
public final class C9OF extends C1H4 {
    public final float A00;
    public final float A01;
    public final MemoryViewModel A02;
    public final EnumC198219Yb A03;
    public final MigColorScheme A04;
    public final FbUserSession A05;
    public static final CallerContext A07 = CallerContext.A0B(C9OF.class.getName());
    public static final int A06 = Color.parseColor("#3B5093");

    public C9OF(FbUserSession fbUserSession, MemoryViewModel memoryViewModel, EnumC198219Yb enumC198219Yb, MigColorScheme migColorScheme, float f, float f2) {
        C18Q.A0W(fbUserSession, memoryViewModel, migColorScheme);
        C24750yX.A0G(enumC198219Yb, 6);
        this.A05 = fbUserSession;
        this.A02 = memoryViewModel;
        this.A04 = migColorScheme;
        this.A00 = f;
        this.A01 = f2;
        this.A03 = enumC198219Yb;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String str;
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A05;
        C29Y c29y = C29X.A02;
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num = C0RG.A0Y;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c2gd, 1));
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 100.0f, 0);
        Integer num3 = C0RG.A00;
        C29X c29xA002 = C61672qw.A00(c29xA00, num3, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int i = C9NU.A06;
        MemoryViewModel memoryViewModel = this.A02;
        CallerContext callerContext = A07;
        float f = this.A00;
        float f2 = this.A01;
        EnumC198219Yb enumC198219Yb = this.A03;
        AbstractC93764aE.A0j(1, fbUserSession, memoryViewModel, callerContext);
        C24750yX.A0G(enumC198219Yb, 6);
        C9NU c9nu = new C9NU();
        c9nu.A02 = fbUserSession;
        c9nu.A04 = memoryViewModel;
        c9nu.A03 = callerContext;
        c9nu.A00 = f;
        c9nu.A01 = f2;
        c9nu.A05 = enumC198219Yb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c9nu);
        if (enumC198219Yb == EnumC198219Yb.A03) {
            C29X c29xA003 = C61672qw.A00(null, num2, 0.0f, 2);
            boolean z = memoryViewModel.A0N;
            C200399eH c200399eH = enumC198219Yb.imageConfig;
            C29X c29xA0K = AbstractC165637oT.A0K(C80U.A00(C61672qw.A00(AbstractC165637oT.A0N(C61672qw.A00(c29xA003, num3, z ? c200399eH.A01 : c200399eH.A02, 0), AbstractC165607oQ.A0q(num, memoryViewModel.A00, 1), num, c2gd, 1), num2, 0.0f, 2), C0RG.A1O, C18O.A05(EnumC45451zD.A07)), AbstractC165607oQ.A0s(C0RG.A02, 0, AbstractC165627oS.A0G()), 0, Double.doubleToRawLongBits(28.0d));
            EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
            C28u c28u = C28u.FLEX_END;
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V2, 0);
            long j = memoryViewModel.A06;
            if (j == 0) {
                str = "";
            } else {
                str = new SimpleDateFormat("MMM d, yyyy", ((C1D3) C272118f.A01(16469)).A04()).format(new Date(j));
                C24750yX.A0C(str);
            }
            c2heA0p.A2q(str);
            AbstractC165617oR.A1R(c2heA0p, A06);
            c2heA0p.A2c();
            c2heA0p.A2g(1);
            c2heA0p.A2p(this.A04);
            AbstractC93744aC.A1H(c2h4A0V2, c2heA0p);
            c2h4A0V.A00(C2H5.A0L(c41681s62, c2h4A0V2, c29xA0K, c28u, enumC49622Gn));
        }
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA002);
    }
}
