package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.model.AdCallToAction;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.business.inboxads.common.InboxAdsMediaInfo;
import redex.C$StoreFenceHelper;

/* renamed from: X.1iR */
/* loaded from: classes2.dex */
public final class C36831iR {
    public final C273418w A04 = C273518x.A00(65750);
    public final C273418w A06 = C273518x.A00(16518);
    public final C273418w A00 = C273518x.A00(132757);
    public final C273418w A05 = C273518x.A00(101259);
    public final C273418w A02 = C273518x.A00(16795);
    public final C273418w A03 = C273318u.A00(147705);
    public final C273418w A01 = C273318u.A00(423);

    public static final InterfaceC12540aG A00(C36831iR c36831iR) {
        return (InterfaceC12540aG) c36831iR.A06.A00.get();
    }

    public static final String A01(C36831iR c36831iR) {
        C0M4 c0m4 = c36831iR.A02.A00;
        if (((C2TX) c0m4.get()).A00().isPresent()) {
            return ((C2TX) c0m4.get()).A00().get().toString();
        }
        return null;
    }

    public static final void A02(C36831iR c36831iR, C65D c65d, String str, String str2, int i) {
        C24750yX.A0G(str2, 2);
        C62112rg c62112rgA0A = C18O.A0A(A00(c36831iR), "inbox_ad_non_click_target_tap");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A6X("ad_position", C18N.A0l(i));
            c62112rgA0A.A7f("client_token", str);
            c62112rgA0A.A7f(AbstractC36434HSp.A00(25), c65d.toString());
            c62112rgA0A.A7f(AbstractC93724aA.A00(50), str2);
            c62112rgA0A.A7f("link_content", "");
            c62112rgA0A.Beo();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(FbUserSession fbUserSession, InboxAdsData inboxAdsData, C65D c65d, String str, int i) {
        Uri uri;
        C24750yX.A0I(fbUserSession, inboxAdsData);
        C24750yX.A0G(str, 4);
        C62112rg c62112rgA00 = C1NF.A00((C1NF) A00(this), C1OD.A03, "inbox_ad_link_click");
        InboxAdsMediaInfo inboxAdsMediaInfo = (InboxAdsMediaInfo) inboxAdsData.A07().get(i);
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("pigeon_reserved_keyword_module", "messenger_inbox_ads");
            c62112rgA00.A7f("client_token", inboxAdsMediaInfo.A0C);
            c62112rgA00.A7f(AbstractC93724aA.A00(50), str);
            c62112rgA00.A7f(AbstractC36434HSp.A00(25), c65d.toString());
            c62112rgA00.A69("ad_position", Integer.valueOf(inboxAdsMediaInfo.A01));
            c62112rgA00.A7f("item_id", inboxAdsMediaInfo.A0A);
            c62112rgA00.Beo();
        }
        C24750yX.A0F(inboxAdsMediaInfo);
        C4MP c4mp = (C4MP) C273418w.A0D(this.A01);
        C41644Jl0 c41644Jl0 = (C41644Jl0) C273418w.A0D(this.A05);
        AbstractC272018e.A0F(c4mp);
        try {
            C47645Mlo c47645Mlo = new C47645Mlo((Ft6) C271918d.A00(101265).get());
            if (inboxAdsMediaInfo != null) {
                String strValueOf = null;
                NMA nma = new NMA(c47645Mlo, null, inboxAdsMediaInfo, "LCF");
                nma.A05(c41644Jl0.A01(inboxAdsMediaInfo));
                int i2 = -2;
                try {
                    String str2 = inboxAdsMediaInfo.A0A;
                    C24750yX.A0C(str2);
                    i2 = Integer.parseInt(str2);
                } catch (NumberFormatException unused) {
                }
                int i3 = C24750yX.areEqual(C65K.A05.toString(), str) ? 86 : 15;
                if (i2 == -2) {
                    AbstractC47004MaQ.A00(nma, i3, -2);
                } else {
                    AbstractC47004MaQ.A00(nma, i3, i2);
                }
                AdCallToAction adCallToAction = inboxAdsMediaInfo.A04;
                if (adCallToAction == null || ((uri = ((CallToAction) adCallToAction).A01) == null && (uri = ((CallToAction) adCallToAction).A00) == null)) {
                    if (adCallToAction != null) {
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C48331MzR c48331MzR = (C48331MzR) C273418w.A0D(this.A00);
                    nma.A06("ALv1.1");
                    if (nma.A03 != null || nma.A00 == null) {
                    }
                    String strA00 = C55872ea.A00();
                    ((C55872ea) c48331MzR.A00.get()).A0D(strValueOf);
                    nma.A06("ALv1.2");
                    NMA.A00(nma, strValueOf, "messenger_inbox_ads", strValueOf, "url", strA00);
                    ((NFQ) c48331MzR.A01.get()).A01(nma, C1BN.A01(), Long.valueOf(AnonymousClass001.A06()));
                    return;
                }
                strValueOf = String.valueOf(uri);
                if (C3jX.A0D == adCallToAction.A07) {
                    ((C48331MzR) C273418w.A0D(this.A00)).A00(nma);
                } else if (strValueOf != null) {
                    try {
                        if ("fbrpc".equals(C0C4.A04(strValueOf).getScheme())) {
                        }
                    } catch (Exception unused2) {
                    }
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C48331MzR c48331MzR2 = (C48331MzR) C273418w.A0D(this.A00);
                nma.A06("ALv1.1");
                if (nma.A03 != null) {
                }
            }
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public final void A04(C65M c65m) {
        if (c65m.A09) {
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(A00(this), "inbox_ad_first_pixel_impression");
        if (c62112rgA0A.isSampled()) {
            String str = c65m.A07;
            if (str == null) {
                str = "";
            }
            c62112rgA0A.A7f("client_token", str);
            c62112rgA0A.A69("ad_position", Integer.valueOf(c65m.A02));
            c62112rgA0A.A7f("pigeon_reserved_keyword_module", "messenger_inbox_ads");
            c62112rgA0A.Beo();
        }
    }

    public final void A05(C65M c65m) {
        if (c65m.A09 || c65m.A06 == C0RG.A00) {
            return;
        }
        C62112rg c62112rgA00 = C1NF.A00((C1NF) A00(this), C1OD.A03, "inbox_ad_impression");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("client_token", c65m.A07);
            c62112rgA00.A69("preclick_indicator_type", Integer.valueOf(c65m.A03));
            c62112rgA00.A7f("pigeon_reserved_keyword_module", "messenger_inbox_ads");
            c62112rgA00.A69("ui_format", Integer.valueOf(c65m.A04));
            c62112rgA00.A7f("impression_type", c65m.A06.intValue() != 0 ? "full_impression" : "no_impression");
            c62112rgA00.A69("ad_position", Integer.valueOf(c65m.A02));
            c62112rgA00.A7f("end_point", A01(this));
            c62112rgA00.Beo();
        }
    }

    public final void A06(C65M c65m) {
        if (c65m.A09 || c65m.A06 == C0RG.A00) {
            return;
        }
        C62112rg c62112rgA00 = C1NF.A00((C1NF) A00(this), C1OD.A03, "inbox_ad_impression_timespent");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("client_token", c65m.A07);
            c62112rgA00.A7f("pigeon_reserved_keyword_module", "messenger_inbox_ads");
            c62112rgA00.A69("ui_format", Integer.valueOf(c65m.A04));
            c62112rgA00.A7f("impression_type", c65m.A06.intValue() != 0 ? "full_impression" : "no_impression");
            c62112rgA00.A69("ad_position", Integer.valueOf(c65m.A02));
            c62112rgA00.A6X("time_on_screen", Long.valueOf(((C0Js) this.A04.A00.get()).now() - c65m.A05));
            c62112rgA00.A7f("end_point", A01(this));
            c62112rgA00.Beo();
        }
    }

    public final void A07(C65M c65m) {
        if (c65m.A09) {
            return;
        }
        C0M4 c0m4 = this.A04.A00;
        ((C0Js) c0m4.get()).now();
        C62112rg c62112rgA00 = C1NF.A00((C1NF) A00(this), C1OD.A02, "inbox_ad_first_pixel_impression_timespent");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A69("ad_position", Integer.valueOf(c65m.A02));
            String str = c65m.A07;
            if (str == null) {
                str = "";
            }
            c62112rgA00.A7f("client_token", str);
            c62112rgA00.A0K("max_visible_dp", Float.valueOf(c65m.A00));
            c62112rgA00.A0K("max_visible_percent", Float.valueOf(c65m.A01));
            c62112rgA00.A6X("time_on_screen", Long.valueOf(((C0Js) c0m4.get()).now() - c65m.A05));
            c62112rgA00.A7f("pigeon_reserved_keyword_module", "messenger_inbox_ads");
            c62112rgA00.Beo();
        }
    }

    public final void A08(Integer num, String str, String str2) {
        C18P.A1J(str, num);
        C62112rg c62112rgA0A = C18O.A0A(A00(this), "inbox_ad_error");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("ad_id", str);
            c62112rgA0A.A7f("error_message", str2);
            c62112rgA0A.A69("error_type", Integer.valueOf(AbstractC68773Da.A00(num)));
            c62112rgA0A.A7f("pigeon_reserved_keyword_module", "messenger_inbox_ads");
            c62112rgA0A.Beo();
        }
    }

    public final void A09(String str, int i) {
        C62112rg c62112rgA00 = C1NF.A00((C1NF) A00(this), C1OD.A02, "inbox_ad_ad_unit_updated");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("client_token", str);
            c62112rgA00.A6X("ad_position", C18N.A0l(i));
            c62112rgA00.Beo();
        }
    }
}
