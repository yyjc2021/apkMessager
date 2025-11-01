package p000X;

/* renamed from: X.Omh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51207Omh {
    /* JADX WARN: Removed duplicated region for block: B:21:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C51208Omi A00(byte[] bArr) {
        long jRotateLeft;
        long jRotateLeft2;
        char c;
        long jRotateLeft3 = 0;
        int length = bArr.length;
        int i = (length / 16) * 16;
        C09710Mg c09710MgA08 = AbstractC066207a.A08(AbstractC066207a.A09(0, i), 16);
        int i2 = c09710MgA08.A00;
        int i3 = c09710MgA08.A01;
        int i4 = c09710MgA08.A02;
        if (i4 <= 0 ? !(i4 >= 0 || i3 > i2) : i2 <= i3) {
            jRotateLeft = 0;
            while (true) {
                long jA0J = AbstractC50867Og2.A0J(bArr, i2);
                long jA0J2 = AbstractC50867Og2.A0J(bArr, i2 + 8);
                jRotateLeft = ((Long.rotateLeft(jRotateLeft ^ (Long.rotateLeft(jA0J * (-8663945395140668459L), 31) * 5545529020109919103L), 27) + jRotateLeft3) * 5) + 1390208809;
                jRotateLeft3 = ((Long.rotateLeft(jRotateLeft3 ^ (Long.rotateLeft(jA0J2 * 5545529020109919103L, 33) * (-8663945395140668459L)), 31) + jRotateLeft) * 5) + 944331445;
                jRotateLeft2 = jRotateLeft3;
                if (i2 == i3) {
                    break;
                }
                i2 += i4;
            }
        } else {
            jRotateLeft = 0;
            jRotateLeft2 = 0;
        }
        int i5 = length - i;
        long j = 0;
        long j2 = i5 == 15 ? (bArr[i + 14] & 255) << 48 : 0L;
        if (i5 >= 14) {
            j2 ^= (bArr[i + 13] & 255) << 40;
        }
        if (i5 >= 13) {
            j2 ^= (bArr[i + 12] & 255) << 32;
        }
        if (i5 < 12) {
            if (i5 >= 11) {
            }
            if (i5 >= 10) {
                if (i5 < 9) {
                    c = '\b';
                    if (i5 < 8) {
                        if (i5 < 7) {
                            if (i5 < 6) {
                                if (i5 < 5) {
                                    if (i5 < 4) {
                                        if (i5 < 3) {
                                            if (i5 < 2) {
                                                if (i5 >= 1) {
                                                }
                                                long j3 = length;
                                                long j4 = jRotateLeft2 ^ j3;
                                                long j5 = (jRotateLeft ^ j3) + j4;
                                                long j6 = j4 + j5;
                                                long j7 = (j5 ^ (j5 >>> 33)) * (-49064778989728563L);
                                                long j8 = (j7 ^ (j7 >>> 33)) * (-4265267296055464877L);
                                                long j9 = (j6 ^ (j6 >>> 33)) * (-49064778989728563L);
                                                long j10 = (j9 ^ (j9 >>> 33)) * (-4265267296055464877L);
                                                long j11 = j10 ^ (j10 >>> 33);
                                                long j12 = (j8 ^ (j8 >>> 33)) + j11;
                                                return new C51208Omi(new C0U4[]{new C0U4(j12), new C0U4(j11 + j12)});
                                            }
                                            jRotateLeft ^= Long.rotateLeft(((bArr[i] & 255) ^ j) * (-8663945395140668459L), 31) * 5545529020109919103L;
                                            long j32 = length;
                                            long j42 = jRotateLeft2 ^ j32;
                                            long j52 = (jRotateLeft ^ j32) + j42;
                                            long j62 = j42 + j52;
                                            long j72 = (j52 ^ (j52 >>> 33)) * (-49064778989728563L);
                                            long j82 = (j72 ^ (j72 >>> 33)) * (-4265267296055464877L);
                                            long j92 = (j62 ^ (j62 >>> 33)) * (-49064778989728563L);
                                            long j102 = (j92 ^ (j92 >>> 33)) * (-4265267296055464877L);
                                            long j112 = j102 ^ (j102 >>> 33);
                                            long j122 = (j82 ^ (j82 >>> 33)) + j112;
                                            return new C51208Omi(new C0U4[]{new C0U4(j122), new C0U4(j112 + j122)});
                                        }
                                        j = ((bArr[i + 1] & 255) << c) ^ j;
                                        jRotateLeft ^= Long.rotateLeft(((bArr[i] & 255) ^ j) * (-8663945395140668459L), 31) * 5545529020109919103L;
                                        long j322 = length;
                                        long j422 = jRotateLeft2 ^ j322;
                                        long j522 = (jRotateLeft ^ j322) + j422;
                                        long j622 = j422 + j522;
                                        long j722 = (j522 ^ (j522 >>> 33)) * (-49064778989728563L);
                                        long j822 = (j722 ^ (j722 >>> 33)) * (-4265267296055464877L);
                                        long j922 = (j622 ^ (j622 >>> 33)) * (-49064778989728563L);
                                        long j1022 = (j922 ^ (j922 >>> 33)) * (-4265267296055464877L);
                                        long j1122 = j1022 ^ (j1022 >>> 33);
                                        long j1222 = (j822 ^ (j822 >>> 33)) + j1122;
                                        return new C51208Omi(new C0U4[]{new C0U4(j1222), new C0U4(j1122 + j1222)});
                                    }
                                    j = ((bArr[i + 2] & 255) << 16) ^ j;
                                    j = ((bArr[i + 1] & 255) << c) ^ j;
                                    jRotateLeft ^= Long.rotateLeft(((bArr[i] & 255) ^ j) * (-8663945395140668459L), 31) * 5545529020109919103L;
                                    long j3222 = length;
                                    long j4222 = jRotateLeft2 ^ j3222;
                                    long j5222 = (jRotateLeft ^ j3222) + j4222;
                                    long j6222 = j4222 + j5222;
                                    long j7222 = (j5222 ^ (j5222 >>> 33)) * (-49064778989728563L);
                                    long j8222 = (j7222 ^ (j7222 >>> 33)) * (-4265267296055464877L);
                                    long j9222 = (j6222 ^ (j6222 >>> 33)) * (-49064778989728563L);
                                    long j10222 = (j9222 ^ (j9222 >>> 33)) * (-4265267296055464877L);
                                    long j11222 = j10222 ^ (j10222 >>> 33);
                                    long j12222 = (j8222 ^ (j8222 >>> 33)) + j11222;
                                    return new C51208Omi(new C0U4[]{new C0U4(j12222), new C0U4(j11222 + j12222)});
                                }
                                j = ((bArr[i + 3] & 255) << 24) ^ j;
                                j = ((bArr[i + 2] & 255) << 16) ^ j;
                                j = ((bArr[i + 1] & 255) << c) ^ j;
                                jRotateLeft ^= Long.rotateLeft(((bArr[i] & 255) ^ j) * (-8663945395140668459L), 31) * 5545529020109919103L;
                                long j32222 = length;
                                long j42222 = jRotateLeft2 ^ j32222;
                                long j52222 = (jRotateLeft ^ j32222) + j42222;
                                long j62222 = j42222 + j52222;
                                long j72222 = (j52222 ^ (j52222 >>> 33)) * (-49064778989728563L);
                                long j82222 = (j72222 ^ (j72222 >>> 33)) * (-4265267296055464877L);
                                long j92222 = (j62222 ^ (j62222 >>> 33)) * (-49064778989728563L);
                                long j102222 = (j92222 ^ (j92222 >>> 33)) * (-4265267296055464877L);
                                long j112222 = j102222 ^ (j102222 >>> 33);
                                long j122222 = (j82222 ^ (j82222 >>> 33)) + j112222;
                                return new C51208Omi(new C0U4[]{new C0U4(j122222), new C0U4(j112222 + j122222)});
                            }
                            j = ((bArr[i + 4] & 255) << 32) ^ j;
                            j = ((bArr[i + 3] & 255) << 24) ^ j;
                            j = ((bArr[i + 2] & 255) << 16) ^ j;
                            j = ((bArr[i + 1] & 255) << c) ^ j;
                            jRotateLeft ^= Long.rotateLeft(((bArr[i] & 255) ^ j) * (-8663945395140668459L), 31) * 5545529020109919103L;
                            long j322222 = length;
                            long j422222 = jRotateLeft2 ^ j322222;
                            long j522222 = (jRotateLeft ^ j322222) + j422222;
                            long j622222 = j422222 + j522222;
                            long j722222 = (j522222 ^ (j522222 >>> 33)) * (-49064778989728563L);
                            long j822222 = (j722222 ^ (j722222 >>> 33)) * (-4265267296055464877L);
                            long j922222 = (j622222 ^ (j622222 >>> 33)) * (-49064778989728563L);
                            long j1022222 = (j922222 ^ (j922222 >>> 33)) * (-4265267296055464877L);
                            long j1122222 = j1022222 ^ (j1022222 >>> 33);
                            long j1222222 = (j822222 ^ (j822222 >>> 33)) + j1122222;
                            return new C51208Omi(new C0U4[]{new C0U4(j1222222), new C0U4(j1122222 + j1222222)});
                        }
                        j = ((bArr[i + 5] & 255) << 40) ^ j;
                        j = ((bArr[i + 4] & 255) << 32) ^ j;
                        j = ((bArr[i + 3] & 255) << 24) ^ j;
                        j = ((bArr[i + 2] & 255) << 16) ^ j;
                        j = ((bArr[i + 1] & 255) << c) ^ j;
                        jRotateLeft ^= Long.rotateLeft(((bArr[i] & 255) ^ j) * (-8663945395140668459L), 31) * 5545529020109919103L;
                        long j3222222 = length;
                        long j4222222 = jRotateLeft2 ^ j3222222;
                        long j5222222 = (jRotateLeft ^ j3222222) + j4222222;
                        long j6222222 = j4222222 + j5222222;
                        long j7222222 = (j5222222 ^ (j5222222 >>> 33)) * (-49064778989728563L);
                        long j8222222 = (j7222222 ^ (j7222222 >>> 33)) * (-4265267296055464877L);
                        long j9222222 = (j6222222 ^ (j6222222 >>> 33)) * (-49064778989728563L);
                        long j10222222 = (j9222222 ^ (j9222222 >>> 33)) * (-4265267296055464877L);
                        long j11222222 = j10222222 ^ (j10222222 >>> 33);
                        long j12222222 = (j8222222 ^ (j8222222 >>> 33)) + j11222222;
                        return new C51208Omi(new C0U4[]{new C0U4(j12222222), new C0U4(j11222222 + j12222222)});
                    }
                    j = ((bArr[i + 6] & 255) << 48) ^ j;
                    j = ((bArr[i + 5] & 255) << 40) ^ j;
                    j = ((bArr[i + 4] & 255) << 32) ^ j;
                    j = ((bArr[i + 3] & 255) << 24) ^ j;
                    j = ((bArr[i + 2] & 255) << 16) ^ j;
                    j = ((bArr[i + 1] & 255) << c) ^ j;
                    jRotateLeft ^= Long.rotateLeft(((bArr[i] & 255) ^ j) * (-8663945395140668459L), 31) * 5545529020109919103L;
                    long j32222222 = length;
                    long j42222222 = jRotateLeft2 ^ j32222222;
                    long j52222222 = (jRotateLeft ^ j32222222) + j42222222;
                    long j62222222 = j42222222 + j52222222;
                    long j72222222 = (j52222222 ^ (j52222222 >>> 33)) * (-49064778989728563L);
                    long j82222222 = (j72222222 ^ (j72222222 >>> 33)) * (-4265267296055464877L);
                    long j92222222 = (j62222222 ^ (j62222222 >>> 33)) * (-49064778989728563L);
                    long j102222222 = (j92222222 ^ (j92222222 >>> 33)) * (-4265267296055464877L);
                    long j112222222 = j102222222 ^ (j102222222 >>> 33);
                    long j122222222 = (j82222222 ^ (j82222222 >>> 33)) + j112222222;
                    return new C51208Omi(new C0U4[]{new C0U4(j122222222), new C0U4(j112222222 + j122222222)});
                }
                j = (bArr[i + 7] & 255) << 56;
                j = ((bArr[i + 6] & 255) << 48) ^ j;
                j = ((bArr[i + 5] & 255) << 40) ^ j;
                j = ((bArr[i + 4] & 255) << 32) ^ j;
                j = ((bArr[i + 3] & 255) << 24) ^ j;
                j = ((bArr[i + 2] & 255) << 16) ^ j;
                j = ((bArr[i + 1] & 255) << c) ^ j;
                jRotateLeft ^= Long.rotateLeft(((bArr[i] & 255) ^ j) * (-8663945395140668459L), 31) * 5545529020109919103L;
                long j322222222 = length;
                long j422222222 = jRotateLeft2 ^ j322222222;
                long j522222222 = (jRotateLeft ^ j322222222) + j422222222;
                long j622222222 = j422222222 + j522222222;
                long j722222222 = (j522222222 ^ (j522222222 >>> 33)) * (-49064778989728563L);
                long j822222222 = (j722222222 ^ (j722222222 >>> 33)) * (-4265267296055464877L);
                long j922222222 = (j622222222 ^ (j622222222 >>> 33)) * (-49064778989728563L);
                long j1022222222 = (j922222222 ^ (j922222222 >>> 33)) * (-4265267296055464877L);
                long j1122222222 = j1022222222 ^ (j1022222222 >>> 33);
                long j1222222222 = (j822222222 ^ (j822222222 >>> 33)) + j1122222222;
                return new C51208Omi(new C0U4[]{new C0U4(j1222222222), new C0U4(j1122222222 + j1222222222)});
            }
            j2 ^= (bArr[i + 9] & 255) << 8;
            c = '\b';
            jRotateLeft2 = jRotateLeft3 ^ (Long.rotateLeft((j2 ^ (bArr[i + 8] & 255)) * 5545529020109919103L, 33) * (-8663945395140668459L));
            j = (bArr[i + 7] & 255) << 56;
            j = ((bArr[i + 6] & 255) << 48) ^ j;
            j = ((bArr[i + 5] & 255) << 40) ^ j;
            j = ((bArr[i + 4] & 255) << 32) ^ j;
            j = ((bArr[i + 3] & 255) << 24) ^ j;
            j = ((bArr[i + 2] & 255) << 16) ^ j;
            j = ((bArr[i + 1] & 255) << c) ^ j;
            jRotateLeft ^= Long.rotateLeft(((bArr[i] & 255) ^ j) * (-8663945395140668459L), 31) * 5545529020109919103L;
            long j3222222222 = length;
            long j4222222222 = jRotateLeft2 ^ j3222222222;
            long j5222222222 = (jRotateLeft ^ j3222222222) + j4222222222;
            long j6222222222 = j4222222222 + j5222222222;
            long j7222222222 = (j5222222222 ^ (j5222222222 >>> 33)) * (-49064778989728563L);
            long j8222222222 = (j7222222222 ^ (j7222222222 >>> 33)) * (-4265267296055464877L);
            long j9222222222 = (j6222222222 ^ (j6222222222 >>> 33)) * (-49064778989728563L);
            long j10222222222 = (j9222222222 ^ (j9222222222 >>> 33)) * (-4265267296055464877L);
            long j11222222222 = j10222222222 ^ (j10222222222 >>> 33);
            long j12222222222 = (j8222222222 ^ (j8222222222 >>> 33)) + j11222222222;
            return new C51208Omi(new C0U4[]{new C0U4(j12222222222), new C0U4(j11222222222 + j12222222222)});
        }
        j2 ^= (bArr[i + 11] & 255) << 24;
        j2 ^= (bArr[i + 10] & 255) << 16;
        if (i5 >= 10) {
        }
        c = '\b';
        jRotateLeft2 = jRotateLeft3 ^ (Long.rotateLeft((j2 ^ (bArr[i + 8] & 255)) * 5545529020109919103L, 33) * (-8663945395140668459L));
        j = (bArr[i + 7] & 255) << 56;
        j = ((bArr[i + 6] & 255) << 48) ^ j;
        j = ((bArr[i + 5] & 255) << 40) ^ j;
        j = ((bArr[i + 4] & 255) << 32) ^ j;
        j = ((bArr[i + 3] & 255) << 24) ^ j;
        j = ((bArr[i + 2] & 255) << 16) ^ j;
        j = ((bArr[i + 1] & 255) << c) ^ j;
        jRotateLeft ^= Long.rotateLeft(((bArr[i] & 255) ^ j) * (-8663945395140668459L), 31) * 5545529020109919103L;
        long j32222222222 = length;
        long j42222222222 = jRotateLeft2 ^ j32222222222;
        long j52222222222 = (jRotateLeft ^ j32222222222) + j42222222222;
        long j62222222222 = j42222222222 + j52222222222;
        long j72222222222 = (j52222222222 ^ (j52222222222 >>> 33)) * (-49064778989728563L);
        long j82222222222 = (j72222222222 ^ (j72222222222 >>> 33)) * (-4265267296055464877L);
        long j92222222222 = (j62222222222 ^ (j62222222222 >>> 33)) * (-49064778989728563L);
        long j102222222222 = (j92222222222 ^ (j92222222222 >>> 33)) * (-4265267296055464877L);
        long j112222222222 = j102222222222 ^ (j102222222222 >>> 33);
        long j122222222222 = (j82222222222 ^ (j82222222222 >>> 33)) + j112222222222;
        return new C51208Omi(new C0U4[]{new C0U4(j122222222222), new C0U4(j112222222222 + j122222222222)});
    }
}
