package org.webrtc.legacy.opengl;

import java.nio.FloatBuffer;

/* loaded from: classes10.dex */
public class Drawable2d {
    public static final FloatBuffer FULL_RECTANGLE_BUF;
    public static final float[] FULL_RECTANGLE_COORDS;
    public static final FloatBuffer FULL_RECTANGLE_TEX_BUF;
    public static final float[] FULL_RECTANGLE_TEX_COORDS;
    public static final int SIZEOF_FLOAT = 4;

    static {
        float[] fArr = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        FULL_RECTANGLE_COORDS = fArr;
        float[] fArr2 = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        FULL_RECTANGLE_TEX_COORDS = fArr2;
        FULL_RECTANGLE_BUF = GlUtil.createFloatBuffer(fArr);
        FULL_RECTANGLE_TEX_BUF = GlUtil.createFloatBuffer(fArr2);
    }

    public static int getCoordsPerVertex() {
        return 2;
    }

    public static int getTexCoordStride() {
        return 8;
    }

    public static int getVertexCount() {
        return FULL_RECTANGLE_COORDS.length / 2;
    }

    public static int getVertexStride() {
        return 8;
    }

    public FloatBuffer getTexCoordArray() {
        return FULL_RECTANGLE_TEX_BUF;
    }

    public FloatBuffer getVertexArray() {
        return FULL_RECTANGLE_BUF;
    }
}
