package p000X;

import android.hardware.Camera;

/* loaded from: classes9.dex */
public final class NRH implements Camera.PreviewCallback {
    public final /* synthetic */ Camera.PictureCallback A00;
    public final /* synthetic */ C48672NGb A01;

    public NRH(Camera.PictureCallback pictureCallback, C48672NGb c48672NGb) {
        this.A01 = c48672NGb;
        this.A00 = pictureCallback;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        this.A00.onPictureTaken(bArr, camera);
    }
}
