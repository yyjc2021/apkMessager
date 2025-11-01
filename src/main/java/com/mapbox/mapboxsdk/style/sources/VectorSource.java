package com.mapbox.mapboxsdk.style.sources;

import android.net.Uri;
import com.mapbox.geojson.Feature;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import p000X.AbstractC50865Og0;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class VectorSource extends Source {
    public VectorSource(long j) {
        super(j);
    }

    private native Feature[] querySourceFeatures(String[] strArr, Object[] objArr);

    public native void finalize();

    public String getUri() {
        AbstractC50865Og0.A1E();
        return nativeGetUrl();
    }

    @Deprecated
    public String getUrl() {
        AbstractC50865Og0.A1E();
        return nativeGetUrl();
    }

    public native void initialize(String str, Object obj);

    public native String nativeGetUrl();

    public List querySourceFeatures(String[] strArr, Expression expression) {
        AbstractC50865Og0.A1E();
        Feature[] featureArrQuerySourceFeatures = querySourceFeatures(strArr, expression != null ? expression.toArray() : null);
        return featureArrQuerySourceFeatures != null ? Arrays.asList(featureArrQuerySourceFeatures) : AnonymousClass001.A0t();
    }

    public VectorSource(String str, String str2) {
        initialize(str, str2);
    }

    @Deprecated
    public VectorSource(String str, URL url) {
        this(str, url.toExternalForm());
    }

    public VectorSource(String str, TileSet tileSet) {
        initialize(str, tileSet.toValueObject());
    }

    public VectorSource(String str, Uri uri) {
        this(str, uri.toString());
    }
}
