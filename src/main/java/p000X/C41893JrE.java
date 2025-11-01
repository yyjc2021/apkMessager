package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.JrE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41893JrE {
    public ConcurrentLinkedQueue A00;
    public final Map A01 = AnonymousClass001.A0w();

    public static final Bitmap A00(Context context, C41893JrE c41893JrE, int i, boolean z) {
        Bitmap bitmap;
        IFJ ifj = new IFJ(i, z, 1);
        Map map = c41893JrE.A01;
        if (map.get(ifj) == null || ((bitmap = (Bitmap) map.get(ifj)) != null && bitmap.isRecycled())) {
            Resources resourcesA0F = C18N.A0F(context);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeResource(resourcesA0F, C01892.indeterminate_thumbnail_spinner, options);
            int i2 = options.outHeight;
            int i3 = options.outWidth;
            int i4 = 1;
            if (i2 > i || i3 > i) {
                int i5 = i2 / 2;
                int i6 = i3 / 2;
                while (i5 / i4 >= i && i6 / i4 >= i) {
                    i4 *= 2;
                }
            }
            options.inSampleSize = i4;
            options.inJustDecodeBounds = false;
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resourcesA0F, C01892.indeterminate_thumbnail_spinner, options);
            if (z && (bitmapDecodeResource.getWidth() > i || bitmapDecodeResource.getHeight() > i)) {
                AbstractC11090Sv.A00(bitmapDecodeResource);
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeResource, i, i, true);
                C24750yX.A0C(bitmapCreateScaledBitmap);
                bitmapDecodeResource.recycle();
                bitmapDecodeResource = bitmapCreateScaledBitmap;
            }
            map.put(ifj, bitmapDecodeResource);
        }
        return (Bitmap) map.get(ifj);
    }

    public static final Hz7 A01(BitmapDrawable bitmapDrawable, C41893JrE c41893JrE) {
        Hz7 hz7 = new Hz7(bitmapDrawable, 1800);
        ConcurrentLinkedQueue concurrentLinkedQueue = c41893JrE.A00;
        if (concurrentLinkedQueue == null) {
            c41893JrE.A00 = new ConcurrentLinkedQueue();
        } else {
            Iterator it = concurrentLinkedQueue.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                if (AbstractC36438HSt.A0t(it) == null) {
                    it.remove();
                }
            }
        }
        ConcurrentLinkedQueue concurrentLinkedQueue2 = c41893JrE.A00;
        if (concurrentLinkedQueue2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        concurrentLinkedQueue2.add(AbstractC93734aB.A1C(hz7));
        return hz7;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Hz7 A02(Context context, Integer num) throws Resources.NotFoundException {
        int dimensionPixelSize;
        boolean z;
        C24750yX.A0G(context, 0);
        if (num == null || (dimensionPixelSize = num.intValue()) == 0 || dimensionPixelSize > context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190028)) {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190028);
        }
        Resources resources = context.getResources();
        if (num != null) {
            z = num.intValue() > 0;
        }
        return A01(new BitmapDrawable(resources, A00(context, this, dimensionPixelSize, z)), this);
    }

    public final void A03() {
        Map map = this.A01;
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Bitmap bitmap = (Bitmap) C18P.A0g(itA12);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
        map.clear();
        ConcurrentLinkedQueue concurrentLinkedQueue = this.A00;
        if (concurrentLinkedQueue != null) {
            Iterator it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                C111655Li c111655Li = (C111655Li) AbstractC36438HSt.A0t(it);
                if (c111655Li != null) {
                    c111655Li.A03(null);
                }
            }
            concurrentLinkedQueue.clear();
        }
    }
}
