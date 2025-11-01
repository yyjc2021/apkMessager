package org.pytorch.executorch;

import android.util.Log;
import com.facebook.jni.HybridData;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.util.Arrays;
import java.util.Locale;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44813L6s;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.EnumC46608MHq;
import p000X.OR1;
import p000X.OR2;
import p000X.OR3;
import p000X.OR4;
import p000X.OR5;
import p000X.OR6;
import p000X.OR7;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class Tensor {
    public HybridData mHybridData;
    public final long[] shape;

    public Tensor(long[] jArr) {
        checkShape(jArr);
        this.shape = Arrays.copyOf(jArr, jArr.length);
    }

    public static void checkShape(long[] jArr) {
        Object[] objArr = new Object[0];
        if (!AnonymousClass001.A1S(jArr)) {
            throw AnonymousClass001.A0L(String.format(Locale.US, "Shape must be not null", objArr));
        }
        for (long j : jArr) {
            Object[] objArr2 = new Object[0];
            if (!C18O.A1S((j > 0L ? 1 : (j == 0L ? 0 : -1)))) {
                throw AnonymousClass001.A0L(String.format(Locale.US, "Shape elements must be non negative", objArr2));
            }
        }
    }

    public static void checkShapeAndDataCapacityConsistency(int i, long[] jArr) {
        checkShape(jArr);
        int i2 = 1;
        for (long j : jArr) {
            i2 = (int) (i2 * j);
        }
        long j2 = i2;
        boolean zA1O = AnonymousClass001.A1O((j2 > i ? 1 : (j2 == i ? 0 : -1)));
        Object[] objArr = {Integer.valueOf(i), Long.valueOf(j2), Arrays.toString(jArr)};
        if (!zA1O) {
            throw AnonymousClass001.A0L(String.format(Locale.US, "Inconsistent data capacity:%d and shape number elements:%d shape:%s", objArr));
        }
    }

    public static Tensor fromBlob(long[] jArr, long[] jArr2) {
        checkShape(jArr2);
        checkShapeAndDataCapacityConsistency(jArr.length, jArr2);
        checkShape(jArr2);
        int i = 1;
        for (long j : jArr2) {
            i = (int) (i * j);
        }
        LongBuffer longBufferAsLongBuffer = AbstractC44813L6s.A0l(i * 8).asLongBuffer();
        longBufferAsLongBuffer.put(jArr);
        OR7 or7 = new OR7(jArr2);
        or7.A00 = longBufferAsLongBuffer;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return or7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Tensor nativeNewTensor(ByteBuffer byteBuffer, long[] jArr, int i, HybridData hybridData) {
        OR1 or1;
        if (EnumC46608MHq.FLOAT.jniCode == i) {
            FloatBuffer floatBufferAsFloatBuffer = byteBuffer.asFloatBuffer();
            OR6 or6 = new OR6(jArr);
            or6.A00 = floatBufferAsFloatBuffer;
            or1 = or6;
        } else if (EnumC46608MHq.INT32.jniCode == i) {
            IntBuffer intBufferAsIntBuffer = byteBuffer.asIntBuffer();
            OR3 or3 = new OR3(jArr);
            or3.A00 = intBufferAsIntBuffer;
            or1 = or3;
        } else if (EnumC46608MHq.INT64.jniCode == i) {
            LongBuffer longBufferAsLongBuffer = byteBuffer.asLongBuffer();
            OR7 or7 = new OR7(jArr);
            or7.A00 = longBufferAsLongBuffer;
            or1 = or7;
        } else if (EnumC46608MHq.DOUBLE.jniCode == i) {
            DoubleBuffer doubleBufferAsDoubleBuffer = byteBuffer.asDoubleBuffer();
            OR2 or2 = new OR2(jArr);
            or2.A00 = doubleBufferAsDoubleBuffer;
            or1 = or2;
        } else if (EnumC46608MHq.UINT8.jniCode == i) {
            OR5 or5 = new OR5(jArr);
            or5.A00 = byteBuffer;
            or1 = or5;
        } else {
            if (EnumC46608MHq.INT8.jniCode != i) {
                for (EnumC46608MHq enumC46608MHq : EnumC46608MHq.values()) {
                    if (enumC46608MHq.jniCode == i) {
                        OR1 or12 = new OR1(jArr);
                        or12.A00 = byteBuffer;
                        or12.A01 = enumC46608MHq;
                        Log.e("ExecuTorch", AbstractC10760Rg.A0Z(or12.toString(), " in Java. Please consider re-export the model with proper return type"));
                        or1 = or12;
                    }
                }
                throw AbstractC10760Rg.A03("No DType found for jniCode ", i);
            }
            OR4 or4 = new OR4(jArr);
            or4.A00 = byteBuffer;
            or1 = or4;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        or1.mHybridData = hybridData;
        return or1;
    }

    public abstract EnumC46608MHq dtype();

    public int dtypeJniCode() {
        return dtype().jniCode;
    }

    public float[] getDataAsFloatArray() {
        throw C18O.A0X("Tensor of type ", AnonymousClass001.A0X(this), " cannot return data as float array.");
    }

    public long[] getDataAsLongArray() {
        throw C18O.A0X("Tensor of type ", AnonymousClass001.A0X(this), " cannot return data as long array.");
    }

    public Buffer getRawDataBuffer() {
        throw C18O.A0X("Tensor of type ", AnonymousClass001.A0X(this), " cannot return raw data buffer.");
    }
}
