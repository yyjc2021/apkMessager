package p000X;

import com.facebook.messaging.model.attribution.AttributionVisibility;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.4nF */
/* loaded from: classes4.dex */
public final class C100764nF {
    public final C4n5 A00 = (C4n5) C272118f.A01(98422);

    @NeverInline
    public C100764nF() {
    }

    public static String A00(ContentAppAttribution contentAppAttribution) {
        if (contentAppAttribution == null) {
            return null;
        }
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        c2l6A0v.A0r("attachment_fbid", contentAppAttribution.A08);
        c2l6A0v.A0r("app_id", contentAppAttribution.A04);
        String str = contentAppAttribution.A06;
        if (!AbstractC29281Ij.A0A(str)) {
            c2l6A0v.A0r("app_name", str);
        }
        String str2 = contentAppAttribution.A05;
        if (!AbstractC29281Ij.A0A(str2)) {
            c2l6A0v.A0r("app_key_hash", str2);
        }
        String str3 = contentAppAttribution.A07;
        if (!AbstractC29281Ij.A0A(str3)) {
            c2l6A0v.A0r("app_package", str3);
        }
        String str4 = contentAppAttribution.A0A;
        if (!AbstractC29281Ij.A0A(str4)) {
            c2l6A0v.A0r("metadata", str4);
        }
        c2l6A0v.A0i(C0FA.A0D(contentAppAttribution.A03), "app_scoped_user_ids");
        C2L6 c2l6A0w = AbstractC93734aB.A0w(c2l6A0v._nodeFactory);
        c2l6A0v._children.put("visibility", c2l6A0w);
        AttributionVisibility attributionVisibility = contentAppAttribution.A01;
        c2l6A0w.A0s("hideAttribution", attributionVisibility.A01);
        c2l6A0w.A0s("hideInstallButton", attributionVisibility.A03);
        c2l6A0w.A0s("hideReplyButton", attributionVisibility.A04);
        c2l6A0w.A0s("hideAppIcon", attributionVisibility.A00);
        FNC fnc = contentAppAttribution.A02;
        if (fnc == null) {
            fnc = FNC.UNRECOGNIZED;
        }
        c2l6A0v.A0n("app_type", fnc.mValue);
        String str5 = contentAppAttribution.A09;
        if (!AbstractC29281Ij.A0A(str5)) {
            c2l6A0v.A0r("icon_uri", str5);
        }
        return c2l6A0v.toString();
    }

    public ContentAppAttribution A01(String str) {
        if (AbstractC29281Ij.A0A(str)) {
            return null;
        }
        AbstractC38141kx abstractC38141kxA01 = this.A00.A01(str);
        String strA0Z = AbstractC93764aE.A0Z(abstractC38141kxA01, "attachment_fbid");
        String strA0p = AbstractC93744aC.A0p(abstractC38141kxA01, "app_id");
        String strA0Z2 = AbstractC93764aE.A0Z(abstractC38141kxA01, "app_name");
        String strA0Z3 = AbstractC93764aE.A0Z(abstractC38141kxA01, "app_key_hash");
        String strA0Z4 = AbstractC93764aE.A0Z(abstractC38141kxA01, "app_package");
        String strA0Z5 = AbstractC93764aE.A0Z(abstractC38141kxA01, "metadata");
        AttributionVisibility attributionVisibility = AttributionVisibility.A05;
        if (abstractC38141kxA01.A0d("visibility")) {
            AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA01.A0G("visibility");
            attributionVisibility = new AttributionVisibility(C0FA.A0L(abstractC38141kxA0G.A0G("hideAppIcon"), false), abstractC38141kxA0G.A0G("hideAttribution").A0R(), false, abstractC38141kxA0G.A0G("hideInstallButton").A0R(), abstractC38141kxA0G.A0G("hideReplyButton").A0R());
        }
        ImmutableMap.Builder builderA0O = C18O.A0O();
        if (abstractC38141kxA01.A0d("app_scoped_user_ids")) {
            Iterator itA0Q = abstractC38141kxA01.A0G("app_scoped_user_ids").A0Q();
            while (itA0Q.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA0Q);
                builderA0O.put(entryA13.getKey(), ((AbstractC38141kx) entryA13.getValue()).A0K());
            }
        }
        FNC fncA00 = abstractC38141kxA01.A0d("app_type") ? FNC.A00(abstractC38141kxA01.A0G("app_type").A07()) : FNC.UNRECOGNIZED;
        String strA0p2 = abstractC38141kxA01.A0d("icon_uri") ? AbstractC93744aC.A0p(abstractC38141kxA01, "icon_uri") : null;
        GBV gbv = new GBV();
        gbv.A08 = strA0Z;
        gbv.A04 = strA0p;
        gbv.A06 = strA0Z2;
        gbv.A05 = strA0Z3;
        gbv.A07 = strA0Z4;
        gbv.A0A = strA0Z5;
        gbv.A03 = ImmutableMap.copyOf((Map) builderA0O.build());
        gbv.A01 = attributionVisibility;
        gbv.A02 = fncA00;
        gbv.A09 = strA0p2;
        return new ContentAppAttribution(gbv);
    }
}
