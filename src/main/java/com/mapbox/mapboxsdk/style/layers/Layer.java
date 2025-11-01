package com.mapbox.mapboxsdk.style.layers;

import com.google.gson.JsonElement;
import com.mapbox.mapboxsdk.LibraryLoader;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import com.mapbox.mapboxsdk.style.types.Formatted;
import p000X.AbstractC50865Og0;

/* loaded from: classes10.dex */
public abstract class Layer {
    public static final String TAG = "Mbgl-Layer";
    public boolean detached;
    public boolean invalidated;
    public long nativePtr;

    static {
        LibraryLoader.load();
    }

    public Layer(long j) {
        AbstractC50865Og0.A1D();
        this.nativePtr = j;
    }

    private Object convertValue(Object obj) {
        return obj instanceof Expression ? ((Expression) obj).toArray() : obj instanceof Formatted ? ((Formatted) obj).toArray() : obj;
    }

    public void checkThread() {
        AbstractC50865Og0.A1D();
    }

    public native void finalize();

    public String getId() {
        AbstractC50865Og0.A1D();
        return nativeGetId();
    }

    public float getMaxZoom() {
        AbstractC50865Og0.A1D();
        return nativeGetMaxZoom();
    }

    public float getMinZoom() {
        AbstractC50865Og0.A1D();
        return nativeGetMinZoom();
    }

    public long getNativePtr() {
        return this.nativePtr;
    }

    public PropertyValue getVisibility() {
        AbstractC50865Og0.A1D();
        return AbstractC50865Og0.A0c(nativeGetVisibility(), "visibility");
    }

    public boolean isDetached() {
        return this.detached;
    }

    public native JsonElement nativeGetFilter();

    public native String nativeGetId();

    public native float nativeGetMaxZoom();

    public native float nativeGetMinZoom();

    public native String nativeGetSourceId();

    public native String nativeGetSourceLayer();

    public native Object nativeGetVisibility();

    public native void nativeSetFilter(Object[] objArr);

    public native void nativeSetLayoutProperty(String str, Object obj);

    public native void nativeSetMaxZoom(float f);

    public native void nativeSetMinZoom(float f);

    public native void nativeSetPaintProperty(String str, Object obj);

    public native void nativeSetSourceLayer(String str);

    public void setDetached() {
        this.detached = true;
    }

    public void setMaxZoom(float f) {
        AbstractC50865Og0.A1D();
        nativeSetMaxZoom(f);
    }

    public void setMinZoom(float f) {
        AbstractC50865Og0.A1D();
        nativeSetMinZoom(f);
    }

    public void setProperties(PropertyValue... propertyValueArr) {
        if (this.detached) {
            return;
        }
        AbstractC50865Og0.A1D();
        int length = propertyValueArr.length;
        if (length != 0) {
            int i = 0;
            do {
                PropertyValue propertyValue = propertyValueArr[i];
                Object objConvertValue = convertValue(propertyValue.value);
                boolean z = propertyValue instanceof PaintPropertyValue;
                String str = propertyValue.name;
                if (z) {
                    nativeSetPaintProperty(str, objConvertValue);
                } else {
                    nativeSetLayoutProperty(str, objConvertValue);
                }
                i++;
            } while (i < length);
        }
    }

    public Layer() {
        AbstractC50865Og0.A1D();
    }
}
