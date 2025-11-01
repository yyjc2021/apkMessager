package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.DisplayMetrics;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.ocean.qrcodedetector.QRCodeDetector;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.widget.tiles.BlurThreadTileView;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public final class Kb3 implements Callable {

    /* renamed from: $t */
    public final int f2467$t;
    public final Object A00;
    public final Object A01;

    public Kb3(Object obj, Object obj2, int i) {
        this.f2467$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static ListenableFuture A00(AnonymousClass469 anonymousClass469, Object obj, Object obj2, int i) {
        return anonymousClass469.submit(new Kb3(obj, obj2, i));
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws FileNotFoundException {
        String[] strArrDetectQRCodes;
        Object objA04;
        AbstractC36549HYc abstractC36549HYc;
        Object obj;
        switch (this.f2467$t) {
            case 0:
                Bitmap bitmap = (Bitmap) this.A01;
                if (bitmap != null) {
                    return ((C41747Jms) this.A00).A02(bitmap, -11184811, true);
                }
                throw AnonymousClass001.A0T("Null bitmap when generating gradient.");
            case 1:
                return ((JYD) this.A01).A05.AT6(((MediaResource) this.A00).A0G);
            case 2:
                C41631Jkm c41631Jkm = (C41631Jkm) this.A01;
                C5VN c5vn = (C5VN) C273418w.A0D(c41631Jkm.A05);
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                MediaResource mediaResource = c41631Jkm.A02;
                if (mediaResource != null) {
                    return c5vn.A09(fbUserSession, mediaResource);
                }
                throw AnonymousClass001.A0O();
            case 3:
                abstractC36549HYc = (AbstractC36549HYc) ((C41865Jql) this.A01).A06.get();
                obj = (BaseItem) this.A00;
                return Boolean.valueOf(abstractC36549HYc.A06((EffectItem) obj));
            case 4:
                objA04 = ((C41865Jql) this.A01).A06.get();
                abstractC36549HYc = (AbstractC36549HYc) objA04;
                obj = this.A00;
                return Boolean.valueOf(abstractC36549HYc.A06((EffectItem) obj));
            case 5:
                return ((AbstractC36549HYc) ((C0M4) this.A00).get()).A00.A02((EffectItem) this.A01);
            case 6:
                return Boolean.valueOf(((AbstractC36549HYc) ((C0M4) this.A00).get()).A06((EffectItem) this.A01));
            case 7:
                C42579KCz c42579KCz = (C42579KCz) this.A01;
                objA04 = AbstractC29061Hl.A04(c42579KCz.A00, c42579KCz.A02, 114903);
                abstractC36549HYc = (AbstractC36549HYc) objA04;
                obj = this.A00;
                return Boolean.valueOf(abstractC36549HYc.A06((EffectItem) obj));
            case 8:
                KD5 kd5 = (KD5) this.A01;
                return ((AbstractC36549HYc) AbstractC29061Hl.A04(kd5.A02, kd5.A03, 114903)).A00.A02((EffectItem) this.A00);
            case 9:
                EI3 ei3 = (EI3) this.A00;
                CallerContext callerContext = EI3.A0B;
                return ei3.A03.A00((Bitmap) this.A01, null);
            case 10:
                try {
                    InputStream inputStreamOpenInputStream = ((Context) this.A00).getContentResolver().openInputStream((Uri) this.A01);
                    if (inputStreamOpenInputStream == null) {
                        throw AnonymousClass001.A0O();
                    }
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
                    if (bitmapDecodeStream == null || (strArrDetectQRCodes = QRCodeDetector.detectQRCodes(bitmapDecodeStream)) == null || strArrDetectQRCodes.length == 0) {
                        return null;
                    }
                    return strArrDetectQRCodes[0];
                } catch (FileNotFoundException e) {
                    C18960nH.A0H(AbstractC44809L6o.A00(215), "Could not find the file: ", e);
                    return null;
                }
            case 11:
                BlurThreadTileView blurThreadTileView = (BlurThreadTileView) this.A00;
                C36492HVl c36492HVl = blurThreadTileView.A06;
                Preconditions.checkNotNull(c36492HVl);
                Drawable drawable = c36492HVl.A06;
                DisplayMetrics displayMetricsA0D = AbstractC22356AkH.A0D();
                int iMax = Math.max(displayMetricsA0D.heightPixels, displayMetricsA0D.widthPixels) / blurThreadTileView.A01;
                C4KU c4ku = blurThreadTileView.A05;
                Preconditions.checkNotNull(c4ku);
                C2D2 c2d2A03 = c4ku.A03(iMax, iMax);
                try {
                    Canvas canvasA0D = AbstractC22360AkL.A0D(c2d2A03);
                    drawable.setBounds(0, 0, canvasA0D.getWidth(), canvasA0D.getHeight());
                    drawable.draw(canvasA0D);
                    C2D2 c2d2A08 = c2d2A03.A08();
                    c2d2A03.close();
                    if (c2d2A08 == null) {
                        return null;
                    }
                    try {
                        NativeBlurFilter.iterativeBoxBlur(AbstractC22353AkE.A0D(c2d2A08), 2, blurThreadTileView.A00);
                        return c2d2A08.A08();
                    } finally {
                        c2d2A08.close();
                    }
                } catch (Throwable th) {
                    C2D2.A04(c2d2A03);
                    throw th;
                }
            default:
                return ((L9O) C273418w.A0D(((C41996JtR) this.A01).A00)).A02((Uri) this.A00, C0RG.A00);
        }
    }
}
