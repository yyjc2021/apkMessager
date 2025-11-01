package p000X;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import sun.misc.Unsafe;

/* renamed from: X.Qo3 */
/* loaded from: classes10.dex */
public final class C54078Qo3 {
    public static final long A00;
    public static final AbstractC53787QbF A01;
    public static final Unsafe A02 = A03();
    public static final boolean A03;
    public static final boolean A04;
    public static final boolean A05;
    public static final boolean A06;
    public static final Class A07;

    static {
        Class cls = AbstractC53329QCl.A00;
        A07 = cls;
        A05 = A08(Long.TYPE);
        boolean zA08 = A08(Integer.TYPE);
        Unsafe unsafe = A02;
        AbstractC53787QbF c51975PQk = null;
        if (unsafe != null) {
            if (cls == null || AbstractC53329QCl.A01) {
                c51975PQk = new C51975PQk(unsafe);
            } else if (A05) {
                c51975PQk = new C51974PQj(unsafe);
            } else if (zA08) {
                c51975PQk = new C51973PQi(unsafe);
            }
        }
        A01 = c51975PQk;
        A04 = c51975PQk == null ? false : c51975PQk.A0I();
        AbstractC53787QbF abstractC53787QbF = A01;
        A03 = abstractC53787QbF == null ? false : abstractC53787QbF.A0H();
        A00 = A00(byte[].class);
        A00(boolean[].class);
        boolean z = A03;
        if (z) {
            abstractC53787QbF.A08(boolean[].class);
        }
        A00(int[].class);
        if (z) {
            abstractC53787QbF.A08(int[].class);
        }
        A00(long[].class);
        if (z) {
            abstractC53787QbF.A08(long[].class);
        }
        A00(float[].class);
        if (z) {
            abstractC53787QbF.A08(float[].class);
        }
        A00(double[].class);
        if (z) {
            abstractC53787QbF.A08(double[].class);
        }
        A00(Object[].class);
        if (z) {
            abstractC53787QbF.A08(Object[].class);
        }
        Field fieldA02 = A02();
        if (fieldA02 != null && abstractC53787QbF != null) {
            abstractC53787QbF.A0G(fieldA02);
        }
        A06 = C18O.A1W(ByteOrder.nativeOrder(), ByteOrder.BIG_ENDIAN);
    }

    public static int A00(Class clazz) {
        if (A03) {
            return A01.A04(clazz);
        }
        return -1;
    }

    public static Object A01(Class clazz) {
        try {
            return A02.allocateInstance(clazz);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Field A02() {
        boolean z;
        Field declaredField;
        Field declaredField2;
        if (AbstractC53329QCl.A00 != null) {
            z = AbstractC53329QCl.A01 ? false : true;
        }
        if (z) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                declaredField2 = null;
            }
            if (declaredField2 != null) {
                return declaredField2;
            }
        }
        try {
            declaredField = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField = null;
        }
        if (declaredField == null || declaredField.getType() != Long.TYPE) {
            return null;
        }
        return declaredField;
    }

    public static Unsafe A03() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C55002RWl());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void A04(Object target, long offset, int value) {
        A01.A0C(target, offset, value);
    }

    public static void A05(Object target, long offset, Object value) {
        A01.A0E(target, offset, value);
    }

    public static void A06(Throwable e) {
        AbstractC50863Ofy.A1A(C54078Qo3.class).log(Level.WARNING, AnonymousClass001.A0Z(e, "platform method missing - proto runtime falling back to safer methods: ", AnonymousClass001.A0k()));
    }

    public static void A07(byte[] target, byte index, long value) {
        A01.A09(target, A00 + value, index);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A08(Class addressClass) {
        boolean z;
        if (AbstractC53329QCl.A00 != null) {
            z = AbstractC53329QCl.A01 ? false : true;
        }
        if (!z) {
            return false;
        }
        try {
            Class cls = A07;
            Class cls2 = Boolean.TYPE;
            cls.getMethod("peekLong", addressClass, cls2);
            cls.getMethod("pokeLong", addressClass, Long.TYPE, cls2);
            Class cls3 = Integer.TYPE;
            cls.getMethod("pokeInt", addressClass, cls3, cls2);
            cls.getMethod("peekInt", addressClass, cls2);
            cls.getMethod("pokeByte", addressClass, Byte.TYPE);
            cls.getMethod("peekByte", addressClass);
            cls.getMethod("pokeByteArray", addressClass, byte[].class, cls3, cls3);
            cls.getMethod("peekByteArray", addressClass, byte[].class, cls3, cls3);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
