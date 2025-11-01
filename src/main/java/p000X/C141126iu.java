package p000X;

import com.facebook.quicklog.reliability.UserFlowLogger;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6iu */
/* loaded from: classes4.dex */
public final class C141126iu {
    public int A00;
    public C3Cf A01;
    public String A02;
    public String A03;
    public boolean A04;
    public final C273418w A06 = C273518x.A00(65687);
    public final C273418w A05 = C273518x.A00(66086);

    public C141126iu() {
        ((C126125wc) new C271818c(65825).get()).A00(C0RG.A01, new Runnable() { // from class: X.6iv
            public static final String __redex_internal_original_name = "SearchNavigationQplLogger$1";

            public RunnableC141136iv() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                C141126iu c141126iu = this.A00;
                if (C141126iu.A01(c141126iu, C18P.A06(c141126iu.A02)) != null) {
                    c141126iu.A06(C18P.A06(c141126iu.A02), ECE.A00(29), false);
                }
            }
        });
    }

    public static final UserFlowLogger A00(C141126iu c141126iu) {
        return (UserFlowLogger) c141126iu.A06.A00.get();
    }

    public static final Long A01(C141126iu c141126iu, int i) {
        long jGenerateFlowId = A00(c141126iu).generateFlowId(282136431, i);
        Long lValueOf = Long.valueOf(jGenerateFlowId);
        if (A00(c141126iu).isOngoingFlow(jGenerateFlowId)) {
            return lValueOf;
        }
        return null;
    }

    @NeverInline
    public static final void A02(C141126iu c141126iu) {
        C3Cf c3Cf = c141126iu.A01;
        if (c3Cf != null) {
            c3Cf.A00();
        }
        c141126iu.A01 = null;
        c141126iu.A02 = null;
        c141126iu.A03 = null;
        c141126iu.A04 = false;
        c141126iu.A00 = 0;
    }

    @NeverInline
    public final void A03(int i, String str) {
        Long lA01 = A01(this, i);
        if (lA01 != null) {
            A00(this).flowEndCancel(lA01.longValue(), str);
            A02(this);
        }
    }

    public final void A04(int i, String str) {
        Long lA01 = A01(this, i);
        if (lA01 != null) {
            A00(this).flowMarkPoint(lA01.longValue(), str);
        }
    }

    public final void A05(int i, String str, String str2) {
        C24750yX.A0G(str2, 2);
        Long lA01 = A01(this, i);
        if (lA01 != null) {
            A00(this).flowAnnotate(lA01.longValue(), str, str2);
        }
    }

    @NeverInline
    public final void A06(int i, String str, boolean z) {
        Long lA01 = A01(this, i);
        if (lA01 != null) {
            A00(this).flowAnnotate(lA01.longValue(), str, z);
        }
    }
}
