package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Map;

/* loaded from: classes9.dex */
public final class NLT {
    public static final NLT A06 = new NLT();
    public Uri A00;
    public Uri A01;
    public boolean A04;
    public final Object A05 = AnonymousClass001.A0S();
    public Map A03 = AnonymousClass001.A0w();
    public Map A02 = AnonymousClass001.A0w();

    public static Bitmap A00(Context context, Uri uri) throws FileNotFoundException {
        InputStream inputStreamOpenInputStream;
        while (true) {
            Bitmap bitmapDecodeStream = null;
            try {
                inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                inputStreamOpenInputStream = null;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = 1;
            try {
                bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                return bitmapDecodeStream;
            } catch (OutOfMemoryError unused) {
                int i = options.inSampleSize;
                if (i >= 64) {
                    return bitmapDecodeStream;
                }
                options.inSampleSize = i * 2;
            }
        }
    }

    public void A01(Context context, Uri uri, OWH owh, String str, boolean z, boolean z2) {
        synchronized (this.A05) {
            Map map = this.A03;
            boolean zContainsKey = map.containsKey(uri);
            map.put(uri, owh);
            if (zContainsKey) {
                return;
            }
            Context applicationContext = context.getApplicationContext();
            LHX lhx = new LHX();
            lhx.A00 = applicationContext;
            lhx.A02 = uri;
            lhx.A04 = z;
            lhx.A05 = z2;
            lhx.A03 = str;
            lhx.A01 = null;
            lhx.execute(new Void[0]);
        }
    }
}
