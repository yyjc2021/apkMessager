package p000X;

import android.graphics.Color;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.highlightstab.model.HighlightsAttachmentContent;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bq8 */
/* loaded from: classes6.dex */
public final class C25079Bq8 extends C1H4 {
    public FbUserSession A00;
    public C22485AmP A01;
    public HighlightsAttachmentContent A02;
    public HighlightsFeedContent A03;
    public CLU A04;
    public MigColorScheme A05;
    public Function0 A06;
    public Function1 A07;
    public static final CallerContext A0C = CallerContext.A0B("HighlightsTabXMAComponent");
    public static final long A0B = AbstractC165627oS.A0D();
    public static final long A0A = AbstractC165627oS.A0B();
    public static final long A09 = AbstractC165627oS.A0E();
    public static final int A08 = C09670Ly.A01(127.5f);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0138  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C26T c26tA0F;
        AnonymousClass837 anonymousClass837;
        C25222BsZ c25222BsZ;
        C1732186w c1732186wA2N;
        String str;
        String str2;
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorScheme = this.A05;
        C64X c64x = new C64X(migColorScheme.Az7());
        c64x.D3p(AbstractC480329m.A01(c479229a).A01(AbstractC22363AkO.A02(c479229a, R.integer._name_removed__res_0x7f0c0021)));
        String str3 = this.A04 == CLU.A0C ? null : this.A02.A08;
        long jA05 = DB4.A00.A06(this.A03) ? AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190008) : AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190004);
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(null, C0RG.A1O, 0, jA05), C0RG.A1G, new C22370AkW(this, 23), 2);
        C22370AkW c22370AkW = new C22370AkW(this, 24);
        Integer num = C0RG.A03;
        C29X c29xA012 = C61692qy.A01(c29xA01, num, c22370AkW, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        HighlightsAttachmentContent highlightsAttachmentContent = this.A02;
        Integer num2 = highlightsAttachmentContent.A03;
        int i = CLM.A06.value;
        if (num2 == null || num2.intValue() != i) {
            C41681s6 c41681s62 = c2h4A0V.A00;
            AnonymousClass837 anonymousClass837A05 = AnonymousClass835.A05(c41681s62);
            anonymousClass837A05.A2R(migColorScheme);
            String str4 = highlightsAttachmentContent.A0I;
            AnonymousClass835 anonymousClass835 = anonymousClass837A05.A01;
            anonymousClass835.A0P = str4;
            anonymousClass835.A0D = C29V.A09;
            anonymousClass835.A0E = C29T.A03;
            anonymousClass835.A0O = highlightsAttachmentContent.A0H;
            anonymousClass835.A0C = C29V.A0B;
            anonymousClass835.A0S = str3;
            String str5 = highlightsAttachmentContent.A0E;
            if (str5 != null) {
                Integer num3 = C0RG.A00;
                C29X c29xA00 = C61672qw.A00(null, num3, 100.0f, 0);
                C2GD c2gd = C2GD.RELATIVE;
                Integer num4 = C0RG.A0Y;
                C29X c29xA013 = C61692qy.A01(c29xA00, num4, c2gd, 1);
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                C41681s6 c41681s63 = c2h4A0V2.A00;
                C53E c53eA06 = C53C.A06(c41681s63);
                C53G c53gA0P = AbstractC165627oS.A0P();
                float fA01 = AbstractC480329m.A01(c2h4A0V2).A01(AbstractC22363AkO.A02(c2h4A0V2, R.integer._name_removed__res_0x7f0c0021));
                AbstractC22358AkJ.A19(c53eA06, c53gA0P, C53U.A01(fA01, fA01, 0.0f, 0.0f));
                c53eA06.A0q(100.0f);
                c53eA06.A2T(A0C);
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(str5);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                c53eA06.A2P(uriA04);
                c53eA06.A2O((float) DB4.A00(this.A02));
                c53eA06.A15(0);
                AbstractC22356AkH.A1B(c53eA06, c2h4A0V2);
                HighlightsAttachmentContent highlightsAttachmentContent2 = this.A02;
                String str6 = highlightsAttachmentContent2.A0F;
                if ((C24750yX.areEqual(str6, AbstractC93724aA.A00(920)) || C24750yX.areEqual(str6, AbstractC165597oP.A00(74))) && highlightsAttachmentContent2.A0D != null) {
                    C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                    int i2 = A08;
                    MigColorScheme migColorScheme2 = this.A05;
                    RippleDrawable rippleDrawableA03 = AbstractC50172Iv.A03(AbstractC22358AkJ.A01(c2h4A0V2, A09), Color.argb(i2, Color.red(migColorScheme2.Abf()), Color.green(migColorScheme2.Abf()), Color.blue(migColorScheme2.Abf())), migColorScheme2.Abe());
                    C29X c29xA002 = C61672qw.A00(null, num3, 100.0f, 0);
                    Integer num5 = C0RG.A01;
                    C29X c29xA014 = C61692qy.A01(C61672qw.A00(c29xA002, num5, 100.0f, 0), num4, C2GD.ABSOLUTE, 1);
                    long jA04 = AbstractC165617oR.A04();
                    Integer num6 = C0RG.A0C;
                    C29X c29xA003 = C61682qx.A00(C61682qx.A00(c29xA014, num6, 1, jA04), C0RG.A0N, 1, jA04);
                    C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                    C29X c29xA0N = AbstractC165637oT.A0N(AbstractC165647oU.A0Q(null, num5, num6, 0.0f, 1), AbstractC165607oQ.A0s(C0RG.A08, 0, A0A), num3, rippleDrawableA03, 2);
                    C41681s6 c41681s64 = c2h4A0V3.A00;
                    C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
                    C2GG c2ggA0K = AbstractC22353AkE.A0K(c2h4A0V4);
                    AbstractC165617oR.A16(c2ggA0K, EnumC34131dQ.A5m, c45761zkA0O);
                    c2ggA0K.A2P(migColorScheme2.BOc());
                    long j = A0B;
                    c2ggA0K.A1J(AbstractC165617oR.A02(c2h4A0V4, j));
                    c2ggA0K.A19(AbstractC165617oR.A02(c2h4A0V4, j));
                    AbstractC165627oS.A1I(AbstractC22352AkD.A0E(c2ggA0K), c41681s64, c2h4A0V4, c2h4A0V3, c29xA0N);
                    c2h4A0V2.A00(C2H5.A0B(c41681s63, c2h4A0V3, c29xA003));
                }
                c26tA0F = C2H5.A0F(c41681s62, c2h4A0V2, c29xA013);
            } else {
                c26tA0F = null;
            }
            anonymousClass837A05.A2Q(c26tA0F);
            anonymousClass835.A0V = this.A04 == CLU.A0N ? C24750yX.A07(AnonymousClass833.A01(new C21257AEm(c2h4A0V, this, 0), AbstractC480029j.A08(c2h4A0V, 2132030955))) : null;
            AbstractC165617oR.A1L(anonymousClass837A05, new C22370AkW(this, 25));
            AbstractC22361AkM.A1D(anonymousClass837A05, null, C0RG.A00, c64x, 2);
            anonymousClass837 = anonymousClass837A05;
        } else {
            C41681s6 c41681s65 = c2h4A0V.A00;
            AnonymousClass837 anonymousClass837A052 = AnonymousClass835.A05(c41681s65);
            anonymousClass837A052.A2R(migColorScheme);
            String str7 = highlightsAttachmentContent.A0I;
            AnonymousClass835 anonymousClass8352 = anonymousClass837A052.A01;
            anonymousClass8352.A0P = str7;
            anonymousClass8352.A0D = C29V.A09;
            anonymousClass8352.A0E = C29T.A02;
            anonymousClass8352.A04 = 7;
            anonymousClass8352.A0Q = Float.valueOf(3.0f);
            anonymousClass8352.A0O = highlightsAttachmentContent.A0H;
            anonymousClass8352.A0C = C29V.A0B;
            anonymousClass8352.A0S = str3;
            HighlightsFeedContent highlightsFeedContent = this.A03;
            AbstractC480329m.A00(c2h4A0V);
            List listA02 = DB4.A02(highlightsFeedContent);
            if (listA02.isEmpty() || (str2 = ((HighlightsAttachmentContent) AbstractC12100Xa.A0U(listA02)).A0E) == null || str2.length() == 0) {
                c25222BsZ = null;
            } else {
                HighlightsAttachmentContent highlightsAttachmentContent3 = this.A02;
                Integer num7 = highlightsAttachmentContent3.A00;
                int i3 = CLM.A03.value;
                if ((num7 == null || num7.intValue() != i3) && listA02.size() <= 1) {
                    c25222BsZ = new C25222BsZ(this.A00, C61682qx.A00(null, C0RG.A0A, 0, AbstractC480029j.A04(c2h4A0V)), this.A01, (C22711AqC) C272118f.A01(83094), (HighlightsAttachmentContent) AbstractC12100Xa.A0U(listA02), highlightsFeedContent, this.A05, this.A07, 0, false, true, true);
                } else {
                    boolean zA05 = DB4.A05(highlightsAttachmentContent3);
                    int i4 = C01882._name_removed__res_0x7f19001b;
                    if (zA05) {
                        i4 = C01882._name_removed__res_0x7f19000a;
                    }
                    long jA052 = AbstractC480029j.A05(c2h4A0V, i4);
                    String str8 = highlightsAttachmentContent3.A0I;
                    if (str8 != null) {
                        int length = str8.length();
                        int i5 = C01882._name_removed__res_0x7f190019;
                        if (length == 0) {
                            i5 = C01882._name_removed__res_0x7f19001b;
                        }
                        long jA053 = AbstractC480029j.A05(c2h4A0V, i5);
                        FbUserSession fbUserSession = this.A00;
                        C22485AmP c22485AmP = this.A01;
                        C22711AqC c22711AqC = (C22711AqC) C272118f.A01(83094);
                        Function1 function1 = this.A07;
                        C29X c29xA004 = C61682qx.A00(C61682qx.A00(null, C0RG.A0A, 0, jA052), num, 0, jA053);
                        MigColorScheme migColorScheme3 = this.A05;
                        C24750yX.A0G(fbUserSession, 1);
                        AbstractC22363AkO.A0u(3, highlightsFeedContent, c22485AmP, c22711AqC, function1);
                        C24750yX.A0G(migColorScheme3, 8);
                        C24763Bl2 c24763Bl2 = new C24763Bl2();
                        c24763Bl2.A00 = fbUserSession;
                        c24763Bl2.A06 = listA02;
                        c24763Bl2.A04 = highlightsFeedContent;
                        c24763Bl2.A02 = c22485AmP;
                        c24763Bl2.A03 = c22711AqC;
                        c24763Bl2.A07 = function1;
                        c24763Bl2.A01 = c29xA004;
                        c24763Bl2.A05 = migColorScheme3;
                        c24763Bl2.A08 = true;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c25222BsZ = c24763Bl2;
                    }
                }
            }
            anonymousClass837A052.A2Q(c25222BsZ);
            HighlightsAttachmentContent highlightsAttachmentContent4 = this.A02;
            String str9 = highlightsAttachmentContent4.A0A;
            if (str9 == null || (str = highlightsAttachmentContent4.A09) == null) {
                c1732186wA2N = null;
            } else {
                C1732286x c1732286xA05 = C1732186w.A05(c41681s65);
                c1732286xA05.A2P(this.A00);
                c1732286xA05.A2Q(this.A05);
                c1732286xA05.A2R(str9);
                c1732286xA05.A2S(str);
                EnumC45451zD enumC45451zD = EnumC45451zD.A04;
                AbstractC93744aC.A1E(c1732286xA05, enumC45451zD);
                c1732286xA05.A0r(0.0f);
                AbstractC93744aC.A1D(c1732286xA05, enumC45451zD);
                c1732186wA2N = c1732286xA05.A2N();
            }
            anonymousClass837A052.A2P(c1732186wA2N);
            C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s65, 0);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
            c1287564uA0K.A08(anonymousClass277, migColorScheme.Aw9());
            c1287564uA0K.A07(anonymousClass277, AbstractC22363AkO.A02(c2h4A0V, R.integer._name_removed__res_0x7f0c0019));
            c1287564uA0K.A02(AbstractC22363AkO.A02(c2h4A0V, R.integer._name_removed__res_0x7f0c0021));
            AbstractC49322Fi.A00(anonymousClass837A052, AbstractC165637oT.A0Q(AbstractC165637oT.A0S(null, C0RG.A01, c1287564uA0K.A01()), C0RG.A00, migColorScheme.BHB(), 2));
            anonymousClass837 = anonymousClass837A052;
        }
        return AbstractC165617oR.A0J(anonymousClass837.A2N(), c41681s6, c2h4A0V, c29xA012);
    }
}
