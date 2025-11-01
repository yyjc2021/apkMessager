package p000X;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.BjD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24650BjD extends C1H4 {
    public LifecycleCoroutineScope A00;
    public EnumC81693qi A01;
    public EnumC131656Hr A02;
    public FbUserSession A03;
    public MigColorScheme A04;
    public Function1 A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29554DuX.A00);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29555DuY.A00);
        C2JI.A00(c479229a, new C22687Apn(15, c1075453gA00, this, c2jgA00, c479229a), AbstractC22352AkD.A1a());
        C29X c29xA0E = AbstractC22362AkN.A0E();
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (!((Collection) c2jgA00.A00()).isEmpty()) {
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            MigColorScheme migColorScheme = this.A04;
            FbUserSession fbUserSession = this.A03;
            List list = (List) c2jgA00.A00();
            EnumC131656Hr enumC131656Hr = this.A02;
            EnumC81693qi enumC81693qi = this.A01;
            Function1 function1 = this.A05;
            AbstractC93764aE.A0j(1, migColorScheme, fbUserSession, list);
            C24750yX.A0G(function1, 6);
            C24651BjE c24651BjE = new C24651BjE();
            c24651BjE.A03 = migColorScheme;
            c24651BjE.A02 = fbUserSession;
            c24651BjE.A04 = list;
            c24651BjE.A01 = enumC131656Hr;
            c24651BjE.A00 = enumC81693qi;
            c24651BjE.A05 = function1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC165627oS.A1G(c24651BjE, c41681s62, c2h4A0V2, c2h4A0V);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0E);
    }
}
