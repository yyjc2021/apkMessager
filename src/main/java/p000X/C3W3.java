package p000X;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* renamed from: X.3W3, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3W3 implements Runnable {
    public static Field A04 = null;
    public static final String __redex_internal_original_name = "ComponentEraser";
    public C95644dr A00;
    public WeakReference A01;
    public boolean A02;
    public boolean A03;

    /* JADX WARN: Removed duplicated region for block: B:31:0x008c A[Catch: all -> 0x0089, TRY_ENTER, TryCatch #0 {all -> 0x0089, blocks: (B:15:0x0037, B:17:0x0041, B:31:0x008c, B:33:0x0094, B:34:0x009e, B:21:0x004e, B:23:0x0053, B:24:0x0060, B:26:0x0072, B:27:0x007b, B:28:0x0083), top: B:40:0x0037 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        Object obj = this.A01.get();
        if (obj != null) {
            for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                do {
                    for (Field field : superclass.getDeclaredFields()) {
                        if (!field.isSynthetic() && !field.getType().isPrimitive() && !Context.class.isAssignableFrom(field.getType())) {
                            boolean z = this.A03;
                            try {
                                if (!Modifier.isStatic(field.getModifiers())) {
                                    boolean zIsFinal = Modifier.isFinal(field.getModifiers());
                                    if (z) {
                                        if (zIsFinal) {
                                            if (A04 == null) {
                                                Field declaredField = Field.class.getDeclaredField("accessFlags");
                                                A04 = declaredField;
                                                declaredField.setAccessible(true);
                                            }
                                            int modifiers = field.getModifiers();
                                            A04.setInt(field, modifiers & (-17));
                                            if (field.isAccessible()) {
                                                field.set(obj, null);
                                            } else {
                                                field.setAccessible(true);
                                                field.set(obj, null);
                                                field.setAccessible(false);
                                            }
                                            A04.setInt(field, modifiers | 16);
                                        }
                                    } else if (!zIsFinal) {
                                        if (field.isAccessible()) {
                                            field.set(obj, null);
                                        } else {
                                            field.setAccessible(true);
                                            field.set(obj, null);
                                            field.setAccessible(false);
                                        }
                                    }
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }
                } while (!this.A02);
            }
        }
    }
}
