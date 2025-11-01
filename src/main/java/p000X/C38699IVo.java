package p000X;

import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.plugins.suggestedreply.bottomsheet.SuggestedReplyControlBottomSheet;
import com.facebook.messaging.business.plugins.suggestedreply.model.ReplyEntry;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.IVo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38699IVo extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C5AO A01;
    public static final CharSequence A03 = "\u00b7";
    public static final CallerContext A02 = CallerContext.A0B("SuggestedReplyListItemLayoutSpec");

    public C38699IVo() {
        super("SuggestedReplyListItemLayout");
    }

    public static final C53C A05(C41681s6 c41681s6, ReplyEntry replyEntry) {
        String str = replyEntry.A07;
        if (str == null) {
            return null;
        }
        C53E c53eA06 = C53C.A06(c41681s6);
        c53eA06.A0p(66.0f);
        c53eA06.A0a(66.0f);
        c53eA06.A0t(8.0f);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c53eA06.A2P(uriA04);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        AbstractC165607oQ.A1J(c53gA0E, AbstractC36435HSq.A02(C41681s6.A00(c41681s6), 12.0f));
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        c53eA06.A0L();
        c53eA06.A2T(A02);
        c53eA06.A0D();
        return c53eA06.A00;
    }

    public static IHI A06(C41681s6 c41681s6) {
        C38699IVo c38699IVo = new C38699IVo();
        IHI ihi = new IHI(c38699IVo, c41681s6, 0, 0);
        ihi.A03 = new String[]{"fbUserSession", "model"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        ihi.A02 = bitSetA1D;
        ihi.A01 = c38699IVo;
        ihi.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ihi;
    }

    public static final String A07(C1D3 c1d3, String str) {
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            int i2 = length;
            if (!z) {
                i2 = i;
            }
            boolean zA1K = AbstractC93764aE.A1K(str, i2);
            if (z) {
                if (!zA1K) {
                    break;
                }
                length--;
            } else if (zA1K) {
                i++;
            } else {
                z = true;
            }
        }
        return AbstractC93734aB.A1B(c1d3.A04(), AbstractC93754aD.A0o(length, i, str));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A08(String str, String str2) {
        StringBuilder sb = new StringBuilder(3);
        if (str != null && str.length() != 0) {
            sb.append(str);
            if (str2 != null) {
                if (str2.length() != 0) {
                    sb.append(" \u00b7 ");
                }
                if (str2.length() != 0) {
                }
            }
        } else if (str2 != null) {
            if (str2.length() != 0) {
                sb.append(str2);
            }
        }
        return C24750yX.A03(sb);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C273418w c273418w;
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C4AQ c4aq = c89744Gn.A00.A01;
            View view = ((C4b5) obj).A00;
            C5AO c5ao = ((C38699IVo) c4aq).A01;
            C18P.A1I(c5ao, view);
            InterfaceC44436Kwe interfaceC44436Kwe = c5ao.A03;
            ReplyEntry replyEntry = c5ao.A04;
            C24750yX.A0C(replyEntry);
            interfaceC44436Kwe.CYU(replyEntry);
        } else {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == 847160241) {
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq2 = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                C38699IVo c38699IVo = (C38699IVo) c4aq2;
                FbUserSession fbUserSession = c38699IVo.A00;
                C5AO c5ao2 = c38699IVo.A01;
                boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
                C24750yX.A0G(c5ao2, 2);
                C40721JPp c40721JPp = (C40721JPp) AbstractC165607oQ.A13(c41681s6.A0C, 115322);
                ReplyEntry replyEntry2 = c5ao2.A04;
                EnumC39794Iv1 enumC39794Iv1 = replyEntry2.A01;
                if (enumC39794Iv1 == null) {
                    throw AnonymousClass001.A0O();
                }
                int iOrdinal = enumC39794Iv1.ordinal();
                if (iOrdinal == zA0Q || iOrdinal == 0) {
                    c273418w = c40721JPp.A01;
                } else {
                    if (iOrdinal != 3 && iOrdinal != 2) {
                        throw AnonymousClass001.A0L("Unknown Reply Type");
                    }
                    c273418w = c40721JPp.A00;
                }
                JXV jxv = (JXV) C273418w.A0D(c273418w);
                InterfaceC44436Kwe interfaceC44436Kwe2 = c5ao2.A03;
                C0X0 c0x0 = c5ao2.A02;
                SuggestedReplyControlBottomSheet suggestedReplyControlBottomSheet = new SuggestedReplyControlBottomSheet();
                suggestedReplyControlBottomSheet.A03 = replyEntry2;
                suggestedReplyControlBottomSheet.A01 = jxv;
                suggestedReplyControlBottomSheet.A02 = interfaceC44436Kwe2;
                suggestedReplyControlBottomSheet.A00 = c0x0;
                suggestedReplyControlBottomSheet.setArguments(C18N.A0G());
                suggestedReplyControlBottomSheet.overrideColorScheme = c5ao2.A05;
                suggestedReplyControlBottomSheet.A0x(c0x0, "suggested_reply_bottom_sheet");
                C62112rg c62112rgA0A = C18O.A0A(jxv.A01(), "biim_smart_suggestions_business_control_mini_menu_entry_button_click");
                if (c62112rgA0A.isSampled()) {
                    AbstractC36436HSr.A1I(c62112rgA0A);
                    AbstractC36439HSu.A1H(new C37687Hv0(), c62112rgA0A, fbUserSession);
                    JXV.A00(c62112rgA0A, jxv);
                    return null;
                }
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        C1GB c1gbA0E;
        C2GF c2gfA0E;
        AnonymousClass273 anonymousClass273A01;
        FbUserSession fbUserSession = this.A00;
        C5AO c5ao = this.A01;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C24750yX.A0G(c5ao, 2);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C1D3 c1d3 = (C1D3) C272118f.A01(16469);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        c26uA01.A0P();
        c26uA01.A0T();
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A013.A0x(8.0f);
        anonymousClass273A013.A0y(12.0f);
        anonymousClass273A013.A0K();
        anonymousClass273A013.A2U();
        if (c5ao.A01 != zA0Q) {
            MigColorScheme migColorScheme = c5ao.A05;
            C24750yX.A0C(migColorScheme);
            String string = AbstractC165607oQ.A09(c41681s6).getString(2132033724, AnonymousClass001.A1a(Integer.valueOf(c5ao.A00 + 1), c5ao.A01));
            C24750yX.A0C(string);
            C2HE c2heA0h = AbstractC22359AkK.A0h(c41681s6, migColorScheme, string, 0);
            c2heA0h.A2V();
            c2heA0h.A2Z();
            anonymousClass273A013.A2O(c2heA0h);
            C2HE c2heA0h2 = AbstractC22359AkK.A0h(c41681s6, migColorScheme, "\u00b7", 0);
            c2heA0h2.A2V();
            c2heA0h2.A2Z();
            c2heA0h2.A1t(anonymousClass277, 4.0f);
            c2heA0h2.A2i(TextUtils.TruncateAt.MARQUEE);
            anonymousClass273A013.A2O(c2heA0h2);
        }
        MigColorScheme migColorScheme2 = c5ao.A05;
        C24750yX.A0C(migColorScheme2);
        EnumC39794Iv1 enumC39794Iv1 = c5ao.A04.A01;
        EnumC39794Iv1 enumC39794Iv12 = EnumC39794Iv1.A02;
        if (enumC39794Iv1 != enumC39794Iv12) {
            c1gbA0E = null;
        } else {
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A2P(migColorScheme2.B7P());
            AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A3u, c45761zkA0O);
            c2ggA05.A0L();
            c2ggA05.A17(2132033743);
            AbstractC22354AkF.A1H(c2ggA05, c41681s6, C38699IVo.class, "SuggestedReplyListItemLayout", 847160241);
            c2ggA05.A2A("control_icon");
            c1gbA0E = AbstractC22352AkD.A0E(c2ggA05);
        }
        anonymousClass273A013.A2P(c1gbA0E);
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
        CharSequence text = resourcesA09.getText(c5ao.A04.A00);
        C24750yX.A0C(text);
        C2HE c2heA0h3 = AbstractC22359AkK.A0h(c41681s6, migColorScheme2, text, 0);
        c2heA0h3.A2V();
        c2heA0h3.A2Z();
        anonymousClass273A013.A2O(c2heA0h3);
        C2HE c2heA0h4 = AbstractC22359AkK.A0h(c41681s6, migColorScheme2, "\u00b7", 0);
        c2heA0h4.A2V();
        c2heA0h4.A2Z();
        c2heA0h4.A1s(anonymousClass277, 4.0f);
        c2heA0h4.A2i(TextUtils.TruncateAt.MARQUEE);
        anonymousClass273A013.A2O(c2heA0h4);
        C2HE c2heA0h5 = AbstractC22359AkK.A0h(c41681s6, migColorScheme2, AbstractC93744aC.A0k(resourcesA09, 2132033725), 0);
        c2heA0h5.A2V();
        c2heA0h5.A2Z();
        anonymousClass273A013.A2O(c2heA0h5);
        anonymousClass273A012.A2P(anonymousClass273A013.A00);
        MigColorScheme migColorScheme3 = c5ao.A05;
        C24750yX.A0C(migColorScheme3);
        if (c5ao.A00 != 0) {
            c2gfA0E = null;
        } else {
            C2GG c2ggA052 = C2GF.A05(c41681s6);
            c2ggA052.A2P(migColorScheme3.B7P());
            AbstractC165617oR.A16(c2ggA052, EnumC34131dQ.A2l, c45761zkA0O);
            c2ggA052.A0L();
            c2ggA052.A17(2132033743);
            AbstractC22354AkF.A1H(c2ggA052, c41681s6, C38699IVo.class, "SuggestedReplyListItemLayout", 847160241);
            c2ggA052.A2A("control_icon");
            c2gfA0E = AbstractC22352AkD.A0E(c2ggA052);
        }
        AbstractC22355AkG.A1D(c26uA012, c2gfA0E, anonymousClass273A012);
        MigColorScheme migColorScheme4 = c5ao.A05;
        C24750yX.A0C(migColorScheme4);
        ReplyEntry replyEntry = c5ao.A04;
        C24750yX.A0C(replyEntry);
        EnumC39794Iv1 enumC39794Iv13 = replyEntry.A01;
        String str = c5ao.A06;
        if (enumC39794Iv13 == EnumC39794Iv1.A05 || enumC39794Iv13 == EnumC39794Iv1.A04 || enumC39794Iv13 == enumC39794Iv12) {
            anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A2P(A05(c41681s6, replyEntry));
            C2HE c2heA0h6 = AbstractC22359AkK.A0h(c41681s6, migColorScheme4, JDW.A00(c1d3, replyEntry.A01, migColorScheme4, str, A08(replyEntry.A0A, replyEntry.A06)), 0);
            c2heA0h6.A2U();
            c2heA0h6.A2d();
            c2heA0h6.A2g(3);
            anonymousClass273A01.A2P(c2heA0h6.A2N());
            anonymousClass273A01.A0x(12.0f);
            anonymousClass273A01.A2U();
        } else {
            if (enumC39794Iv13 != EnumC39794Iv1.A03) {
                throw AnonymousClass001.A0L("replyType does not match");
            }
            C0OO.A01(str, "typedMessage in catalog must be not null");
            String str2 = replyEntry.A08;
            C0OO.A01(str2, "replyEntry.getPrice() in catalog must be not null");
            C2HE c2heA0h7 = AbstractC22359AkK.A0h(c41681s6, migColorScheme4, JDW.A00(c1d3, replyEntry.A01, migColorScheme4, str, A08(replyEntry.A0A, replyEntry.A06)), 0);
            c2heA0h7.A2U();
            c2heA0h7.A2d();
            c2heA0h7.A2g(2);
            C2H9 c2h9A2N = c2heA0h7.A2N();
            C2HE c2heA0h8 = AbstractC22359AkK.A0h(c41681s6, migColorScheme4, str2, 0);
            c2heA0h8.A2V();
            c2heA0h8.A2b();
            c2heA0h8.A2g(zA0Q ? 1 : 0);
            C2H9 c2h9A2N2 = c2heA0h8.A2N();
            anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A2U();
            anonymousClass273A01.A2P(A05(c41681s6, replyEntry));
            C26u c26uA013 = C26D.A01(c41681s6, null, 0);
            c26uA013.A2P(c2h9A2N);
            c26uA013.A2P(c2h9A2N2);
            c26uA013.A1t(AnonymousClass277.LEFT, 12.0f);
            anonymousClass273A01.A2P(c26uA013.A00);
            anonymousClass273A01.A0x(12.0f);
        }
        AbstractC165607oQ.A1K(c26uA012, anonymousClass273A01);
        AbstractC165607oQ.A1N(c26uA012, c41681s6, C38699IVo.class, "SuggestedReplyListItemLayout");
        AbstractC22352AkD.A1G(c26uA012, c26uA01);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
