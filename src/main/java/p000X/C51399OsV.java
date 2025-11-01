package p000X;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.util.Log;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;

/* renamed from: X.OsV, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51399OsV extends AbstractC51400OsW {
    public final Constructor A00;
    public final Method A01;
    public final Method A02;
    public final Method A03;
    public final Method A04;
    public final Class A05;
    public final Method A06;

    public C51399OsV(int i) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Class<?> cls;
        Constructor<?> constructor;
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method declaredMethod;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method = cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
            method2 = cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
            method3 = cls.getMethod("freeze", null);
            method4 = cls.getMethod("abortCreation", null);
            declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), String.class, cls2, cls2);
            declaredMethod.setAccessible(true);
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", AbstractC10760Rg.A0Z("Unable to collect necessary methods for class ", AnonymousClass001.A0Y(e)), e);
            cls = null;
            constructor = null;
            method = null;
            method2 = null;
            method3 = null;
            method4 = null;
            declaredMethod = null;
        }
        this.A05 = cls;
        this.A00 = constructor;
        this.A02 = method;
        this.A03 = method2;
        this.A04 = method3;
        this.A01 = method4;
        this.A06 = declaredMethod;
    }

    @Override // p000X.AbstractC51400OsW, p000X.AbstractC51275Op9
    public Typeface A01(Context context, Resources resources, C54179Qxl c54179Qxl, int i) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        boolean zA1U;
        Method method = this.A02;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (!AnonymousClass001.A1S(method)) {
            return super.A01(context, resources, c54179Qxl, i);
        }
        Object objNewInstance = null;
        try {
            objNewInstance = this.A00.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
        }
        if (objNewInstance != null) {
            PrD[] prDArr = c54179Qxl.A00;
            int length = prDArr.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    PrD prD = prDArr[i2];
                    String str = prD.A03;
                    int i3 = prD.A01;
                    int i4 = prD.A02;
                    boolean z = prD.A05;
                    boolean zA1U2 = false;
                    try {
                        zA1U2 = AnonymousClass001.A1U(this.A02.invoke(objNewInstance, context.getAssets(), str, 0, false, Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(z ? 1 : 0), FontVariationAxis.fromFontVariationSettings(prD.A04)));
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                    if (zA1U2) {
                        i2++;
                    } else {
                        try {
                            this.A01.invoke(objNewInstance, null);
                            break;
                        } catch (IllegalAccessException | InvocationTargetException unused3) {
                        }
                    }
                } else {
                    try {
                        zA1U = AnonymousClass001.A1U(this.A04.invoke(objNewInstance, null));
                    } catch (IllegalAccessException | InvocationTargetException unused4) {
                        zA1U = false;
                    }
                    if (zA1U) {
                        return A05(objNewInstance);
                    }
                }
            }
        }
        return null;
    }

    @Override // p000X.AbstractC51275Op9
    public Typeface A02(Context context, Resources resources, String str, int i, int i2) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        boolean zA1U;
        Method method = this.A02;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (!AnonymousClass001.A1S(method)) {
            return super.A02(context, resources, str, i, i2);
        }
        Object objNewInstance = null;
        try {
            objNewInstance = this.A00.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
        }
        if (objNewInstance != null) {
            boolean zA1U2 = false;
            try {
                zA1U2 = AnonymousClass001.A1U(this.A02.invoke(objNewInstance, context.getAssets(), str, 0, false, 0, -1, -1, null));
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
            if (!zA1U2) {
                try {
                    this.A01.invoke(objNewInstance, null);
                } catch (IllegalAccessException | InvocationTargetException unused3) {
                }
                return null;
            }
            try {
                zA1U = AnonymousClass001.A1U(this.A04.invoke(objNewInstance, null));
            } catch (IllegalAccessException | InvocationTargetException unused4) {
                zA1U = false;
            }
            if (zA1U) {
                return A05(objNewInstance);
            }
        }
        return null;
    }

    public Typeface A05(Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.A05, 1);
            Array.set(objNewInstance, 0, obj);
            Method method = this.A06;
            Integer numA0r = AbstractC22354AkF.A0r();
            return (Typeface) method.invoke(null, objNewInstance, "sans-serif", numA0r, numA0r);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public C51399OsV() {
        this(0);
    }
}
