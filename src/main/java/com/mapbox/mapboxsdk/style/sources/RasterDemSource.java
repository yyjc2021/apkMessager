package com.mapbox.mapboxsdk.style.sources;

import java.net.URI;
import java.net.URL;
import p000X.AbstractC50865Og0;

/* loaded from: classes10.dex */
public class RasterDemSource extends Source {
    public static final int DEFAULT_TILE_SIZE = 512;

    public RasterDemSource(long j) {
        super(j);
    }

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

    public native void initialize(String str, Object obj, int i);

    public native String nativeGetUrl();

    public RasterDemSource(String str, TileSet tileSet, int i) {
        initialize(str, tileSet.toValueObject(), i);
    }

    @Deprecated
    public RasterDemSource(String str, URL url) {
        this(str, url.toExternalForm());
    }

    public RasterDemSource(String str, TileSet tileSet) {
        initialize(str, tileSet.toValueObject(), 512);
    }

    public RasterDemSource(String str, String str2) {
        initialize(str, str2, 512);
    }

    public RasterDemSource(String str, String str2, int i) {
        initialize(str, str2, i);
    }

    public RasterDemSource(String str, URI uri) {
        this(str, uri.toString());
    }
}
