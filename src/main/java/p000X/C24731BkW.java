package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.BkW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24731BkW extends C1H4 {
    public long A00;
    public FbUserSession A01;
    public C22485AmP A02;
    public C22711AqC A03;
    public HighlightsFeedContent A04;
    public C22487AmR A05;
    public MigColorScheme A06;
    public Function1 A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C866641o c866641o = (C866641o) AbstractC272018e.A05(32913);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        HighlightsFeedContent highlightsFeedContent = this.A04;
        MigColorScheme migColorScheme = this.A06;
        C22487AmR c22487AmR = this.A05;
        C22485AmP c22485AmP = this.A02;
        C22711AqC c22711AqC = this.A03;
        long j = this.A00;
        Function1 function1 = this.A07;
        C24750yX.A0G(fbUserSession, 1);
        AbstractC22363AkO.A1V(highlightsFeedContent, migColorScheme, c866641o, c22487AmR, c22485AmP);
        C24750yX.A0G(c22711AqC, 7);
        C24761Bl0 c24761Bl0 = new C24761Bl0();
        c24761Bl0.A01 = fbUserSession;
        c24761Bl0.A05 = highlightsFeedContent;
        c24761Bl0.A07 = migColorScheme;
        c24761Bl0.A03 = c866641o;
        c24761Bl0.A06 = c22487AmR;
        c24761Bl0.A02 = c22485AmP;
        c24761Bl0.A04 = c22711AqC;
        c24761Bl0.A00 = j;
        c24761Bl0.A08 = function1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24761Bl0);
        C24750yX.A0G(function1, 6);
        C24610BiZ c24610BiZ = new C24610BiZ();
        c24610BiZ.A00 = fbUserSession;
        c24610BiZ.A03 = highlightsFeedContent;
        c24610BiZ.A01 = c22485AmP;
        c24610BiZ.A04 = migColorScheme;
        c24610BiZ.A02 = c22711AqC;
        c24610BiZ.A05 = function1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24610BiZ);
        C24240Bcb c24240Bcb = new C24240Bcb();
        c24240Bcb.A02 = highlightsFeedContent;
        c24240Bcb.A01 = c22485AmP;
        c24240Bcb.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24240Bcb);
        C24373Bek c24373Bek = new C24373Bek();
        c24373Bek.A00 = fbUserSession;
        c24373Bek.A02 = highlightsFeedContent;
        c24373Bek.A03 = migColorScheme;
        c24373Bek.A01 = c22485AmP;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165617oR.A0H(c24373Bek, c41681s6, c2h4A0V);
    }
}
