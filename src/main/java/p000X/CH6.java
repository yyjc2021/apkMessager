package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class CH6 extends AbstractC88524Ao {
    public final MigColorScheme A00;

    @NeverInline
    public CH6(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 1);
        this.A00 = migColorScheme;
    }

    @Override // p000X.AbstractC88524Ao
    public C1GB A00(C1GB c1gb, C41681s6 c41681s6, C3d3 c3d3, Object obj) {
        BWJ bwj;
        Double d;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0j(1, c1gb, obj, c3d3);
        HeterogeneousMap heterogeneousMap = ((C52992Xz) c3d3).A01;
        C22949AuM c22949AuM = (C22949AuM) heterogeneousMap.A00(C22949AuM.A01);
        if ((c22949AuM != null ? c22949AuM.A00 : null) != EnumC28201Db.A0H || (bwj = (BWJ) heterogeneousMap.A00(BWJ.A03)) == null || (d = bwj.A00) == null) {
            return c1gb;
        }
        double dDoubleValue = d.doubleValue();
        C0DK c0dkA0H = AbstractC165637oT.A0H(c41681s6.A0C);
        c0dkA0H.A02(2132025298);
        c0dkA0H.A07(AbstractC93724aA.A00(922), String.valueOf(C09670Ly.A00(dDoubleValue * 100.0d)));
        String strA03 = C24750yX.A03(c0dkA0H.A00());
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2P(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, C29V.A0B, null, C29T.A02, this.A00, null, strA03, null, null, 1.0f, Float.MAX_VALUE, 1, false, false, true, false, false, false, false));
        return AbstractC165607oQ.A0X(c26uA01, c1gb);
    }
}
