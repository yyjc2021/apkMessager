package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BpH */
/* loaded from: classes6.dex */
public final class C25026BpH extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public G8P A02;
    public BW2 A03;
    public MigColorScheme A04;
    public String A05;

    private final ImmutableList A05(BS0 bs0) {
        boolean zA1Y;
        MigColorScheme migColorScheme;
        String str;
        String str2;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Number number = (Number) bs0.A01;
        if (number != null) {
            builderA0x.add((Object) AbstractC157487a7.A01(this.A04, "", number.intValue()));
        }
        int iA01 = AnonymousClass001.A01(bs0.A04);
        if (iA01 != 16) {
            if (iA01 == 17) {
                zA1Y = C18O.A1Y(bs0.A00, true);
                migColorScheme = this.A04;
                str = "";
                str2 = "HD_VIDEO";
            }
            return C1C4.A01(builderA0x);
        }
        zA1Y = C18O.A1Y(bs0.A00, true);
        migColorScheme = this.A04;
        str = "";
        str2 = "NOISE_SUPPRESSION";
        builderA0x.add((Object) D12.A00(migColorScheme, str2, str, zA1Y));
        return C1C4.A01(builderA0x);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v33, types: [X.7ke] */
    /* JADX WARN: Type inference failed for: r1v38, types: [X.5A6, java.lang.Object] */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24691Bjs c24691Bjs;
        C109625Cf c109625CfA00;
        String str;
        boolean z;
        C5D0 c5d0A00;
        String str2;
        boolean z2;
        Object objA00;
        C24750yX.A0G(c479229a, 0);
        boolean z3 = this.A03.A09;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        if (z3) {
            C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1)), C0RG.A0C, 1.0f, 1).A00(this.A01);
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            if (this.A03.A08) {
                C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A4n;
                EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_16;
                MigColorScheme migColorScheme = this.A04;
                Drawable drawableA0B = c45761zkA0O.A0B(enumC34131dQ, enumC45771zl, migColorScheme.BCT());
                String strA08 = AbstractC480029j.A08(c2h4A0V, 2132032168);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) strA08);
                C41681s6 c41681s62 = c2h4A0V.A00;
                int iA03 = C0CS.A03(AbstractC22358AkJ.A0E(c41681s62), 10.0f);
                drawableA0B.setBounds(0, 0, iA03, iA03);
                spannableStringBuilder.setSpan(new C36587HZx(drawableA0B, 2), 0, 1, 33);
                C29X c29xA0P = AbstractC165637oT.A0P(null, C0RG.A00, 0);
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                C114035Wo c114035WoA06 = C114025Wn.A06(c2h4A0V2.A00);
                c114035WoA06.A2Q(this.A00);
                c114035WoA06.A2R(migColorScheme);
                c114035WoA06.A2L("");
                c114035WoA06.A2T(spannableStringBuilder);
                AbstractC22359AkK.A1K(c114035WoA06.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0P);
            }
            C22957AuU c22957AuUA05 = C22945AuI.A05(c2h4A0V.A00);
            c22957AuUA05.A0Z(1.0f);
            c22957AuUA05.A0Y(1.0f);
            c22957AuUA05.A01.A04 = true;
            ImmutableList.Builder builder = ImmutableList.builder();
            BW2 bw2 = this.A03;
            for (BTP btp : bw2.A06) {
                List<BS0> listA0j = AbstractC12100Xa.A0j((Iterable) btp.A01);
                if (!listA0j.isEmpty()) {
                    C27789D4g c27789D4g = new C27789D4g();
                    String str3 = btp.A02;
                    C24750yX.A0G(str3, 0);
                    c27789D4g.A06 = str3;
                    c27789D4g.A05 = str3;
                    MigColorScheme migColorScheme2 = this.A04;
                    c27789D4g.A03 = migColorScheme2;
                    BTR btr = (BTR) btp.A00;
                    if (btr != null) {
                        c27789D4g.A04 = btr.A01;
                        c27789D4g.A01 = DFH.A01(btr, 116);
                    }
                    builder.add(c27789D4g.A01());
                    ArrayList arrayListA1R = AnonymousClass177.A1R(listA0j);
                    for (BS0 bs0 : listA0j) {
                        Number number = (Number) bs0.A04;
                        if (number == C0RG.A0A) {
                            BTS bts = bw2.A01;
                            List list = bw2.A07;
                            C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(this.A02, 107);
                            FbUserSession fbUserSession = this.A00;
                            AbstractC22361AkM.A0y(2, list, migColorScheme2, fbUserSession);
                            objA00 = new C5A6();
                            objA00.A01 = bts;
                            objA00.A03 = list;
                            objA00.A04 = c22615AoZA0w;
                            objA00.A02 = migColorScheme2;
                            objA00.A00 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } else {
                            C1083656w c1083656wA0W = AbstractC22355AkG.A0W(migColorScheme2);
                            c1083656wA0W.A00 = number.intValue();
                            AbstractC22743Aqr.A02(c1083656wA0W, bs0.A05);
                            EnumC34131dQ enumC34131dQ2 = (EnumC34131dQ) bs0.A03;
                            if (enumC34131dQ2 == null) {
                                c5d0A00 = null;
                            } else {
                                C45761zk c45761zkA0O2 = AbstractC93754aD.A0O();
                                MigColorScheme migColorScheme3 = this.A04;
                                Drawable drawableA09 = AbstractC22356AkH.A09(enumC34131dQ2, c45761zkA0O2, migColorScheme3);
                                C24750yX.A0F(drawableA09);
                                c5d0A00 = C158027b5.A00(drawableA09, "", migColorScheme3.B7P(), 0);
                            }
                            c1083656wA0W.A03 = c5d0A00;
                            c1083656wA0W.A06(A05(bs0));
                            DRR drr = new DRR(bs0, this, 27);
                            Object obj = bs0.A00;
                            if (obj != null) {
                                str2 = "android.widget.Switch";
                                z2 = true;
                            } else {
                                str2 = "android.widget.Button";
                                z2 = false;
                            }
                            c1083656wA0W.A02(C5Z0.A00(drr, null, migColorScheme2, null, null, str2, z2, C18O.A1Y(obj, true)));
                            if (number == C0RG.A1G) {
                                C1083956z c1083956zA01 = AbstractC1083856y.A01(bs0.A06, migColorScheme2.Amk());
                                if (c1083956zA01 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                c1083656wA0W.A03(c1083956zA01);
                            } else {
                                c1083656wA0W.A08(bs0.A06);
                            }
                            objA00 = c1083656wA0W.A00();
                        }
                        builder.add(objA00);
                        AbstractC22352AkD.A1X(arrayListA1R);
                    }
                }
            }
            C22957AuU.A07(c22957AuUA05, builder);
            c22957AuUA05.A0D();
            return AbstractC165607oQ.A0Y(c22957AuUA05.A01, c41681s6, c2h4A0V, c29xA00);
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1));
        Integer num2 = C0RG.A0C;
        C29X c29xA002 = C61672qw.A00(c29xA0d, num2, 1.0f, 1).A00(this.A01);
        C41681s6 c41681s63 = c479229a.A06;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        BZC bzcA05 = C25466Bx4.A05(c41681s64);
        bzcA05.A2P(this.A00);
        bzcA05.A2Q(AbstractC480029j.A08(c2h4A0V3, 2132032134));
        AbstractC165617oR.A1G(bzcA05, EnumC45451zD.A03);
        C25466Bx4 c25466Bx4A2N = bzcA05.A2N();
        C24750yX.A0C(c25466Bx4A2N);
        c2h4A0V3.A00(c25466Bx4A2N);
        C194979Hm c194979Hm = this.A03.A00;
        if (c194979Hm.A01) {
            String str4 = this.A05;
            Context contextA00 = AbstractC480329m.A00(c2h4A0V3);
            MigColorScheme migColorScheme4 = this.A04;
            int iA0A = AbstractC165627oS.A0A(str4, migColorScheme4, 1);
            CUB cub = new CUB();
            cub.A03 = str4;
            cub.A00 = contextA00;
            cub.A02 = migColorScheme4;
            cub.A01 = C273318u.A00(67458);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbUserSession fbUserSession2 = this.A00;
            boolean z4 = c194979Hm.A00;
            EGH egh = new EGH(this, 30);
            EGH egh2 = new EGH(this, 31);
            C24750yX.A0G(fbUserSession2, 0);
            ImmutableList immutableList = ((C1917291p) C273418w.A0D(cub.A01)).A00;
            MigColorScheme migColorScheme5 = cub.A02;
            C28196DPu c28196DPu = new C28196DPu(fbUserSession2, cub);
            C28195DPt c28195DPt = new C28195DPt(egh);
            EGH egh3 = new EGH(egh2, 29);
            C24750yX.A0G(migColorScheme5, iA0A);
            c24691Bjs = new C24691Bjs();
            c24691Bjs.A00 = fbUserSession2;
            c24691Bjs.A04 = immutableList;
            c24691Bjs.A03 = migColorScheme5;
            c24691Bjs.A02 = c28196DPu;
            c24691Bjs.A01 = c28195DPt;
            c24691Bjs.A05 = egh3;
            c24691Bjs.A06 = z4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c24691Bjs = null;
        }
        c2h4A0V3.A00(c24691Bjs);
        C22957AuU c22957AuUA052 = C22945AuI.A05(c41681s64);
        c22957AuUA052.A0Z(1.0f);
        c22957AuUA052.A0Y(1.0f);
        c22957AuUA052.A01.A04 = true;
        ImmutableList.Builder builder2 = ImmutableList.builder();
        BW2 bw22 = this.A03;
        List list2 = bw22.A06;
        int i = 0;
        for (Object obj2 : list2) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            List<BS0> listA0j2 = AbstractC12100Xa.A0j((Iterable) ((BTP) obj2).A01);
            ArrayList arrayListA1R2 = AnonymousClass177.A1R(listA0j2);
            boolean z5 = false;
            for (BS0 bs02 : listA0j2) {
                C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                MigColorScheme migColorScheme6 = this.A04;
                c1083656wA0c.A05(migColorScheme6);
                Number number2 = (Number) bs02.A04;
                c1083656wA0c.A00 = number2.intValue();
                AbstractC22743Aqr.A02(c1083656wA0c, bs02.A05);
                EnumC34141dR enumC34141dR = (EnumC34141dR) bs02.A02;
                if (enumC34141dR != null) {
                    MigColorScheme migColorScheme7 = this.A04;
                    C24750yX.A0G(migColorScheme7, 0);
                    c109625CfA00 = AbstractC26536CfK.A00(enumC34141dR, null, null, migColorScheme7, num2, 0);
                } else {
                    c109625CfA00 = null;
                }
                c1083656wA0c.A03 = c109625CfA00;
                c1083656wA0c.A06(A05(bs02));
                DRR drr2 = new DRR(bs02, this, 26);
                Object obj3 = bs02.A00;
                if (obj3 != null) {
                    str = "android.widget.Switch";
                    z = true;
                } else {
                    str = "android.widget.Button";
                    z = false;
                }
                c1083656wA0c.A02(C5Z0.A00(drr2, null, migColorScheme6, null, null, str, z, C18O.A1Y(obj3, true)));
                if (number2 == C0RG.A1G) {
                    C1083956z c1083956zA012 = AbstractC1083856y.A01(bs02.A06, migColorScheme6.Amk());
                    if (c1083956zA012 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c1083656wA0c.A03(c1083956zA012);
                } else {
                    c1083656wA0c.A08(bs02.A06);
                }
                AbstractC22354AkF.A1V(c1083656wA0c, builder2);
                arrayListA1R2.add(builder2);
                z5 = true;
            }
            if (i != AbstractC22353AkE.A05(list2, 1) && z5) {
                builder2.add((Object) C1087458v.A05.A00(this.A04));
            }
            i = i2;
        }
        if (bw22.A08) {
            LightColorScheme.A00();
            MigColorScheme migColorScheme8 = this.A04;
            C24750yX.A0G(migColorScheme8, 0);
            builder2.add((Object) new C1087458v(migColorScheme8, 0, 20, 0, 0));
            C5A4 c5a4 = new C5A4();
            c5a4.A00 = migColorScheme8;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder2.add((Object) c5a4);
        }
        C22957AuU.A07(c22957AuUA052, builder2);
        c22957AuUA052.A0D();
        return AbstractC165607oQ.A0Y(c22957AuUA052.A01, c41681s63, c2h4A0V3, c29xA002);
    }
}
