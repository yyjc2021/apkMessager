package com.facebook.common.hiddenapis2;

import android.os.Build;
import com.facebook.common.hiddenapis2.ApiExemption;
import com.facebook.common.hiddenapis2.Structs;
import dalvik.system.VMRuntime;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import p000X.C03E;
import p000X.C18960nH;
import p000X.C20050pB;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public class ApiExemption {
    public static final String[] EXEMPTIONS = {"L"};
    public static volatile boolean sCalled;
    public static volatile boolean sResult;

    public static native int nativeSetHiddenApiExemptions(int i, String[] strArr);

    public static native int nativeSetHiddenApiExemptions2(String[] strArr);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.035] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v8 */
    public static synchronized boolean removeRestriction_DO_NOT_USE() {
        ?? A00;
        boolean z;
        Method method;
        if (sCalled) {
            z = sResult;
        } else {
            int i = Build.VERSION.SDK_INT;
            if (i <= 29) {
                String[] strArr = EXEMPTIONS;
                try {
                    method = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class).invoke(VMRuntime.class, "setHiddenApiExemptions", new Class[]{String[].class});
                } catch (Throwable th) {
                    C18960nH.A0H("ApiExemption", "Enable api exemption failed:", th);
                }
                if (method != null) {
                    method.invoke(VMRuntime.getRuntime(), strArr);
                    A00 = 1;
                } else {
                    A00 = 0;
                }
            } else {
                A00 = 0;
                A00 = 0;
                if (i <= 36) {
                    String[] strArr2 = EXEMPTIONS;
                    try {
                        C20050pB.loadLibrary("hiddenapis2");
                        A00 = nativeSetHiddenApiExemptions(i, strArr2);
                    } catch (Throwable unused) {
                    }
                    if (A00 == 1) {
                        A00 = 1;
                        if (A00 == 0) {
                        }
                    }
                    A00 = new Object() { // from class: X.035
                        public long A00;
                        public long A01;
                        public long A02;
                        public long A03;
                        public Unsafe A04;
                        public long A05;
                        public boolean A06;

                        public static void invoke(Object... objArr) {
                            throw AnonymousClass001.A0P("This is a stub, can not call invoke");
                        }

                        public boolean A00() {
                            Unsafe unsafe;
                            int i2;
                            if (this.A06 && (unsafe = this.A04) != null) {
                                try {
                                    Method declaredMethod = AnonymousClass035.class.getDeclaredMethod("invoke", Object[].class);
                                    declaredMethod.setAccessible(true);
                                    long j = unsafe.getLong(VMRuntime.class, this.A03);
                                    if (j == 0 || (i2 = unsafe.getInt(j)) == 0) {
                                        return false;
                                    }
                                    for (int i3 = 0; i3 < i2; i3++) {
                                        unsafe.putLong(declaredMethod, this.A05, (i3 * this.A01) + j + this.A00);
                                        if (declaredMethod.getName().equals("setHiddenApiExemptions")) {
                                            declaredMethod.invoke(VMRuntime.getRuntime(), ApiExemption.EXEMPTIONS);
                                            return true;
                                        }
                                    }
                                } catch (Throwable unused2) {
                                }
                            }
                            return false;
                        }

                        {
                            boolean z2 = false;
                            this.A06 = false;
                            try {
                                Unsafe unsafe = (Unsafe) Unsafe.class.getDeclaredMethod("getUnsafe", null).invoke(null, null);
                                this.A04 = unsafe;
                                if (unsafe == null) {
                                    return;
                                }
                                this.A03 = unsafe.objectFieldOffset(Structs.Class.class.getDeclaredField("methods"));
                                this.A05 = this.A04.objectFieldOffset(Structs.Executable.class.getDeclaredField("artMethod"));
                                this.A02 = this.A04.objectFieldOffset(Structs.MethodHandle.class.getDeclaredField("artFieldOrMethod"));
                                Unsafe unsafe2 = this.A04;
                                if (unsafe2 != null) {
                                    try {
                                        Method declaredMethod = Structs.Stub.class.getDeclaredMethod("f1", null);
                                        declaredMethod.setAccessible(true);
                                        Method declaredMethod2 = Structs.Stub.class.getDeclaredMethod("f2", null);
                                        declaredMethod2.setAccessible(true);
                                        MethodHandle methodHandleUnreflect = MethodHandles.lookup().unreflect(declaredMethod);
                                        MethodHandle methodHandleUnreflect2 = MethodHandles.lookup().unreflect(declaredMethod2);
                                        long j = this.A02;
                                        long j2 = unsafe2.getLong(methodHandleUnreflect, j);
                                        long j3 = unsafe2.getLong(methodHandleUnreflect2, j);
                                        long j4 = unsafe2.getLong(Structs.Stub.class, this.A03);
                                        long j5 = j3 - j2;
                                        this.A01 = j5;
                                        this.A00 = (j2 - j4) - j5;
                                        z2 = true;
                                    } catch (Throwable unused2) {
                                        z2 = false;
                                    }
                                }
                                this.A06 = z2;
                            } catch (Throwable unused3) {
                            }
                        }
                    }.A00();
                }
            }
            sResult = A00;
            sCalled = true;
            C03E.A00 = sResult;
            z = sResult;
        }
        return z;
    }
}
