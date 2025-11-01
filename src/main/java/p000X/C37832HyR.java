package p000X;

import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;

/* renamed from: X.HyR */
/* loaded from: classes8.dex */
public final class C37832HyR extends C36821iQ {
    public final /* synthetic */ JUS A00;

    public C37832HyR(JUS jus) {
        this.A00 = jus;
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
        JQ0 jq0;
        JUS jus = this.A00;
        JM8 jm8 = jus.A06;
        if (jm8 != null && (jq0 = jm8.A00.A0D) != null) {
            jq0.A01.A09(jq0.A00, C0RG.A0C);
        }
        JQC jqc = jus.A07;
        if (jqc.A00) {
            return;
        }
        jqc.A00 = true;
        C273418w.A0C(jqc.A01).markerEnd(5505178, (short) 4);
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        JQ0 jq0;
        C41999JtV c41999JtV;
        JXR jxr;
        AbstractCollection abstractCollection = (AbstractCollection) obj2;
        JUS jus = this.A00;
        if (jus.A06 == null || !abstractCollection.isEmpty() || (jq0 = jus.A06.A00.A0D) == null || (jxr = (c41999JtV = jq0.A01).A0P) == null) {
            return;
        }
        if (jxr.A06 == null) {
            c41999JtV.A09(jq0.A00, C0RG.A01);
        } else {
            JXR.A00(null, jxr, jxr.A0G);
            jxr.A01();
        }
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
        ImmutableList immutableList = (ImmutableList) obj2;
        JUS jus = this.A00;
        JQC jqc = jus.A07;
        if (!jqc.A00) {
            C273418w.A0C(jqc.A01).markerPoint(5505178, "media_load_complete");
        }
        C273418w.A0C(((C205739pR) jus.A02.get()).A00).markerEnd(5505171, (short) 2);
        JM8 jm8 = jus.A06;
        if (jm8 != null) {
            JXS jxs = jm8.A00;
            if (jxs.A0D != null && !immutableList.isEmpty()) {
                JQ0 jq0 = jxs.A0D;
                jq0.A01.A09(jq0.A00, C0RG.A0N);
            }
            C37520HsF c37520HsF = jxs.A0G;
            if (c37520HsF != null) {
                c37520HsF.A0K(immutableList);
            }
        }
    }
}
