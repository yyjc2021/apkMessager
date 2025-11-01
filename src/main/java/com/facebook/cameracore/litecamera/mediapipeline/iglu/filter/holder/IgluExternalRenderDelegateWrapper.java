package com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder;

import com.facebook.onecamera.components.mediapipeline.p083gl.context.igl.IglTexture;
import p000X.C18O;
import p000X.C20050pB;

/* loaded from: classes10.dex */
public final class IgluExternalRenderDelegateWrapper {
    public int minInputSize = -1;
    public int sizeDivisor = -1;

    public IgluExternalRenderDelegateWrapper() {
        C20050pB.loadLibrary("mediapipeline-iglufilter-holder");
    }

    public final boolean doRender(IglTexture iglTexture, IglTexture iglTexture2) {
        C18O.A1K(iglTexture, 0, iglTexture2);
        return false;
    }

    public final int minInputSize() {
        return -1;
    }

    public final int numDelayedFrames() {
        return 0;
    }

    public final int sizeDivisor() {
        return -1;
    }
}
