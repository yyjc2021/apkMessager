package p000X;

import android.R;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.EvF, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31888EvF extends C1H4 {
    public FbUserSession A00;
    public C110035Du A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(C61682qx.A00(null, C0RG.A07, zA1b ? 1 : 0, Double.doubleToRawLongBits(1.0d)), C0RG.A0F, Boolean.valueOf(zA1b), 2), C0RG.A00, AbstractC480029j.A06(c479229a, R.attr.selectableItemBackground), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2HE c2heA05 = C2H9.A05(c41681s6, zA1b ? 1 : 0);
        C110035Du c110035Du = this.A01;
        c2heA05.A2q(c110035Du.A02);
        C29T c29t = C29T.A05;
        c2heA05.A2o(c29t);
        c2heA05.A2n(C29V.A06);
        MigColorScheme migColorScheme = c110035Du.A00;
        c2heA05.A2p(migColorScheme);
        c2heA05.A0M();
        C2H9 c2h9A2N = c2heA05.A2N();
        String str = c110035Du.A01;
        if (str == null) {
            C2H4 c2h4A00 = C1GB.A00(c41681s6);
            c2h4A00.A00(c2h9A2N);
            return C2H5.A0W(c41681s6, c2h4A00, c29xA01);
        }
        C2HE c2heA052 = C2H9.A05(c41681s6, zA1b ? 1 : 0);
        c2heA052.A2q(AbstractC10760Rg.A0Z(" \u2022 ", str));
        c2heA052.A2o(c29t);
        c2heA052.A2V();
        c2heA052.A2p(migColorScheme);
        c2heA052.A0M();
        C2H9 c2h9A2N2 = c2heA052.A2N();
        C2H4 c2h4A002 = C1GB.A00(c41681s6);
        c2h4A002.A00(c2h9A2N);
        c2h4A002.A00(c2h9A2N2);
        return C2H5.A0W(c41681s6, c2h4A002, c29xA01);
    }
}
