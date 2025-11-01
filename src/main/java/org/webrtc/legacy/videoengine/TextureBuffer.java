package org.webrtc.legacy.videoengine;

import org.webrtc.legacy.SurfaceTextureHelper;

/* loaded from: classes5.dex */
public class TextureBuffer extends VideoFrameBuffer {
    public SurfaceTextureHelper surfaceTextureHelper;
    public int textureId;
    public float[] transformMatrix;

    public TextureBuffer(int i, int i2, SurfaceTextureHelper surfaceTextureHelper, float[] fArr, int i3, boolean z) {
        super(i, i2, z);
        this.surfaceTextureHelper = surfaceTextureHelper;
        this.transformMatrix = fArr;
        this.textureId = i3;
    }

    @Override // org.webrtc.legacy.videoengine.VideoFrameBuffer
    public Object getBuffer() {
        return null;
    }
}
