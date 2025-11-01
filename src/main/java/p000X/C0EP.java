package p000X;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Arrays;

/* renamed from: X.0EP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0EP extends AbstractC16240gi {
    @Override // p000X.AbstractC16240gi
    public boolean A02(Context context, byte[] bArr) throws Throwable {
        File file = this.A00;
        if (file != null) {
            if (!file.exists()) {
                return true;
            }
            InputStream inputStreamOpen = context.getAssets().open(this.A02, 2);
            try {
                byte[] bArrA02 = C0EM.A02(inputStreamOpen, bArr, Integer.MAX_VALUE);
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                file = this.A00;
                if (file != null) {
                    inputStreamOpen = new FileInputStream(file);
                    try {
                        byte[] bArrA022 = C0EM.A02(inputStreamOpen, bArr, bArrA02.length + 1);
                        inputStreamOpen.close();
                        return !Arrays.equals(bArrA02, bArrA022);
                    } catch (Throwable th) {
                        th = th;
                        try {
                            inputStreamOpen.close();
                            throw th;
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                            throw th;
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (inputStreamOpen == null) {
                    throw th;
                }
            }
        }
        C0OO.A00(file);
        throw C0RU.createAndThrow();
    }
}
