package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BeH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24344BeH extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public List A02;
    public Function1 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        String strA0Z;
        C24750yX.A0G(c479229a, 0);
        List<BQZ> list = this.A02;
        if (list == null || list.isEmpty()) {
            return AbstractC22352AkD.A0P();
        }
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(AbstractC93754aD.A0S(C0RG.A01, 1.0f, 1), C0RG.A0C, 1.0f, 1);
        Integer num = C0RG.A00;
        C29X c29xA002 = C61682qx.A00(c29xA00, num, 1, 9221401712017801217L);
        MigColorScheme migColorScheme = this.A01;
        C29X c29xA0f = AbstractC22362AkN.A0f(c29xA002, num, migColorScheme.BHB());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C22957AuU c22957AuUA05 = C22945AuI.A05(c41681s62);
        AbstractC22353AkE.A1G(c22957AuUA05, migColorScheme);
        c22957AuUA05.A0W(1.0f);
        Function1 function1 = this.A03;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (BQZ bqz : list) {
            C27650CzL c27650CzL = new C27650CzL();
            c27650CzL.A00 = bqz.A00;
            c27650CzL.A06(bqz.A07);
            Context context = c41681s62.A0C;
            Context contextA08 = AbstractC22353AkE.A08(context);
            Long l = bqz.A06;
            c27650CzL.A05(l == null ? "" : AbstractC165627oS.A14(contextA08, AbstractC22357AkI.A12(DateFormat.getDateTimeInstance(1, 3), l.longValue()), 2132022395));
            Context contextA082 = AbstractC22353AkE.A08(context);
            C272118f.A01(82409);
            long jA0A = AbstractC93754aD.A0A(bqz.A06);
            Long l2 = bqz.A05;
            long jLongValue = l2 != null ? l2.longValue() : 0L;
            long jNow = C18P.A0P().now();
            if ((jLongValue == 0 || jLongValue >= jNow) && (jLongValue != 0 || jA0A >= jNow)) {
                Resources resources = contextA082.getResources();
                long j = bqz.A01;
                String quantityString = resources.getQuantityString(R.plurals._name_removed__res_0x7f120036, (int) j, C18N.A1a(j));
                Resources resources2 = contextA082.getResources();
                long j2 = bqz.A02;
                strA0Z = AbstractC10760Rg.A0Z(quantityString, resources2.getQuantityString(R.plurals._name_removed__res_0x7f120037, (int) j2, C18N.A1a(j2)));
            } else {
                Resources resources3 = contextA082.getResources();
                long j3 = bqz.A01;
                strA0Z = resources3.getQuantityString(R.plurals._name_removed__res_0x7f120038, (int) j3, C18N.A1a(j3));
            }
            C24750yX.A0F(strA0Z);
            c27650CzL.A02 = AnonymousClass570.A00(strA0Z);
            c27650CzL.A03(migColorScheme);
            c27650CzL.A01(AbstractC157497a8.A01(C0C4.A04(bqz.A08), AbstractC53282Ze.A0A, EnumC53302Zg.ROUND_RECT, migColorScheme, "", 0));
            c27650CzL.A02(DAC.A00(EnumC34141dR.A0A, C2JK.SIZE_32, (S2B) function1.invoke(bqz), migColorScheme, AbstractC480029j.A08(c2h4A0V, 2132022396)));
            arrayListA1R.add(c27650CzL.A00());
        }
        c22957AuUA05.A2O(AbstractC07670Bu.A00(arrayListA1R));
        c22957AuUA05.A0D();
        return AbstractC165607oQ.A0Y(c22957AuUA05.A01, c41681s6, c2h4A0V, c29xA0f);
    }
}
