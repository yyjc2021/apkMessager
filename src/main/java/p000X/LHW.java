package p000X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import com.facebook.fxcropapp.CropActivity;
import com.facebook.resources.p103ui.FbButton;
import java.io.IOException;
import java.net.URLConnection;

/* loaded from: classes9.dex */
public final class LHW extends AsyncTask {
    public Drawable A00;
    public C47717Mn2 A01;
    public String A02;

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        String str = this.A02;
        if (str == null) {
            return AnonymousClass001.A0R("Failed to load icon");
        }
        try {
            URLConnection uRLConnectionA17 = AbstractC44812L6r.A17(str);
            C0F9.A02(uRLConnectionA17, 1716580836);
            this.A00 = new BitmapDrawable(Resources.getSystem(), BitmapFactory.decodeStream(C0F9.A00(uRLConnectionA17, -2039668637)));
            return null;
        } catch (IOException e) {
            return e;
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        Drawable drawable;
        if (obj != null || (drawable = this.A00) == null) {
            return;
        }
        C47717Mn2 c47717Mn2 = this.A01;
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        CropActivity cropActivity = c47717Mn2.A00;
        float f = CropActivity.A02;
        if (cropActivity.A01 == null || bitmap == null) {
            return;
        }
        int i = (int) CropActivity.A02;
        AbstractC11090Sv.A00(bitmap);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i, false);
        C24750yX.A0C(bitmapCreateScaledBitmap);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(cropActivity.getResources(), bitmapCreateScaledBitmap);
        bitmapDrawable.mutate();
        bitmapDrawable.setTint(-1);
        FbButton fbButton = cropActivity.A01;
        if (fbButton != null) {
            fbButton.setCompoundDrawablesWithIntrinsicBounds(bitmapDrawable, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        FbButton fbButton2 = cropActivity.A01;
        if (fbButton2 != null) {
            fbButton2.invalidate();
        }
    }
}
