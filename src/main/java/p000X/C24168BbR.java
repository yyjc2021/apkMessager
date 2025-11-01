package p000X;

import android.content.res.Resources;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.BbR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24168BbR extends C1H4 {
    public BTJ A00;
    public CWT A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        String strA0t;
        Long l;
        BT1 bt1A00;
        int i;
        Long l2;
        Long l3;
        C24750yX.A0G(c479229a, 0);
        C51982Sb c51982SbA0Q = AbstractC22364AkP.A0Q();
        C22957AuU c22957AuUA05 = C22945AuI.A05(c479229a.A06);
        c22957AuUA05.A15(this.A02.AlR());
        c22957AuUA05.A0Y(1.0f);
        c22957AuUA05.A0Z(1.0f);
        c22957AuUA05.A0T();
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator itA10 = AbstractC22353AkE.A10(this.A00.A00);
        while (itA10.hasNext()) {
            BQY bqy = (BQY) itA10.next();
            String str = bqy.A0A;
            if (str != null && str.length() != 0) {
                C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                MigColorScheme migColorScheme = this.A02;
                c1083656wA0c.A05(migColorScheme);
                String str2 = bqy.A0A;
                if (str2 == null) {
                    throw AnonymousClass001.A0O();
                }
                c1083656wA0c.A08(str2);
                Integer num = bqy.A01;
                if (num != C0RG.A00 || (l3 = bqy.A02) == null) {
                    if (num == C0RG.A01 && (l2 = bqy.A03) != null) {
                        bt1A00 = D9S.A01(l2.longValue());
                        i = 2132018223;
                    } else if (num != C0RG.A0C || (l = bqy.A04) == null) {
                        strA0t = "";
                    } else {
                        bt1A00 = D9S.A00(l.longValue());
                        i = 2132018207;
                    }
                    strA0t = AbstractC22356AkH.A0t(c479229a, bt1A00.A00, bt1A00.A01, i);
                } else {
                    strA0t = AbstractC480029j.A09(c479229a, D9S.A02("h:mm a", D9S.A03(l3.longValue())), 2132018213);
                }
                c1083656wA0c.A07(strA0t);
                c1083656wA0c.A01();
                DRR.A00(c1083656wA0c, bqy, this, 0);
                BTJ btj = this.A00;
                if (btj.A02) {
                    AbstractC22355AkG.A1S(c1083656wA0c, AbstractC26529CfD.A00(new DSK(this, bqy, 0), migColorScheme, "", 0, ((Set) btj.A01).contains(bqy)));
                }
                AbstractC22358AkJ.A1N(c1083656wA0c, builderA0x);
            }
        }
        C22957AuU.A07(c22957AuUA05, builderA0x);
        c22957AuUA05.A01.A02 = c51982SbA0Q;
        return C22957AuU.A06(c22957AuUA05);
    }
}
