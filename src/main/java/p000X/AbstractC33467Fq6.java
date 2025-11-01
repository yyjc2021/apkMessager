package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.Fq6, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33467Fq6 {
    public static final String A00(FbUserSession fbUserSession, String str, int i) {
        StringBuilder sbA0n;
        String str2;
        Object[] objArrA1a;
        String strLocaleSafe;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, str);
        if (i != zA0Q) {
            str2 = " AND (%s >= %d OR %s <> %s) AND (%s >= %d AND %s <= %d)";
            if (i != 2) {
                sbA0n = AnonymousClass001.A0k();
                sbA0n.append(str);
                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(" AND (%s >= %d AND %s <= %d)", "_size", Long.valueOf(OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED), "_size", 1073741824L);
                return AnonymousClass001.A0e(strLocaleSafe, sbA0n);
            }
            sbA0n = AnonymousClass001.A0n(str);
            objArrA1a = new Object[8];
            objArrA1a[0] = TraceFieldType.Duration;
            objArrA1a[zA0Q ? 1 : 0] = 1000L;
            objArrA1a[2] = "media_type";
            objArrA1a[3] = 3;
            objArrA1a[4] = "_size";
            objArrA1a[5] = Long.valueOf(OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED);
            objArrA1a[6] = "_size";
            objArrA1a[7] = 1073741824L;
        } else {
            sbA0n = AnonymousClass001.A0n(str);
            str2 = " AND %s >= %d ";
            sbA0n.append(StringFormatUtil.formatStrLocaleSafe(" AND %s >= %d ", AnonymousClass001.A1a(TraceFieldType.Duration, 20000)));
            sbA0n.append(StringFormatUtil.formatStrLocaleSafe(" AND %s <= %d ", AnonymousClass001.A1a(TraceFieldType.Duration, 90000)));
            sbA0n.append(StringFormatUtil.formatStrLocaleSafe(" AND %s >= %d ", AnonymousClass001.A1a(Property.ICON_TEXT_FIT_WIDTH, 820)));
            objArrA1a = AnonymousClass001.A1a(Property.ICON_TEXT_FIT_HEIGHT, 312);
        }
        strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str2, objArrA1a);
        return AnonymousClass001.A0e(strLocaleSafe, sbA0n);
    }
}
