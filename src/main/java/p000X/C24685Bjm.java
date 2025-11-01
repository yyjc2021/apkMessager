package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bjm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24685Bjm extends C1H4 {
    public FbUserSession A00;
    public MessengerStoryViewerLoggerData A01;
    public D8M A02;
    public MigColorScheme A03;
    public Function0 A04;
    public Function1 A05;
    public C0WF A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C120855mo c120855moA00 = AbstractC120835mm.A00(c479229a);
        Iterable iterable = (Iterable) AbstractC51082Nu.A00(c479229a, this.A06);
        long jA03 = AbstractC165617oR.A03();
        long jA05 = AbstractC165617oR.A05();
        long jA04 = AbstractC165617oR.A04();
        C27096Con c27096Con = new C27096Con(this.A04, 0);
        C2H6 c2h6A0f = AbstractC22352AkD.A0f(jA03);
        C2H6 c2h6A0f2 = AbstractC22352AkD.A0f(jA03);
        C2H6 c2h6A0f3 = AbstractC22352AkD.A0f(jA05);
        C2H6 c2h6A0f4 = AbstractC22352AkD.A0f(jA04);
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120895ms c120895ms = new C120895ms(c41681s6);
        C120895ms.A04(c120895ms, iterable, E0G.A00, new C29996E4l(this, 48));
        return new C120995n2(c4fk, null, null, null, null, null, null, AnonymousClass657.A01(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), c120895ms.A01, c120855moA00, c27096Con, c2h6A0f, c2h6A0f2, c2h6A0f3, c2h6A0f4, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
