package p000X;

import android.graphics.Bitmap;
import android.util.SparseArray;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedList;

/* renamed from: X.R4l, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54409R4l implements InterfaceC88494Ak {
    public int A00;
    public int A01;
    public final int A02;
    public final QWO A03 = new QWO(0);
    public final InterfaceC876946j A04;

    @NeverInline
    public C54409R4l(InterfaceC876946j interfaceC876946j, int i, int i2) {
        this.A02 = i;
        this.A01 = i2;
        this.A04 = interfaceC876946j;
    }

    private synchronized void A00(int i) {
        Object objPollLast;
        int byteCount;
        while (this.A00 > i) {
            QWO qwo = this.A03;
            C53671QWd c53671QWd = qwo.A00;
            synchronized (c53671QWd) {
                try {
                    C52771Pt7 c52771Pt7 = c53671QWd.A01;
                    if (c52771Pt7 == null) {
                        objPollLast = null;
                    } else {
                        objPollLast = c52771Pt7.A03.pollLast();
                        if (c52771Pt7.A03.isEmpty()) {
                            C53671QWd.A00(c52771Pt7, c53671QWd);
                            c53671QWd.A02.remove(c52771Pt7.A00);
                        }
                        if (objPollLast != null) {
                            synchronized (qwo) {
                                try {
                                    qwo.A01.remove(objPollLast);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            Bitmap bitmap = (Bitmap) objPollLast;
            if (bitmap == null) {
                break;
            }
            try {
                byteCount = bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                byteCount = bitmap.getByteCount();
            }
            this.A00 -= byteCount;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.C4F3, p000X.C4AP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cml(Object obj) {
        int byteCount;
        boolean zAdd;
        int byteCount2;
        Object[] objArr;
        String str;
        Bitmap bitmap = (Bitmap) obj;
        QWO qwo = this.A03;
        C24750yX.A0G(bitmap, 0);
        try {
            byteCount = bitmap.getAllocationByteCount();
        } catch (NullPointerException unused) {
            byteCount = bitmap.getByteCount();
        }
        if (byteCount > this.A01) {
            return;
        }
        if (bitmap.isRecycled()) {
            objArr = new Object[]{bitmap};
            str = "Cannot reuse a recycled bitmap: %s";
        } else {
            if (bitmap.isMutable()) {
                synchronized (qwo) {
                    zAdd = qwo.A01.add(bitmap);
                }
                if (zAdd) {
                    C53671QWd c53671QWd = qwo.A00;
                    try {
                        byteCount2 = bitmap.getAllocationByteCount();
                    } catch (NullPointerException unused2) {
                        byteCount2 = bitmap.getByteCount();
                    }
                    synchronized (c53671QWd) {
                        SparseArray sparseArray = c53671QWd.A02;
                        C52771Pt7 c52771Pt7 = (C52771Pt7) sparseArray.get(byteCount2);
                        if (c52771Pt7 == null) {
                            LinkedList linkedListA11 = C18N.A11();
                            c52771Pt7 = new C52771Pt7();
                            c52771Pt7.A02 = null;
                            c52771Pt7.A00 = byteCount2;
                            c52771Pt7.A03 = linkedListA11;
                            c52771Pt7.A01 = null;
                            sparseArray.put(byteCount2, c52771Pt7);
                        }
                        c52771Pt7.A03.addLast(bitmap);
                        if (c53671QWd.A00 != c52771Pt7) {
                            C53671QWd.A00(c52771Pt7, c53671QWd);
                            C52771Pt7 c52771Pt72 = c53671QWd.A00;
                            if (c52771Pt72 == null) {
                                c53671QWd.A00 = c52771Pt7;
                                c53671QWd.A01 = c52771Pt7;
                            } else {
                                c52771Pt7.A01 = c52771Pt72;
                                c52771Pt72.A02 = c52771Pt7;
                                c53671QWd.A00 = c52771Pt7;
                            }
                        }
                    }
                }
                synchronized (this) {
                    this.A00 += byteCount;
                }
                return;
            }
            objArr = new Object[]{bitmap};
            str = "Cannot reuse an immutable bitmap: %s";
        }
        AbstractC17300kB.A0C("BitmapPoolBackend", str, objArr);
        synchronized (this) {
        }
    }

    @Override // p000X.C4EC
    public void DG0(C4K0 c4k0) {
        A00((int) (this.A02 * (1.0d - c4k0.mSuggestedTrimRatio)));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0071 A[Catch: all -> 0x0093, TryCatch #2 {, blocks: (B:4:0x0002, B:6:0x0008, B:7:0x000b, B:8:0x000f, B:11:0x001a, B:23:0x003d, B:53:0x0092, B:30:0x0048, B:32:0x004c, B:34:0x0055, B:35:0x005b, B:42:0x0071, B:45:0x0078, B:47:0x0081, B:48:0x0087, B:46:0x007d, B:36:0x005f, B:38:0x0065, B:19:0x0038), top: B:60:0x0002, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087 A[Catch: all -> 0x0093, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0002, B:6:0x0008, B:7:0x000b, B:8:0x000f, B:11:0x001a, B:23:0x003d, B:53:0x0092, B:30:0x0048, B:32:0x004c, B:34:0x0055, B:35:0x005b, B:42:0x0071, B:45:0x0078, B:47:0x0081, B:48:0x0087, B:46:0x007d, B:36:0x005f, B:38:0x0065, B:19:0x0038), top: B:60:0x0002, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.C4F3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object get(int i) {
        Object objPollFirst;
        Bitmap bitmapCreateBitmap;
        int byteCount;
        boolean z;
        Object[] objArr;
        String str;
        synchronized (this) {
            int i2 = this.A00;
            int i3 = this.A02;
            if (i2 > i3) {
                A00(i3);
            }
            QWO qwo = this.A03;
            C53671QWd c53671QWd = qwo.A00;
            synchronized (c53671QWd) {
                try {
                    C52771Pt7 c52771Pt7 = (C52771Pt7) c53671QWd.A02.get(i);
                    if (c52771Pt7 == null) {
                        objPollFirst = null;
                    } else {
                        objPollFirst = c52771Pt7.A03.pollFirst();
                        if (c53671QWd.A00 != c52771Pt7) {
                            C53671QWd.A00(c52771Pt7, c53671QWd);
                            C52771Pt7 c52771Pt72 = c53671QWd.A00;
                            if (c52771Pt72 == null) {
                                c53671QWd.A00 = c52771Pt7;
                                c53671QWd.A01 = c52771Pt7;
                            } else {
                                c52771Pt7.A01 = c52771Pt72;
                                c52771Pt72.A02 = c52771Pt7;
                                c53671QWd.A00 = c52771Pt7;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (objPollFirst != null) {
                synchronized (qwo) {
                    try {
                        qwo.A01.remove(objPollFirst);
                    } finally {
                    }
                }
            }
            bitmapCreateBitmap = (Bitmap) objPollFirst;
            if (bitmapCreateBitmap == null) {
                bitmapCreateBitmap = null;
                if (bitmapCreateBitmap != null) {
                    try {
                        byteCount = bitmapCreateBitmap.getAllocationByteCount();
                    } catch (NullPointerException unused) {
                        byteCount = bitmapCreateBitmap.getByteCount();
                    }
                    this.A00 -= byteCount;
                } else {
                    bitmapCreateBitmap = Bitmap.createBitmap(1, i, Bitmap.Config.ALPHA_8);
                }
            } else {
                if (bitmapCreateBitmap.isRecycled()) {
                    objArr = new Object[]{bitmapCreateBitmap};
                    str = "Cannot reuse a recycled bitmap: %s";
                } else if (bitmapCreateBitmap.isMutable()) {
                    z = true;
                    if (!z) {
                        bitmapCreateBitmap.eraseColor(0);
                    }
                    if (bitmapCreateBitmap != null) {
                    }
                } else {
                    objArr = new Object[]{bitmapCreateBitmap};
                    str = "Cannot reuse an immutable bitmap: %s";
                }
                AbstractC17300kB.A0C("BitmapPoolBackend", str, objArr);
                z = false;
                if (!z) {
                }
                if (bitmapCreateBitmap != null) {
                }
            }
        }
        return bitmapCreateBitmap;
    }
}
