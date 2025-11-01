package com.facebook.maps.mapbox.common;

import android.net.Uri;
import com.mapbox.mapboxsdk.maps.MapboxMapOptions;
import p000X.AbstractC10760Rg;
import p000X.C18N;

/* loaded from: classes10.dex */
public final class FbMapboxMapOptions extends MapboxMapOptions {
    public String A02;
    public String A03;
    public boolean A04;
    public String A01 = "FbMapboxMapOptions.java";
    public Boolean A00 = C18N.A0g();

    public String A00(String str) {
        if (!str.contains("_nc_client_caller=")) {
            str = AbstractC10760Rg.A0k(AbstractC10760Rg.A0Z(str, str.contains("?") ? "&" : "?"), "_nc_client_caller=", Uri.encode(this.A01));
        }
        return (this.A03 == null || str.contains("&_nc_client_id=")) ? str : AbstractC10760Rg.A0k(str, "&_nc_client_id=", Uri.encode(this.A03));
    }
}
