package com.facebook.cameracore.mediapipeline.engine.assets.texture.fbfresco;

import android.content.Context;
import android.graphics.Bitmap;
import com.google.common.base.Preconditions;
import p000X.AbstractC19000nL;
import p000X.AbstractC43269Kby;
import p000X.C0M4;
import p000X.C271818c;
import p000X.C2CF;
import p000X.C2D2;
import p000X.C2EG;
import p000X.C48952Dv;
import p000X.C4EU;

/* loaded from: classes2.dex */
public final class BitmapDecoder {
    public C0M4 A01 = C271818c.A00(32798);
    public C0M4 A00 = C271818c.A00(32973);

    public BitmapDecoder(Context context) {
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x006c: IF  (r3 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:40:0x0071, block:B:38:0x006c */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DecodedBitmap decodeBitmap(byte[] bArr, int i) throws Throwable {
        C2D2 c2d2A03;
        C2D2 c2d2AMw;
        AutoCloseable autoCloseable;
        try {
            try {
                C0M4 c0m4 = this.A00;
                Preconditions.checkNotNull(c0m4);
                c2d2A03 = C2D2.A03(((C2EG) c0m4.get()).A01(bArr));
                try {
                    C2CF c2cf = new C2CF(c2d2A03);
                    C0M4 c0m42 = this.A01;
                    Preconditions.checkNotNull(c0m42);
                    c2d2AMw = ((C48952Dv) ((C4EU) c0m42.get())).AMw(Bitmap.Config.ARGB_8888, null, c2cf);
                    if (c2d2AMw == null) {
                        if (c2d2A03 == null) {
                            return null;
                        }
                        c2d2A03.close();
                        return null;
                    }
                    try {
                        DecodedBitmap decodedBitmap = new DecodedBitmap(c2d2AMw);
                        c2d2AMw.close();
                        if (c2d2A03 == null) {
                            return decodedBitmap;
                        }
                        c2d2A03.close();
                        return decodedBitmap;
                    } catch (AbstractC43269Kby e) {
                        e = e;
                        AbstractC19000nL.A04("BitmapDecoder", "Failed to decode bitmap due to memory constraints", e);
                        if (c2d2AMw != null) {
                            c2d2AMw.close();
                        }
                        if (c2d2A03 != null) {
                            return null;
                        }
                        c2d2A03.close();
                        return null;
                    } catch (OutOfMemoryError e2) {
                        e = e2;
                        AbstractC19000nL.A04("BitmapDecoder", "Failed to decode bitmap due to memory constraints", e);
                        if (c2d2AMw != null) {
                        }
                        if (c2d2A03 != null) {
                        }
                    }
                } catch (AbstractC43269Kby e3) {
                    e = e3;
                    c2d2AMw = null;
                    AbstractC19000nL.A04("BitmapDecoder", "Failed to decode bitmap due to memory constraints", e);
                    if (c2d2AMw != null) {
                    }
                    if (c2d2A03 != null) {
                    }
                } catch (OutOfMemoryError e4) {
                    e = e4;
                    c2d2AMw = null;
                    AbstractC19000nL.A04("BitmapDecoder", "Failed to decode bitmap due to memory constraints", e);
                    if (c2d2AMw != null) {
                    }
                    if (c2d2A03 != null) {
                    }
                } catch (Throwable th) {
                    th = th;
                    if (c2d2A03 != null) {
                        c2d2A03.close();
                    }
                    throw th;
                }
            } catch (AbstractC43269Kby | OutOfMemoryError e5) {
                e = e5;
                c2d2A03 = null;
                c2d2AMw = null;
            }
        } catch (Throwable th2) {
            th = th2;
            if (autoCloseable != null) {
                autoCloseable.close();
            }
        }
    }
}
