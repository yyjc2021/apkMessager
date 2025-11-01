package p000X;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.1aA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C32521aA implements C4LU {
    public final String A00;

    public C32521aA(String str) {
        this.A00 = str;
    }

    @Override // p000X.C4LU
    public Object get() throws ClassNotFoundException {
        String str = this.A00;
        try {
            Class<?> cls = Class.forName(str);
            if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                return cls.getDeclaredConstructor(null).newInstance(null);
            }
            throw new C79243mF(String.format("Class %s is not an instance of %s", str, "com.google.firebase.components.ComponentRegistrar"));
        } catch (ClassNotFoundException unused) {
            Log.w("ComponentDiscovery", String.format("Class %s is not an found.", str));
            return null;
        } catch (IllegalAccessException e) {
            throw new C79243mF(String.format("Could not instantiate %s.", str), e);
        } catch (InstantiationException e2) {
            throw new C79243mF(String.format("Could not instantiate %s.", str), e2);
        } catch (NoSuchMethodException e3) {
            throw new C79243mF(String.format("Could not instantiate %s", str), e3);
        } catch (InvocationTargetException e4) {
            throw new C79243mF(String.format("Could not instantiate %s", str), e4);
        }
    }
}
