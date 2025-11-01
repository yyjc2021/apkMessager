package p000X;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* renamed from: X.Qoa */
/* loaded from: classes10.dex */
public final class C54092Qoa {
    public static final QRO A00;
    public static final boolean A01;
    public static final boolean A02;
    public static final Class A03;
    public static final Unsafe A04;

    /* JADX WARN: Removed duplicated region for block: B:96:0x015e A[PHI: r1
      0x015e: PHI (r1v1 java.lang.reflect.Field) = (r1v3 java.lang.reflect.Field), (r1v4 java.lang.reflect.Field) binds: [B:95:0x015c, B:90:0x014e] A[DONT_GENERATE, DONT_INLINE]] */
    static {
        boolean z;
        Field declaredField;
        Unsafe unsafeA03 = A03();
        A04 = unsafeA03;
        A03 = Memory.class;
        Class<?> cls = Long.TYPE;
        boolean zA0C = A0C(cls);
        Class cls2 = Integer.TYPE;
        boolean zA0C2 = A0C(cls2);
        QRO pmn = null;
        if (unsafeA03 != null) {
            if (zA0C) {
                pmn = new PMO(unsafeA03);
            } else if (zA0C2) {
                pmn = new PMN(unsafeA03);
            }
        }
        A00 = pmn;
        if (pmn != null) {
            try {
                Class<?> cls3 = pmn.A00.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                if (Buffer.class.getDeclaredField("effectiveDirectAddress") == null) {
                    try {
                        Field declaredField2 = Buffer.class.getDeclaredField("address");
                        if (declaredField2 != null) {
                            declaredField2.getType();
                        }
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable th) {
                AbstractC50863Ofy.A1A(C54092Qoa.class).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
            }
        }
        QRO qro = A00;
        if (qro != null) {
            try {
                Class<?> cls4 = qro.A00.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z = true;
            } catch (Throwable th2) {
                AbstractC50863Ofy.A1A(C54092Qoa.class).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
            }
        } else {
            z = false;
        }
        A02 = z;
        A05(byte[].class);
        A05(boolean[].class);
        A06(boolean[].class);
        A05(int[].class);
        A06(int[].class);
        A05(long[].class);
        A06(long[].class);
        A05(float[].class);
        A06(float[].class);
        A05(double[].class);
        A06(double[].class);
        A05(Object[].class);
        A06(Object[].class);
        try {
            declaredField = Buffer.class.getDeclaredField("effectiveDirectAddress");
        } catch (Throwable unused2) {
        }
        if (declaredField == null) {
            try {
                declaredField = Buffer.class.getDeclaredField("address");
                if (declaredField != null && declaredField.getType() == cls) {
                    if (declaredField != null && qro != null) {
                        qro.A00.objectFieldOffset(declaredField);
                    }
                }
            } catch (Throwable unused3) {
            }
        }
        A01 = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static int A00(Object obj, long j) {
        return A00.A00.getInt(obj, j);
    }

    public static long A01(Object obj, long j) {
        return A00.A00.getLong(obj, j);
    }

    public static Object A02(Object obj, long j) {
        return A00.A00.getObject(obj, j);
    }

    public static Unsafe A03() {
        try {
            return (Unsafe) AccessController.doPrivileged(new RWj());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void A04(Class cls) {
        try {
            A04.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    public static void A05(Class cls) {
        if (A02) {
            A00.A00.arrayBaseOffset(cls);
        }
    }

    public static void A06(Class cls) {
        if (A02) {
            A00.A00.arrayIndexScale(cls);
        }
    }

    public static void A07(Object obj, long j, int i) {
        A00.A00.putInt(obj, j, i);
    }

    public static void A08(Object obj, long j, long j2) {
        A00.A00.putLong(obj, j, j2);
    }

    public static void A09(Object obj, long j, Object obj2) {
        A00.A00.putObject(obj, j, obj2);
    }

    public static /* synthetic */ void A0A(Object obj, long j, boolean z) {
        Unsafe unsafe = A00.A00;
        long j2 = (-4) & j;
        int i = ((((int) j) ^ (-1)) & 3) << 3;
        unsafe.putInt(obj, j2, ((z ? 1 : 0) << i) | (((255 << i) ^ (-1)) & unsafe.getInt(obj, j2)));
    }

    public static /* synthetic */ void A0B(Object obj, long j, boolean z) {
        Unsafe unsafe = A00.A00;
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        unsafe.putInt(obj, j2, ((z ? 1 : 0) << i) | (((255 << i) ^ (-1)) & unsafe.getInt(obj, j2)));
    }

    public static boolean A0C(Class cls) {
        try {
            Class cls2 = A03;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static /* bridge */ /* synthetic */ boolean A0D(Object obj, long j) {
        return AbstractC50867Og2.A00(A00.A00.getInt(obj, (-4) & j), j ^ (-1)) != 0;
    }

    public static /* bridge */ /* synthetic */ boolean A0E(Object obj, long j) {
        return AbstractC50867Og2.A00(A00.A00.getInt(obj, (-4) & j), j) != 0;
    }
}
