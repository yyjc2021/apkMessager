package com.facebook.libyuv;

import java.nio.ByteBuffer;
import p000X.AbstractC165617oR;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C18O;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C53002Pxe;
import p000X.P4r;

/* loaded from: classes10.dex */
public final class Transformation {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(Transformation.class, "yuvLib", "getYuvLib()Lcom/facebook/libyuv/YuvLib;")};
    public static final C53002Pxe Companion = new C53002Pxe();
    public static final int FILTER_MODE_BILINEAR = 2;
    public static final int FILTER_MODE_BOX = 3;
    public static final int FILTER_MODE_LINEAR = 1;
    public static final int FILTER_MODE_NONE = 0;
    public final C273418w yuvLib$delegate = C273518x.A00(148407);

    public Transformation() {
        getYuvLib().A00();
    }

    private final P4r getYuvLib() {
        return (P4r) C273418w.A0D(this.yuvLib$delegate);
    }

    public static final native int nativeRotateI420(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, ByteBuffer byteBuffer4, int i4, ByteBuffer byteBuffer5, int i5, ByteBuffer byteBuffer6, int i6, int i7, int i8, int i9);

    public static final native int nativeRotatePlane(byte[] bArr, int i, byte[] bArr2, int i2, int i3, int i4, int i5);

    public static final native int nativeScaleI420(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, ByteBuffer byteBuffer4, int i6, ByteBuffer byteBuffer5, int i7, ByteBuffer byteBuffer6, int i8, int i9, int i10, int i11);

    public static final native int nativeScalePlane(byte[] bArr, int i, int i2, int i3, byte[] bArr2, int i4, int i5, int i6, int i7);

    public final int rotateI420(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, ByteBuffer byteBuffer4, int i4, ByteBuffer byteBuffer5, int i5, ByteBuffer byteBuffer6, int i6, int i7, int i8, int i9) {
        AbstractC93754aD.A1K(byteBuffer, byteBuffer2);
        C18O.A1O(byteBuffer3, 4, byteBuffer4);
        AbstractC93744aC.A1L(byteBuffer5, 8, byteBuffer6);
        if (!byteBuffer.isDirect()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (!byteBuffer2.isDirect()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (!byteBuffer3.isDirect()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (!byteBuffer4.isDirect()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (!byteBuffer5.isDirect()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (byteBuffer6.isDirect()) {
            return nativeRotateI420(byteBuffer, i, byteBuffer2, i2, byteBuffer3, i3, byteBuffer4, i4, byteBuffer5, i5, byteBuffer6, i6, i7, i8, i9);
        }
        throw AnonymousClass001.A0P("Check failed.");
    }

    public final int rotatePlane(byte[] bArr, int i, byte[] bArr2, int i2, int i3, int i4, int i5) {
        if (bArr == null) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (bArr2 != null) {
            return nativeRotatePlane(bArr, i, bArr2, i2, i3, i4, i5);
        }
        throw AnonymousClass001.A0P("Check failed.");
    }

    public final int scaleI420(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, ByteBuffer byteBuffer4, int i6, ByteBuffer byteBuffer5, int i7, ByteBuffer byteBuffer6, int i8, int i9, int i10, int i11) {
        AbstractC93754aD.A1K(byteBuffer, byteBuffer2);
        AbstractC165617oR.A1U(byteBuffer3, 4, byteBuffer4);
        AbstractC165617oR.A1W(byteBuffer5, 10, byteBuffer6);
        if (!byteBuffer.isDirect()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (!byteBuffer2.isDirect()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (!byteBuffer3.isDirect()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (!byteBuffer4.isDirect()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (!byteBuffer5.isDirect()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (!byteBuffer6.isDirect()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (i11 < 0 || i11 > 3) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        return nativeScaleI420(byteBuffer, i, byteBuffer2, i2, byteBuffer3, i3, i4, i5, byteBuffer4, i6, byteBuffer5, i7, byteBuffer6, i8, i9, i10, i11);
    }

    public final int scalePlane(byte[] bArr, int i, int i2, int i3, byte[] bArr2, int i4, int i5, int i6, int i7) {
        if (bArr == null) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (bArr2 == null) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (i7 < 0 || i7 > 3) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        return nativeScalePlane(bArr, i, i2, i3, bArr2, i4, i5, i6, i7);
    }
}
