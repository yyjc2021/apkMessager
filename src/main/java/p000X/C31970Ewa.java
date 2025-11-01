package p000X;

import android.text.SpannableString;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.DeliverySetting;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.MultiIgSetting;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySection;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySetting;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySettingsData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.Ewa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31970Ewa extends C1H4 {
    public static final C273418w A06 = ECG.A0J();
    public FbUserSession A00;
    public C33978FzG A01;
    public ReachabilitySettingsData A02;
    public MigColorScheme A03;
    public InterfaceC36401HRb A04;
    public Integer A05;

    /* JADX WARN: Removed duplicated region for block: B:70:0x02ff  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA07;
        C24750yX.A0G(c479229a, 0);
        EMK emk = (EMK) AbstractC272018e.A05(81997);
        AbstractC272018e.A05(147799);
        C34154G9r c34154G9r = (C34154G9r) AbstractC272018e.A05(100063);
        G1O g1o = (G1O) AbstractC272018e.A05(100062);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A08;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, new C61692qy(num, "top-level-container", 2));
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 1.0f, 1);
        MigColorScheme migColorScheme = this.A03;
        C29X c29xA0Q = AbstractC165637oT.A0Q(c29xA00, C0RG.A00, migColorScheme.BHB(), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C41681s6 c41681s62 = c2h4A00.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        c93934aXA05.A2A("title-bar");
        c93934aXA05.A2c(false);
        c93934aXA05.A2P();
        c93934aXA05.A2X(AbstractC480029j.A08(c2h4A00, 2132031394));
        c93934aXA05.A2T(migColorScheme);
        c93934aXA05.A2a(false);
        AbstractC22358AkJ.A1I(c2h4A00, c93934aXA05, this.A04);
        Integer num3 = this.A05;
        if (num3 == null) {
            C29X c29xA0M = AbstractC22361AkM.A0M(null, new C61692qy(num, "error-container", 2), num2, 1.0f, 1);
            C2H4 c2h4A002 = C1GB.A00(c41681s62);
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A002, 0);
            c2heA0p.A2A("error-text");
            c2heA0p.A2v(false);
            c2heA0p.A2h(2132022332);
            c2heA0p.A2c();
            c2heA0p.A2V();
            AbstractC22358AkJ.A1H(c2h4A002, migColorScheme, c2heA0p);
            c1gbA07 = C2H5.A07(c41681s62, c2h4A002, c29xA0M);
        } else {
            int iIntValue = num3.intValue();
            if (iIntValue == 1) {
                FbUserSession fbUserSession = this.A00;
                ReachabilitySettingsData reachabilitySettingsData = this.A02;
                C33978FzG c33978FzG = this.A01;
                C24750yX.A0G(fbUserSession, 0);
                boolean zA00 = ((C30403ELm) C273418w.A0D(g1o.A01)).A00(fbUserSession, AbstractC33539FrJ.A00);
                C31881Euy c31881EuyA05 = C32014Exa.A05(c41681s62);
                c31881EuyA05.A2R(fbUserSession);
                c31881EuyA05.A2A("settings-content-container");
                ImmutableList.Builder builder = ImmutableList.builder();
                String str = reachabilitySettingsData.A02;
                if (str != null && str.length() != 0) {
                    int i = D9Y.A01;
                    LightColorScheme.A00();
                    C29T c29t = C29T.A02;
                    C29V c29v = C29V.A09;
                    int iA01 = AbstractC22353AkE.A01();
                    EnumC45451zD enumC45451zD = EnumC45451zD.A05;
                    builder.add((Object) D9Y.A00(c29v, c29t, migColorScheme, str, enumC45451zD.A00(), iA01, enumC45451zD.A00(), -1L, false));
                }
                ImmutableList immutableList = reachabilitySettingsData.A01;
                boolean z = false;
                if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                    Iterator<E> it = immutableList.iterator();
                    while (it.hasNext()) {
                        ReachabilitySetting reachabilitySetting = (ReachabilitySetting) it.next();
                        C24750yX.A0F(reachabilitySetting);
                        String str2 = reachabilitySetting.A06;
                        C24750yX.A0C(str2);
                        if (str2.equals("IG_FOLLOWEES") || str2.equals("IG_FOLLOWERS")) {
                            z = true;
                            break;
                        }
                    }
                }
                C4GG c4ggA0e = C18N.A0e(reachabilitySettingsData.A00);
                boolean z2 = false;
                while (c4ggA0e.hasNext()) {
                    ReachabilitySection reachabilitySection = (ReachabilitySection) c4ggA0e.next();
                    if (z2) {
                        if (z) {
                            LightColorScheme.A00();
                            EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
                            builder.add((Object) new C1087458v(migColorScheme, enumC45451zD2.A00(), enumC45451zD2.A00(), 0, 0));
                            String str3 = reachabilitySection.A01;
                            C24750yX.A0C(str3);
                            emk.A07 = str3;
                            emk.A04 = migColorScheme;
                            builder.add((Object) emk.A01());
                        }
                    } else if (z) {
                        String str32 = reachabilitySection.A01;
                        C24750yX.A0C(str32);
                        emk.A07 = str32;
                        emk.A04 = migColorScheme;
                        builder.add((Object) emk.A01());
                    }
                    C24750yX.A0F(builder);
                    MIL mil = reachabilitySection.A00;
                    C24750yX.A0C(mil);
                    C4GG c4ggA0e2 = C18N.A0e(reachabilitySettingsData.A01);
                    boolean z3 = false;
                    while (c4ggA0e2.hasNext()) {
                        ReachabilitySetting reachabilitySetting2 = (ReachabilitySetting) c4ggA0e2.next();
                        if (reachabilitySetting2.A00 == mil) {
                            DeliverySetting deliverySetting = reachabilitySetting2.A02;
                            C24750yX.A0C(deliverySetting);
                            String str4 = reachabilitySetting2.A06;
                            C24750yX.A0C(str4);
                            if ((str4.equals("IG_FOLLOWEES") || str4.equals("IG_FOLLOWERS")) && "DISABLED".equals(deliverySetting.A00)) {
                                C1BN.A0A();
                                if (C18N.A1X(C1CO.A08(), 36313042249652715L)) {
                                    z3 = true;
                                }
                            }
                            ECa eCa = new ECa(c33978FzG, 31);
                            DeliverySetting deliverySetting2 = reachabilitySetting2.A02;
                            C24750yX.A0C(deliverySetting2);
                            ImmutableList immutableList2 = reachabilitySetting2.A04;
                            C24750yX.A0C(immutableList2);
                            String strJoin = deliverySetting2.A01;
                            C24750yX.A0C(strJoin);
                            if (!immutableList2.isEmpty() && zA00) {
                                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                                C4GG c4ggA0e3 = C18N.A0e(immutableList2);
                                while (c4ggA0e3.hasNext()) {
                                    builderA0x.add((Object) ((MultiIgSetting) c4ggA0e3.next()).A00.A01);
                                }
                                strJoin = TextUtils.join(", ", builderA0x.build());
                                C24750yX.A0C(strJoin);
                            }
                            C1083656w c1083656wA0W = AbstractC22355AkG.A0W(migColorScheme);
                            c1083656wA0W.A01();
                            c1083656wA0W.A07(strJoin);
                            c1083656wA0W.A0C = !"DISABLED".equals(deliverySetting2.A00);
                            Gv2.A00(c1083656wA0W, eCa, reachabilitySetting2, 30);
                            C5DG c5dgA01 = AbstractC113435Tt.A01(reachabilitySetting2.A0B, 2);
                            if (c5dgA01 != null) {
                                c1083656wA0W.A03(c5dgA01);
                            }
                            AbstractC22358AkJ.A1N(c1083656wA0W, builder);
                        }
                    }
                    if (z3) {
                        C1083656w c1083656wA0W2 = AbstractC22355AkG.A0W(migColorScheme);
                        c1083656wA0W2.A01();
                        c1083656wA0W2.A08(AbstractC480029j.A08(c2h4A00, 2132031388));
                        c1083656wA0W2.A04 = Gv5.A03(c33978FzG, 111);
                        AbstractC22358AkJ.A1N(c1083656wA0W2, builder);
                        int i2 = D9Y.A01;
                        LightColorScheme.A00();
                        String strA08 = AbstractC480029j.A08(c2h4A00, 2132031389);
                        C29T c29t2 = C29T.A02;
                        C29V c29v2 = C29V.A0B;
                        int iA012 = AbstractC22353AkE.A01();
                        EnumC45451zD enumC45451zD3 = EnumC45451zD.A05;
                        builder.add((Object) D9Y.A00(c29v2, c29t2, migColorScheme, strA08, enumC45451zD3.A00(), iA012, enumC45451zD3.A00(), -1L, false));
                    }
                    z2 = true;
                }
                if (!AbstractC93754aD.A1Y(A06)) {
                    String strA082 = AbstractC480029j.A08(c2h4A00, 2132031390);
                    int i3 = D9Y.A01;
                    LightColorScheme.A00();
                    long jHashCode = Arrays.hashCode(new Object[]{strA082});
                    SpannableString spannableStringA00 = c34154G9r.A00(AbstractC480329m.A00(c2h4A00), new C35617Gvs(c33978FzG), migColorScheme, strA082);
                    C24750yX.A0G(spannableStringA00, 0);
                    builder.add((Object) D9Y.A00(C29V.A09, C29T.A02, migColorScheme, spannableStringA00, i3, AbstractC22353AkE.A01(), AbstractC22353AkE.A00(), jHashCode, true));
                }
                c31881EuyA05.A2S(C1C4.A01(builder));
                c31881EuyA05.A0Y(1.0f);
                c1gbA07 = c31881EuyA05.A2N();
                C24750yX.A0C(c1gbA07);
            } else if (iIntValue == 0) {
                C29X c29xA0M2 = AbstractC22361AkM.A0M(null, new C61692qy(num, "loading-container", 2), num2, 1.0f, 1);
                C2H4 c2h4A003 = C1GB.A00(c41681s62);
                c2h4A003.A00(new C24936Bnp(null, EnumC45781zm.A02, migColorScheme, null));
                c1gbA07 = C2H5.A07(c41681s62, c2h4A003, c29xA0M2);
            }
        }
        return AbstractC165607oQ.A0Y(c1gbA07, c41681s6, c2h4A00, c29xA0Q);
    }
}
