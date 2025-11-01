package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;

/* loaded from: classes8.dex */
public final class KHO implements InterfaceC55819RqF {
    public static final C4AP A00 = C42366K4u.A00;

    @Override // p000X.InterfaceC55819RqF
    public C2D2 Be6(Context context, Uri uri) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(4, 4, Bitmap.Config.ARGB_8888);
        C24750yX.A0C(bitmapCreateBitmap);
        return C2D2.A00(C2D2.A05, A00, bitmapCreateBitmap);
    }

    @Override // p000X.InterfaceC55819RqF
    public C2D2 Be7(Context context, Uri uri, CallerContext callerContext) {
        C24750yX.A0G(uri, 1);
        return Be6(context, uri);
    }
}
