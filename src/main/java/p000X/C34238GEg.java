package p000X;

import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.GEg */
/* loaded from: classes7.dex */
public final class C34238GEg {
    public static C35056Gjn A00(ThreadSummary threadSummary, ImmutableList immutableList, ImmutableList immutableList2, String str, int i) {
        C35056Gjn c35056Gjn = new C35056Gjn();
        c35056Gjn.A0B = str;
        c35056Gjn.A00 = i;
        c35056Gjn.A08 = threadSummary;
        c35056Gjn.A0A = immutableList;
        c35056Gjn.A09 = immutableList2;
        c35056Gjn.A07 = AbstractC22352AkD.A0b(threadSummary);
        c35056Gjn.A04 = C273518x.A00(131142);
        C18U c18u = FbInjector.A00;
        C24750yX.A0C(c18u);
        c35056Gjn.A02 = c18u;
        c35056Gjn.A06 = C273318u.A00(131434);
        c35056Gjn.A03 = C273318u.A00(99619);
        c35056Gjn.A05 = ECG.A0J();
        c35056Gjn.A01 = Math.max((int) threadSummary.A04, threadSummary.A1B.size());
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c35056Gjn;
    }
}
