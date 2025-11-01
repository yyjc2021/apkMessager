package p000X;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.facebook.inspiration.model.InspirationPreviewBounds;
import com.facebook.inspiration.model.movableoverlay.InspirationPollInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationStickerParams;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.google.common.collect.ImmutableList;

/* loaded from: classes10.dex */
public abstract class QSm {
    public static final InspirationPollInfo A00(Rect rect, ImmutableList immutableList) {
        if (rect != null) {
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                InspirationStickerParams inspirationStickerParamsA0P = AbstractC50866Og1.A0P(c4ggA0e);
                if (inspirationStickerParamsA0P != null && inspirationStickerParamsA0P.A0S != null) {
                    PhX phXA01 = inspirationStickerParamsA0P.A01();
                    C24750yX.A0C(phXA01);
                    if (PxU.A00(phXA01)) {
                        InspirationPollInfo inspirationPollInfo = inspirationStickerParamsA0P.A0S;
                        if (inspirationPollInfo == null) {
                            throw AnonymousClass001.A0O();
                        }
                        RectF rectF = new RectF(rect);
                        float f = inspirationStickerParamsA0P.A02;
                        float f2 = inspirationStickerParamsA0P.A05;
                        float f3 = inspirationStickerParamsA0P.A06;
                        float f4 = inspirationStickerParamsA0P.A01;
                        Matrix matrixA0T = AbstractC36435HSq.A0T();
                        matrixA0T.postScale(f3, f4, rectF.left, rectF.top);
                        matrixA0T.postTranslate(rectF.width() * f, rectF.height() * f2);
                        RectF rectFA0a = AbstractC36435HSq.A0a();
                        matrixA0T.mapRect(rectFA0a, rectF);
                        PointF pointF = new PointF(rectFA0a.centerX(), rectFA0a.centerY());
                        float f5 = inspirationPollInfo.A01;
                        float f6 = inspirationPollInfo.A02;
                        float f7 = inspirationPollInfo.A03;
                        float f8 = inspirationPollInfo.A00;
                        Matrix matrixA0T2 = AbstractC36435HSq.A0T();
                        matrixA0T2.postScale(f7, f8, rectFA0a.left, rectFA0a.top);
                        matrixA0T2.postTranslate(rectFA0a.width() * f5, rectFA0a.height() * f6);
                        RectF rectFA0a2 = AbstractC36435HSq.A0a();
                        matrixA0T2.mapRect(rectFA0a2, rectFA0a);
                        float[] fArr = {rectFA0a2.centerX(), rectFA0a2.centerY()};
                        float f9 = inspirationStickerParamsA0P.A03;
                        Matrix matrixA0T3 = AbstractC36435HSq.A0T();
                        matrixA0T3.postRotate(f9, pointF.x, pointF.y);
                        matrixA0T3.mapPoints(fArr);
                        matrixA0T3.postRotate(360.0f - f9, fArr[0], fArr[1]);
                        matrixA0T3.mapRect(rectFA0a2);
                        QZ5 qz5 = new QZ5(inspirationPollInfo);
                        qz5.A01 = (rectFA0a2.left - rect.left) / rect.width();
                        qz5.A02 = (rectFA0a2.top - rect.top) / rect.height();
                        qz5.A03 = rectFA0a2.width() / rect.width();
                        qz5.A00 = rectFA0a2.height() / rect.height();
                        qz5.A04 = f9;
                        return new InspirationPollInfo(qz5);
                    }
                }
            }
        }
        return null;
    }

    public static final InspirationPollInfo A01(InterfaceC55659RmM interfaceC55659RmM, ImmutableList immutableList) {
        Rect rectA00;
        InspirationPreviewBounds inspirationPreviewBoundsAtd;
        C24750yX.A0G(interfaceC55659RmM, 0);
        if (!(interfaceC55659RmM instanceof InterfaceC55657RmK) || (inspirationPreviewBoundsAtd = ((InterfaceC55657RmK) interfaceC55659RmM).Atd()) == null) {
            rectA00 = null;
        } else {
            PersistableRect persistableRectA01 = inspirationPreviewBoundsAtd.A01();
            C24750yX.A0C(persistableRectA01);
            rectA00 = AbstractC53947Qjd.A00(persistableRectA01);
        }
        return A00(rectA00, immutableList);
    }
}
