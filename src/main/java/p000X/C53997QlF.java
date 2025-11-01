package p000X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Looper;

/* renamed from: X.QlF, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53997QlF {
    public static boolean A0C = true;
    public static BitmapFactory.Options A0E;
    public int A00;
    public int A01;
    public Bitmap A05;
    public BitmapFactory.Options A08;
    public static final Bitmap A0F = Bitmap.createBitmap(1, 1, Bitmap.Config.ALPHA_8);
    public static final C53742Qa8 A0H = new C53742Qa8(32);
    public static final C53742Qa8 A0G = new C53742Qa8(20);
    public static Bitmap.Config A0D = Bitmap.Config.ARGB_8888;
    public int A04 = -1;
    public int A02 = -1;
    public int A03 = -1;
    public final C53997QlF[] A09 = new C53997QlF[4];
    public C53997QlF A07 = null;
    public C53997QlF A06 = null;
    public volatile int A0B = 0;
    public final OGP A0A = new C51630Owa(this);

    public C53997QlF(int i, int i2) {
        this.A00 = -1;
        this.A01 = -1;
        this.A01 = i;
        this.A00 = i2;
        if (A0C) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            this.A08 = options;
            options.inSampleSize = 1;
            options.inPreferredConfig = A0D;
            options.inMutable = true;
            return;
        }
        BitmapFactory.Options options2 = A0E;
        if (options2 == null) {
            options2 = new BitmapFactory.Options();
            A0E = options2;
            options2.inPreferredConfig = Bitmap.Config.RGB_565;
        }
        this.A08 = options2;
    }

    public static C53997QlF A00(byte[] bArr, int i) {
        Bitmap bitmapDecodeByteArray;
        C53997QlF c53997QlF = new C53997QlF(-1, -1);
        if (A0C) {
            BitmapFactory.Options options = c53997QlF.A08;
            if (options.inBitmap == null) {
                options.inBitmap = (Bitmap) A0H.A00();
            }
        }
        try {
            BitmapFactory.Options options2 = c53997QlF.A08;
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, i, options2);
            c53997QlF.A05 = bitmapDecodeByteArray;
            if (A0C) {
                options2.inBitmap = null;
            }
        } catch (IllegalArgumentException e) {
            C53996QlE.A08.A04(e);
            A0C = false;
            BitmapFactory.Options options3 = c53997QlF.A08;
            options3.inBitmap.recycle();
            options3.inBitmap = null;
            A0H.A01();
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, i, options3);
            c53997QlF.A05 = bitmapDecodeByteArray;
        }
        if (bitmapDecodeByteArray == null) {
            c53997QlF.A03();
            return null;
        }
        c53997QlF.A01 = bitmapDecodeByteArray.getWidth();
        c53997QlF.A00 = c53997QlF.A05.getHeight();
        return c53997QlF;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.QlF) */
    public static synchronized void A01(C53997QlF c53997QlF) {
        synchronized (c53997QlF) {
            Bitmap bitmap = c53997QlF.A05;
            if (bitmap != null && bitmap != A0F) {
                if (bitmap.getConfig() == Bitmap.Config.ARGB_8888) {
                    A0G.A02(c53997QlF.A05);
                } else if (A0C) {
                    A0H.A02(c53997QlF.A05);
                } else {
                    c53997QlF.A05.recycle();
                }
            }
            c53997QlF.A05 = null;
        }
    }

    public synchronized Bitmap A02() {
        return this.A05;
    }

    public void A03() {
        this.A01 = -1;
        this.A00 = -1;
        for (int i = 0; i < 4; i++) {
            this.A09[i] = null;
        }
        A01(this);
        this.A0B = 0;
        this.A06 = null;
        this.A07 = null;
        this.A02 = -1;
        this.A03 = -1;
        this.A04 = -1;
    }

    public void A04() {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            NOh.A02.post(this.A0A);
            return;
        }
        this.A0B = 0;
        if (this.A06 == null && this.A07 == null) {
            A03();
        }
    }

    public synchronized String toString() {
        StringBuilder sbA0p;
        sbA0p = AbstractC50866Og1.A0p(this);
        sbA0p.append(" {x=");
        sbA0p.append(this.A02);
        sbA0p.append(", y=");
        sbA0p.append(this.A03);
        sbA0p.append(", zoom=");
        sbA0p.append(this.A04);
        sbA0p.append(", status=");
        sbA0p.append(this.A0B);
        sbA0p.append("}");
        return AnonymousClass001.A0e(this.A05 == null ? "x" : MDq.__redex_internal_original_name, sbA0p);
    }
}
