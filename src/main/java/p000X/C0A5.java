package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import redex.C$StoreFenceHelper;

/* renamed from: X.0A5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0A5 {
    public ContentResolver A00 = null;
    public String A02 = "";
    public boolean A03 = false;
    public IntentFilter A01 = null;

    public C0A5() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0A5 A00(ContentResolver contentResolver, String str) throws XmlPullParserException, IOException {
        int iIndexOf;
        String strSubstring;
        String strA0W;
        IntentFilter intentFilter;
        boolean z;
        if (TextUtils.isEmpty(str)) {
            return new C0A5();
        }
        boolean z2 = false;
        int iCodePointAt = str.codePointAt(0);
        if (iCodePointAt == 33) {
            iIndexOf = str.indexOf(iCodePointAt, 1);
            if (iIndexOf >= 0) {
                throw AnonymousClass001.A0L("Criteria specification is not valid");
            }
            strSubstring = str.substring(1, iIndexOf);
            strA0W = AnonymousClass001.A0W(iIndexOf, str);
            if (iCodePointAt == 33) {
                z2 = true;
            }
        } else if (iCodePointAt != 42) {
            if (iCodePointAt != 58) {
                throw AnonymousClass001.A0L("Criteria specification is not valid");
            }
            iIndexOf = str.indexOf(iCodePointAt, 1);
            if (iIndexOf >= 0) {
            }
        } else {
            strA0W = str.substring(1);
            strSubstring = null;
        }
        if (TextUtils.isEmpty(strA0W)) {
            intentFilter = null;
        } else {
            intentFilter = new IntentFilter();
            try {
                XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
                xmlPullParserFactoryNewInstance.setNamespaceAware(true);
                XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
                xmlPullParserNewPullParser.setInput(new StringReader(strA0W));
                intentFilter.readFromXml(xmlPullParserNewPullParser);
            } catch (XmlPullParserException e) {
                throw new IOException("Something went wrong with the parser", e);
            }
        }
        C0A5 c0a5 = new C0A5();
        c0a5.A00 = contentResolver;
        c0a5.A02 = strSubstring;
        if (strSubstring != null) {
            z = z2;
        }
        c0a5.A03 = z;
        c0a5.A01 = intentFilter;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c0a5;
    }

    public static C0A5[] A01(Context context, String str) {
        try {
            ContentResolver contentResolver = context.getContentResolver();
            if (TextUtils.isEmpty(str)) {
                return new C0A5[0];
            }
            String[] strArrSplit = str.split("\\^\\^\\^");
            int length = strArrSplit.length;
            C0A5[] c0a5Arr = new C0A5[length];
            for (int i = 0; i < length; i++) {
                c0a5Arr[i] = A00(contentResolver, strArrSplit[i]);
            }
            return c0a5Arr;
        } catch (IOException | IllegalArgumentException e) {
            Log.e("IntentCriteria", "Error parsing switch-off criteria.", e);
            return new C0A5[0];
        }
    }
}
