package p000X;

import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.9iB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC201969iB {
    public static String A00(TAG tag) {
        HT4 ht4A0J = C18N.A0J(tag.A00, C58462jc.class, -482950335, -1926217998);
        String strA00 = C18M.A00(MapboxConstants.ANIMATION_DURATION_SHORT);
        if (ht4A0J == null) {
            return strA00;
        }
        String strA0v = ht4A0J.A0v(GraphQLStringDefUtil.A00(), "GraphQLContinuousContactUploadSettingStatusEnum", -1546582847);
        return "ON".equals(strA0v) ? "on" : "OFF".equals(strA0v) ? "off" : "DEFAULT".equals(strA0v) ? "default" : strA00;
    }
}
