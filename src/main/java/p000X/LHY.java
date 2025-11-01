package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes9.dex */
public final class LHY extends AsyncTask {
    public int A00;
    public int A01;
    public Context A02;
    public Bitmap A03;
    public RectF A04;
    public Uri A05;

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) throws IOException {
        try {
            this.A03 = AbstractC47150MdD.A00(this.A03, this.A00);
            float width = r0.getWidth() / this.A01;
            RectF rectF = this.A04;
            float f = rectF.left * width;
            float f2 = rectF.top * width;
            float fWidth = rectF.width() * width;
            float fHeight = rectF.height() * width;
            if (f < 0.0f) {
                f = 0.0f;
            }
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            if ((f + fWidth) - 1.0f >= this.A03.getWidth()) {
                fWidth = this.A03.getWidth() - f;
            }
            if ((f2 + fHeight) - 1.0f >= this.A03.getHeight()) {
                fHeight = this.A03.getHeight() - f2;
            }
            Bitmap bitmap = this.A03;
            AbstractC11090Sv.A00(bitmap);
            this.A03 = Bitmap.createBitmap(bitmap, (int) f, (int) f2, (int) fWidth, (int) fHeight);
            OutputStream outputStreamOpenOutputStream = this.A02.getContentResolver().openOutputStream(this.A05);
            if (outputStreamOpenOutputStream != null) {
                this.A03.compress(Bitmap.CompressFormat.JPEG, 100, outputStreamOpenOutputStream);
                outputStreamOpenOutputStream.close();
            }
            this.A03.recycle();
            return null;
        } catch (IOException | IllegalArgumentException e) {
            e.printStackTrace();
            return e;
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        Context context;
        Intent intentA08;
        Throwable th = (Throwable) obj;
        if (th == null) {
            AbstractC48607NBz.A00 = this.A00;
            RectF rectF = this.A04;
            if (rectF == null) {
                AbstractC48607NBz.A01 = null;
            } else {
                RectF rectF2 = AbstractC48607NBz.A01;
                if (rectF2 == null) {
                    rectF2 = new RectF();
                    AbstractC48607NBz.A01 = rectF2;
                }
                rectF2.set(rectF);
            }
            context = this.A02;
            Uri uri = this.A05;
            intentA08 = AnonymousClass001.A08("crop_action_crop_completed");
            intentA08.putExtra("extra_uri", uri);
        } else {
            context = this.A02;
            intentA08 = AnonymousClass001.A08("crop_action_crop_completed");
            intentA08.putExtra("extra_error", th);
        }
        C09a.A00().A0C().A0I(context, intentA08);
    }
}
