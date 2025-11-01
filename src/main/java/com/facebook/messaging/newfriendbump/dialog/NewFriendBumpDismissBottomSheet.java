package com.facebook.messaging.newfriendbump.dialog;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC22360AkL;
import p000X.AbstractC43861wL;
import p000X.AbstractC49322Fi;
import p000X.AbstractC93754aD;
import p000X.C0RG;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.C25098BqR;
import p000X.C26D;
import p000X.C26u;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C29974E3p;
import p000X.C29T;
import p000X.C29V;
import p000X.C29W;
import p000X.C29X;
import p000X.C29Y;
import p000X.C2GF;
import p000X.C2GG;
import p000X.C2H1;
import p000X.C41681s6;
import p000X.C45761zk;
import p000X.C61682qx;
import p000X.EnumC49722Gy;
import p000X.EnumC94054aj;
import p000X.GwI;
import p000X.InterfaceC90634Ku;

/* loaded from: classes7.dex */
public final class NewFriendBumpDismissBottomSheet extends MigBottomSheetDialogFragment {
    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6, 66203);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C273418w c273418wA00 = C273318u.A00(99588);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C29Y c29y = C29X.A02;
        AbstractC22360AkL.A1D(c26uA01, C61682qx.A00(null, C0RG.A06, 0, Double.doubleToRawLongBits(16.0d)), C0RG.A00, new C29974E3p(19, this, c273418wA00));
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2P(migColorSchemeA0d.B7P());
        c2ggA05.A2S(c45761zkA0O.A00());
        c2ggA05.A0F();
        AbstractC49322Fi.A00(c2ggA05, AbstractC165637oT.A0T(null, C0RG.A1G, new C29974E3p(20, this, c273418wA00)));
        c2ggA05.A0D();
        c26uA01.A2P(c2ggA05.A00);
        CharSequence charSequenceA0K = c41681s6.A0K(2132029078);
        C29T c29t = C29T.A07;
        C29V c29v = C29V.A09;
        C29W c29w = C29W.A02;
        long jA0G = AbstractC165627oS.A0G();
        Integer num = C0RG.A03;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA0G);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c26uA01.A2P(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA00, c29w, enumC49722Gy, c29v, null, c29t, migColorSchemeA0d, null, charSequenceA0K, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        CharSequence charSequenceA0K2 = c41681s6.A0K(2132029077);
        C29T c29t2 = C29T.A09;
        C29V c29v2 = C29V.A0B;
        c26uA01.A2P(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(null, num, 0, Double.doubleToRawLongBits(24.0d)), c29w, enumC49722Gy, c29v2, null, c29t2, migColorSchemeA0d, null, charSequenceA0K2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        return AbstractC165607oQ.A0X(c26uA01, new C25098BqR(null, c29v2, new GwI(c273418wA00, this, 6), EnumC94054aj.A02, migColorSchemeA0d, c41681s6.A0K(2132029076), null, null, null, true));
    }
}
