package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class CH5 extends AbstractC88524Ao {
    public final MigColorScheme A00;

    @NeverInline
    public CH5(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 1);
        this.A00 = migColorScheme;
    }

    @Override // p000X.AbstractC88524Ao
    public C1GB A00(C1GB c1gb, C41681s6 c41681s6, C3d3 c3d3, Object obj) {
        BWJ bwj;
        Double d;
        Integer num;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, c1gb);
        C18O.A1L(obj, 2, c3d3);
        HeterogeneousMap heterogeneousMap = ((C52992Xz) c3d3).A01;
        C22949AuM c22949AuM = (C22949AuM) heterogeneousMap.A00(C22949AuM.A01);
        if ((c22949AuM != null ? c22949AuM.A00 : null) != EnumC28201Db.A0E || (bwj = (BWJ) heterogeneousMap.A00(BWJ.A03)) == null || (d = bwj.A01) == null || (num = bwj.A02) == null) {
            return c1gb;
        }
        String str = String.format("%.1f (%d)", Arrays.copyOf(new Object[]{d, num}, 2));
        C24750yX.A0C(str);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A73;
        MigColorScheme migColorScheme = this.A00;
        AbstractC22353AkE.A1D(enumC34131dQ, c45761zkA0O, c49312FhA05, migColorScheme.BCP());
        c49312FhA05.A0a(20.0f);
        c49312FhA05.A0p(20.0f);
        AbstractC22354AkF.A1O(anonymousClass273A01, c49312FhA05);
        anonymousClass273A01.A2P(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, C29V.A0B, null, C29T.A02, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, zA0Q ? 1 : 0, false, false, zA0Q, false, false, false, false));
        c26uA01.A2O(anonymousClass273A01);
        return AbstractC165607oQ.A0X(c26uA01, c1gb);
    }
}
