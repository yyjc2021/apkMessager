package p000X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.util.Base64;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import java.util.concurrent.Callable;

/* renamed from: X.AVu, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class CallableC21674AVu implements Callable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ String A01;

    public CallableC21674AVu(String str, int i) {
        this.A01 = str;
        this.A00 = i;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        byte[] bArrDecode = Base64.decode(this.A01, 0);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inMutable = true;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
        C24750yX.A0F(bitmapDecodeByteArray);
        NativeBlurFilter.iterativeBoxBlur(bitmapDecodeByteArray, 2, this.A00);
        return new BitmapDrawable(Resources.getSystem(), bitmapDecodeByteArray);
    }
}
