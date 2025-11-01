package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;

/* renamed from: X.Cui */
/* loaded from: classes6.dex */
public final class C27418Cui {
    public final ArrayList A00(FbUserSession fbUserSession, ThreadSummary threadSummary, boolean z) {
        ArrayList arrayListA1E;
        EnumC25958CLe enumC25958CLe;
        ThreadKey threadKey;
        C24750yX.A0G(fbUserSession, 1);
        if (threadSummary == null || (threadKey = threadSummary.A0i) == null || !(threadKey.A15() || threadKey.A1D())) {
            C271918d c271918dA00 = C271918d.A00(147485);
            ImmutableSet immutableSetA01 = ((AnonymousClass402) AbstractC272018e.A05(98641)).A01(threadSummary);
            arrayListA1E = AbstractC16250gj.A1E(EnumC25958CLe.A07);
            if (!z) {
                c271918dA00.get();
                if (C18N.A1X(C1CO.A08(), 36315627819902872L)) {
                    arrayListA1E.add(EnumC25958CLe.A05);
                }
                c271918dA00.get();
                if (!immutableSetA01.contains(EnumC84593wU.A0P)) {
                    enumC25958CLe = EnumC25958CLe.A06;
                    arrayListA1E.add(enumC25958CLe);
                }
            }
        } else {
            AbstractC272018e.A05(147485);
            ImmutableSet immutableSetA012 = ((AnonymousClass402) AbstractC272018e.A05(98641)).A01(threadSummary);
            arrayListA1E = AbstractC16250gj.A1E(EnumC25958CLe.A04);
            if (C18N.A1X(C1CO.A08(), 36322134695430744L)) {
                arrayListA1E.add(EnumC25958CLe.A02);
            }
            if (!immutableSetA012.contains(EnumC84593wU.A0P) && C18N.A1X(C1CO.A08(), 36322134695365207L)) {
                enumC25958CLe = EnumC25958CLe.A03;
                arrayListA1E.add(enumC25958CLe);
            }
        }
        return arrayListA1E;
    }
}
