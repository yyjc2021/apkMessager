package p000X;

import android.os.Build;
import com.facebook.soloader.asec.AsecWorkaroundHolder;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.InMemoryDexClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.function.Function;

/* renamed from: X.0mI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18470mI {
    public static Function A00(String str) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        InMemoryDexClassLoader inMemoryDexClassLoader;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            ByteBuffer[] byteBufferArr = {ByteBuffer.wrap(AsecWorkaroundHolder.get0())};
            final ClassLoader classLoader = C18470mI.class.getClassLoader();
            if (i >= 33) {
                classLoader = new ClassLoader(classLoader) { // from class: X.0mN
                };
                inMemoryDexClassLoader = new InMemoryDexClassLoader(byteBufferArr, str, classLoader);
            } else {
                if (i == 31) {
                    try {
                        String.class.getMethod("repeat", Integer.TYPE);
                        classLoader = new ClassLoader(classLoader) { // from class: X.0mN
                        };
                    } catch (NoSuchMethodException unused) {
                        C18960nH.A0F("AsecWorkaroud", "Could not find String.repeat(int)");
                    }
                }
                inMemoryDexClassLoader = new InMemoryDexClassLoader(byteBufferArr, str, classLoader);
            }
        } else {
            inMemoryDexClassLoader = new InMemoryDexClassLoader(ByteBuffer.wrap(AsecWorkaroundHolder.get0()), C18470mI.class.getClassLoader());
            try {
                Field declaredField = BaseDexClassLoader.class.getDeclaredField("pathList");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(inMemoryDexClassLoader);
                if (obj == null) {
                    throw AnonymousClass001.A0P("pathList is null");
                }
                AnonymousClass001.A0r(obj.getClass(), "nativeLibraryDirectories").set(obj, Collections.singletonList(AnonymousClass001.A0G(str)));
            } catch (IllegalAccessException | IllegalStateException | NoSuchFieldException e) {
                C18960nH.A0H("AsecWorkaroud", "Could not setup ld library path", e);
                C18960nH.A0F("AsecWorkaroud", "Could not initialise class loader");
                inMemoryDexClassLoader = null;
            }
        }
        if (inMemoryDexClassLoader == null) {
            return null;
        }
        try {
            return (Function) inMemoryDexClassLoader.loadClass("com.facebook.soloader.asec.AsecWorkaroundImpl").getConstructor(null).newInstance(null);
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw AnonymousClass001.A0U(e2);
        }
    }
}
