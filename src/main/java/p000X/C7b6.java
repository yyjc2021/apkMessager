package p000X;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.7b6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7b6 {
    public static Uri A00(String str) {
        if (str == null) {
            return null;
        }
        return C0C4.A02(new C83953vD(C18O.A0D(), "SecureUriParser"), str);
    }

    public static Bundle A01(AbstractC38141kx abstractC38141kx) {
        String[] strArr;
        int iOrdinal;
        Bundle bundleA0G = C18N.A0G();
        Iterator itA0Q = abstractC38141kx.A0Q();
        while (itA0Q.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA0Q);
            String strA0j = AnonymousClass001.A0j(entryA13);
            AbstractC38141kx abstractC38141kx2 = (AbstractC38141kx) entryA13.getValue();
            if (abstractC38141kx2 != null) {
                int iOrdinal2 = abstractC38141kx2.A0I().ordinal();
                if (iOrdinal2 != 0 && iOrdinal2 != 6 && iOrdinal2 != 3) {
                    bundleA0G.putString(strA0j, abstractC38141kx2.A0L());
                } else if (abstractC38141kx2.A0Y()) {
                    bundleA0G.putBundle(strA0j, A01(abstractC38141kx2));
                } else {
                    int i = 0;
                    if (abstractC38141kx2.A0U()) {
                        if (abstractC38141kx2.A08() == 0) {
                            strArr = new String[0];
                        } else {
                            AbstractC38141kx abstractC38141kxA0E = abstractC38141kx2.A0E(0);
                            if (abstractC38141kxA0E == null || (iOrdinal = abstractC38141kxA0E.A0I().ordinal()) == 0 || iOrdinal == 6 || iOrdinal == 3) {
                                Bundle[] bundleArr = new Bundle[abstractC38141kx2.A08()];
                                while (i < abstractC38141kx2.A08()) {
                                    AbstractC38141kx abstractC38141kxA0E2 = abstractC38141kx2.A0E(i);
                                    if (abstractC38141kxA0E2 != null) {
                                        bundleArr[i] = A01(abstractC38141kxA0E2);
                                    }
                                    i++;
                                }
                                bundleA0G.putParcelableArray(strA0j, bundleArr);
                            } else {
                                strArr = new String[abstractC38141kx2.A08()];
                                while (i < abstractC38141kx2.A08()) {
                                    AbstractC38141kx abstractC38141kxA0E3 = abstractC38141kx2.A0E(i);
                                    if (abstractC38141kxA0E3 != null) {
                                        strArr[i] = abstractC38141kxA0E3.A0L();
                                    }
                                    i++;
                                }
                            }
                        }
                        bundleA0G.putStringArray(strA0j, strArr);
                    } else {
                        C18960nH.A0C(C7b6.class, "Unsupported value type in bundle for key %s with value %s", strA0j, abstractC38141kx2.toString());
                    }
                }
            }
        }
        return bundleA0G;
    }

    public static boolean A02(Uri uri, String str) {
        String queryParameter = uri.getQueryParameter(str);
        return !TextUtils.isEmpty(queryParameter) && Boolean.parseBoolean(queryParameter);
    }
}
