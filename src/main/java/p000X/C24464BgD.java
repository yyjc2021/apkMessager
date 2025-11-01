package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.BgD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24464BgD extends C1H4 {
    public FbUserSession A00;
    public BSU A01;
    public MigColorScheme A02;
    public Function2 A03;
    public boolean A04;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24465BgE c24465BgE;
        C24750yX.A0G(c479229a, 0);
        BSU bsu = this.A01;
        Integer num = bsu.A00;
        Integer num2 = C0RG.A00;
        if (num == num2 || num == C0RG.A0N) {
            C29Y c29y = C29X.A02;
            Integer num3 = C0RG.A01;
            C29X c29xA00 = C61672qw.A00(C61672qw.A00(null, num3, 1.0f, 1), num3, 50.0f, 0);
            MigColorScheme migColorScheme = this.A02;
            C29X c29xA0Q = AbstractC165637oT.A0Q(c29xA00, num2, migColorScheme.BHB(), 2);
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            C22876At8 c22876At8A05 = C22877At9.A05(c2h4A0V.A00);
            c22876At8A05.A2Q(migColorScheme);
            return AbstractC165607oQ.A0a(c22876At8A05.A2N(), c41681s6, c2h4A0V, c29xA0Q);
        }
        C29Y c29y2 = C29X.A02;
        MigColorScheme migColorScheme2 = this.A02;
        C29X c29xA0Q2 = AbstractC165637oT.A0Q(null, num2, migColorScheme2.BHB(), 2);
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        List list = bsu.A04;
        boolean zIsEmpty = list.isEmpty();
        FbUserSession fbUserSession = this.A00;
        if (zIsEmpty) {
            boolean z = this.A04;
            C24750yX.A0G(fbUserSession, 1);
            C24176BbZ c24176BbZ = new C24176BbZ();
            c24176BbZ.A00 = fbUserSession;
            c24176BbZ.A02 = z;
            c24176BbZ.A01 = migColorScheme2;
            c24465BgE = c24176BbZ;
        } else {
            boolean z2 = this.A04;
            C24750yX.A0G(fbUserSession, 1);
            C24175BbY c24175BbY = new C24175BbY();
            c24175BbY.A00 = fbUserSession;
            c24175BbY.A02 = z2;
            c24175BbY.A01 = migColorScheme2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V2.A00(c24175BbY);
            Function2 function2 = this.A03;
            C24750yX.A0G(function2, 5);
            C24465BgE c24465BgE2 = new C24465BgE();
            c24465BgE2.A00 = fbUserSession;
            c24465BgE2.A02 = migColorScheme2;
            c24465BgE2.A03 = list;
            c24465BgE2.A01 = bsu;
            c24465BgE2.A04 = function2;
            c24465BgE = c24465BgE2;
        }
        return AbstractC22358AkJ.A0S(c24465BgE, c41681s62, c2h4A0V2, c29xA0Q2);
    }
}
