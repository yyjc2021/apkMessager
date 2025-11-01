package p000X;

import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.tree.TreeJNI;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.9vY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C208519vY {
    public final /* synthetic */ C193889Dg A00;

    public C208519vY(C193889Dg c193889Dg) {
        this.A00 = c193889Dg;
    }

    public String A00() {
        C193889Dg c193889Dg = this.A00;
        TreeJNI treeJNIA0L = c193889Dg.A0L(-482950335, C193879Df.class, 83555874);
        String strA00 = C18M.A00(MapboxConstants.ANIMATION_DURATION_SHORT);
        if (treeJNIA0L == null) {
            return strA00;
        }
        String strA0v = C18N.A0J(c193889Dg, C193879Df.class, -482950335, 83555874).A0v(GraphQLStringDefUtil.A00(), "GraphQLContinuousContactUploadSettingStatusEnum", -1546582847);
        return "ON".equals(strA0v) ? "on" : "OFF".equals(strA0v) ? "off" : "DEFAULT".equals(strA0v) ? "default" : strA00;
    }
}
