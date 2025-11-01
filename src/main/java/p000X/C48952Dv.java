package p000X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: X.2Dv */
/* loaded from: classes2.dex */
public final class C48952Dv implements C4EU {
    public static final byte[] A06 = {-1, -39};
    public boolean A00;
    public boolean A01;
    public final InterfaceC09790Ms A02;
    public final InterfaceC88494Ak A03;
    public final C48962Dw A04;
    public final C48612Cd A05;

    public C48952Dv(InterfaceC09790Ms interfaceC09790Ms, InterfaceC88494Ak interfaceC88494Ak, C48612Cd c48612Cd) {
        C24750yX.A0G(interfaceC88494Ak, 1);
        C24750yX.A0G(c48612Cd, 3);
        this.A04 = new C48962Dw();
        this.A03 = interfaceC88494Ak;
        if (interfaceC88494Ak instanceof C48922Ds) {
            this.A00 = c48612Cd.A00;
            this.A01 = c48612Cd.A01;
        }
        this.A02 = interfaceC09790Ms;
        this.A05 = c48612Cd;
    }

    public static BitmapFactory.Options A00(Bitmap.Config config, C2CF c2cf, boolean z) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = c2cf.A03;
        options.inJustDecodeBounds = true;
        options.inDither = true;
        boolean z2 = true;
        if (config != Bitmap.Config.HARDWARE) {
            z2 = false;
            options.inPreferredConfig = config;
        }
        options.inMutable = true;
        if (!z) {
            BitmapFactory.decodeStream(c2cf.A06(), null, options);
            if (options.outWidth == -1 || options.outHeight == -1) {
                throw new IllegalArgumentException();
            }
        }
        if (z2) {
            options.inPreferredConfig = config;
        }
        options.inJustDecodeBounds = false;
        return options;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C2D2 A01(BitmapFactory.Options options, ColorSpace colorSpace, InputStream inputStream) {
        Bitmap bitmap;
        InterfaceC09790Ms interfaceC09790Ms;
        ByteBuffer byteBufferAllocate;
        Bitmap bitmapDecodeStream;
        if (inputStream == null) {
            C0CO.A02(inputStream);
            throw C0RU.createAndThrow();
        }
        int i = options.outWidth;
        int i2 = options.outHeight;
        try {
            try {
                try {
                    if (!(this.A04.A00(options.inPreferredConfig))) {
                        if (!this.A00) {
                            Bitmap.Config config = options.outConfig;
                            if (config == null) {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            bitmap = (Bitmap) this.A03.get(C2CG.A01(config, i, i2));
                            if (bitmap == null) {
                                throw AnonymousClass001.A0R("BitmapPool.get returned null");
                            }
                        }
                        options.inBitmap = bitmap;
                        if (colorSpace == null) {
                            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                        }
                        options.inPreferredColorSpace = colorSpace;
                        interfaceC09790Ms = this.A02;
                        byteBufferAllocate = (ByteBuffer) interfaceC09790Ms.A3k();
                        if (byteBufferAllocate == null) {
                            byteBufferAllocate = ByteBuffer.allocate(C48902Dq.A00);
                        }
                        options.inTempStorage = byteBufferAllocate.array();
                        bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                        interfaceC09790Ms.Cmm(byteBufferAllocate);
                        if (bitmap != null || bitmap == bitmapDecodeStream) {
                            return C2D2.A00(C2D2.A05, !this.A01 ? C3PZ.A00 : this.A03, bitmapDecodeStream);
                        }
                        this.A03.Cml(bitmap);
                        if (bitmapDecodeStream != null) {
                            bitmapDecodeStream.recycle();
                        }
                        throw new IllegalStateException();
                    }
                    options.inMutable = false;
                    options.inTempStorage = byteBufferAllocate.array();
                    bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                    interfaceC09790Ms.Cmm(byteBufferAllocate);
                    if (bitmap != null) {
                    }
                    return C2D2.A00(C2D2.A05, !this.A01 ? C3PZ.A00 : this.A03, bitmapDecodeStream);
                } catch (IllegalArgumentException e) {
                    if (bitmap != null) {
                        this.A03.Cml(bitmap);
                    }
                    try {
                        inputStream.reset();
                        Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream(inputStream);
                        if (bitmapDecodeStream2 == null) {
                            throw e;
                        }
                        C2D2 c2d2A01 = C2D2.A01(C2D2.A05, HXY.A01(), bitmapDecodeStream2);
                        interfaceC09790Ms.Cmm(byteBufferAllocate);
                        return c2d2A01;
                    } catch (IOException unused) {
                        throw e;
                    }
                }
            } catch (RuntimeException e2) {
                if (bitmap != null) {
                    this.A03.Cml(bitmap);
                }
                throw e2;
            }
        } catch (Throwable th) {
            interfaceC09790Ms.Cmm(byteBufferAllocate);
            throw th;
        }
        bitmap = null;
        options.inBitmap = bitmap;
        if (colorSpace == null) {
        }
        options.inPreferredColorSpace = colorSpace;
        interfaceC09790Ms = this.A02;
        byteBufferAllocate = (ByteBuffer) interfaceC09790Ms.A3k();
        if (byteBufferAllocate == null) {
        }
    }

    @Override // p000X.C4EU
    public C2D2 AMw(Bitmap.Config config, ColorSpace colorSpace, C2CF c2cf) {
        BitmapFactory.Options optionsA00 = A00(config, c2cf, this.A00);
        Bitmap.Config config2 = optionsA00.inPreferredConfig;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        boolean z = config2 != config3;
        try {
            InputStream inputStreamA06 = c2cf.A06();
            C0CO.A02(inputStreamA06);
            return A01(optionsA00, colorSpace, inputStreamA06);
        } catch (RuntimeException e) {
            if (z) {
                return AMw(config3, colorSpace, c2cf);
            }
            throw e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.2D2] */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // p000X.C4EU
    public C2D2 AN1(Bitmap.Config config, ColorSpace colorSpace, C2CF c2cf, int i) throws IOException {
        C2D2 c2d2AN1;
        boolean zA0A = c2cf.A0A(i);
        BitmapFactory.Options optionsA00 = A00(config, c2cf, this.A00);
        InputStream inputStreamA06 = c2cf.A06();
        C0CO.A02(inputStreamA06);
        if (c2cf.A05() > i) {
            inputStreamA06 = new C46542MEo(inputStreamA06, i);
        }
        if (!zA0A) {
            inputStreamA06 = new C46541MEn(inputStreamA06, A06);
        }
        Bitmap.Config config2 = optionsA00.inPreferredConfig;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        ?? A01 = config2 != config3 ? 1 : 0;
        try {
            try {
                A01 = A01(optionsA00, colorSpace, inputStreamA06);
                c2d2AN1 = A01;
            } catch (RuntimeException e) {
                if (A01 == 0) {
                    throw e;
                }
                c2d2AN1 = AN1(config3, colorSpace, c2cf, i);
            }
            try {
                inputStreamA06.close();
                return c2d2AN1;
            } catch (IOException e2) {
                e2.printStackTrace();
                return c2d2AN1;
            }
        } catch (Throwable th) {
            try {
                inputStreamA06.close();
                throw th;
            } catch (IOException e3) {
                e3.printStackTrace();
                throw th;
            }
        }
    }
}
