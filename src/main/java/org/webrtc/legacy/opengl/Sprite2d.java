package org.webrtc.legacy.opengl;

import android.opengl.Matrix;

/* loaded from: classes10.dex */
public class Sprite2d {
    public float[] mColor;
    public boolean mMatrixReady;
    public float[] mModelViewMatrix;
    public float mScale;
    public int mTextureId;
    public final float[] mScratchMatrix = new float[16];
    public Drawable2d mDrawable = new Drawable2d();

    public Sprite2d() {
        float[] fArr = new float[4];
        this.mColor = fArr;
        fArr[3] = 1.0f;
        this.mTextureId = -1;
        this.mModelViewMatrix = new float[16];
        this.mMatrixReady = false;
    }

    private void recomputeMatrix() {
        float[] fArr = this.mModelViewMatrix;
        Matrix.setIdentityM(fArr, 0);
        Matrix.rotateM(fArr, 0, 90.0f, 0.0f, 0.0f, 1.0f);
        Matrix.scaleM(fArr, 0, 1.0f, 1.0f, 1.0f);
        this.mMatrixReady = true;
    }

    public void draw(Texture2dProgram texture2dProgram, float[] fArr) {
        Matrix.multiplyMM(this.mScratchMatrix, 0, fArr, 0, getModelViewMatrix(), 0);
        texture2dProgram.draw(this.mScratchMatrix, Drawable2d.FULL_RECTANGLE_BUF, 0, Drawable2d.FULL_RECTANGLE_COORDS.length / 2, 2, 8, GlUtil.IDENTITY_MATRIX, Drawable2d.FULL_RECTANGLE_TEX_BUF, this.mTextureId, 8, this.mScale);
    }

    public float[] getModelViewMatrix() {
        if (!this.mMatrixReady) {
            recomputeMatrix();
        }
        return this.mModelViewMatrix;
    }

    public void setScale(float f) {
        this.mScale = f;
    }

    public void setTexture(int i) {
        this.mTextureId = i;
    }
}
