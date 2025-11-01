package com.facebook.animated.gif;

import android.graphics.Bitmap;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import p000X.AbstractC10760Rg;
import p000X.AbstractC17300kB;
import p000X.AbstractC50862Ofx;
import p000X.AnonymousClass001;
import p000X.C0GM;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2C8;
import p000X.C2CF;
import p000X.C2D2;
import p000X.C3Ar;
import p000X.C4AY;
import p000X.C4FN;
import p000X.C4KU;
import p000X.C4LQ;
import p000X.C67C;
import p000X.InterfaceC75343ct;
import p000X.InterfaceC75693dT;
import p000X.InterfaceC76753fy;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class GifImageDecoder extends C4AY implements InterfaceC75693dT {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GifImageDecoder(C4KU c4ku, boolean z, boolean z2, boolean z3) {
        super(c4ku, z2, z, z3);
        C24750yX.A0G(c4ku, 1);
    }

    public static EOFException A00() {
        return new EOFException(AbstractC50862Ofx.A00(175));
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x00ee, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x00ee, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x00ee, code lost:
    
        continue;
     */
    @Override // p000X.InterfaceC75693dT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4LQ AMc(C2C8 c2c8, C2CF c2cf, InterfaceC75343ct interfaceC75343ct, int i) throws IOException {
        C3Ar c3Ar;
        GifImage gifImageNativeCreateFromNativeMemory;
        char c;
        int i2;
        int i3;
        int i4;
        C24750yX.A0G(c2cf, 0);
        C24750yX.A0G(c2c8, 3);
        C2D2 c2d2A02 = C2D2.A02(c2cf.A0C);
        C24750yX.A0C(c2d2A02);
        try {
            InputStream inputStreamA06 = c2cf.A06();
            try {
                if (inputStreamA06 != null) {
                    try {
                        byte[] bArr = new byte[256];
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        if (inputStreamA06.read(bArr, 0, 6) == -1) {
                            throw A00();
                        }
                        if ('G' != ((char) bArr[0]) || 'I' != ((char) bArr[1]) || 'F' != ((char) bArr[2]) || '8' != ((char) bArr[3]) || (('7' != (c = (char) bArr[4]) && '9' != c) || 'a' != ((char) bArr[5]))) {
                            throw AnonymousClass001.A0H("Illegal header for gif");
                        }
                        int i5 = inputStreamA06.read();
                        if (i5 != -1 && (i2 = inputStreamA06.read()) != -1) {
                            int i6 = i5 | (i2 << 8);
                            int i7 = inputStreamA06.read();
                            if (i7 != -1 && (i3 = inputStreamA06.read()) != -1) {
                                int i8 = i7 | (i3 << 8);
                                int i9 = inputStreamA06.read();
                                if (i9 == -1) {
                                    throw A00();
                                }
                                boolean z = (i9 & 128) != 0;
                                int i10 = 2 << (i9 & 7);
                                inputStreamA06.skip(2L);
                                if (z) {
                                    inputStreamA06.skip(i10 * 3);
                                }
                                int[] iArr = {0, 0};
                                while (true) {
                                    int i11 = inputStreamA06.read();
                                    if (i11 == -1) {
                                        throw A00();
                                    }
                                    if (i11 == 33) {
                                        int i12 = inputStreamA06.read();
                                        if (i12 == -1) {
                                            throw A00();
                                        }
                                        if (i12 == 1) {
                                            arrayListA0t.add(Arrays.copyOf(iArr, 2));
                                        } else {
                                            if (i12 == 249) {
                                                inputStreamA06.skip(1L);
                                                int i13 = inputStreamA06.read();
                                                if (i13 == -1) {
                                                    throw A00();
                                                }
                                                iArr[0] = (i13 & 28) >> 2;
                                                int i14 = inputStreamA06.read();
                                                if (i14 != -1 && (i4 = inputStreamA06.read()) != -1) {
                                                    int i15 = (i14 | (i4 << 8)) * 10;
                                                    iArr[1] = i15;
                                                    if (i15 == 0) {
                                                        iArr[1] = 100;
                                                    }
                                                    inputStreamA06.skip(2L);
                                                }
                                                throw A00();
                                            }
                                            if (i12 == 255) {
                                                int i16 = inputStreamA06.read();
                                                if (i16 == -1) {
                                                    throw A00();
                                                }
                                                int i17 = 0;
                                                if (i16 > 0) {
                                                    do {
                                                        int i18 = inputStreamA06.read(bArr, i17, i16 - i17);
                                                        if (i18 == -1) {
                                                            throw A00();
                                                        }
                                                        i17 += i18;
                                                    } while (i17 < i16);
                                                }
                                                char[] cArr = C67C.A00;
                                                int i19 = 0;
                                                while (cArr[i19] == ((char) bArr[i19])) {
                                                    i19++;
                                                    if (i19 >= 11) {
                                                        while (true) {
                                                            int i20 = inputStreamA06.read();
                                                            if (i20 == -1) {
                                                                throw A00();
                                                            }
                                                            int i21 = 0;
                                                            if (i20 > 0) {
                                                                do {
                                                                    int i22 = inputStreamA06.read(bArr, i21, i20 - i21);
                                                                    if (i22 == -1) {
                                                                        throw A00();
                                                                    }
                                                                    i21 += i22;
                                                                } while (i21 < i20);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        while (true) {
                                            int i23 = inputStreamA06.read();
                                            if (i23 == -1) {
                                                throw A00();
                                            }
                                            int i24 = 0;
                                            if (i23 > 0) {
                                                do {
                                                    int i25 = inputStreamA06.read(bArr, i24, i23 - i24);
                                                    if (i25 == -1) {
                                                        throw A00();
                                                    }
                                                    i24 += i25;
                                                } while (i24 < i23);
                                            }
                                        }
                                    } else if (i11 == 44) {
                                        arrayListA0t.add(Arrays.copyOf(iArr, 2));
                                        inputStreamA06.skip(8L);
                                        int i26 = inputStreamA06.read();
                                        if (i26 == -1) {
                                            throw A00();
                                        }
                                        if ((i26 & 128) != 0) {
                                            inputStreamA06.skip((2 << (i26 & 7)) * 3);
                                        }
                                        inputStreamA06.skip(1L);
                                        while (true) {
                                            int i27 = inputStreamA06.read();
                                            if (i27 == -1) {
                                                throw A00();
                                            }
                                            int i28 = 0;
                                            if (i27 > 0) {
                                                do {
                                                    int i29 = inputStreamA06.read(bArr, i28, i27 - i28);
                                                    if (i29 == -1) {
                                                        throw A00();
                                                    }
                                                    i28 += i29;
                                                } while (i28 < i27);
                                            }
                                        }
                                    } else {
                                        if (i11 != 59) {
                                            throw AnonymousClass001.A0H(AbstractC10760Rg.A0k("Unknown block header [", Integer.toHexString(i11), "]"));
                                        }
                                        if (i6 <= 0 || i8 <= 0) {
                                            final String strA0C = AbstractC10760Rg.A0C(i6, i8, "GIF invalid logical screen size: ", " x ");
                                            c3Ar = new C3Ar(strA0C) { // from class: X.32M
                                                {
                                                    C24750yX.A0G(strA0C, 1);
                                                    this.A01 = false;
                                                    this.A00 = strA0C;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                }
                                            };
                                        } else {
                                            int size = i6 * i8 * arrayListA0t.size();
                                            if (size > 100000000) {
                                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                                C18P.A1M("GIF too large: ", " x ", sbA0k, i6, i8);
                                                sbA0k.append(" x ");
                                                sbA0k.append(arrayListA0t.size());
                                                sbA0k.append(" frames = ");
                                                sbA0k.append(size);
                                                final String strA0e = AnonymousClass001.A0e(" pixels", sbA0k);
                                                c3Ar = new C3Ar(strA0e) { // from class: X.32M
                                                    {
                                                        C24750yX.A0G(strA0e, 1);
                                                        this.A01 = false;
                                                        this.A00 = strA0e;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    }
                                                };
                                            } else {
                                                inputStreamA06.close();
                                                c3Ar = new C3Ar() { // from class: X.5Gw
                                                    {
                                                        this.A01 = true;
                                                        this.A00 = null;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    }
                                                };
                                            }
                                        }
                                        inputStreamA06.close();
                                    }
                                }
                            }
                            throw A00();
                        }
                        throw A00();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            C0GM.A00(inputStreamA06, th);
                            throw th2;
                        }
                    }
                }
                final String str = "No input stream available";
                c3Ar = new C3Ar(str) { // from class: X.32M
                    {
                        C24750yX.A0G(str, 1);
                        this.A01 = false;
                        this.A00 = str;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                };
            } catch (Exception e) {
                final String strA1C = AbstractC10760Rg.A1C("Error parsing GIF: ", e);
                c3Ar = new C3Ar(strA1C) { // from class: X.32M
                    {
                        C24750yX.A0G(strA1C, 1);
                        this.A01 = false;
                        this.A00 = strA1C;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                };
            }
            if (!c3Ar.A01) {
                String str2 = c3Ar.A00;
                AbstractC17300kB.A06("GifImageDecoder", AbstractC10760Rg.A0Z("Image validation failed: ", str2));
                throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z("Invalid image: ", str2));
            }
            InterfaceC76753fy interfaceC76753fy = (InterfaceC76753fy) c2d2A02.A09();
            ByteBuffer byteBuffer = interfaceC76753fy.getByteBuffer();
            if (byteBuffer != null) {
                gifImageNativeCreateFromNativeMemory = GifImage.createFromByteBuffer(byteBuffer, c2c8);
            } else {
                long nativePtr = interfaceC76753fy.getNativePtr();
                int size2 = interfaceC76753fy.size();
                GifImage.ensure();
                C18N.A1T(AnonymousClass001.A1N((nativePtr > 0L ? 1 : (nativePtr == 0L ? 0 : -1))));
                gifImageNativeCreateFromNativeMemory = GifImage.nativeCreateFromNativeMemory(nativePtr, size2, c2c8.A00, c2c8.A09);
                gifImageNativeCreateFromNativeMemory.mDecodeBitmapConfig = c2c8.A02;
            }
            String str3 = c2cf.A09;
            Bitmap.Config config = c2c8.A02;
            C24750yX.A0B(config);
            C4FN c4fnA02 = A02(config, gifImageNativeCreateFromNativeMemory, c2c8, str3);
            c2d2A02.close();
            return c4fnA02;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                C0GM.A00(c2d2A02, th3);
                throw th4;
            }
        }
    }
}
