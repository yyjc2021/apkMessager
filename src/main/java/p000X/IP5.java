package p000X;

import android.content.Context;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IP5 extends C1H4 {
    public final AnonymousClass873 A00;
    public final MigColorScheme A01;
    public final E95 A02;
    public final List A03;

    public IP5(AnonymousClass873 anonymousClass873, MigColorScheme migColorScheme, E95 e95, List list) {
        AbstractC22363AkO.A1U(migColorScheme, list, e95, anonymousClass873);
        this.A01 = migColorScheme;
        this.A03 = list;
        this.A02 = e95;
        this.A00 = anonymousClass873;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        Context context = c41681s6.A0C;
        C44053Kpp c44053Kpp = new C44053Kpp(2, this, AbstractC165637oT.A0G(context), c479229a);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C36872Heh(this, 2));
        List list = this.A03;
        int i = list.size() == 1 ? 1 : 2;
        List listSubList = list.subList(0, Math.min(list.size(), 4));
        int iA04 = AbstractC81593qX.A04(C18N.A0F(context), 4.0f);
        int size = list.size() - 3;
        C29Y c29y = C29X.A02;
        C29X c29xA0Y = AbstractC165627oS.A0Y(C61682qx.A00(null, C0RG.A0C, 0, Double.doubleToRawLongBits(204.0d)), C0RG.A0Y, function1A01);
        DJT djt = new DJT(iA04);
        C23184Ayc c23184Ayc = new C23184Ayc();
        c23184Ayc.A00 = iA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C4FK c4fk = C120885mr.A0S;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120895ms c120895ms = new C120895ms(c41681s6);
        C120895ms.A04(c120895ms, AbstractC12100Xa.A11(listSubList), C43849KmL.A00, new C44001Kow(this, listSubList, c44053Kpp, i, size, 3));
        return new C120995n2(c4fk, c23184Ayc, null, null, null, c29xA0Y, null, new C02(c41681s6, c77983jn, djt, 1, i, z), c120895ms.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
