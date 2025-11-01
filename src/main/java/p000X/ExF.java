package p000X;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.URLUtil;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class ExF extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C35254Gon A02;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A03;

    public ExF() {
        super("BusinessProfileInformationCardItemComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) throws NumberFormatException {
        String string;
        String str;
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 466811311) {
            C27632Cyy c27632Cyy = (C27632Cyy) obj;
            View view = c27632Cyy.A00;
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
            C0U5 c0u5 = c27632Cyy.A01;
            C18Q.A0W(view, accessibilityNodeInfoCompat, c0u5);
            c0u5.A0Z(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.A0L(false);
            accessibilityNodeInfoCompat.A0B(C0QJ.A08);
            accessibilityNodeInfoCompat.A0A(C0QJ.A0I);
            return null;
        }
        if (i == 2096925462) {
            C4AQ c4aq = c89744Gn.A00.A01;
            CTD ctd = (CTD) c89744Gn.A03[0];
            C35254Gon c35254Gon = ((ExF) c4aq).A02;
            C24750yX.A0G(ctd, 2);
            if (c35254Gon != null) {
                C30603EVs c30603EVs = (C30603EVs) c35254Gon.A00;
                C34076G3n c34076G3n = c30603EVs.A03;
                if (c34076G3n != null) {
                    switch (ctd.A01.intValue()) {
                        case 1:
                            str = "RESPONSIVENESS_CONTEXT";
                            break;
                        case 2:
                            str = "ADDRESS";
                            break;
                        case 3:
                            str = "VIEW_FACEBOOK_PAGE";
                            break;
                        case 4:
                            str = "SOCIAL_CONTEXT";
                            break;
                        case 5:
                            str = "BUSINESS_OPEN_HOURS";
                            break;
                        default:
                            str = "WEBSITE_LINK";
                            break;
                    }
                    GQH gqh = (GQH) c34076G3n.A04.A01.get();
                    String str2 = c34076G3n.A03.A08;
                    C62112rg c62112rgA0A = C18O.A0A(GQH.A00(gqh), "mn_story_ads_business_profile_item_click");
                    if (c62112rgA0A.isSampled()) {
                        ECF.A1N(c62112rgA0A, str2);
                        c62112rgA0A.A7f("item_name", str);
                        c62112rgA0A.Beo();
                    }
                }
                int iIntValue = ctd.A01.intValue();
                if (iIntValue == 0) {
                    String str3 = ctd.A02;
                    if (URLUtil.isNetworkUrl(str3)) {
                        try {
                            Uri uriA04 = C0C4.A04(str3);
                            if (uriA04 != null) {
                                C140926iV c140926iV = (C140926iV) c30603EVs.A0A.get();
                                FbUserSession fbUserSession = c30603EVs.A01;
                                AnonymousClass066.A00(fbUserSession);
                                c140926iV.A0L(c30603EVs.getContext(), uriA04, fbUserSession, EnumC93794aH.A0g);
                                return null;
                            }
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                    }
                } else if (iIntValue == 1) {
                    C34076G3n c34076G3n2 = c30603EVs.A03;
                    if (c34076G3n2 != null) {
                        C32773FbO c32773FbO = c34076G3n2.A04;
                        ((C1289265n) c32773FbO.A03.get()).A06(((C51S) c32773FbO.A02.get()).A02(Long.parseLong(c34076G3n2.A03.A0B)), "click_on_story_ads_business_profile_response_item");
                        return null;
                    }
                } else {
                    if (iIntValue == 2) {
                        GPg gPg = c30603EVs.A0B;
                        AnonymousClass066.A00(c30603EVs.A01);
                        Context context = c30603EVs.getContext();
                        String str4 = ctd.A02;
                        C10E c10e = (C10E) ((C06I) gPg.A02.get()).A07.get();
                        if (TextUtils.isEmpty(str4)) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append(0.0d);
                            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            sbA0k.append(0.0d);
                            string = sbA0k.toString();
                        } else {
                            string = Uri.encode(str4);
                        }
                        Intent intentA00 = GPg.A00(AbstractC10760Rg.A0Z("geo:0,0?q=", string));
                        if (!GPM.A00(context, intentA00)) {
                            intentA00.setData(C0C4.A04(StringFormatUtil.formatStrLocaleSafe("%s?q=%s", "https://maps.google.com/maps", string)));
                        }
                        c10e.A0B(context, intentA00);
                        return null;
                    }
                    if (iIntValue == 3) {
                        C34410GQa c34410GQa = c30603EVs.A04;
                        FbUserSession fbUserSession2 = c30603EVs.A01;
                        AnonymousClass066.A00(fbUserSession2);
                        User userA11 = c30603EVs.A06;
                        if (userA11 == null) {
                            C1CP c1cpA0g = AbstractC22352AkD.A0g();
                            c1cpA0g.A04(c30603EVs.A07);
                            c1cpA0g.A0P = C1CR.A08;
                            userA11 = ECF.A11(c1cpA0g);
                            c30603EVs.A06 = userA11;
                        }
                        c34410GQa.A03(c30603EVs.mFragmentManager, fbUserSession2, userA11);
                        return null;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        int i;
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableList = this.A03;
        MigColorScheme migColorScheme = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, immutableList, migColorScheme);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0T();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            CTD ctd = (CTD) c4ggA0e.next();
            C24750yX.A0F(ctd);
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A10(20.0f);
            anonymousClass273A01.A11(12.0f);
            Integer num = ctd.A01;
            if (C0RG.A0C == num || C0RG.A01 == num || C0RG.A0N == num) {
                z = true;
                i = R.attr.selectableItemBackground;
            } else {
                z = false;
                i = 0;
                if (C0RG.A00 == num) {
                }
            }
            anonymousClass273A01.A14(i);
            anonymousClass273A01.A1a(c41681s6.A0G(ExF.class, "BusinessProfileInformationCardItemComponent", new Object[]{ctd}, 2096925462));
            anonymousClass273A01.A1h(z ? null : c41681s6.A08(ExF.class, "BusinessProfileInformationCardItemComponent"));
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A2S(ctd.A00);
            c2ggA05.A2P(migColorScheme.BCP());
            c2ggA05.A0p(32.0f);
            c2ggA05.A0a(32.0f);
            c2ggA05.A1s(AnonymousClass277.RIGHT, 16.0f);
            c2ggA05.A0D();
            anonymousClass273A01.A2P(c2ggA05.A00);
            C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
            AbstractC22358AkJ.A1Q(c2heA0o, ctd.A02);
            c2heA0o.A2g(2);
            c2heA0o.A2R();
            c2heA0o.A2p(migColorScheme);
            c2heA0o.A0y(4.0f);
            AbstractC22355AkG.A1O(anonymousClass273A01, c2heA0o);
            AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
        }
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A02, this.A00, this.A03};
    }
}
