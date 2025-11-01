package p000X;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;

/* renamed from: X.RRy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54899RRy implements Runnable {
    public static final String __redex_internal_original_name = "ARFrameLiteRenderer$updateBitmap$1$1";
    public final /* synthetic */ Bitmap A00;
    public final /* synthetic */ R3B A01;

    public RunnableC54899RRy(Bitmap bitmap, R3B r3b) {
        this.A01 = r3b;
        this.A00 = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        R3B r3b = this.A01;
        Bitmap bitmap = this.A00;
        QPw qPw = r3b.A06;
        if (qPw != null) {
            GLES20.glBindTexture(3553, qPw.A00);
            GLUtils.texImage2D(3553, 0, bitmap, 0);
            GLES20.glFlush();
        }
    }
}
