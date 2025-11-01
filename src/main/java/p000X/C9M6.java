package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.9M6, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9M6 extends C1H4 {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public MigColorScheme A03;
    public String A04;
    public List A05;
    public Function1 A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29Y c29y = C29X.A02;
        C29X c29xA0V = AbstractC165637oT.A0V(C0RG.A1G, this.A06, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A02;
        MigColorScheme migColorScheme = this.A03;
        String str = this.A04;
        int i = this.A01;
        int i2 = this.A00;
        List list = this.A05;
        C24750yX.A0G(fbUserSession, 1);
        C18O.A1O(migColorScheme, 2, list);
        C195999Lu c195999Lu = new C195999Lu();
        c195999Lu.A02 = fbUserSession;
        c195999Lu.A03 = migColorScheme;
        c195999Lu.A04 = str;
        c195999Lu.A01 = i;
        c195999Lu.A00 = i2;
        c195999Lu.A05 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165607oQ.A0Y(c195999Lu, c41681s6, c2h4A0V, c29xA0V);
    }
}
