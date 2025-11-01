package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.channels.pause.model.PauseDuration;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseDurationController;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BgY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24485BgY extends C1H4 {
    public FbUserSession A00;
    public PauseDuration A01;
    public PauseDurationController A02;
    public MigColorScheme A03;
    public Function0 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, this.A03);
        Object objA00 = C2J4.A00(c479229a, C29278Dq3.A00, new Object[0]);
        C24750yX.A0C(objA00);
        C51982Sb c51982Sb = (C51982Sb) objA00;
        C24750yX.A0G(c51982Sb, 0);
        dbbA00.A00 = c51982Sb;
        C2JG c2jgA00 = C2JB.A00(c479229a, C22592AoB.A00(this, 34));
        C27808D5i c27808D5i = new C27808D5i();
        c27808D5i.A03(new DQH(c2jgA00, this, 2));
        c27808D5i.A01 = c2jgA00.A00();
        for (PauseDuration pauseDuration : PauseDuration.values()) {
            if (pauseDuration != PauseDuration.A06) {
                String strA0r = AbstractC22360AkL.A0r(AbstractC165607oQ.A09(c41681s6), pauseDuration.durationHr, R.plurals._name_removed__res_0x7f1200e4);
                C24750yX.A0C(strA0r);
                c27808D5i.A06(strA0r, pauseDuration);
            }
        }
        c27808D5i.A06(AbstractC480029j.A08(c479229a, 2132030107), PauseDuration.A06);
        C29Y c29y = C29X.A02;
        C29X c29xA0Q = AbstractC22361AkM.A0Q(C0RG.A07, 0, AbstractC22359AkK.A07());
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        DBB.A04(c27808D5i, dbbA00);
        return DBB.A00(c41681s6, c2h4A0V, c29xA0Q, dbbA00);
    }
}
