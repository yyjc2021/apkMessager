package p000X;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* renamed from: X.OmA, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51184OmA {
    public Unsafe A00;

    public AbstractC51184OmA(Unsafe unsafe) {
        this.A00 = unsafe;
    }

    public static Object A00(Object obj, long j) {
        return C51188OmG.A02.A00.getObject(obj, j);
    }

    public byte A01(long address) {
        throw AnonymousClass001.A0p();
    }

    public byte A02(Object target, long offset) {
        boolean z = this instanceof Pa7;
        boolean z2 = C51188OmG.A07;
        int i = C51188OmG.A02.A00.getInt(target, (-4) & offset);
        return z ? z2 ? AbstractC50867Og2.A00(i, offset ^ (-1)) : AbstractC50867Og2.A00(i, offset) : z2 ? AbstractC50867Og2.A00(i, offset ^ (-1)) : AbstractC50867Og2.A00(i, offset);
    }

    public double A03(Object target, long offset) {
        return Double.longBitsToDouble(this.A00.getLong(target, offset));
    }

    public float A04(Object target, long offset) {
        return Float.intBitsToFloat(this.A00.getInt(target, offset));
    }

    public final int A05(Class clazz) {
        return this.A00.arrayBaseOffset(clazz);
    }

    public final int A06(Object target, long offset) {
        return this.A00.getInt(target, offset);
    }

    public final long A07(Object target, long offset) {
        return this.A00.getLong(target, offset);
    }

    public final long A08(Field field) {
        return this.A00.objectFieldOffset(field);
    }

    public final Object A09(Object target, long offset) {
        return this.A00.getObject(target, offset);
    }

    public final void A0A(Class clazz) {
        this.A00.arrayIndexScale(clazz);
    }

    public void A0B(Object target, long offset, byte value) {
        int iA06;
        boolean z = C51188OmG.A07;
        long j = offset & (-4);
        AbstractC51184OmA abstractC51184OmA = C51188OmG.A02;
        if (z) {
            iA06 = AbstractC50867Og2.A05(((int) offset) ^ (-1), abstractC51184OmA.A06(target, j), value);
        } else {
            int i = (((int) offset) & 3) << 3;
            int i2 = (value & 255) << i;
            iA06 = i2 | (abstractC51184OmA.A06(target, j) & ((255 << i) ^ (-1)));
        }
        C51188OmG.A04(target, j, iA06);
    }

    public void A0C(Object target, long offset, double value) {
        A0F(target, offset, Double.doubleToLongBits(value));
    }

    public void A0D(Object target, long offset, float value) {
        A0E(target, offset, Float.floatToIntBits(value));
    }

    public final void A0E(Object target, long offset, int value) {
        this.A00.putInt(target, offset, value);
    }

    public final void A0F(Object target, long offset, long value) {
        this.A00.putLong(target, offset, value);
    }

    public final void A0G(Object target, long offset, Object value) {
        this.A00.putObject(target, offset, value);
    }

    public void A0H(Object obj, long j, boolean z) {
        long j2;
        int iA06;
        if (C51188OmG.A07) {
            byte b = z ? (byte) 1 : (byte) 0;
            j2 = j & (-4);
            iA06 = AbstractC50867Og2.A05(((int) j) ^ (-1), C51188OmG.A02.A06(obj, j2), b);
        } else {
            byte b2 = z ? (byte) 1 : (byte) 0;
            j2 = j & (-4);
            int i = (((int) j) & 3) << 3;
            int i2 = (b2 & 255) << i;
            iA06 = i2 | (C51188OmG.A02.A06(obj, j2) & ((255 << i) ^ (-1)));
        }
        C51188OmG.A04(obj, j2, iA06);
    }

    public void A0I(byte[] bArr, long j, long j2) {
        throw AnonymousClass001.A0p();
    }

    public boolean A0J() {
        try {
            Class<?> cls = this.A00.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            return true;
        } catch (Throwable th) {
            C51188OmG.A06(th);
            return false;
        }
    }

    public boolean A0K() {
        try {
            Class<?> cls = this.A00.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("getLong", Object.class, Long.TYPE);
            return C51188OmG.A02() != null;
        } catch (Throwable th) {
            C51188OmG.A06(th);
            return false;
        }
    }

    public boolean A0L(Object target, long offset) {
        boolean z = this instanceof Pa7;
        boolean z2 = C51188OmG.A07;
        int i = C51188OmG.A02.A00.getInt(target, (-4) & offset);
        if (z) {
            return AnonymousClass001.A1N(z2 ? AbstractC50867Og2.A00(i, offset ^ (-1)) : AbstractC50867Og2.A00(i, offset));
        }
        return AnonymousClass001.A1N(z2 ? AbstractC50867Og2.A00(i, offset ^ (-1)) : AbstractC50867Og2.A00(i, offset));
    }
}
