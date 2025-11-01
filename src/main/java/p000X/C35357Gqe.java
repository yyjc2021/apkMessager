package p000X;

import android.database.Cursor;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.user.model.Name;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.Gqe */
/* loaded from: classes7.dex */
public final class C35357Gqe implements HQE {
    public final C100924nV A00 = (C100924nV) C272118f.A01(49390);

    @Override // p000X.HQE
    public DataSourceIdentifier Aie() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0038 A[SYNTHETIC] */
    @Override // p000X.HQE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ ImmutableList BAs(G65 g65, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ImmutableList immutableListM410of;
        InterfaceC36432HSm interfaceC36432HSmA00;
        ImmutableList.Builder builder;
        int i;
        C30246EEu c30246EEuA00;
        String str = (String) obj;
        if (str == null) {
            str = "";
        }
        if (str.isEmpty()) {
            return ImmutableList.m410of();
        }
        FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
        try {
            C100924nV c100924nV = this.A00;
            C272118f.A01(131160);
            Cursor cursorA00 = c100924nV.A03.A00(fbUserSessionA06, str, true);
            interfaceC36432HSmA00 = cursorA00 == null ? InterfaceC36432HSm.A00 : C100924nV.A00(cursorA00, fbUserSessionA06);
            try {
                builder = ImmutableList.builder();
                i = 0;
            } finally {
            }
        } catch (Exception e) {
            C18960nH.A0I("ChatsSearchItemDataSource", "Exception loading chats", e);
            immutableListM410of = ImmutableList.m410of();
        }
        while (true) {
            ThreadSummary threadSummaryBlU = interfaceC36432HSmA00.BlU();
            if (threadSummaryBlU == null) {
                break;
            }
            ThreadKey threadKey = threadSummaryBlU.A0i;
            if (threadKey.A1L()) {
                if (threadSummaryBlU.A1B.size() >= 2) {
                    c30246EEuA00 = C30246EEu.A00(null, threadSummaryBlU, ClientDataSourceIdentifier.A0y, C1070551c.A01(threadSummaryBlU));
                    builder.add((Object) c30246EEuA00);
                    i++;
                    if (i < 10) {
                        break;
                    }
                } else {
                    continue;
                }
            } else if (ThreadKey.A0q(threadKey)) {
                String strA15 = AbstractC93734aB.A15(threadKey);
                C4GG it = threadSummaryBlU.A1B.iterator();
                while (it.hasNext()) {
                    ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(it);
                    if (C2NN.A00(threadParticipantA0j).f3830id.equals(strA15)) {
                        C24750yX.A0G(threadParticipantA0j, 0);
                        ParticipantInfo participantInfo = threadParticipantA0j.A05;
                        if (!participantInfo.A0N) {
                            boolean z = participantInfo.A08 == C1CR.A08;
                            C1CP c1cpA0g = AbstractC22352AkD.A0g();
                            c1cpA0g.A04(strA15);
                            c1cpA0g.A0S = new Name(participantInfo.A0A.A00);
                            c1cpA0g.A1W = z ? "page" : "user";
                            c30246EEuA00 = C30246EEu.A03(null, ClientDataSourceIdentifier.A0y, z ? C51b.A0U : C51b.A07, ECF.A11(c1cpA0g));
                            builder.add((Object) c30246EEuA00);
                            i++;
                            if (i < 10) {
                            }
                        }
                    }
                }
            } else {
                C18960nH.A0P("ChatsSearchItemDataSource", "Can't get SearchResultItem from ThreadSummary with ThreadKey of type: %s", threadKey.A06);
            }
            return AbstractC33283Fmx.A00((C35403GrT) AbstractC272018e.A05(98622), immutableListM410of);
        }
        immutableListM410of = builder.build();
        immutableListM410of.size();
        interfaceC36432HSmA00.close();
        return AbstractC33283Fmx.A00((C35403GrT) AbstractC272018e.A05(98622), immutableListM410of);
    }

    @Override // p000X.HQE
    public String getFriendlyName() {
        return "ChatsSearchItemDataSource";
    }
}
