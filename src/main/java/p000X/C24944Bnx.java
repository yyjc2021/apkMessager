package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bnx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24944Bnx extends C1H4 {
    public final Function1 A00;
    public final FbUserSession A01;
    public final MigColorScheme A02;
    public final List A03;

    public C24944Bnx(FbUserSession fbUserSession, MigColorScheme migColorScheme, List list, Function1 function1) {
        C24750yX.A0J(migColorScheme, list);
        this.A01 = fbUserSession;
        this.A02 = migColorScheme;
        this.A03 = list;
        this.A00 = function1;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, new C29674DwT(this, 11));
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(C0RG.A00, 0));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        List list = this.A03;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            BTS bts = (BTS) obj;
            C29X c29xA00 = C61682qx.A00(null, C0RG.A0F, 0, i == AnonymousClass001.A05(list) ? 9221401712017801216L : ((int) AbstractC165607oQ.A09(c2h4A0V.A00).getDimension(EnumC45451zD.A04.sizeRes)) | 9221401712017801216L);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            FbUserSession fbUserSession = this.A01;
            MigColorScheme migColorScheme = this.A02;
            boolean zA1P = AnonymousClass001.A1P(i, AbstractC165627oS.A08(c2jgA0T));
            C29X c29xA01 = C61692qy.A01(null, C0RG.A1G, new C22829AsN(i, 5, bts, this, c2jgA0T), 2);
            AbstractC22360AkL.A0x(1, 2, fbUserSession, migColorScheme, bts);
            C25007Boy c25007Boy = new C25007Boy();
            c25007Boy.A00 = fbUserSession;
            c25007Boy.A03 = migColorScheme;
            c25007Boy.A01 = bts;
            c25007Boy.A04 = zA1P;
            c25007Boy.A02 = c29xA01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC165627oS.A1H(c25007Boy, c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
            i = i2;
        }
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA0d);
    }
}
