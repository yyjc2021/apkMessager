package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.maps.FbStaticMapView;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.Hvp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37737Hvp extends OGP {
    public static final String __redex_internal_original_name = "StaticMapView$1$1";
    public final /* synthetic */ Drawable A00;
    public final /* synthetic */ C37738Hvq A01;
    public final /* synthetic */ OGP A02;

    public C37737Hvp(Drawable drawable, C37738Hvq c37738Hvq, OGP ogp) {
        this.A01 = c37738Hvq;
        this.A00 = drawable;
        this.A02 = ogp;
    }

    @Override // p000X.OGP, java.lang.Runnable
    public void run() {
        JSZ jsz;
        C37738Hvq c37738Hvq = this.A01;
        AbstractC37308Hn4 abstractC37308Hn4 = c37738Hvq.A02;
        Drawable drawable = this.A00;
        ImageView imageView = (ImageView) c37738Hvq.A01;
        FbStaticMapView fbStaticMapView = (FbStaticMapView) abstractC37308Hn4;
        if (fbStaticMapView.A02 > 0 || fbStaticMapView.A03 > 0 || fbStaticMapView.A01 > 0 || fbStaticMapView.A00 > 0) {
            fbStaticMapView.A05.setVisibility(0);
            if (!(drawable instanceof BitmapDrawable)) {
                throw AnonymousClass001.A0L("Expected BitmapDrawable instance as argument");
            }
            C37093HiQ c37093HiQ = new C37093HiQ(fbStaticMapView.getResources(), ((BitmapDrawable) drawable).getBitmap());
            c37093HiQ.A01(fbStaticMapView.A02);
            imageView.setImageDrawable(c37093HiQ);
        } else {
            imageView.setImageDrawable(drawable);
        }
        if (abstractC37308Hn4.A03 > 0 && (jsz = abstractC37308Hn4.A0F) != null) {
            new C43283KcD(this);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1090, 280, Bitmap.Config.ARGB_8888);
            C24750yX.A0C(bitmapCreateBitmap);
            jsz.A01.draw(AbstractC36435HSq.A0S(bitmapCreateBitmap));
            C34173GAr c34173GAr = jsz.A02;
            C22554AnZ c22554AnZ = new C22554AnZ(jsz.A03, 12);
            C2D2 c2d2A03 = ((C4KU) AbstractC36436HSr.A0p()).A03(545, 280);
            Canvas canvasA0D = AbstractC22360AkL.A0D(c2d2A03);
            Matrix matrixA0T = AbstractC36435HSq.A0T();
            InterfaceC84623wX.A01.BKr(matrixA0T, new Rect(0, 0, 545, 280), 0.0f, 0.0f, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
            Paint paintA0U = AbstractC36435HSq.A0U();
            paintA0U.setFilterBitmap(true);
            canvasA0D.drawBitmap(bitmapCreateBitmap, matrixA0T, paintA0U);
            ((BitmapUtil) C273418w.A0D(c34173GAr.A01)).A09(CallerContext.A0B("EncryptedLocationXmaSenderUtil"), C2F8.A00(C01892.lls_drop_pin).A04(), new KBP(canvasA0D, paintA0U, c2d2A03, c34173GAr, c22554AnZ));
            abstractC37308Hn4.A03 = 0L;
        }
        if (abstractC37308Hn4.A0E == this.A02) {
            abstractC37308Hn4.A0E = null;
        }
    }
}
