package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.polling.datamodels.PollingDraftOption;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.BuN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25299BuN extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C58Y A01;

    public C25299BuN() {
        super("PollVotingDraftOptionComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1850725627) {
            C4AQ c4aq = c89744Gn.A00.A01;
            View view = ((C4b5) obj).A00;
            C58Y c58y = ((C25299BuN) c4aq).A01;
            C24750yX.A0H(c58y, 1, view);
            view.performHapticFeedback(1);
            c58y.A02.Cec(c58y.A00, !c58y.A03.A09);
            return null;
        }
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 733243285) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            C24750yX.A0G(c41681s6, 0);
            C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, 1301724706, "PollVotingDraftOptionComponent");
            if (eventTrigger != null) {
                AbstractC22352AkD.A1J(eventTrigger, new Ca5());
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String str;
        C2GG c2gg;
        FbUserSession fbUserSession = this.A00;
        C58Y c58y = this.A01;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c58y, 2);
        AnonymousClass273 anonymousClass273A0S = AbstractC22353AkE.A0S(c41681s6);
        anonymousClass273A0S.A0T();
        anonymousClass273A0S.A2U();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C18O.A13(anonymousClass273A0S, enumC45451zD, anonymousClass277);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.END;
        C18O.A13(anonymousClass273A0S, EnumC45451zD.A03, anonymousClass2772);
        PollingDraftOption pollingDraftOption = c58y.A03;
        String str2 = pollingDraftOption.A05;
        C24750yX.A0C(str2);
        boolean zA1T = C18O.A1T(AbstractC93744aC.A0r(str2).length());
        boolean z = pollingDraftOption.A09;
        MigColorScheme migColorScheme = c58y.A04;
        if (zA1T) {
            BZV bzvA05 = C25398Bvy.A05(c41681s6);
            bzvA05.A2P(fbUserSession);
            bzvA05.A01.A05 = z;
            bzvA05.A2Q(migColorScheme);
            AbstractC165617oR.A1J(bzvA05, enumC45451zD, anonymousClass2772);
            str = "PollVotingDraftOptionComponent";
            AbstractC22354AkF.A1H(bzvA05, c41681s6, C25299BuN.class, "PollVotingDraftOptionComponent", -1850725627);
            c2gg = bzvA05;
        } else {
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A5o, c45761zkA0K);
            c2ggA05.A2P(migColorScheme.Ask());
            c2ggA05.A0p(36.0f);
            AbstractC165617oR.A1J(c2ggA05, EnumC45451zD.A09, anonymousClass277);
            c2ggA05.A1s(anonymousClass2772, 14.0f);
            c2ggA05.A17(2132030621);
            str = "PollVotingDraftOptionComponent";
            AbstractC22354AkF.A1H(c2ggA05, c41681s6, C25299BuN.class, "PollVotingDraftOptionComponent", 733243285);
            c2gg = c2ggA05;
        }
        c2gg.A0L();
        anonymousClass273A0S.A2O(c2gg);
        C24045BYs c24045BYsA06 = C25499Bxb.A06(c41681s6);
        c24045BYsA06.A01.A01 = fbUserSession;
        c24045BYsA06.A02.set(zA0Q ? 1 : 0);
        c24045BYsA06.A29(str);
        c24045BYsA06.A01.A06 = str2;
        c24045BYsA06.A02.set(3);
        String strA0P = c41681s6.A0P(2132030606);
        C25499Bxb c25499Bxb = c24045BYsA06.A01;
        c25499Bxb.A05 = strA0P;
        BitSet bitSet = c24045BYsA06.A02;
        bitSet.set(2);
        c25499Bxb.A04 = migColorScheme;
        bitSet.set(0);
        c25499Bxb.A03 = c58y.A01;
        bitSet.set(4);
        c25499Bxb.A00 = c58y.A00;
        c25499Bxb.A07 = c58y.A05;
        c25499Bxb.A08 = zA0Q;
        c24045BYsA06.A0K();
        anonymousClass273A0S.A2O(c24045BYsA06);
        return anonymousClass273A0S.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
