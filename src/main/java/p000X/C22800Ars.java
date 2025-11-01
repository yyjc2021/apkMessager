package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;

/* renamed from: X.Ars, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22800Ars extends C1H4 {
    public final FbUserSession A00;
    public final MigColorScheme A01;
    public final Boolean A02;
    public final Long A03;
    public final Long A04;

    public C22800Ars(FbUserSession fbUserSession, MigColorScheme migColorScheme, Boolean bool, Long l, Long l2) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = migColorScheme;
        this.A04 = l;
        this.A03 = l2;
        this.A02 = bool;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        Long l;
        Boolean bool;
        C24750yX.A0G(c479229a, 0);
        Long l2 = this.A03;
        if (l2 != null) {
            long jLongValue = l2.longValue();
            if (jLongValue != 0 && (l = this.A04) != null && (bool = this.A02) != null && bool.booleanValue()) {
                int i = (int) jLongValue;
                Integer numValueOf = Integer.valueOf(i);
                C41681s6 c41681s6 = c479229a.A06;
                Context context = c41681s6.A0C;
                String strA00 = C0RB.A00(C18N.A0F(context), numValueOf, null, true, true, false);
                long jLongValue2 = l.longValue();
                String strA002 = C0RB.A00(C18N.A0F(context), Integer.valueOf((int) jLongValue2), null, true, true, false);
                C29Y c29y = C29X.A02;
                C29X c29xA00 = C61682qx.A00(null, C0RG.A09, 0, AbstractC480029j.A01(c479229a));
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                if (jLongValue2 <= 0) {
                    C41681s6 c41681s62 = c2h4A0V.A00;
                    C2HE c2heA05 = C2H9.A05(c41681s62, 0);
                    c2heA05.A2q(AbstractC165607oQ.A09(c41681s62).getQuantityString(R.plurals._name_removed__res_0x7f1200ee, i, strA00));
                    c2heA05.A2p(this.A01);
                    c2heA05.A2V();
                    c2heA05.A2Z();
                    AbstractC93744aC.A1H(c2h4A0V, c2heA05);
                    return C2H5.A0f(c41681s6, c2h4A0V, c29xA00);
                }
                C41681s6 c41681s63 = c2h4A0V.A00;
                C78993ln c78993lnA05 = C78983lm.A05(c41681s63);
                Context context2 = c41681s63.A0C;
                c78993lnA05.A2Q(context2.getResources().getDimension(2132344911));
                MigColorScheme migColorScheme = this.A01;
                c78993lnA05.A2R(migColorScheme.AXN());
                c78993lnA05.A1z(AnonymousClass277.RIGHT, 2132344832);
                C2HE c2heA0e = AbstractC22353AkE.A0e(c78993lnA05.A2O(), c41681s63, c2h4A0V, 0);
                c2heA0e.A2q(context2.getResources().getQuantityString(R.plurals._name_removed__res_0x7f1200ed, i, strA002, strA00));
                c2heA0e.A2p(migColorScheme);
                c2heA0e.A2V();
                c2heA0e.A2Z();
                AbstractC93744aC.A1H(c2h4A0V, c2heA0e);
                return C2H5.A0f(c41681s6, c2h4A0V, c29xA00);
            }
        }
        return C2H5.A0R(c479229a.A06);
    }
}
