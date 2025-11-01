package com.mapbox.mapboxsdk.style.sources;

import java.util.HashMap;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class GeoJsonOptions extends HashMap<String, Object> {
    public GeoJsonOptions withBuffer(int i) {
        AnonymousClass001.A1E("buffer", this, i);
        return this;
    }

    public GeoJsonOptions withCluster(boolean z) {
        AbstractC93734aB.A1U("cluster", this, z);
        return this;
    }

    public GeoJsonOptions withClusterMaxZoom(int i) {
        AnonymousClass001.A1E("clusterMaxZoom", this, i);
        return this;
    }

    public GeoJsonOptions withClusterRadius(int i) {
        AnonymousClass001.A1E("clusterRadius", this, i);
        return this;
    }

    public GeoJsonOptions withLineMetrics(boolean z) {
        AbstractC93734aB.A1U("lineMetrics", this, z);
        return this;
    }

    public GeoJsonOptions withMaxZoom(int i) {
        AnonymousClass001.A1E("maxzoom", this, i);
        return this;
    }

    public GeoJsonOptions withMinZoom(int i) {
        AnonymousClass001.A1E("minzoom", this, i);
        return this;
    }

    public GeoJsonOptions withTolerance(float f) {
        put("tolerance", Float.valueOf(f));
        return this;
    }
}
