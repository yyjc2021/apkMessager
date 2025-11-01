package p000X;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* renamed from: X.1Cz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C28181Cz extends AbstractC68743Cx {
    public static final long A00;
    public static final long A01;
    public static final long A02;
    public static final long A03;
    public static final long A04;
    public static final Unsafe A05;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e) {
                throw C18N.A0r("Could not initialize intrinsics", e.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: X.1D0
                @Override // java.security.PrivilegedExceptionAction
                public /* bridge */ /* synthetic */ Object run() throws IllegalAccessException, SecurityException, IllegalArgumentException {
                    for (Field field : Unsafe.class.getDeclaredFields()) {
                        field.setAccessible(true);
                        Object obj = field.get(null);
                        if (Unsafe.class.isInstance(obj)) {
                            return Unsafe.class.cast(obj);
                        }
                    }
                    throw new NoSuchFieldError("the Unsafe");
                }
            });
        }
        try {
            A02 = unsafe.objectFieldOffset(AbstractC62992t9.class.getDeclaredField("waiters"));
            A00 = unsafe.objectFieldOffset(AbstractC62992t9.class.getDeclaredField("listeners"));
            A01 = unsafe.objectFieldOffset(AbstractC62992t9.class.getDeclaredField("value"));
            A04 = unsafe.objectFieldOffset(C1D1.class.getDeclaredField("thread"));
            A03 = unsafe.objectFieldOffset(C1D1.class.getDeclaredField("next"));
            A05 = unsafe;
        } catch (NoSuchFieldException e2) {
            throw AnonymousClass001.A0U(e2);
        }
    }

    @Override // p000X.AbstractC68743Cx
    public C1D2 A00(AbstractC62992t9 future, C1D2 update) {
        C1D2 c1d2;
        do {
            boolean z = AbstractC62992t9.GENERATE_CANCELLATION_CAUSES;
            c1d2 = future.listeners;
            if (update == c1d2) {
                break;
            }
        } while (!A04(c1d2, update, future));
        return c1d2;
    }

    @Override // p000X.AbstractC68743Cx
    public C1D1 A01(AbstractC62992t9 future, C1D1 update) {
        C1D1 c1d1;
        do {
            boolean z = AbstractC62992t9.GENERATE_CANCELLATION_CAUSES;
            c1d1 = future.waiters;
            if (update == c1d1) {
                break;
            }
        } while (!A05(c1d1, update, future));
        return c1d1;
    }

    @Override // p000X.AbstractC68743Cx
    public void A02(C1D1 waiter, C1D1 newValue) {
        A05.putObject(waiter, A03, newValue);
    }

    @Override // p000X.AbstractC68743Cx
    public void A03(C1D1 waiter, Thread newValue) {
        A05.putObject(waiter, A04, newValue);
    }

    @Override // p000X.AbstractC68743Cx
    public boolean A04(C1D2 future, C1D2 expect, AbstractC62992t9 update) {
        Unsafe unsafe = A05;
        long j = A00;
        while (!unsafe.compareAndSwapObject(update, j, future, expect)) {
            if (unsafe.getObject(update, j) != future) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.AbstractC68743Cx
    public boolean A05(C1D1 future, C1D1 expect, AbstractC62992t9 update) {
        Unsafe unsafe = A05;
        long j = A02;
        while (!unsafe.compareAndSwapObject(update, j, future, expect)) {
            if (unsafe.getObject(update, j) != future) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.AbstractC68743Cx
    public boolean A06(AbstractC62992t9 future, Object expect, Object update) {
        Unsafe unsafe = A05;
        long j = A01;
        while (!unsafe.compareAndSwapObject(future, j, expect, update)) {
            if (unsafe.getObject(future, j) != expect) {
                return false;
            }
        }
        return true;
    }
}
