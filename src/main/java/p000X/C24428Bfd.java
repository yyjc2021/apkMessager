package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bfd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24428Bfd extends C1H4 {
    public FbUserSession A00;
    public C27013CnP A01;
    public CXp A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Object objA01;
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, this.A03);
        CXp cXp = this.A02;
        List listA0f = AbstractC22364AkP.A0f(cXp.A01, c479229a);
        List listA0f2 = AbstractC22364AkP.A0f(cXp.A03, c479229a);
        CJY cjy = (CJY) AbstractC41083Jbs.A00(cXp.A04, c479229a);
        if (cjy == null) {
            cjy = CJY.A02;
        }
        C273418w.A0G(cXp.A0D);
        if (C18N.A1X(C1CO.A0B(cXp.A05, 0), 36323852682810117L)) {
            FbUserSession fbUserSession = this.A00;
            MigColorScheme migColorScheme = this.A03;
            CXp cXp2 = this.A02;
            C18Q.A0W(fbUserSession, migColorScheme, cXp2);
            C1090359y c1090359y = new C1090359y();
            c1090359y.A00 = fbUserSession;
            c1090359y.A02 = migColorScheme;
            c1090359y.A01 = cXp2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            DBB.A08(dbbA00, c1090359y);
        }
        if (C18N.A1V(AbstractC62132rj.A03(), AbstractC22361AkM.A0b(cXp.A07), 36315726623942760L)) {
            C27858DAo c27858DAoA00 = C27858DAo.A00();
            C27858DAo.A03(c27858DAoA00, c479229a, 2132033548);
            c27858DAoA00.A06(new DRA(this, 11));
            C27378Ctr c27378CtrA05 = c27858DAoA00.A05();
            dbbA00.A0D(2132033550);
            dbbA00.A0F(c27378CtrA05);
            dbbA00.A0C(2132033549);
        }
        C273418w.A0G(cXp.A0D);
        if (C18N.A1X(C1CO.A0B(cXp.A05, 0), 36323852682679044L) && !listA0f.isEmpty()) {
            C27789D4g c27789D4g = new C27789D4g();
            C27789D4g.A00(c27789D4g, c479229a, 2132033547);
            c27789D4g.A04 = AbstractC480029j.A08(c479229a, 2132033539);
            c27789D4g.A07 = true;
            c27789D4g.A01 = DFH.A01(this, 130);
            c27789D4g.A03 = this.A03;
            C1086258j c1086258jA01 = c27789D4g.A01();
            ImmutableList.Builder builder = dbbA00.A03;
            builder.add((Object) c1086258jA01);
            C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, new C22371AkX(11, C41681s6.A00(c41681s6), this));
            FbUserSession fbUserSession2 = this.A00;
            CXp cXp3 = this.A02;
            MigColorScheme migColorScheme2 = this.A03;
            E8B e8b = (E8B) c0k4A00.getValue();
            C18Q.A0J(1, fbUserSession2, cXp3, migColorScheme2, e8b);
            C1090159w c1090159w = new C1090159w();
            c1090159w.A00 = fbUserSession2;
            c1090159w.A02 = cXp3;
            c1090159w.A03 = migColorScheme2;
            c1090159w.A01 = e8b;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) c1090159w);
        }
        C273418w.A0G(cXp.A0D);
        if (C18N.A1X(C1CO.A0B(cXp.A05, 0), 36323852682351363L) && !listA0f2.isEmpty()) {
            C27789D4g c27789D4g2 = new C27789D4g();
            C27789D4g.A00(c27789D4g2, c479229a, 2132033545);
            c27789D4g2.A04 = AbstractC480029j.A08(c479229a, 2132033546);
            c27789D4g2.A07 = true;
            c27789D4g2.A01 = DFH.A01(this, 129);
            MigColorScheme migColorScheme3 = this.A03;
            c27789D4g2.A03 = migColorScheme3;
            C1086258j c1086258jA012 = c27789D4g2.A01();
            ImmutableList.Builder builder2 = dbbA00.A03;
            builder2.add((Object) c1086258jA012);
            if (cjy.ordinal() == 0) {
                Context contextA00 = C41681s6.A00(c41681s6);
                C23030Avj c23030Avj = new C23030Avj(new C22386Akm(this, 8), migColorScheme3.AwF(), 1);
                Resources resourcesA0F = C18N.A0F(contextA00);
                String strA08 = AbstractC480029j.A08(c479229a, 2132033541);
                String strA082 = AbstractC480029j.A08(c479229a, 2132033542);
                C0DK c0dk = new C0DK(resourcesA0F);
                c0dk.A03(strA08);
                SpannableString spannableStringA0D = AbstractC22359AkK.A0D(c0dk, c23030Avj, "[[thread-manager-setting-try-again]]", strA082);
                int i = D9Y.A00;
                int i2 = D9Y.A01;
                LightColorScheme.A00();
                C24750yX.A0G(spannableStringA0D, 0);
                MigColorScheme migColorScheme4 = this.A03;
                C24750yX.A0G(migColorScheme4, 0);
                objA01 = D9Y.A01(migColorScheme4, spannableStringA0D, i2, i, i2);
            } else {
                CXp cXp4 = this.A02;
                C24750yX.A0H(migColorScheme3, 1, cXp4);
                C5A0 c5a0 = new C5A0();
                c5a0.A01 = migColorScheme3;
                c5a0.A00 = cXp4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                objA01 = c5a0;
            }
            builder2.add(objA01);
        }
        Context contextA002 = C41681s6.A00(c41681s6);
        C23030Avj c23030Avj2 = new C23030Avj(new C22386Akm(this, 7), this.A03.AwF(), 1);
        Resources resourcesA0F2 = C18N.A0F(contextA002);
        String strA083 = AbstractC480029j.A08(c479229a, 2132033543);
        String strA084 = AbstractC480029j.A08(c479229a, 2132033544);
        C0DK c0dk2 = new C0DK(resourcesA0F2);
        c0dk2.A03(strA083);
        SpannableString spannableStringA0D2 = AbstractC22359AkK.A0D(c0dk2, c23030Avj2, "[[device-settings-storage-management]]", strA084);
        int i3 = D9Y.A00;
        int i4 = D9Y.A01;
        LightColorScheme.A00();
        C24750yX.A0G(spannableStringA0D2, 0);
        MigColorScheme migColorScheme5 = this.A03;
        C24750yX.A0G(migColorScheme5, 0);
        DBB.A08(dbbA00, D9Y.A01(migColorScheme5, spannableStringA0D2, i4, i3, i4));
        return dbbA00.A0A();
    }
}
