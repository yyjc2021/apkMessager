package com.facebook.cameracore.mediapipeline.services.messagechannel.implementation;

import com.facebook.jni.HybridData;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p000X.AbstractC22357AkI;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC76803hP;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C199589bz;
import p000X.C24750yX;
import p000X.C53624QTu;
import p000X.C8F1;
import p000X.QNV;

/* loaded from: classes10.dex */
public final class ServiceMessageDataSourceHybrid {
    public final QNV dataSource;
    public final HybridData mHybridData;

    public ServiceMessageDataSourceHybrid(QNV qnv) {
        C24750yX.A0G(qnv, 1);
        this.dataSource = qnv;
        this.mHybridData = initHybrid();
    }

    public static void A00(char[] cArr, byte b, byte b2, byte b3, int i) {
        if (b2 > -65 || (b != -32 ? !(b != -19 || b2 < -96) : b2 < -96) || b3 > -65) {
            throw AnonymousClass001.A0L("Invalid UTF-8");
        }
        cArr[i] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
    }

    private final native HybridData initHybrid();

    public final void didReceiveFromXplat(int i, byte[] bArr) {
        String strA0J;
        short s;
        QNV qnv = this.dataSource;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        C199589bz c199589bz = qnv.A02;
        if (c199589bz != null) {
            if (C53624QTu.A00 == null) {
                C53624QTu.A00 = new C53624QTu();
            }
            byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
            int i2 = byteBufferWrap.getInt(byteBufferWrap.position()) + byteBufferWrap.position();
            int i3 = i2 - byteBufferWrap.getInt(i2);
            short s2 = byteBufferWrap.getShort(i3);
            C8F1 c8f1 = c199589bz.A00;
            if (4 < s2 && (s = byteBufferWrap.getShort(i3 + 4)) != 0) {
                int i4 = s + i2;
                int i5 = i4 + byteBufferWrap.getInt(i4);
                int i6 = byteBufferWrap.getInt(i5);
                int i7 = i5 + 4;
                if (!byteBufferWrap.hasArray()) {
                    if ((i7 | i6 | ((byteBufferWrap.limit() - i7) - i6)) < 0) {
                        throw AbstractC50866Og1.A0g("buffer limit=%d, index=%d, limit=%d", AbstractC44815L6u.A1Z(Integer.valueOf(byteBufferWrap.limit()), i7, i6));
                    }
                    int i8 = i7 + i6;
                    char[] cArr = new char[i6];
                    int i9 = 0;
                    while (i7 < i8) {
                        byte b = byteBufferWrap.get(i7);
                        if (b < 0) {
                            break;
                        }
                        i7++;
                        cArr[i9] = (char) b;
                        i9++;
                    }
                    while (true) {
                        int i10 = i9;
                        if (i7 >= i8) {
                            strA0J = AbstractC76803hP.A0J(cArr, 0, i9);
                            break;
                        }
                        int i11 = i7 + 1;
                        byte b2 = byteBufferWrap.get(i7);
                        if (b2 >= 0) {
                            i9++;
                            cArr[i10] = (char) b2;
                            while (i11 < i8) {
                                byte b3 = byteBufferWrap.get(i11);
                                if (b3 < 0) {
                                    break;
                                }
                                i11++;
                                cArr[i9] = (char) b3;
                                i9++;
                            }
                            i7 = i11;
                        } else if (AbstractC22357AkI.A1W(b2, -32)) {
                            if (i11 >= i8) {
                                throw AnonymousClass001.A0L("Invalid UTF-8");
                            }
                            i7 = i11 + 1;
                            byte b4 = byteBufferWrap.get(i11);
                            i9++;
                            if (b2 < -62) {
                                throw AnonymousClass001.A0L(AbstractC93724aA.A00(260));
                            }
                            if (b4 > -65) {
                                throw AnonymousClass001.A0L(AbstractC93724aA.A00(261));
                            }
                            cArr[i10] = (char) (((b2 & 31) << 6) | (b4 & 63));
                        } else if (b2 < -16) {
                            if (i11 >= i8 - 1) {
                                throw AnonymousClass001.A0L("Invalid UTF-8");
                            }
                            int i12 = i11 + 1;
                            i7 = i12 + 1;
                            i9++;
                            A00(cArr, b2, byteBufferWrap.get(i11), byteBufferWrap.get(i12), i10);
                        } else {
                            if (i11 >= i8 - 2) {
                                throw AnonymousClass001.A0L("Invalid UTF-8");
                            }
                            int i13 = i11 + 1;
                            byte b5 = byteBufferWrap.get(i11);
                            int i14 = i13 + 1;
                            byte b6 = byteBufferWrap.get(i13);
                            i7 = i14 + 1;
                            byte b7 = byteBufferWrap.get(i14);
                            int i15 = i9 + 1;
                            if (b5 > -65 || AbstractC50864Ofz.A03(b2, b5) != 0 || b6 > -65 || b7 > -65) {
                                break;
                            }
                            AbstractC50865Og0.A1G(AbstractC50865Og0.A04(b2, b5, b6), b7 & 63, cArr, i9);
                            i9 = i15 + 1;
                        }
                    }
                    throw AnonymousClass001.A0L("Invalid UTF-8");
                }
                byte[] bArrArray = byteBufferWrap.array();
                int iArrayOffset = byteBufferWrap.arrayOffset() + i7;
                int length = bArrArray.length;
                if ((iArrayOffset | i6 | ((length - iArrayOffset) - i6)) < 0) {
                    throw AbstractC50866Og1.A0g("buffer length=%d, index=%d, size=%d", AbstractC44815L6u.A1Z(Integer.valueOf(length), iArrayOffset, i6));
                }
                int i16 = iArrayOffset + i6;
                char[] cArr2 = new char[i6];
                int i17 = 0;
                while (iArrayOffset < i16) {
                    byte b8 = bArrArray[iArrayOffset];
                    if (b8 < 0) {
                        break;
                    }
                    iArrayOffset++;
                    cArr2[i17] = (char) b8;
                    i17++;
                }
                while (true) {
                    int i18 = i17;
                    if (iArrayOffset >= i16) {
                        strA0J = AbstractC76803hP.A0J(cArr2, 0, i17);
                        break;
                    }
                    int i19 = iArrayOffset + 1;
                    byte b9 = bArrArray[iArrayOffset];
                    if (b9 >= 0) {
                        i17++;
                        cArr2[i18] = (char) b9;
                        while (i19 < i16) {
                            byte b10 = bArrArray[i19];
                            if (b10 < 0) {
                                break;
                            }
                            i19++;
                            cArr2[i17] = (char) b10;
                            i17++;
                        }
                        iArrayOffset = i19;
                    } else if (AbstractC22357AkI.A1W(b9, -32)) {
                        if (i19 >= i16) {
                            throw AnonymousClass001.A0L("Invalid UTF-8");
                        }
                        iArrayOffset = i19 + 1;
                        byte b11 = bArrArray[i19];
                        i17++;
                        if (b9 < -62) {
                            throw AnonymousClass001.A0L(AbstractC93724aA.A00(260));
                        }
                        if (b11 > -65) {
                            throw AnonymousClass001.A0L(AbstractC93724aA.A00(261));
                        }
                        cArr2[i18] = (char) (((b9 & 31) << 6) | (b11 & 63));
                    } else if (b9 < -16) {
                        if (i19 >= i16 - 1) {
                            throw AnonymousClass001.A0L("Invalid UTF-8");
                        }
                        int i20 = i19 + 1;
                        iArrayOffset = i20 + 1;
                        i17++;
                        A00(cArr2, b9, bArrArray[i19], bArrArray[i20], i18);
                    } else {
                        if (i19 >= i16 - 2) {
                            throw AnonymousClass001.A0L("Invalid UTF-8");
                        }
                        int i21 = i19 + 1;
                        byte b12 = bArrArray[i19];
                        int i22 = i21 + 1;
                        byte b13 = bArrArray[i21];
                        iArrayOffset = i22 + 1;
                        byte b14 = bArrArray[i22];
                        int i23 = i17 + 1;
                        if (b12 > -65 || AbstractC50864Ofz.A03(b9, b12) != 0 || b13 > -65 || b14 > -65) {
                            break;
                        }
                        AbstractC50865Og0.A1G(AbstractC50865Og0.A04(b9, b12, b13), b14 & 63, cArr2, i17);
                        i17 = i23 + 1;
                    }
                }
                throw AnonymousClass001.A0L("Invalid UTF-8");
            }
            strA0J = null;
            IOException iOExceptionA0H = AnonymousClass001.A0H(strA0J);
            short s3 = 6 < s2 ? byteBufferWrap.getShort(i3 + 6) : (short) 0;
            boolean z = false;
            if (s3 != 0 && byteBufferWrap.get(s3 + i2) != 0) {
                z = true;
            }
            c8f1.A00(Boolean.valueOf(z), iOExceptionA0H);
        }
    }

    public native void didReceiveMessageFromPlatform(int i, ByteBuffer byteBuffer, int i2);

    public native void setConfiguration(int i, ByteBuffer byteBuffer, int i2);
}
