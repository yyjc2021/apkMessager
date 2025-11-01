package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.ipc.media.data.MimeType;

/* loaded from: classes7.dex */
public abstract class GEM {
    public static final String A00() {
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s in (%s, %s)", C18O.A1a("media_type", 1, 3));
        C24750yX.A0C(strLocaleSafe);
        return strLocaleSafe;
    }

    public static final String A01(FLB flb) {
        Object[] objArr;
        Object[] objArr2;
        String strLocaleSafe;
        int iOrdinal = flb.ordinal();
        String str = "%s AND %s NOT IN ('%s','%s')";
        String strA00 = AbstractC50862Ofx.A00(34);
        Integer numA11 = AbstractC165607oQ.A11();
        switch (iOrdinal) {
            case 0:
                objArr2 = new Object[]{"media_type", 1};
                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s = %s", objArr2);
                C24750yX.A0C(strLocaleSafe);
                return strLocaleSafe;
            case 1:
            case 2:
                objArr2 = new Object[]{"media_type", numA11};
                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s = %s", objArr2);
                C24750yX.A0C(strLocaleSafe);
                return strLocaleSafe;
            case 3:
                objArr = new Object[]{"media_type", numA11, "mime_type", MimeType.A0B.toString()};
                str = "%s = %s AND %s NOT IN ('%s')";
                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str, objArr);
                C24750yX.A0C(strLocaleSafe);
                return strLocaleSafe;
            case 4:
            default:
                return A00();
            case 5:
            case 6:
                objArr = new Object[]{"media_type", 1, "mime_type", MimeType.A03.toString()};
                str = "(%s = %s AND %s != '%s')";
                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str, objArr);
                C24750yX.A0C(strLocaleSafe);
                return strLocaleSafe;
            case 7:
                objArr = new Object[]{A00(), strA00, 1, "media_type", 1, "mime_type", MimeType.A03.toString()};
                str = "%s AND %s = %s AND %s = %s AND %s NOT IN ('%s')";
                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str, objArr);
                C24750yX.A0C(strLocaleSafe);
                return strLocaleSafe;
            case 8:
                objArr = new Object[]{A00(), "mime_type", MimeType.A03.toString(), MimeType.A0C.toString()};
                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str, objArr);
                C24750yX.A0C(strLocaleSafe);
                return strLocaleSafe;
            case 9:
                objArr = new Object[]{A00(), strA00, 1, "mime_type", MimeType.A03.toString()};
                str = "%s AND %s = %s AND %s NOT IN ('%s')";
                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str, objArr);
                C24750yX.A0C(strLocaleSafe);
                return strLocaleSafe;
            case 10:
                objArr = new Object[]{A00(), "mime_type", MimeType.A03.toString()};
                str = "%s AND %s NOT IN ('%s')";
                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str, objArr);
                C24750yX.A0C(strLocaleSafe);
                return strLocaleSafe;
            case 11:
                objArr = new Object[]{A00(), "mime_type", MimeType.A01.toString(), MimeType.A0C.toString()};
                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str, objArr);
                C24750yX.A0C(strLocaleSafe);
                return strLocaleSafe;
            case 12:
                objArr = new Object[]{A00(), "mime_type", MimeType.A03.toString(), MimeType.A0C.toString(), MimeType.A01.toString(), MimeType.A0A.toString()};
                str = "%s AND %s NOT IN ('%s','%s','%s','%s')";
                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str, objArr);
                C24750yX.A0C(strLocaleSafe);
                return strLocaleSafe;
        }
    }
}
