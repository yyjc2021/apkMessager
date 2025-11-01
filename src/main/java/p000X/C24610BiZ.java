package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsAttachmentContent;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.BiZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24610BiZ extends C1H4 {
    public FbUserSession A00;
    public C22485AmP A01;
    public C22711AqC A02;
    public HighlightsFeedContent A03;
    public MigColorScheme A04;
    public Function1 A05;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        HighlightsAttachmentContent highlightsAttachmentContent;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        HighlightsAttachmentContent highlightsAttachmentContentA0U;
        C24750yX.A0G(c479229a, 0);
        DB4 db4 = DB4.A00;
        HighlightsFeedContent highlightsFeedContent = this.A03;
        C24750yX.A0G(highlightsFeedContent, 0);
        List list = highlightsFeedContent.A0g;
        HighlightsAttachmentContent highlightsAttachmentContent2 = null;
        if (list.isEmpty()) {
            if (AbstractC061004r.A0I(Integer.valueOf(highlightsFeedContent.A01), new Integer[]{Integer.valueOf(CLU.A0A.value)})) {
                List list2 = highlightsFeedContent.A0l;
                if (!list2.isEmpty()) {
                    highlightsAttachmentContentA0U = AbstractC12100Xa.A0U(list2);
                }
            }
            if (highlightsAttachmentContent2 != null) {
            }
            return null;
        }
        Object objA0U = AbstractC12100Xa.A0U(list);
        HighlightsAttachmentContent highlightsAttachmentContent3 = (HighlightsAttachmentContent) objA0U;
        C24750yX.A0G(highlightsAttachmentContent3, 0);
        String str7 = highlightsAttachmentContent3.A08;
        if (str7 != null) {
            highlightsAttachmentContentA0U = objA0U;
            if (str7.length() == 0) {
                String str8 = highlightsAttachmentContent3.A0I;
                if (str8 != null) {
                    highlightsAttachmentContentA0U = objA0U;
                    if (str8.length() == 0) {
                        String str9 = highlightsAttachmentContent3.A0H;
                        if (str9 != null) {
                            highlightsAttachmentContentA0U = objA0U;
                            if (str9.length() != 0) {
                            }
                        }
                        highlightsAttachmentContent2 = highlightsAttachmentContent2;
                    }
                }
            }
        }
        if (highlightsAttachmentContent2 != null) {
            Integer num = highlightsAttachmentContent2.A03;
            int i = CLM.A06.value;
            if (num != null && num.intValue() == i && (((str4 = highlightsAttachmentContent2.A0A) != null && str4.length() != 0) || ((str5 = highlightsAttachmentContent2.A09) != null && str5.length() != 0))) {
                Integer num2 = highlightsAttachmentContent2.A00;
                int i2 = CLM.A08.value;
                if (num2 == null) {
                    String str10 = highlightsAttachmentContent2.A0E;
                    if (str10 == null || str10.length() == 0) {
                    }
                } else {
                    int iIntValue = num2.intValue();
                    if (iIntValue != i2 || (str6 = highlightsAttachmentContent2.A0I) == null || str6.length() == 0) {
                        if (iIntValue != i2) {
                        }
                    }
                }
            } else if (!DB4.A05(highlightsAttachmentContent2) && (((str = highlightsAttachmentContent2.A0I) != null && str.length() != 0) || (((str2 = highlightsAttachmentContent2.A0H) != null && str2.length() != 0) || ((str3 = highlightsAttachmentContent2.A0E) != null && str3.length() != 0)))) {
                int i3 = C25079Bq8.A08;
                FbUserSession fbUserSession = this.A00;
                MigColorScheme migColorScheme = this.A04;
                CLU cluA00 = AbstractC27691D0a.A00(highlightsFeedContent);
                C22485AmP c22485AmP = this.A01;
                C22496Ama c22496AmaA00 = C22496Ama.A00(highlightsAttachmentContent2, this, c479229a, 37);
                C22370AkW c22370AkW = new C22370AkW(this, 17);
                C18O.A1M(fbUserSession, 2, migColorScheme);
                C24750yX.A0G(c22485AmP, 6);
                C25079Bq8 c25079Bq8 = new C25079Bq8();
                c25079Bq8.A03 = highlightsFeedContent;
                c25079Bq8.A00 = fbUserSession;
                c25079Bq8.A02 = highlightsAttachmentContent2;
                c25079Bq8.A05 = migColorScheme;
                c25079Bq8.A04 = cluA00;
                c25079Bq8.A01 = c22485AmP;
                c25079Bq8.A06 = c22496AmaA00;
                c25079Bq8.A07 = c22370AkW;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C41681s6 c41681s6 = c479229a.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                AbstractC22363AkO.A1J(c2h4A0V, C01882._name_removed__res_0x7f190027);
                C29Y c29y = C29X.A02;
                C29X c29xA0J = AbstractC22362AkN.A0J(C61672qw.A00(null, C0RG.A01, 1.0f, 1), 0.0d, 0);
                C41681s6 c41681s62 = c2h4A0V.A00;
                AbstractC165627oS.A1I(c25079Bq8, c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, c29xA0J);
                return C2H5.A0T(c41681s6, c2h4A0V);
            }
        } else {
            AbstractC480329m.A00(c479229a);
            List listA02 = DB4.A02(highlightsFeedContent);
            if (!listA02.isEmpty() && ((HighlightsAttachmentContent) AbstractC12100Xa.A0U(listA02)).A0E != null) {
                if (listA02.size() != 1) {
                    Integer num3 = ((HighlightsAttachmentContent) AbstractC12100Xa.A0U(listA02)).A03;
                    highlightsAttachmentContent = (num3 != null && num3.intValue() == CLM.A09.value && listA02.size() == 1) ? (HighlightsAttachmentContent) AbstractC12100Xa.A0U(listA02) : null;
                }
                long jA05 = db4.A06(highlightsFeedContent) ? AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190008) : AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190004);
                if (highlightsAttachmentContent != null) {
                    C29Y c29y2 = C29X.A02;
                    C25222BsZ c25222BsZ = new C25222BsZ(this.A00, AbstractC165637oT.A0P(C61682qx.A00(C61682qx.A00(C61682qx.A00(null, C0RG.A0A, 0, jA05), C0RG.A15, 0, AbstractC480029j.A05(c479229a, 2132344973)), C0RG.A0Y, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190025)), C0RG.A00, 0), this.A01, this.A02, highlightsAttachmentContent, highlightsFeedContent, this.A04, this.A05, 0, false, true, false);
                    C41681s6 c41681s63 = c479229a.A06;
                    C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
                    AbstractC22363AkO.A1J(c2h4A0V2, C01882._name_removed__res_0x7f190027);
                    C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
                    C41681s6 c41681s64 = c2h4A0V2.A00;
                    AbstractC165627oS.A1I(c25222BsZ, c41681s64, AbstractC165627oS.A0V(c41681s64), c2h4A0V2, c29xA00);
                    return C2H5.A0T(c41681s63, c2h4A0V2);
                }
                FbUserSession fbUserSession2 = this.A00;
                C22485AmP c22485AmP2 = this.A01;
                C22711AqC c22711AqC = this.A02;
                Function1 function1 = this.A05;
                C29Y c29y3 = C29X.A02;
                C29X c29xA002 = C61682qx.A00(null, C0RG.A0A, 0, jA05);
                MigColorScheme migColorScheme2 = this.A04;
                C24750yX.A0G(fbUserSession2, 1);
                AbstractC22363AkO.A0u(3, highlightsFeedContent, c22485AmP2, c22711AqC, function1);
                C24750yX.A0G(migColorScheme2, 8);
                C24763Bl2 c24763Bl2 = new C24763Bl2();
                c24763Bl2.A00 = fbUserSession2;
                c24763Bl2.A06 = listA02;
                c24763Bl2.A04 = highlightsFeedContent;
                c24763Bl2.A02 = c22485AmP2;
                c24763Bl2.A03 = c22711AqC;
                c24763Bl2.A07 = function1;
                c24763Bl2.A01 = c29xA002;
                c24763Bl2.A05 = migColorScheme2;
                c24763Bl2.A08 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c24763Bl2;
            }
        }
        return null;
        highlightsAttachmentContent2 = highlightsAttachmentContentA0U;
        highlightsAttachmentContent2 = highlightsAttachmentContent2;
        if (highlightsAttachmentContent2 != null) {
        }
        return null;
    }
}
