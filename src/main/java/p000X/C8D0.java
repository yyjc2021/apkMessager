package p000X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.os.Handler;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import java.util.concurrent.ExecutorService;

/* renamed from: X.8D0, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8D0 implements InterfaceC22225Ai3, CallerContextable {
    public static final CallerContext A03 = CallerContext.A06(C8D0.class);
    public static final String __redex_internal_original_name = "BitmapUtilImpl";
    public final Handler A00;
    public final C2DT A01;
    public final ExecutorService A02;

    public C8D0(Handler handler, C2DT c2dt, ExecutorService executorService) {
        this.A00 = handler;
        this.A02 = executorService;
        this.A01 = c2dt;
    }

    @Override // p000X.InterfaceC22225Ai3
    public Bitmap AIc(Bitmap bitmap) {
        try {
            return bitmap.copy(bitmap.getConfig(), false);
        } catch (Throwable th) {
            C18960nH.A0H(C174558Cz.__redex_internal_original_name, "copyBitmap", th);
            return null;
        }
    }

    @Override // p000X.InterfaceC22225Ai3
    public Bitmap AJa(int i, int i2) {
        try {
            return Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        } catch (Throwable th) {
            C18960nH.A0H(C174558Cz.__redex_internal_original_name, "createBitmap", th);
            return null;
        }
    }

    @Override // p000X.InterfaceC22225Ai3
    public Bitmap AJb(Bitmap bitmap, Matrix matrix, int i, int i2, int i3, int i4) {
        try {
            AbstractC11090Sv.A00(bitmap);
            return Bitmap.createBitmap(bitmap, i, i2, i3, i4, matrix, false);
        } catch (Throwable th) {
            C18960nH.A0H(C174558Cz.__redex_internal_original_name, "createBitmap", th);
            return null;
        }
    }

    @Override // p000X.InterfaceC22225Ai3
    public Bitmap AMg(byte[] bArr, int i) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = i;
            options.inJustDecodeBounds = false;
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } catch (Throwable th) {
            C18960nH.A0H(C174558Cz.__redex_internal_original_name, "decodeBitmapMinBounds", th);
            return null;
        }
    }

    @Override // p000X.InterfaceC22225Ai3
    public boolean APG(C174378Ce c174378Ce) {
        return true;
    }

    @Override // p000X.InterfaceC22225Ai3
    public C174378Ce ASz(byte[] bArr) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        return new C174378Ce(options.outWidth, options.outHeight);
    }

    @Override // p000X.InterfaceC22225Ai3
    public void Clh(Bitmap bitmap) {
        if (bitmap.isRecycled()) {
            return;
        }
        bitmap.recycle();
    }
}
