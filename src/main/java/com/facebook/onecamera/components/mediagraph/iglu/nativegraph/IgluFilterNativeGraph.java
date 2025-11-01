package com.facebook.onecamera.components.mediagraph.iglu.nativegraph;

import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.FilterWeakPtr;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.IgluConfigHolder;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.IgluIODescriptor;
import com.facebook.jni.HybridData;
import p000X.AbstractC10760Rg;
import p000X.AbstractC50863Ofy;
import p000X.C20050pB;

/* loaded from: classes10.dex */
public class IgluFilterNativeGraph {
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("onecamera-iglufilter-graph");
    }

    public static native HybridData initHybrid();

    private native void render();

    public native void attach(IgluConfigHolder igluConfigHolder);

    public native void detach();

    public void render(String str) {
        AbstractC50863Ofy.A1Q(AbstractC10760Rg.A0Z("[IgluFilterNativeGraph#pre-render]", str));
        render();
        AbstractC50863Ofy.A1Q(AbstractC10760Rg.A0Z("[IgluFilterNativeGraph#render]", str));
    }

    public native void setClearFramebuffer(boolean z);

    public native void setInputTexture(IgluIODescriptor igluIODescriptor);

    public native void setOutputTexture(IgluIODescriptor igluIODescriptor);

    public native void updateFilter(FilterWeakPtr filterWeakPtr);

    public native void useCurrentOutputFramebuffer(int i);
}
