package org.pytorch;

import com.facebook.jni.HybridData;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.util.Arrays;
import java.util.Locale;
import p000X.AbstractC44813L6s;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C50398OQv;
import p000X.C50399OQw;
import p000X.C50400OQx;
import p000X.C50401OQy;
import p000X.C50402OQz;
import p000X.MF7;
import p000X.MHJ;
import p000X.OR0;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class Tensor {
    public HybridData mHybridData;
    public final MHJ memoryFormat;
    public final long[] shape;

    public Tensor(long[] jArr, MHJ mhj) {
        checkShape(jArr);
        this.shape = Arrays.copyOf(jArr, jArr.length);
        this.memoryFormat = mhj;
    }

    public static void checkArgument(boolean z, String str, Object... objArr) {
        if (!z) {
            throw AnonymousClass001.A0L(String.format(Locale.US, str, objArr));
        }
    }

    public static void checkShape(long[] jArr) {
        checkArgument(AnonymousClass001.A1S(jArr), "Shape must be not null", new Object[0]);
        for (long j : jArr) {
            checkArgument(C18O.A1S((j > 0L ? 1 : (j == 0L ? 0 : -1))), "Shape elements must be non negative", new Object[0]);
        }
    }

    public static void checkShapeAndDataCapacityConsistency(int i, long[] jArr) {
        checkShape(jArr);
        int i2 = 1;
        for (long j : jArr) {
            i2 = (int) (i2 * j);
        }
        long j2 = i2;
        checkArgument(AnonymousClass001.A1O((j2 > i ? 1 : (j2 == i ? 0 : -1))), "Inconsistent data capacity:%d and shape number elements:%d shape:%s", Integer.valueOf(i), Long.valueOf(j2), Arrays.toString(jArr));
    }

    public static Tensor fromBlob(long[] jArr, long[] jArr2) {
        MHJ mhj = MHJ.CONTIGUOUS;
        checkShape(jArr2);
        checkShapeAndDataCapacityConsistency(jArr.length, jArr2);
        checkShape(jArr2);
        int i = 1;
        for (long j : jArr2) {
            i = (int) (i * j);
        }
        LongBuffer longBufferAsLongBuffer = AbstractC44813L6s.A0l(i * 8).asLongBuffer();
        longBufferAsLongBuffer.put(jArr);
        C50400OQx c50400OQx = new C50400OQx(jArr2, mhj);
        c50400OQx.A00 = longBufferAsLongBuffer;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c50400OQx;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000e A[PHI: r2
      0x000e: PHI (r2v1 X.MHJ) = (r2v0 X.MHJ), (r2v11 X.MHJ) binds: [B:3:0x0006, B:5:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Tensor nativeNewTensor(ByteBuffer byteBuffer, long[] jArr, int i, int i2, HybridData hybridData) {
        C50401OQy c50401OQy;
        C50401OQy c50401OQy2;
        MHJ mhj = MHJ.CONTIGUOUS;
        MHJ mhj2 = MHJ.CHANNELS_LAST;
        if (mhj2.jniCode != i2) {
            mhj2 = MHJ.CHANNELS_LAST_3D;
            if (mhj2.jniCode == i2) {
                mhj = mhj2;
            }
        }
        if (MF7.A00.jniCode == i) {
            FloatBuffer floatBufferAsFloatBuffer = byteBuffer.asFloatBuffer();
            OR0 or0 = new OR0(jArr, mhj);
            or0.A00 = floatBufferAsFloatBuffer;
            c50401OQy2 = or0;
        } else {
            c50401OQy = null;
            if (MF7.A02.jniCode == i) {
                IntBuffer intBufferAsIntBuffer = byteBuffer.asIntBuffer();
                C50399OQw c50399OQw = new C50399OQw(jArr, mhj);
                c50399OQw.A00 = intBufferAsIntBuffer;
                c50401OQy2 = c50399OQw;
            } else if (MF7.A03.jniCode == i) {
                LongBuffer longBufferAsLongBuffer = byteBuffer.asLongBuffer();
                C50400OQx c50400OQx = new C50400OQx(jArr, mhj);
                c50400OQx.A00 = longBufferAsLongBuffer;
                c50401OQy2 = c50400OQx;
            } else if (MF7.A01.jniCode == i) {
                DoubleBuffer doubleBufferAsDoubleBuffer = byteBuffer.asDoubleBuffer();
                C50398OQv c50398OQv = new C50398OQv(jArr, mhj);
                c50398OQv.A00 = doubleBufferAsDoubleBuffer;
                c50401OQy2 = c50398OQv;
            } else {
                if (MF7.A05.jniCode != i) {
                    if (MF7.A04.jniCode == i) {
                        C50401OQy c50401OQy3 = new C50401OQy(jArr, mhj);
                        c50401OQy3.A00 = byteBuffer;
                        c50401OQy2 = c50401OQy3;
                    }
                    c50401OQy.mHybridData = hybridData;
                    return c50401OQy;
                }
                C50402OQz c50402OQz = new C50402OQz(jArr, mhj);
                c50402OQz.A00 = byteBuffer;
                c50401OQy2 = c50402OQz;
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c50401OQy = c50401OQy2;
        c50401OQy.mHybridData = hybridData;
        return c50401OQy;
    }

    public abstract MF7 dtype();

    public int dtypeJniCode() {
        return dtype().jniCode;
    }

    public float[] getDataAsFloatArray() {
        throw C18O.A0X("Tensor of type ", AnonymousClass001.A0X(this), " cannot return data as float array.");
    }

    public abstract Buffer getRawDataBuffer();

    public int memoryFormatJniCode() {
        return this.memoryFormat.jniCode;
    }

    public static Tensor fromBlob(FloatBuffer floatBuffer, long[] jArr, MHJ mhj) {
        boolean z = true;
        checkArgument(AnonymousClass001.A1S(floatBuffer), "Data buffer must be not null", new Object[0]);
        checkShape(jArr);
        checkShapeAndDataCapacityConsistency(floatBuffer.capacity(), jArr);
        checkArgument(floatBuffer.isDirect(), "Data buffer must be direct (java.nio.ByteBuffer#allocateDirect)", new Object[0]);
        if (floatBuffer.order() != ByteOrder.nativeOrder()) {
            z = false;
        }
        checkArgument(z, "Data buffer must have native byte order (java.nio.ByteOrder#nativeOrder)", new Object[0]);
        OR0 or0 = new OR0(jArr, mhj);
        or0.A00 = floatBuffer;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return or0;
    }
}
