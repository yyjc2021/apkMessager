package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bl0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24761Bl0 extends C1H4 {
    public long A00;
    public FbUserSession A01;
    public C22485AmP A02;
    public InterfaceC187048r6 A03;
    public C22711AqC A04;
    public HighlightsFeedContent A05;
    public C22487AmR A06;
    public MigColorScheme A07;
    public Function1 A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        HighlightsFeedContent highlightsFeedContent = this.A05;
        String str = highlightsFeedContent.A0P;
        if (str == null || str.length() == 0) {
            return null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A07;
        InterfaceC187048r6 interfaceC187048r6 = this.A03;
        AbstractC93764aE.A0k(1, fbUserSession, migColorScheme, interfaceC187048r6);
        C24371Bei c24371Bei = new C24371Bei();
        c24371Bei.A00 = fbUserSession;
        c24371Bei.A02 = highlightsFeedContent;
        c24371Bei.A03 = migColorScheme;
        c24371Bei.A01 = interfaceC187048r6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C22383Akj c22383AkjA0B = this.A05.A01 == CLU.A0A.value ? C22383Akj.A0B(c2h4A0V, this, 7) : null;
        Function1 function1 = this.A08;
        long j = this.A00;
        Integer num = C0RG.A00;
        C22370AkW c22370AkW = new C22370AkW(this, 16);
        C28u c28u = C28u.FLEX_END;
        C24750yX.A0G(num, 12);
        C24788BlR c24788BlR = new C24788BlR();
        c24788BlR.A02 = fbUserSession;
        c24788BlR.A06 = c28u;
        c24788BlR.A05 = migColorScheme;
        c24788BlR.A03 = c24371Bei;
        c24788BlR.A07 = c22383AkjA0B;
        c24788BlR.A08 = function1;
        c24788BlR.A01 = j;
        c24788BlR.A00 = 1.0f;
        c24788BlR.A09 = c22370AkW;
        c24788BlR.A04 = highlightsFeedContent;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC22355AkG.A0K(c24788BlR, c41681s6, c2h4A0V);
    }
}
