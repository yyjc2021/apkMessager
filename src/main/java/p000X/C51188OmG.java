package p000X;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import sun.misc.Unsafe;

/* renamed from: X.OmG */
/* loaded from: classes10.dex */
public final class C51188OmG {
    public static final long A00;
    public static final long A01;
    public static final AbstractC51184OmA A02;
    public static final Unsafe A03 = A03();
    public static final boolean A04;
    public static final boolean A05;
    public static final boolean A06;
    public static final boolean A07;
    public static final Class A08;

    static {
        Class cls = AbstractC53337QCt.A00;
        A08 = cls;
        A06 = A08(Long.TYPE);
        boolean zA08 = A08(Integer.TYPE);
        Unsafe unsafe = A03;
        AbstractC51184OmA pa8 = null;
        if (unsafe != null) {
            if (cls == null || AbstractC53337QCt.A01) {
                pa8 = new Pa8(unsafe);
            } else if (A06) {
                pa8 = new Pa7(unsafe);
            } else if (zA08) {
                pa8 = new Pa6(unsafe);
            }
        }
        A02 = pa8;
        A05 = pa8 == null ? false : pa8.A0K();
        AbstractC51184OmA abstractC51184OmA = A02;
        A04 = abstractC51184OmA == null ? false : abstractC51184OmA.A0J();
        A01 = A00(byte[].class);
        A00(boolean[].class);
        boolean z = A04;
        if (z) {
            abstractC51184OmA.A0A(boolean[].class);
        }
        A00(int[].class);
        if (z) {
            abstractC51184OmA.A0A(int[].class);
        }
        A00(long[].class);
        if (z) {
            abstractC51184OmA.A0A(long[].class);
        }
        A00(float[].class);
        if (z) {
            abstractC51184OmA.A0A(float[].class);
        }
        A00(double[].class);
        if (z) {
            abstractC51184OmA.A0A(double[].class);
        }
        A00(Object[].class);
        if (z) {
            abstractC51184OmA.A0A(Object[].class);
        }
        Field fieldA02 = A02();
        A00 = (fieldA02 == null || abstractC51184OmA == null) ? -1L : abstractC51184OmA.A08(fieldA02);
        A07 = C18O.A1W(ByteOrder.nativeOrder(), ByteOrder.BIG_ENDIAN);
    }

    public static int A00(Class clazz) {
        if (A04) {
            return A02.A05(clazz);
        }
        return -1;
    }

    public static Object A01(Class clazz) {
        try {
            return A03.allocateInstance(clazz);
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
        if (AbstractC53337QCt.A00 != null) {
            z = AbstractC53337QCt.A01 ? false : true;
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
            return (Unsafe) AccessController.doPrivileged(new C55004RWn());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void A04(Object target, long offset, int value) {
        A02.A0E(target, offset, value);
    }

    public static void A05(Object target, long offset, Object value) {
        A02.A0G(target, offset, value);
    }

    public static void A06(Throwable e) {
        AbstractC50863Ofy.A1A(C51188OmG.class).log(Level.WARNING, AnonymousClass001.A0Z(e, "platform method missing - proto runtime falling back to safer methods: ", AnonymousClass001.A0k()));
    }

    public static void A07(byte[] target, byte index, long value) {
        A02.A0B(target, A01 + value, index);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A08(Class addressClass) {
        boolean z;
        if (AbstractC53337QCt.A00 != null) {
            z = AbstractC53337QCt.A01 ? false : true;
        }
        if (!z) {
            return false;
        }
        try {
            Class cls = A08;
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
