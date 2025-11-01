package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.facebook.fxcrop.SimpleCropView;
import java.io.File;

/* renamed from: X.Nmf */
/* loaded from: classes9.dex */
public final class C49355Nmf implements OWH {
    public final /* synthetic */ SimpleCropView A00;

    public C49355Nmf(SimpleCropView simpleCropView) {
        this.A00 = simpleCropView;
    }

    @Override // p000X.OWH
    public void Brw(Context context, Bitmap bitmap, String str) {
        int width;
        if (!"LOAD_SMALL_BITMAP_FOR_EDITING_PREVIEW".equals(str)) {
            if ("LOAD_FULL_SIZE_BITMAP_FOR_SAVING".equals(str)) {
                SimpleCropView simpleCropView = this.A00;
                float f = SimpleCropView.A0C;
                if (simpleCropView.A09 != null) {
                    C0MD c0md = new C0MD();
                    Context context2 = simpleCropView.getContext();
                    File cacheDir = context2.getCacheDir();
                    Uri uri = simpleCropView.A09;
                    c0md.A0E(C0P9.A02.A00(context2), cacheDir, AbstractC10760Rg.A0u("temp__", ".", uri == null ? "jpg" : MimeTypeMap.getFileExtensionFromUrl(uri.toString()), System.currentTimeMillis()));
                    C09370Kj c09370KjA0A = c0md.A0A();
                    int i = simpleCropView.A02;
                    RectF rectF = simpleCropView.A0B;
                    int i2 = simpleCropView.A04;
                    Uri uriFromFile = Uri.fromFile(c09370KjA0A);
                    LHY lhy = new LHY();
                    lhy.A02 = context2;
                    lhy.A03 = bitmap;
                    lhy.A00 = i;
                    lhy.A04 = rectF;
                    lhy.A01 = i2;
                    lhy.A05 = uriFromFile;
                    lhy.execute(new Void[0]);
                    return;
                }
                return;
            }
            return;
        }
        SimpleCropView simpleCropView2 = this.A00;
        float f2 = SimpleCropView.A0C;
        int width2 = bitmap.getWidth();
        int i3 = simpleCropView2.A04;
        if (width2 > i3 && (width = (bitmap.getWidth() * i3) / bitmap.getHeight()) > 0 && i3 > 0) {
            AbstractC11090Sv.A00(bitmap);
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, i3, false);
            bitmap.recycle();
            bitmap = bitmapCreateScaledBitmap;
        }
        int i4 = AbstractC48607NBz.A00;
        simpleCropView2.A02 = i4;
        if (i4 > 0) {
            bitmap = AbstractC47150MdD.A00(bitmap, i4);
        }
        RectF rectF2 = AbstractC48607NBz.A01;
        if (rectF2 != null) {
            simpleCropView2.A0B.set(rectF2);
        } else {
            int height = (simpleCropView2.A04 * bitmap.getHeight()) / bitmap.getWidth();
            if (bitmap.getHeight() >= bitmap.getWidth()) {
                simpleCropView2.A0B.set(0.0f, (height - r7) / 2, simpleCropView2.A04, (height + r7) / 2);
            } else {
                RectF rectF3 = simpleCropView2.A0B;
                int i5 = simpleCropView2.A04;
                rectF3.set((i5 - height) / 2, 0.0f, (i5 + height) / 2, height);
            }
        }
        SimpleCropView.A01(bitmap, simpleCropView2);
    }

    @Override // p000X.OWH
    public void CCN(String str, Throwable th) {
        th.printStackTrace();
    }
}
