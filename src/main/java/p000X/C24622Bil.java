package p000X;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bil, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24622Bil extends C1H4 {
    public FbUserSession A00;
    public CJV A01;
    public CXs A02;
    public MigColorScheme A03;
    public String A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Object objA01 = C272118f.A01(68070);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29385Drm.A00);
        MigColorScheme migColorScheme = this.A03;
        ColorStateList colorStateList = (ColorStateList) C2J4.A00(c479229a, new C187108rC(this, 17), new Object[]{migColorScheme});
        ColorStateList colorStateList2 = (ColorStateList) C2J4.A00(c479229a, new C187108rC(this, 18), new Object[]{migColorScheme});
        Integer numValueOf = Integer.valueOf(migColorScheme.B7V());
        FbUserSession fbUserSession = this.A00;
        Drawable drawable = (Drawable) C2J4.A00(c479229a, C22472AmC.A09(objA01, this, c479229a, 2), new Object[]{numValueOf, Boolean.valueOf(C18N.A1X(C1CO.A0A(fbUserSession), 36325175532214462L))});
        C57162hE c57162hE = (C57162hE) C2J4.A00(c479229a, C29386Drn.A00, new Object[0]);
        C2JI.A00(c479229a, new C22368AkU(40, c2jgA00, c479229a, this, c57162hE), new Object[]{this.A04});
        Object objA00 = C2J4.A00(c479229a, C29387Dro.A00, new Object[0]);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C22549AnT(45, c57162hE, c479229a, this));
        List list = (List) C2J4.A00(c479229a, C22398Aky.A04(c479229a, C273318u.A00(68072), 28), new Object[0]);
        C1GB c1gb = (C1GB) C2J4.A00(c479229a, new C22368AkU(41, objA00, c479229a, this, function1A01), new Object[]{Boolean.valueOf(this.A05), this.A01});
        C29Y c29y = C29X.A02;
        long jA0B = AbstractC165627oS.A0B();
        C29X c29xA0Y = AbstractC22362AkN.A0Y(AbstractC22361AkM.A0Q(C0RG.A0G, 0, AbstractC165617oR.A06()), AbstractC22353AkE.A0m(0, jA0B), 0, AbstractC165627oS.A0G());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        BZI bziA06 = C25497BxZ.A06(c2h4A0V.A00);
        bziA06.A2P(fbUserSession);
        C25497BxZ c25497BxZ = bziA06.A01;
        c25497BxZ.A06 = drawable;
        c25497BxZ.A0D = c57162hE;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C187458rp(this, 17));
        C25497BxZ c25497BxZ2 = bziA06.A01;
        c25497BxZ2.A0B = c49332FjA0b;
        c25497BxZ2.A09 = AbstractC165627oS.A0U(c1gb);
        C25497BxZ c25497BxZ3 = bziA06.A01;
        c25497BxZ3.A02 = 2132035586;
        c25497BxZ3.A01 = C01882._name_removed__res_0x7f19000e;
        c25497BxZ3.A05 = colorStateList2;
        c25497BxZ3.A04 = colorStateList;
        boolean zA1b = AbstractC165607oQ.A1b(list);
        C25497BxZ c25497BxZ4 = bziA06.A01;
        c25497BxZ4.A0K = zA1b;
        c25497BxZ4.A0G = list;
        c25497BxZ4.A0E = EnumC39872IwH.A02;
        return AbstractC165617oR.A0J(bziA06.A2N(), c41681s6, c2h4A0V, c29xA0Y);
    }
}
