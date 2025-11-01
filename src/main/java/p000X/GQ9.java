package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.attribution.AttributionVisibility;
import com.facebook.messaging.model.attribution.ContentAppAttribution;

/* loaded from: classes7.dex */
public final class GQ9 {
    public final ND3 A01 = (ND3) AbstractC272018e.A05(131852);
    public final C51W A00 = (C51W) C272118f.A01(68102);

    public static GBV A00(C58462jc c58462jc) {
        GBV gbv = new GBV();
        String strA0l = c58462jc.A0l();
        gbv.A06 = strA0l;
        gbv.A04 = c58462jc.A0t(-1832280869);
        String strA0v = c58462jc.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessageAttributionType", 115027706);
        gbv.A02 = strA0v != null ? FNC.A01(strA0v) : FNC.UNRECOGNIZED;
        gbv.A06 = strA0l;
        gbv.A09 = c58462jc.A0t(-737588055);
        gbv.A01 = new AttributionVisibility(false, false, false, false, false);
        return gbv;
    }

    public static void A01(C58462jc c58462jc, GBV gbv) {
        AttributionVisibility attributionVisibility;
        gbv.A04 = c58462jc.A0m();
        gbv.A06 = c58462jc.A0l();
        HT4 ht4A0J = C18N.A0J(c58462jc, C58462jc.class, 2065081072, 1136937166);
        if (ht4A0J != null) {
            gbv.A07 = ht4A0J.A0t(-1877165340);
        }
        TreeJNI treeJNIA0L = c58462jc.A0L(-952505508, C58462jc.class, -388303573);
        if (treeJNIA0L == null) {
            attributionVisibility = AttributionVisibility.A06;
        } else {
            boolean booleanValue = treeJNIA0L.getBooleanValue(-1693910782);
            boolean booleanValue2 = treeJNIA0L.getBooleanValue(1377283827);
            attributionVisibility = new AttributionVisibility(booleanValue2, booleanValue, false, booleanValue2, treeJNIA0L.getBooleanValue(63077892));
        }
        gbv.A01 = attributionVisibility;
    }

    public ContentAppAttribution A02(Intent intent, FbUserSession fbUserSession, String str) throws NumberFormatException {
        String stringExtra;
        String strA00;
        String stringExtra2;
        String strA002 = AbstractC93724aA.A00(1045);
        int i = -1;
        int intExtra = intent.getIntExtra(strA002, -1);
        if (intExtra != -1 || (stringExtra2 = intent.getStringExtra(strA002)) == null) {
            i = intExtra;
        } else {
            try {
                i = Integer.parseInt(stringExtra2);
            } catch (NumberFormatException e) {
                AbstractC19000nL.A04("ContentAppAttributionFactory", "Failed to parse messenger platform version string", e);
            }
        }
        C24750yX.A0G(fbUserSession, 0);
        if (!C18O.A1Z(C51W.A00, 20141218)) {
            throw C18N.A0k();
        }
        boolean z = false;
        if (C51W.A00(i) && i >= 20141218) {
            z = true;
        }
        if (!z || (stringExtra = intent.getStringExtra(AbstractC93724aA.A00(1043))) == null || (strA00 = ND3.A00(this.A01, str)) == null) {
            return null;
        }
        String stringExtra3 = intent.getStringExtra(AbstractC93724aA.A00(1044));
        if (stringExtra3 == null || stringExtra3.length() > 262144) {
            stringExtra3 = null;
        }
        GBV gbv = new GBV();
        gbv.A04 = stringExtra;
        gbv.A05 = strA00;
        gbv.A0A = stringExtra3;
        return new ContentAppAttribution(gbv);
    }
}
