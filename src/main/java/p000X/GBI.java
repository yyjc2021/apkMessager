package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GBI {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ C30229EEa A03;
    public final /* synthetic */ FN5 A04;
    public final /* synthetic */ InterfaceC36423HSd A05;
    public final /* synthetic */ C30246EEu A06;
    public final /* synthetic */ User A07;

    public GBI(C30229EEa c30229EEa, FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, User user, int i, int i2, int i3) {
        this.A03 = c30229EEa;
        this.A06 = c30246EEu;
        this.A07 = user;
        this.A05 = interfaceC36423HSd;
        this.A04 = fn5;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A00(Integer num) {
        ELV elv;
        String str;
        C24750yX.A0G(num, 0);
        C30229EEa c30229EEa = this.A03;
        C30246EEu c30246EEu = this.A06;
        User user = this.A07;
        InterfaceC36423HSd interfaceC36423HSd = this.A05;
        FN5 fn5 = this.A04;
        int i = this.A01;
        int i2 = this.A00;
        int iIntValue = this.A02;
        ImmutableList immutableListA05 = C30229EEa.A05(c30229EEa);
        C271918d c271918dA00 = C271918d.A00(98615);
        if (immutableListA05 != null) {
            C5TV c5tv = c30229EEa.A0A;
            if (c5tv == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c5tv.A0D(fn5, interfaceC36423HSd, immutableListA05, C30229EEa.A06(c30229EEa), c30229EEa.A0f, C30246EEu.A06(c30246EEu));
            int i3 = 0;
            for (int i4 = 0; i4 < immutableListA05.size() && i3 < 2; i4++) {
                if (((C30244EEs) immutableListA05.get(i4)).A07 == C51b.A07 && (!(((C30244EEs) immutableListA05.get(i4)).A08 instanceof ELV) || (elv = (ELV) ((C30244EEs) immutableListA05.get(i4)).A08) == null || (str = elv.A00) == null || !AbstractC18130li.A0V(str, "message_search", false))) {
                    i3++;
                }
            }
        }
        if (c30229EEa.getContext() != null) {
            AbstractC272018e.A05(98616);
            ThreadSummary threadSummary = (ThreadSummary) c30246EEu.A08(C30248EEx.A00);
            C5TV c5tv2 = c30229EEa.A0A;
            if (c5tv2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String strA06 = C30246EEu.A06(c30246EEu);
            C51b c51b = c30246EEu.A08;
            DataSourceIdentifier dataSourceIdentifier = c30246EEu.A07;
            Integer num2 = c30229EEa.A0e;
            if (num2 != null) {
                iIntValue = num2.intValue();
            }
            String str2 = c30229EEa.A0f;
            EEe.A00(fn5);
            RankingLoggingItem rankingLoggingItem = c30246EEu.A03;
            C30229EEa.A0O(c30229EEa, c30246EEu);
            EnumC32529FOf enumC32529FOfA00 = AbstractC33294FnA.A00(fn5);
            ImmutableList immutableListM411of = ImmutableList.m411of((Object) user);
            FbUserSession fbUserSession = c30229EEa.A05;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c5tv2.A0B(rankingLoggingItem, ECI.A0O(threadSummary), threadSummary, dataSourceIdentifier, c51b, fn5, interfaceC36423HSd, enumC32529FOfA00, null, immutableListM411of, (Boolean) c30246EEu.A08(new EFB(fbUserSession, c30229EEa.requireContext())), num, null, strA06, str2, null, null, user.A1E, c30229EEa.A1b(), i, i2, iIntValue, 0, false, AnonymousClass001.A1S(c30246EEu.A08((EFC) c271918dA00.get())));
        }
    }
}
