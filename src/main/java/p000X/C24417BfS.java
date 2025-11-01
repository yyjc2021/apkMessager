package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.BfS */
/* loaded from: classes6.dex */
public final class C24417BfS extends C1H4 {
    public FbUserSession A00;
    public Cn1 A01;
    public BW3 A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1Y;
        MigColorScheme migColorScheme;
        String str;
        String str2;
        ImmutableList immutableListM411of;
        EnumC34131dQ enumC34131dQ;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0S = AbstractC93754aD.A0S(C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s62 = c2h4A0V.A00;
        BZC bzcA05 = C25466Bx4.A05(c41681s62);
        bzcA05.A2P(fbUserSession);
        bzcA05.A01.A07 = AbstractC22352AkD.A0p(bzcA05, 2132032132);
        bzcA05.A02.set(1);
        AbstractC165617oR.A1G(bzcA05, EnumC45451zD.A03);
        bzcA05.A01.A08 = true;
        C25466Bx4 c25466Bx4A2N = bzcA05.A2N();
        C24750yX.A0C(c25466Bx4A2N);
        c2h4A0V.A00(c25466Bx4A2N);
        C22957AuU c22957AuUA05 = C22945AuI.A05(c41681s62);
        c22957AuUA05.A0Z(1.0f);
        c22957AuUA05.A0Y(1.0f);
        c22957AuUA05.A01.A04 = zA1b;
        ImmutableList.Builder builder = ImmutableList.builder();
        BW3 bw3 = this.A02;
        List list = bw3.A00;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            BTP btp = (BTP) obj;
            String str3 = btp.A02;
            if (str3.length() > 0) {
                C27789D4g c27789D4g = new C27789D4g();
                c27789D4g.A06 = str3;
                c27789D4g.A05 = str3;
                c27789D4g.A03 = this.A03;
                builder.add((Object) c27789D4g.A01());
            }
            List<BS0> listA0j = AbstractC12100Xa.A0j((Iterable) btp.A01);
            ArrayList arrayListA1S = AnonymousClass177.A1S(listA0j);
            boolean z = false;
            for (BS0 bs0 : listA0j) {
                C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                c1083656wA0c.A05(this.A03);
                int iA01 = AnonymousClass001.A01(bs0.A04);
                c1083656wA0c.A00 = iA01;
                if (iA01 == 10) {
                    zA1Y = C18O.A1Y(bs0.A00, true);
                    migColorScheme = this.A03;
                    str = "";
                    str2 = "SCREEN_SHARING";
                } else if (iA01 == 16) {
                    zA1Y = C18O.A1Y(bs0.A00, true);
                    migColorScheme = this.A03;
                    str = "";
                    str2 = "NOISE_SUPPRESSION";
                } else if (iA01 != 17) {
                    immutableListM411of = ImmutableList.m410of();
                    C24750yX.A0C(immutableListM411of);
                    c1083656wA0c.A06(immutableListM411of);
                    String str4 = bs0.A06;
                    c1083656wA0c.A08(str4);
                    C5D0 c5d0A00 = null;
                    if (!bw3.A02 && (enumC34131dQ = (EnumC34131dQ) bs0.A03) != null) {
                        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                        MigColorScheme migColorScheme2 = this.A03;
                        Drawable drawableA09 = AbstractC22356AkH.A09(enumC34131dQ, c45761zkA0O, migColorScheme2);
                        C24750yX.A0F(drawableA09);
                        c5d0A00 = C158027b5.A00(drawableA09, "", migColorScheme2.B7P(), zA1b ? 1 : 0);
                    }
                    c1083656wA0c.A03 = c5d0A00;
                    c1083656wA0c.A0A = str4;
                    AbstractC22743Aqr.A02(c1083656wA0c, bs0.A05);
                    DRR.A00(c1083656wA0c, bs0, this, 28);
                    AbstractC22354AkF.A1V(c1083656wA0c, builder);
                    arrayListA1S.add(builder);
                    z = true;
                } else {
                    zA1Y = C18O.A1Y(bs0.A00, true);
                    migColorScheme = this.A03;
                    str = "";
                    str2 = "HD_VIDEO";
                }
                immutableListM411of = ImmutableList.m411of((Object) D12.A00(migColorScheme, str2, str, zA1Y));
                C24750yX.A0C(immutableListM411of);
                c1083656wA0c.A06(immutableListM411of);
                String str42 = bs0.A06;
                c1083656wA0c.A08(str42);
                C5D0 c5d0A002 = null;
                if (!bw3.A02) {
                }
                c1083656wA0c.A03 = c5d0A002;
                c1083656wA0c.A0A = str42;
                AbstractC22743Aqr.A02(c1083656wA0c, bs0.A05);
                DRR.A00(c1083656wA0c, bs0, this, 28);
                AbstractC22354AkF.A1V(c1083656wA0c, builder);
                arrayListA1S.add(builder);
                z = true;
            }
            if (i != AbstractC22353AkE.A05(list, 1) && z) {
                builder.add((Object) C1087458v.A05.A00(this.A03));
            }
            i = i2;
        }
        C22957AuU.A07(c22957AuUA05, builder);
        c22957AuUA05.A0D();
        return AbstractC165607oQ.A0Y(c22957AuUA05.A01, c41681s6, c2h4A0V, c29xA0S);
    }
}
