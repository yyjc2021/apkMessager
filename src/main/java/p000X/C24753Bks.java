package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bks, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24753Bks extends C1H4 {
    public FbUserSession A00;
    public BSU A01;
    public MigColorScheme A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;
    public Function2 A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0I = AbstractC165617oR.A0I(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0I);
        FbUserSession fbUserSession = this.A00;
        boolean z = this.A08;
        MigColorScheme migColorScheme = this.A02;
        Function0 function0 = this.A03;
        Function0 function02 = this.A05;
        BSU bsu = this.A01;
        List list = bsu.A04;
        boolean zA1b = AbstractC165607oQ.A1b(list);
        boolean z2 = bsu.A06;
        int size = list.size();
        Set set = bsu.A05;
        boolean zA1P = AnonymousClass001.A1P(size, set.size());
        int size2 = set.size();
        Function0 function03 = this.A04;
        Function0 function04 = this.A06;
        AbstractC93764aE.A0k(1, fbUserSession, migColorScheme, function0);
        C24750yX.A0G(function02, 5);
        AbstractC165617oR.A1V(function03, 10, function04);
        C24803Blg c24803Blg = new C24803Blg();
        c24803Blg.A01 = fbUserSession;
        c24803Blg.A0A = z;
        c24803Blg.A02 = migColorScheme;
        c24803Blg.A03 = function0;
        c24803Blg.A05 = function02;
        c24803Blg.A08 = zA1b;
        c24803Blg.A09 = z2;
        c24803Blg.A07 = zA1P;
        c24803Blg.A00 = size2;
        c24803Blg.A04 = function03;
        c24803Blg.A06 = function04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24803Blg);
        C22602AoL c22602AoLA01 = C22602AoL.A01(this, 28);
        C24464BgD c24464BgD = new C24464BgD();
        c24464BgD.A00 = fbUserSession;
        c24464BgD.A04 = z;
        c24464BgD.A02 = migColorScheme;
        c24464BgD.A01 = bsu;
        c24464BgD.A03 = c22602AoLA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165617oR.A0H(c24464BgD, c41681s6A0I, c2h4A0V);
    }
}
