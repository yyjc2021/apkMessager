package p000X;

import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* renamed from: X.NBw */
/* loaded from: classes9.dex */
public abstract class AbstractC48604NBw {
    public static final Pattern A00 = Pattern.compile("^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$");
    public static final Pattern A01 = Pattern.compile("^(?:[0-9a-fA-F]{1,4}:){7}[0-9a-fA-F]{1,4}$");
    public static final Pattern A02 = Pattern.compile("^((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)::((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)$");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.AbstractMap, java.util.HashMap] */
    public static Map A00(URI uri) throws UnsupportedEncodingException {
        String strDecode;
        ?? EmptyMap = Collections.emptyMap();
        String rawQuery = uri.getRawQuery();
        if (rawQuery != null && rawQuery.length() > 0) {
            EmptyMap = AnonymousClass001.A0w();
            MBe mBe = new MBe();
            mBe.A00 = '=';
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            MN4 mn4 = MBf.A00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            MBe mBe2 = new MBe();
            mBe2.A00 = '&';
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            MBd mBd = new MBd(mn4, mBe2, rawQuery, true);
            while (mBd.hasNext()) {
                String strA0h = AnonymousClass001.A0h(mBd);
                if (strA0h == null) {
                    throw null;
                }
                MBd mBd2 = new MBd(mn4, mBe, strA0h, false);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                while (mBd2.hasNext()) {
                    AbstractC93734aB.A1a(arrayListA0t, mBd2);
                }
                List listUnmodifiableList = Collections.unmodifiableList(arrayListA0t);
                if (listUnmodifiableList.isEmpty() || listUnmodifiableList.size() > 2) {
                    throw AnonymousClass001.A0L("bad parameter");
                }
                try {
                    String strDecode2 = URLDecoder.decode(C18N.A0w(listUnmodifiableList, 0), "UTF-8");
                    if (listUnmodifiableList.size() == 2) {
                        try {
                            strDecode = URLDecoder.decode(C18N.A0w(listUnmodifiableList, 1), "UTF-8");
                        } catch (UnsupportedEncodingException e) {
                            throw new IllegalArgumentException(e);
                        }
                    } else {
                        strDecode = null;
                    }
                    EmptyMap.put(strDecode2, strDecode);
                } catch (UnsupportedEncodingException e2) {
                    throw new IllegalArgumentException(e2);
                }
            }
        }
        return EmptyMap;
    }
}
