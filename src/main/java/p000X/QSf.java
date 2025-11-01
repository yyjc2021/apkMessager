package p000X;

import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel;

/* loaded from: classes10.dex */
public abstract /* synthetic */ class QSf {
    public static void A00(FilterModel filterModel, float[] fArr) {
        float[] contentTransform = filterModel.getContentTransform();
        if (fArr == null) {
            float[] fArr2 = QV6.A01;
            boolean zA1W = AbstractC93744aC.A1W(contentTransform);
            System.arraycopy(fArr2, zA1W ? 1 : 0, contentTransform, zA1W ? 1 : 0, 16);
        } else {
            int length = fArr.length;
            boolean zA1W2 = AbstractC93744aC.A1W(contentTransform);
            System.arraycopy(fArr, zA1W2 ? 1 : 0, contentTransform, zA1W2 ? 1 : 0, length);
        }
    }

    public static void A01(FilterModel filterModel, float[] fArr) {
        float[] textureTransform = filterModel.getTextureTransform();
        if (fArr == null) {
            float[] fArr2 = QV6.A01;
            boolean zA1W = AbstractC93744aC.A1W(textureTransform);
            System.arraycopy(fArr2, zA1W ? 1 : 0, textureTransform, zA1W ? 1 : 0, 16);
        } else {
            int length = fArr.length;
            boolean zA1W2 = AbstractC93744aC.A1W(textureTransform);
            System.arraycopy(fArr, zA1W2 ? 1 : 0, textureTransform, zA1W2 ? 1 : 0, length);
        }
    }
}
