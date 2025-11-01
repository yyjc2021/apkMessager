package p000X;

import android.util.SparseArray;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.1GS */
/* loaded from: classes2.dex */
public final class C1GS {
    public static final C1GU A04 = new Object() { // from class: X.1GU
        public final SparseArray A00 = new SparseArray();
    };
    public int[] A00;
    public int[] A01;
    public final CountDownLatch A03 = new CountDownLatch(1);
    public final C273418w A02 = C273518x.A00(16436);

    public C1GS() throws NoSuchFieldException, ClassNotFoundException, SecurityException {
        int[] iArr;
        int[] iArr2;
        try {
            Class<?> cls = Class.forName("com.facebook.R");
            if (cls == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
            try {
                Field declaredField = cls.getDeclaredField("custom_drawables");
                declaredField.setAccessible(true);
                iArr = (int[]) declaredField.get(null);
                Arrays.sort(iArr);
            } catch (Exception unused) {
                iArr = null;
            }
            this.A00 = iArr;
            try {
                Field declaredField2 = cls.getDeclaredField("grayscale_images");
                declaredField2.setAccessible(true);
                iArr2 = (int[]) declaredField2.get(null);
                Arrays.sort(iArr2);
            } catch (Exception unused2) {
                iArr2 = null;
            }
            this.A01 = iArr2;
        } catch (Exception unused3) {
            this.A00 = null;
            this.A01 = null;
        }
    }
}
