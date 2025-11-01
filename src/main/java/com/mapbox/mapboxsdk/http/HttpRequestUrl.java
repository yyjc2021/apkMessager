package com.mapbox.mapboxsdk.http;

import com.mapbox.mapboxsdk.Mapbox;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;

/* loaded from: classes9.dex */
public class HttpRequestUrl {
    public static String buildResourceUrl(String str, String str2, int i, boolean z) {
        String str3;
        if (isValidMapboxEndpoint(str)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            if (i == 0) {
                sbA0k.append(str2);
                str3 = "?";
            } else {
                sbA0k.append(str2);
                str3 = "&";
            }
            str2 = AbstractC10760Rg.A0k(AnonymousClass001.A0e(str3, sbA0k), "sku=", Mapbox.getSkuToken());
            if (z) {
                return AbstractC10760Rg.A0Z(str2, "&offline=true");
            }
        }
        return str2;
    }

    public static boolean isValidMapboxEndpoint(String str) {
        return str.equals("mapbox.com") || str.endsWith(".mapbox.com") || str.equals("mapbox.cn") || str.endsWith(".mapbox.cn");
    }
}
