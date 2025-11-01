package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IEK extends AbstractC36457HTv {
    public int A00;

    public static IEK A00(MediaResource mediaResource) {
        C5VV c5vv;
        int iA00 = C0RE.A00(mediaResource.A0H);
        if (mediaResource.A00 > mediaResource.A04 && ((c5vv = mediaResource.A0O) == C5VV.A03 || (c5vv == C5VV.A04 && iA00 == 0))) {
            iA00 = 90;
        }
        if (mediaResource.A17 && iA00 > 0) {
            iA00 = 360 - iA00;
        }
        if (iA00 == 0) {
            return null;
        }
        IEK iek = new IEK();
        iek.A00 = iA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iek;
    }

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public C2D2 Cix(Bitmap bitmap, C4KU c4ku) {
        int height;
        int width;
        int i = this.A00;
        if (i == 90 || i == 270) {
            height = bitmap.getHeight();
            width = bitmap.getWidth();
        } else {
            height = bitmap.getWidth();
            width = bitmap.getHeight();
        }
        C2D2 c2d2A03 = c4ku.A03(height, width);
        Canvas canvasA0D = AbstractC22360AkL.A0D(c2d2A03);
        float fA01 = AbstractC36435HSq.A01(Math.min(canvasA0D.getWidth(), canvasA0D.getHeight()));
        canvasA0D.rotate(i, fA01, fA01);
        canvasA0D.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return c2d2A03;
    }
}
