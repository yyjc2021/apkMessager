package p000X;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Collection;

/* renamed from: X.JAe */
/* loaded from: classes8.dex */
public final class C40335JAe {
    public int A00;
    public AnonymousClass033 A01;
    public AbstractC89334Eq A02;
    public C0Js A03;
    public JLO A04;
    public C37589HtN A05;
    public boolean A06;

    public void A00() {
        AnonymousClass033 anonymousClass033 = this.A01;
        int iA01 = anonymousClass033.A01();
        while (true) {
            iA01--;
            if (-1 >= iA01) {
                return;
            }
            Object objA05 = anonymousClass033.A05(iA01);
            C24750yX.A0K(objA05, "null cannot be cast to non-null type com.facebook.messaging.analytics.tracker.ItemInfo<*>");
            C51802Rf c51802Rf = (C51802Rf) objA05;
            if (c51802Rf.A08) {
                c51802Rf.A02 = 0L;
            } else {
                anonymousClass033.A09(iA01);
                AbstractC54962cj.A00.A02(c51802Rf);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0086 A[PHI: r4
      0x0086: PHI (r4v6 X.2Rf) = (r4v5 X.2Rf), (r4v9 X.2Rf) binds: [B:111:0x0074, B:113:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0122 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01() {
        boolean z;
        int iIntValue;
        int iIntValue2;
        if (this.A00 != 2) {
            long jNow = this.A03.now();
            C37589HtN c37589HtN = this.A05;
            C37508Hs3 c37508Hs3 = c37589HtN.A03;
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) c37589HtN.A00.A0K;
            Integer numValueOf = linearLayoutManager != null ? Integer.valueOf(linearLayoutManager.A1r()) : null;
            LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) this.A05.A00.A0K;
            Integer numValueOf2 = linearLayoutManager2 != null ? Integer.valueOf(linearLayoutManager2.A1t()) : null;
            boolean z2 = false;
            if (numValueOf != null && numValueOf2 != null && c37508Hs3 != null && (iIntValue = numValueOf.intValue()) >= 0 && (iIntValue2 = numValueOf2.intValue()) < c37508Hs3.A04.size() && iIntValue <= iIntValue2 && this.A06) {
                while (true) {
                    C42527KAz c42527KAz = (C42527KAz) c37508Hs3.A04.get(iIntValue);
                    AbstractC882949k abstractC882949k = this.A05.A00.A0K;
                    View viewA17 = abstractC882949k != null ? abstractC882949k.A17(iIntValue) : null;
                    if (c42527KAz != null && viewA17 != null) {
                        long jAuf = c42527KAz.Auf();
                        AnonymousClass033 anonymousClass033 = this.A01;
                        C51802Rf c51802Rf = (C51802Rf) anonymousClass033.A06(jAuf);
                        if (c51802Rf == null) {
                            Object objA01 = AbstractC54962cj.A00.A01();
                            C24750yX.A0C(objA01);
                            c51802Rf = (C51802Rf) objA01;
                            anonymousClass033.A0D(jAuf, c51802Rf);
                            if (c51802Rf != null) {
                                c51802Rf.A05 = c42527KAz;
                                if (!c51802Rf.A08) {
                                    z2 = true;
                                    c51802Rf.A08 = true;
                                    c51802Rf.A04 = jNow;
                                }
                                c51802Rf.A03 = jNow;
                                c51802Rf.A00 = (int) (AbstractC36435HSq.A05(viewA17) / AbstractC165607oQ.A08(viewA17).getDisplayMetrics().density);
                                c51802Rf.A01 = iIntValue;
                            }
                        }
                    }
                    if (iIntValue == iIntValue2) {
                        break;
                    } else {
                        iIntValue++;
                    }
                }
            }
            AnonymousClass033 anonymousClass0332 = this.A01;
            int iA01 = anonymousClass0332.A01();
            boolean z3 = false;
            for (int i = 0; i < iA01; i++) {
                C51802Rf c51802Rf2 = (C51802Rf) anonymousClass0332.A05(i);
                if (c51802Rf2 != null && c51802Rf2.A03 != jNow) {
                    if (c51802Rf2.A08) {
                        c51802Rf2.A08 = false;
                        c51802Rf2.A02 += jNow - c51802Rf2.A04;
                        z3 = true;
                    }
                    c51802Rf2.A03 = jNow;
                }
            }
            if (z3 || z2) {
                JUW juw = this.A04.A00;
                juw.A03.A01();
                AnonymousClass033 anonymousClass0333 = juw.A00;
                int iA012 = anonymousClass0333.A01();
                for (int i2 = 0; i2 < iA012; i2++) {
                    C40335JAe c40335JAe = juw.A04;
                    C51802Rf c51802Rf3 = c40335JAe != null ? (C51802Rf) c40335JAe.A01.A06(anonymousClass0333.A03(i2)) : null;
                    C40335JAe c40335JAe2 = (C40335JAe) anonymousClass0333.A05(i2);
                    if (juw.A08 && c51802Rf3 != null && c51802Rf3.A08) {
                        if (c40335JAe2 != null) {
                            z = true;
                            if (c40335JAe2.A06 == z) {
                            }
                        }
                    } else if (c40335JAe2 != null) {
                        z = false;
                        if (c40335JAe2.A06 == z) {
                            c40335JAe2.A06 = z;
                            c40335JAe2.A01();
                        }
                    }
                }
            }
        }
    }

    public void A02(Collection collection) {
        long jNow = this.A03.now();
        AnonymousClass033 anonymousClass033 = this.A01;
        int iA01 = anonymousClass033.A01();
        for (int i = 0; i < iA01; i++) {
            C51802Rf c51802Rf = (C51802Rf) anonymousClass033.A05(i);
            if (c51802Rf != null && c51802Rf.A08) {
                c51802Rf.A02 += jNow - c51802Rf.A04;
                c51802Rf.A04 = jNow;
            }
        }
        AnonymousClass033 anonymousClass0332 = this.A01;
        int iA012 = anonymousClass0332.A01();
        for (int i2 = 0; i2 < iA012; i2++) {
            Object objA05 = anonymousClass0332.A05(i2);
            if (objA05 != null) {
                collection.add(objA05);
            }
        }
    }
}
