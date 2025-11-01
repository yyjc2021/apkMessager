package p000X;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class QPw {
    public final int A00;
    public final int A01;
    public final C52664PrG A02;
    public final boolean A03;
    public final Map A04;
    public volatile boolean A05 = false;

    /* JADX WARN: Removed duplicated region for block: B:108:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public QPw(C53901QiH c53901QiH) {
        int width;
        int height;
        int i;
        int i2;
        int i3;
        C8DO c8do;
        C8DO c8do2;
        boolean zContains;
        int i4;
        HashMap mapA0w = AnonymousClass001.A0w();
        int i5 = 0;
        while (true) {
            SparseIntArray sparseIntArray = c53901QiH.A0A;
            if (i5 >= sparseIntArray.size()) {
                break;
            }
            AnonymousClass001.A1E(Integer.valueOf(sparseIntArray.keyAt(i5)), mapA0w, sparseIntArray.valueAt(i5));
            i5++;
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(mapA0w);
        this.A04 = mapUnmodifiableMap;
        int i6 = c53901QiH.A03;
        this.A01 = i6;
        Bitmap bitmap = c53901QiH.A05;
        int i7 = c53901QiH.A01;
        if (i7 == -1) {
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            i7 = iArr[0];
            this.A00 = i7;
        } else {
            this.A00 = i7;
        }
        try {
            GLES20.glBindTexture(i6, i7);
            Iterator itA12 = AnonymousClass001.A12(mapUnmodifiableMap);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                GLES20.glTexParameteri(this.A01, ((Integer) entryA13.getKey()).intValue(), ((Integer) entryA13.getValue()).intValue());
            }
            if (bitmap != null) {
                if (c53901QiH.A06) {
                    int[] iArr2 = new int[1];
                    GLES20.glGetIntegerv(3317, iArr2, 0);
                    int i8 = iArr2[0];
                    int rowBytes = bitmap.getRowBytes();
                    if (bitmap.getConfig() != Bitmap.Config.ARGB_8888) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("unsupported bitmap config ");
                        sbA0k.append(bitmap.getConfig());
                        throw AbstractC50864Ofz.A0q(sbA0k);
                    }
                    if (rowBytes == 0 || 4 > rowBytes) {
                        i4 = 1;
                        GLES20.glPixelStorei(3317, i4);
                        GLUtils.texImage2D(this.A01, 0, bitmap, 0);
                        GLES20.glPixelStorei(3317, i8);
                    } else {
                        if (rowBytes % 8 == 0) {
                            i4 = 8;
                        } else {
                            i4 = 4;
                            if (rowBytes % 4 != 0) {
                                i4 = 2;
                                if (rowBytes % 2 != 0) {
                                }
                            }
                        }
                        GLES20.glPixelStorei(3317, i4);
                        GLUtils.texImage2D(this.A01, 0, bitmap, 0);
                        GLES20.glPixelStorei(3317, i8);
                    }
                } else {
                    GLUtils.texImage2D(this.A01, 0, bitmap, 0);
                }
                width = bitmap.getWidth();
                height = bitmap.getHeight();
            } else {
                int i9 = c53901QiH.A00;
                width = c53901QiH.A04;
                height = c53901QiH.A02;
                if (c53901QiH.A08) {
                    if (c53901QiH.A09) {
                        i = this.A01;
                        i2 = 33640;
                        i3 = 32857;
                    } else {
                        i = this.A01;
                        i2 = 5121;
                        i3 = i9;
                    }
                    GLES20.glTexImage2D(i, 0, i3, width, height, 0, i9, i2, null);
                }
            }
            GLES20.glBindTexture(this.A01, 0);
            this.A03 = c53901QiH.A07;
            boolean z = c53901QiH.A09;
            C52664PrG c52664PrG = new C52664PrG();
            float[] fArrA1Y = AbstractC50863Ofy.A1Y();
            c52664PrG.A05 = fArrA1Y;
            c52664PrG.A03 = width;
            c52664PrG.A01 = height;
            c52664PrG.A04 = z;
            c52664PrG.A00 = 0;
            c52664PrG.A02 = 0;
            Matrix.setIdentityM(fArrA1Y, 0);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A02 = c52664PrG;
            if (this.A03) {
                return;
            }
            C8DN c8dnA00 = C8DM.A00();
            if (c8dnA00 == null || (c8do2 = c8dnA00.A05) == null) {
                c8do = C21056A0i.A02.A00;
            } else {
                C21056A0i c21056A0i = C21056A0i.A02;
                synchronized (c21056A0i) {
                    zContains = c21056A0i.A01.contains(c8do2);
                }
                if (zContains) {
                    c8do = c8dnA00.A05;
                }
            }
            synchronized (c8do) {
                WeakReference weakReferenceA1C = AbstractC93734aB.A1C(this);
                synchronized (c8do) {
                    c8do.A01.put(this.A02, weakReferenceA1C);
                }
            }
        } catch (Throwable th) {
            GLES20.glBindTexture(this.A01, 0);
            throw th;
        }
    }

    public void A00(int i, int i2) {
        C52664PrG c52664PrG = this.A02;
        c52664PrG.A03 = i;
        c52664PrG.A01 = i2;
    }

    public boolean A01() {
        C8DO c8do;
        synchronized (this) {
            if (this.A05) {
                return false;
            }
            this.A05 = true;
            if (!this.A03) {
                AbstractC50864Ofz.A1J(this.A00);
                C8DN c8dnA00 = C8DM.A00();
                if (c8dnA00 != null && (c8do = c8dnA00.A05) != null) {
                    synchronized (c8do) {
                        c8do.A01.remove(this.A02);
                    }
                }
                C8DO c8do2 = C21056A0i.A02.A00;
                synchronized (c8do2) {
                    c8do2.A01.remove(this.A02);
                }
            }
            return this.A05;
        }
    }
}
