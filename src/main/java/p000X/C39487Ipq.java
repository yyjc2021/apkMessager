package p000X;

import android.graphics.Bitmap;
import android.util.LruCache;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ipq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39487Ipq extends ComponentCallbacks2C42073Jv0 {
    public C39487Ipq() {
        this.A00 = new LruCache(5);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Bitmap A00(String str) {
        C24750yX.A0G(str, 0);
        Bitmap bitmap = (Bitmap) this.A00.get(str);
        if (bitmap != null) {
            if (!bitmap.isRecycled()) {
                return bitmap;
            }
            this.A00.remove(str);
        }
        return null;
    }
}
