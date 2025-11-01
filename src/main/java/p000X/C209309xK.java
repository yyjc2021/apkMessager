package p000X;

import android.content.Context;
import com.facebook.quicklog.reliability.UserFlowConfig;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.9xK */
/* loaded from: classes5.dex */
public final class C209309xK {
    public final C273418w A00 = C273318u.A00(131714);
    public final C273418w A01 = C273518x.A00(69193);

    public final void A00(Context context, C51012Nm c51012Nm) {
        C207689tP c207689tP;
        boolean zEquals;
        String strA00;
        C207699tQ c207699tQ = (C207699tQ) C273418w.A0D(this.A01);
        Map map = c207699tQ.A03;
        synchronized (map) {
            Object c207689tP2 = map.get(c51012Nm);
            if (c207689tP2 == null) {
                c207699tQ.A00 = AbstractC08010Dg.A01.A03();
                long jGenerateFlowId = AbstractC93744aC.A0O(c207699tQ.A02).generateFlowId(326908067, c207699tQ.A00);
                EnumC79923nS enumC79923nS = c51012Nm.A05;
                C4TP c4tp = C4TP.$redex_init_class;
                int iOrdinal = enumC79923nS.ordinal();
                if (iOrdinal == 0) {
                    strA00 = "inbox";
                } else {
                    if (iOrdinal != 1) {
                        throw new InvalidParameterException("Invalid ui type");
                    }
                    strA00 = AbstractC76793hO.A00(64);
                }
                c207689tP2 = new C207689tP(c207699tQ, new UserFlowConfig(strA00, false), c51012Nm, jGenerateFlowId);
                map.put(c51012Nm, c207689tP2);
            }
            c207689tP = (C207689tP) c207689tP2;
        }
        C207699tQ c207699tQ2 = c207689tP.A03;
        C51012Nm c51012Nm2 = c207689tP.A02;
        Map map2 = c207699tQ2.A03;
        synchronized (map2) {
            zEquals = c207689tP.equals(map2.get(c51012Nm2));
        }
        if (zEquals || !C18N.A1X(AbstractC165637oT.A0f(c207699tQ2.A01), 36317461773169182L)) {
            AbstractC93744aC.A0O(c207699tQ2.A02).flowStartIfNotOngoing(c207689tP.A00, c207689tP.A01);
        } else {
            synchronized (map2) {
                map2.remove(c51012Nm2);
            }
        }
        N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.bloks.mwb.education_notice.interstitial");
        n3iA0D.A02("intervention_id", String.valueOf(c51012Nm.A01));
        n3iA0D.A02("payload", c51012Nm.A06);
        n3iA0D.A02(AnonymousClass000.A00(46), String.valueOf(c207699tQ2.A00));
        n3iA0D.A00 = C18N.A1X(AbstractC165637oT.A0f(c207699tQ2.A01), 36317461773169182L) ? 326908067 : 719983200;
        ((C44827L7j) C273418w.A0D(this.A00)).A0B(context, n3iA0D.A00());
    }

    public final void A01(Context context, C51012Nm... c51012NmArr) {
        C24750yX.A0G(c51012NmArr, 1);
        N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.bloks.mwb.cm.education_notice.interstitial");
        ArrayList arrayListA0u = AnonymousClass001.A0u(c51012NmArr.length);
        for (C51012Nm c51012Nm : c51012NmArr) {
            arrayListA0u.add(String.valueOf(c51012Nm.A01));
        }
        n3iA0D.A06.put("intervention_ids", arrayListA0u);
        ((C44827L7j) C273418w.A0D(this.A00)).A0B(context, n3iA0D.A00());
    }
}
