package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.Log;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.OsW, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51400OsW extends AbstractC51275Op9 {
    public static Class A00;
    public static Constructor A01;
    public static Method A02;
    public static Method A03;
    public static boolean A04;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Class] */
    public static void A00() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        ?? method;
        ?? cls;
        ?? r3;
        if (A04) {
            return;
        }
        A04 = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Method method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            constructor = constructor2;
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance((Class<?>) cls, 1).getClass());
            r3 = method2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi21Impl", AnonymousClass001.A0Y(e), e);
            method = constructor;
            cls = constructor;
            r3 = constructor;
        }
        A01 = constructor;
        A00 = cls;
        A02 = r3;
        A03 = method;
    }

    @Override // p000X.AbstractC51275Op9
    public Typeface A01(Context context, Resources resources, C54179Qxl c54179Qxl, int i) throws IllegalAccessException, NoSuchMethodException, InstantiationException, ClassNotFoundException, SecurityException, ArrayIndexOutOfBoundsException, IllegalArgumentException, InvocationTargetException, NegativeArraySizeException {
        A00();
        try {
            Object objNewInstance = A01.newInstance(null);
            for (PrD prD : c54179Qxl.A00) {
                File fileA00 = AbstractC53789QbI.A00(context);
                if (fileA00 == null) {
                    return null;
                }
                try {
                    if (AbstractC53789QbI.A02(resources, fileA00, prD.A00)) {
                        String path = fileA00.getPath();
                        int i2 = prD.A02;
                        boolean z = prD.A05;
                        A00();
                        try {
                            if (AnonymousClass001.A1U(A02.invoke(objNewInstance, path, Integer.valueOf(i2), Boolean.valueOf(z)))) {
                                fileA00.delete();
                            }
                        } catch (IllegalAccessException | InvocationTargetException e) {
                            throw AnonymousClass001.A0U(e);
                        }
                    }
                    return null;
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    fileA00.delete();
                }
            }
            A00();
            try {
                Object objNewInstance2 = Array.newInstance((Class<?>) A00, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) A03.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e2) {
                throw AnonymousClass001.A0U(e2);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e3) {
            throw AnonymousClass001.A0U(e3);
        }
    }
}
