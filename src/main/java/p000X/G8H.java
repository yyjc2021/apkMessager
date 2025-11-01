package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class G8H {
    public final /* synthetic */ F2j A00;

    public G8H(F2j f2j) {
        this.A00 = f2j;
    }

    public void A00() {
        F2j f2j = this.A00;
        ThreadSummary threadSummaryA00 = GRi.A00(f2j.A06);
        GRi gRi = f2j.A06;
        ThreadKey threadKey = gRi.A0O;
        C2BJ c2bj = f2j.A05;
        C4SQ c4sq = C4SQ.A03;
        ArrayList arrayList = gRi.A0Z;
        arrayList.size();
        C2BO c2bo = f2j.A09;
        C24750yX.A0G(threadSummaryA00, 0);
        ImmutableList immutableListA05 = c2bo.A05(threadSummaryA00);
        ImmutableList immutableListA06 = c2bo.A06(arrayList);
        C1F6 c1f6A17 = ECF.A17();
        c1f6A17.A07(immutableListA05);
        c1f6A17.A07(immutableListA06);
        ImmutableList immutableListA0d = C18N.A0d(c1f6A17.build());
        String strA00 = C2BO.A00(threadKey);
        c2bj.A0C(f2j.A09.A04(threadSummaryA00), c4sq, immutableListA0d, ECF.A1A(threadSummaryA00), strA00, false, ECF.A0f(f2j.A02).A04(threadSummaryA00));
        HR1 hr1 = ((EVP) f2j).A00;
        if (hr1 != null) {
            hr1.C5z(threadSummaryA00);
        }
    }
}
