package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.Base64;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* renamed from: X.5ML, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5ML {
    public static final Map A00 = AnonymousClass001.A0w();
    public static final Set A03 = AnonymousClass001.A0x();
    public static final byte[] A02 = {80, 75, 3, 4};
    public static final byte[] A01 = {31, -117, 8};

    public static C5NP A00(Context context, String str, String str2) throws IOException {
        Object objA03;
        Object objA032;
        if (str2 != null && (objA032 = C5MM.A01.A00.A03(str2)) != null) {
            return new C5NP(objA032);
        }
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            if (str2 != null && (objA03 = C5MM.A01.A00.A03(str2)) != null) {
                return new C5NP(objA03);
            }
            try {
                C5MW c5mw = new C5MW(C5MS.A02(inputStreamOpen));
                return A06(c5mw, A02).booleanValue() ? A02(context, str2, null, null, new ZipInputStream(new PdC(c5mw))) : A06(c5mw, A01).booleanValue() ? A04(new GZIPInputStream(new PdC(c5mw)), str2, null, null) : A03(new C111855Mc(c5mw), str2, null, null, true);
            } catch (IOException e) {
                return new C5NP((Throwable) e);
            }
        } catch (IOException e2) {
            return new C5NP((Throwable) e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x0393 A[Catch: IOException -> 0x0494, NotFoundException -> 0x04e3, TryCatch #1 {IOException -> 0x0494, blocks: (B:16:0x0081, B:18:0x00c3, B:19:0x00ca, B:21:0x00ea, B:23:0x00f2, B:31:0x0105, B:33:0x010d, B:34:0x0112, B:36:0x011a, B:40:0x0126, B:42:0x012e, B:49:0x013f, B:51:0x0147, B:52:0x014c, B:54:0x0154, B:56:0x0166, B:58:0x017a, B:61:0x0183, B:63:0x0187, B:66:0x0196, B:68:0x019c, B:71:0x01a5, B:73:0x01a9, B:82:0x01c2, B:96:0x0214, B:176:0x03ee, B:87:0x01d1, B:175:0x03e8, B:97:0x021c, B:90:0x01e0, B:92:0x01e4, B:98:0x0222, B:93:0x01f5, B:95:0x01f9, B:99:0x0228, B:143:0x0322, B:145:0x0334, B:146:0x0338, B:148:0x033e, B:150:0x0344, B:151:0x0348, B:163:0x0393, B:154:0x035f, B:100:0x022e, B:101:0x024f, B:103:0x025c, B:105:0x0263, B:107:0x0269, B:110:0x0276, B:112:0x027e, B:114:0x0285, B:116:0x028b, B:124:0x02a2, B:138:0x0300, B:129:0x02b3, B:139:0x0308, B:140:0x0310, B:132:0x02c2, B:134:0x02c6, B:141:0x0316, B:135:0x02db, B:137:0x02df, B:142:0x031c, B:155:0x0362, B:164:0x0399, B:166:0x03a1, B:168:0x03ad, B:170:0x03b1, B:171:0x03b8, B:173:0x03be, B:174:0x03da, B:179:0x03f3, B:181:0x03fb, B:184:0x040c, B:185:0x0410, B:187:0x0451, B:189:0x045d), top: B:212:0x0081, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0451 A[Catch: IOException -> 0x0494, NotFoundException -> 0x04e3, TryCatch #1 {IOException -> 0x0494, blocks: (B:16:0x0081, B:18:0x00c3, B:19:0x00ca, B:21:0x00ea, B:23:0x00f2, B:31:0x0105, B:33:0x010d, B:34:0x0112, B:36:0x011a, B:40:0x0126, B:42:0x012e, B:49:0x013f, B:51:0x0147, B:52:0x014c, B:54:0x0154, B:56:0x0166, B:58:0x017a, B:61:0x0183, B:63:0x0187, B:66:0x0196, B:68:0x019c, B:71:0x01a5, B:73:0x01a9, B:82:0x01c2, B:96:0x0214, B:176:0x03ee, B:87:0x01d1, B:175:0x03e8, B:97:0x021c, B:90:0x01e0, B:92:0x01e4, B:98:0x0222, B:93:0x01f5, B:95:0x01f9, B:99:0x0228, B:143:0x0322, B:145:0x0334, B:146:0x0338, B:148:0x033e, B:150:0x0344, B:151:0x0348, B:163:0x0393, B:154:0x035f, B:100:0x022e, B:101:0x024f, B:103:0x025c, B:105:0x0263, B:107:0x0269, B:110:0x0276, B:112:0x027e, B:114:0x0285, B:116:0x028b, B:124:0x02a2, B:138:0x0300, B:129:0x02b3, B:139:0x0308, B:140:0x0310, B:132:0x02c2, B:134:0x02c6, B:141:0x0316, B:135:0x02db, B:137:0x02df, B:142:0x031c, B:155:0x0362, B:164:0x0399, B:166:0x03a1, B:168:0x03ad, B:170:0x03b1, B:171:0x03b8, B:173:0x03be, B:174:0x03da, B:179:0x03f3, B:181:0x03fb, B:184:0x040c, B:185:0x0410, B:187:0x0451, B:189:0x045d), top: B:212:0x0081, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0463 A[Catch: NotFoundException -> 0x04e3, TRY_ENTER, TryCatch #2 {NotFoundException -> 0x04e3, blocks: (B:9:0x0028, B:12:0x0068, B:15:0x007c, B:16:0x0081, B:18:0x00c3, B:19:0x00ca, B:21:0x00ea, B:23:0x00f2, B:31:0x0105, B:33:0x010d, B:34:0x0112, B:36:0x011a, B:40:0x0126, B:42:0x012e, B:49:0x013f, B:51:0x0147, B:52:0x014c, B:54:0x0154, B:56:0x0166, B:58:0x017a, B:61:0x0183, B:63:0x0187, B:66:0x0196, B:68:0x019c, B:71:0x01a5, B:73:0x01a9, B:82:0x01c2, B:96:0x0214, B:176:0x03ee, B:87:0x01d1, B:175:0x03e8, B:97:0x021c, B:90:0x01e0, B:92:0x01e4, B:98:0x0222, B:93:0x01f5, B:95:0x01f9, B:99:0x0228, B:143:0x0322, B:145:0x0334, B:146:0x0338, B:148:0x033e, B:150:0x0344, B:151:0x0348, B:163:0x0393, B:154:0x035f, B:100:0x022e, B:101:0x024f, B:103:0x025c, B:105:0x0263, B:107:0x0269, B:110:0x0276, B:112:0x027e, B:114:0x0285, B:116:0x028b, B:124:0x02a2, B:138:0x0300, B:129:0x02b3, B:139:0x0308, B:140:0x0310, B:132:0x02c2, B:134:0x02c6, B:141:0x0316, B:135:0x02db, B:137:0x02df, B:142:0x031c, B:155:0x0362, B:164:0x0399, B:166:0x03a1, B:168:0x03ad, B:170:0x03b1, B:171:0x03b8, B:173:0x03be, B:174:0x03da, B:179:0x03f3, B:181:0x03fb, B:184:0x040c, B:185:0x0410, B:187:0x0451, B:189:0x045d, B:196:0x049a, B:190:0x0463, B:195:0x0495, B:191:0x0469, B:193:0x047e, B:198:0x04a0, B:200:0x04ac, B:205:0x04d6, B:203:0x04c8, B:13:0x0070), top: B:213:0x0028, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C5NP A01(Context context, String str, String str2, String str3, int i) throws Resources.NotFoundException, IOException {
        C5NP c5npA02;
        float f;
        float f2;
        float f3;
        Object objA03;
        short s;
        int i2;
        char[] cArr;
        int i3;
        List listA0t;
        int iA01;
        byte b;
        byte b2;
        short s2;
        short s3;
        short s4;
        short s5;
        Object objA032;
        if (str != null && (objA032 = C5MM.A01.A00.A03(str)) != null) {
            return new C5NP(objA032);
        }
        C5MJ c5mj = (C5MJ) AbstractC272018e.A05(82585);
        AbstractC93744aC.A17(context);
        try {
            c5mj.A07(str2, str3);
            int iA00 = C5MJ.A00(str2, str3);
            C5MJ.A01(c5mj).markerPoint(564401758, iA00, "read_start");
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i);
            C5MJ.A01(c5mj).markerPoint(564401758, iA00, "read_end");
            String resourceEntryName = context.getResources().getResourceEntryName(i);
            int iLastIndexOf = resourceEntryName.lastIndexOf("_");
            if ((iLastIndexOf == -1 ? "" : resourceEntryName.substring(iLastIndexOf + "_".length())).equals("flatbuffer")) {
                c5mj.A06(str2, str3);
                try {
                    byte[] bArr = new byte[inputStreamOpenRawResource.available()];
                    inputStreamOpenRawResource.read(bArr);
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                    C24750yX.A0G(byteBufferWrap, 0);
                    float fA00 = AbstractC111935Mk.A00();
                    AnonymousClass033 anonymousClass033 = new AnonymousClass033(10);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    HashMap mapA0w = AnonymousClass001.A0w();
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    HashMap mapA0w3 = AnonymousClass001.A0w();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    C0AF c0af = new C0AF(10);
                    C111875Me c111875Me = new C111875Me();
                    if (C157697aT.A00 == null) {
                        C157697aT.A00 = new C157697aT();
                    }
                    byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                    int i4 = byteBufferWrap.getInt(byteBufferWrap.position()) + byteBufferWrap.position();
                    int i5 = i4 - byteBufferWrap.getInt(i4);
                    short s6 = byteBufferWrap.getShort(i5);
                    float f4 = (12 >= s6 || (s5 = byteBufferWrap.getShort(i5 + 12)) == 0) ? 0.0f : byteBufferWrap.getFloat(s5 + i4);
                    if (14 >= s6 || (s4 = byteBufferWrap.getShort(i5 + 14)) == 0) {
                        f = 0.0f;
                        if (6 < s6) {
                        }
                        float f5 = (8 < s6 || (s3 = byteBufferWrap.getShort(i5 + 8)) == 0) ? 0.0f : byteBufferWrap.getFloat(s3 + i4);
                        if (10 < s6 || (s2 = byteBufferWrap.getShort(i5 + 10)) == 0) {
                            f3 = 0.0f;
                            if (4 < s6) {
                            }
                            Rect rect = new Rect(0, 0, (int) (f4 * fA00), (int) (f * fA00));
                            float fA002 = AbstractC111935Mk.A00();
                            c111875Me.A05 = rect;
                            c111875Me.A03 = f2;
                            c111875Me.A00 = f5;
                            c111875Me.A01 = f3;
                            c111875Me.A08 = arrayListA0t;
                            c111875Me.A06 = anonymousClass033;
                            c111875Me.A0C = mapA0w;
                            c111875Me.A0B = mapA0w2;
                            c111875Me.A02 = fA002;
                            c111875Me.A07 = c0af;
                            c111875Me.A0A = mapA0w3;
                            c111875Me.A09 = arrayListA0t2;
                            c5npA02 = (str == null || (objA03 = C5MM.A01.A00.A03(str)) == null) ? new C5NP(c111875Me) : new C5NP(objA03);
                        } else {
                            f3 = byteBufferWrap.getFloat(s2 + i4);
                        }
                        short s7 = byteBufferWrap.getShort(i5 + 4);
                        if (s7 != 0) {
                            int i6 = s7 + i4;
                            int i7 = i6 + byteBufferWrap.getInt(i6);
                            int i8 = byteBufferWrap.getInt(i7);
                            int i9 = i7 + 4;
                            if (byteBufferWrap.hasArray()) {
                                byte[] bArrArray = byteBufferWrap.array();
                                int iArrayOffset = byteBufferWrap.arrayOffset() + i9;
                                int length = bArrArray.length;
                                i2 = 1;
                                if ((iArrayOffset | i8 | ((length - iArrayOffset) - i8)) < 0) {
                                    throw new ArrayIndexOutOfBoundsException(String.format(AbstractC50862Ofx.A00(203), Integer.valueOf(length), Integer.valueOf(iArrayOffset), Integer.valueOf(i8)));
                                }
                                int i10 = iArrayOffset + i8;
                                cArr = new char[i8];
                                i3 = 0;
                                while (iArrayOffset < i10 && (b2 = bArrArray[iArrayOffset]) >= 0) {
                                    iArrayOffset++;
                                    cArr[i3] = (char) b2;
                                    i3++;
                                }
                                while (true) {
                                    int i11 = i3;
                                    if (iArrayOffset >= i10) {
                                        break;
                                    }
                                    int i12 = iArrayOffset + 1;
                                    byte b3 = bArrArray[iArrayOffset];
                                    if (b3 >= 0) {
                                        i3++;
                                        cArr[i11] = (char) b3;
                                        while (i12 < i10 && (b = bArrArray[i12]) >= 0) {
                                            i12++;
                                            cArr[i3] = (char) b;
                                            i3++;
                                        }
                                        iArrayOffset = i12;
                                    } else if (b3 < -32) {
                                        if (i12 >= i10) {
                                            throw AnonymousClass001.A0L("Invalid UTF-8");
                                        }
                                        iArrayOffset = i12 + 1;
                                        byte b4 = bArrArray[i12];
                                        i3++;
                                        if (b3 < -62) {
                                            throw AnonymousClass001.A0L("Invalid UTF-8: Illegal leading byte in 2 bytes utf");
                                        }
                                        if (b4 > -65) {
                                            throw AnonymousClass001.A0L("Invalid UTF-8: Illegal trailing byte in 2 bytes utf");
                                        }
                                        cArr[i11] = (char) (((b3 & 31) << 6) | (b4 & 63));
                                    } else if (b3 < -16) {
                                        if (i12 >= i10 - 1) {
                                            throw AnonymousClass001.A0L("Invalid UTF-8");
                                        }
                                        int i13 = i12 + 1;
                                        iArrayOffset = i13 + 1;
                                        i3++;
                                        A0A(cArr, b3, bArrArray[i12], bArrArray[i13], i11);
                                    } else {
                                        if (i12 >= i10 - 2) {
                                            throw AnonymousClass001.A0L("Invalid UTF-8");
                                        }
                                        int i14 = i12 + 1;
                                        byte b5 = bArrArray[i12];
                                        int i15 = i14 + 1;
                                        byte b6 = bArrArray[i14];
                                        iArrayOffset = i15 + 1;
                                        A09(cArr, b3, b5, b6, bArrArray[i15], i3);
                                        i3 = i3 + 1 + 1;
                                    }
                                }
                            } else {
                                i2 = 1;
                                if ((i9 | i8 | ((byteBufferWrap.limit() - i9) - i8)) < 0) {
                                    throw new ArrayIndexOutOfBoundsException(String.format(AbstractC50862Ofx.A00(204), Integer.valueOf(byteBufferWrap.limit()), Integer.valueOf(i9), Integer.valueOf(i8)));
                                }
                                int i16 = i9 + i8;
                                cArr = new char[i8];
                                i3 = 0;
                                while (i9 < i16) {
                                    byte b7 = byteBufferWrap.get(i9);
                                    if (b7 < 0) {
                                        break;
                                    }
                                    i9++;
                                    cArr[i3] = (char) b7;
                                    i3++;
                                }
                                while (true) {
                                    int i17 = i3;
                                    if (i9 >= i16) {
                                        break;
                                    }
                                    int i18 = i9 + 1;
                                    byte b8 = byteBufferWrap.get(i9);
                                    if (b8 >= 0) {
                                        i3++;
                                        cArr[i17] = (char) b8;
                                        while (i18 < i16) {
                                            byte b9 = byteBufferWrap.get(i18);
                                            if (b9 < 0) {
                                                break;
                                            }
                                            i18++;
                                            cArr[i3] = (char) b9;
                                            i3++;
                                        }
                                        i9 = i18;
                                    } else if (b8 < -32) {
                                        if (i18 >= i16) {
                                            throw AnonymousClass001.A0L("Invalid UTF-8");
                                        }
                                        i9 = i18 + 1;
                                        byte b10 = byteBufferWrap.get(i18);
                                        i3++;
                                        if (b8 < -62) {
                                            throw AnonymousClass001.A0L("Invalid UTF-8: Illegal leading byte in 2 bytes utf");
                                        }
                                        if (b10 > -65) {
                                            throw AnonymousClass001.A0L("Invalid UTF-8: Illegal trailing byte in 2 bytes utf");
                                        }
                                        cArr[i17] = (char) (((b8 & 31) << 6) | (b10 & 63));
                                    } else if (b8 < -16) {
                                        if (i18 >= i16 - 1) {
                                            throw AnonymousClass001.A0L("Invalid UTF-8");
                                        }
                                        int i19 = i18 + 1;
                                        i9 = i19 + 1;
                                        i3++;
                                        A0A(cArr, b8, byteBufferWrap.get(i18), byteBufferWrap.get(i19), i17);
                                    } else {
                                        if (i18 >= i16 - 2) {
                                            throw AnonymousClass001.A0L("Invalid UTF-8");
                                        }
                                        int i20 = i18 + 1;
                                        byte b11 = byteBufferWrap.get(i18);
                                        int i21 = i20 + 1;
                                        byte b12 = byteBufferWrap.get(i20);
                                        i9 = i21 + 1;
                                        A09(cArr, b8, b11, b12, byteBufferWrap.get(i21), i3);
                                        i3 = i3 + 1 + 1;
                                    }
                                }
                            }
                            List listA0x = AbstractC93744aC.A0x(new String(cArr, 0, i3), "\\.", 0);
                            if (listA0x.isEmpty()) {
                                listA0t = C17700kr.A00;
                                String[] strArrA1b = C18N.A1b(listA0t, 0);
                                iA01 = AbstractC93734aB.A01(0, strArrA1b);
                                int iA012 = AbstractC93734aB.A01(i2, strArrA1b);
                                int iA013 = AbstractC93734aB.A01(2, strArrA1b);
                                if (iA01 >= 4) {
                                    c111875Me.A02("Lottie only supports bodymovin >= 4.4.0");
                                }
                            } else {
                                ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                                while (listIteratorA0z.hasPrevious()) {
                                    if (C18P.A09(listIteratorA0z) != 0) {
                                        listA0t = C18P.A0t(listA0x, listIteratorA0z);
                                        break;
                                    }
                                }
                                listA0t = C17700kr.A00;
                                String[] strArrA1b2 = C18N.A1b(listA0t, 0);
                                iA01 = AbstractC93734aB.A01(0, strArrA1b2);
                                int iA0122 = AbstractC93734aB.A01(i2, strArrA1b2);
                                int iA0132 = AbstractC93734aB.A01(2, strArrA1b2);
                                if (iA01 >= 4 || (iA01 <= 4 && (iA0122 < 4 || (iA0122 <= 4 && iA0132 < 0)))) {
                                    c111875Me.A02("Lottie only supports bodymovin >= 4.4.0");
                                }
                            }
                        }
                        if (16 < s6) {
                            int i22 = i5 + 16;
                            short s8 = byteBufferWrap.getShort(i22);
                            if (s8 != 0) {
                                int i23 = s8 + i4;
                                if (0 < byteBufferWrap.getInt(i23 + byteBufferWrap.getInt(i23))) {
                                    if (C157697aT.A00 == null) {
                                        C157697aT.A00 = new C157697aT();
                                    }
                                    short s9 = byteBufferWrap.getShort(i22);
                                    if (s9 == 0) {
                                        throw new IndexOutOfBoundsException(AbstractC10760Rg.A0i("Index out of range: ", ", vector layers is empty", 0));
                                    }
                                    int i24 = s9 + i4;
                                    int i25 = i24 + byteBufferWrap.getInt(i24) + 4;
                                    int i26 = i25 + byteBufferWrap.getInt(i25);
                                    byteBufferWrap.getShort(i26 - byteBufferWrap.getInt(i26));
                                    throw AnonymousClass001.A0q("Not implemented yet");
                                }
                            }
                            if (18 < s6 && (s = byteBufferWrap.getShort(i5 + 18)) != 0) {
                                int i27 = s + i4;
                                for (long j = 0; j < byteBufferWrap.getInt(i27 + byteBufferWrap.getInt(i27)); j++) {
                                }
                            }
                        }
                        Rect rect2 = new Rect(0, 0, (int) (f4 * fA00), (int) (f * fA00));
                        float fA0022 = AbstractC111935Mk.A00();
                        c111875Me.A05 = rect2;
                        c111875Me.A03 = f2;
                        c111875Me.A00 = f5;
                        c111875Me.A01 = f3;
                        c111875Me.A08 = arrayListA0t;
                        c111875Me.A06 = anonymousClass033;
                        c111875Me.A0C = mapA0w;
                        c111875Me.A0B = mapA0w2;
                        c111875Me.A02 = fA0022;
                        c111875Me.A07 = c0af;
                        c111875Me.A0A = mapA0w3;
                        c111875Me.A09 = arrayListA0t2;
                        if (str == null) {
                        }
                    } else {
                        f = byteBufferWrap.getFloat(s4 + i4);
                    }
                    short s10 = byteBufferWrap.getShort(i5 + 6);
                    f2 = s10 != 0 ? byteBufferWrap.getFloat(s10 + i4) : 0.0f;
                    if (8 < s6) {
                        if (10 < s6) {
                            f3 = 0.0f;
                            if (4 < s6) {
                            }
                            Rect rect22 = new Rect(0, 0, (int) (f4 * fA00), (int) (f * fA00));
                            float fA00222 = AbstractC111935Mk.A00();
                            c111875Me.A05 = rect22;
                            c111875Me.A03 = f2;
                            c111875Me.A00 = f5;
                            c111875Me.A01 = f3;
                            c111875Me.A08 = arrayListA0t;
                            c111875Me.A06 = anonymousClass033;
                            c111875Me.A0C = mapA0w;
                            c111875Me.A0B = mapA0w2;
                            c111875Me.A02 = fA00222;
                            c111875Me.A07 = c0af;
                            c111875Me.A0A = mapA0w3;
                            c111875Me.A09 = arrayListA0t2;
                            if (str == null) {
                            }
                        }
                    }
                } catch (IOException e) {
                    c5npA02 = new C5NP((Throwable) e);
                }
            } else {
                C5MW c5mw = new C5MW(C5MS.A02(inputStreamOpenRawResource));
                if (!A06(c5mw, A02).booleanValue()) {
                    if (!A06(c5mw, A01).booleanValue()) {
                        return A03(new C111855Mc(c5mw), str, str2, str3, true);
                    }
                    try {
                        c5mj.A06(str2, str3);
                        C5NP c5npA04 = A04(new GZIPInputStream(new PdC(c5mw)), str, str2, str3);
                        c5mj.A05(str2, str3);
                        return c5npA04;
                    } catch (IOException e2) {
                        C5MJ.A01(c5mj).markerEnd(564401758, iA00, (short) 3);
                        return new C5NP((Throwable) e2);
                    }
                }
                c5mj.A06(str2, str3);
                c5npA02 = A02(context, str, str2, str3, new ZipInputStream(new PdC(c5mw)));
            }
            c5mj.A05(str2, str3);
            return c5npA02;
        } catch (Resources.NotFoundException e3) {
            C5MJ.A01(c5mj).markerEnd(564401758, C5MJ.A00(str2, str3), (short) 3);
            return new C5NP((Throwable) e3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0237 A[Catch: all -> 0x0250, TryCatch #1 {all -> 0x0250, blocks: (B:2:0x0000, B:4:0x000d, B:6:0x0019, B:7:0x0020, B:10:0x0029, B:12:0x0036, B:14:0x0043, B:16:0x004f, B:17:0x0069, B:18:0x006e, B:21:0x0078, B:23:0x0080, B:25:0x0088, B:27:0x0094, B:29:0x009c, B:31:0x00a4, B:53:0x0102, B:55:0x010c, B:56:0x011b, B:52:0x00f5, B:57:0x0120, B:58:0x0131, B:60:0x0138, B:61:0x0145, B:62:0x0149, B:64:0x014f, B:65:0x015f, B:67:0x0165, B:69:0x0173, B:70:0x0184, B:71:0x0188, B:73:0x018e, B:74:0x0199, B:76:0x019f, B:78:0x01b1, B:80:0x01bd, B:81:0x01cd, B:83:0x01d3, B:84:0x01db, B:86:0x01e1, B:88:0x01e9, B:90:0x01ff, B:93:0x020a, B:94:0x0218, B:96:0x021f, B:98:0x022b, B:100:0x0237, B:101:0x023e, B:103:0x0245), top: B:112:0x0000, inners: #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0131 A[Catch: IOException -> 0x0244, all -> 0x0250, TryCatch #4 {IOException -> 0x0244, blocks: (B:4:0x000d, B:6:0x0019, B:7:0x0020, B:10:0x0029, B:12:0x0036, B:14:0x0043, B:16:0x004f, B:17:0x0069, B:18:0x006e, B:21:0x0078, B:23:0x0080, B:25:0x0088, B:27:0x0094, B:29:0x009c, B:31:0x00a4, B:53:0x0102, B:55:0x010c, B:56:0x011b, B:52:0x00f5, B:57:0x0120, B:58:0x0131), top: B:116:0x000d, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020 A[Catch: IOException -> 0x0244, all -> 0x0250, TryCatch #4 {IOException -> 0x0244, blocks: (B:4:0x000d, B:6:0x0019, B:7:0x0020, B:10:0x0029, B:12:0x0036, B:14:0x0043, B:16:0x004f, B:17:0x0069, B:18:0x006e, B:21:0x0078, B:23:0x0080, B:25:0x0088, B:27:0x0094, B:29:0x009c, B:31:0x00a4, B:53:0x0102, B:55:0x010c, B:56:0x011b, B:52:0x00f5, B:57:0x0120, B:58:0x0131), top: B:116:0x000d, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C5NP A02(Context context, String str, String str2, String str3, ZipInputStream zipInputStream) throws IOException {
        C5NP c5np;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        try {
            HashMap mapA0w = AnonymousClass001.A0w();
            HashMap mapA0w2 = AnonymousClass001.A0w();
            if (str != null) {
                try {
                    C111875Me c111875Me = (C111875Me) C5MM.A01.A00.A03(str);
                    if (c111875Me != null) {
                        c5np = new C5NP(c111875Me);
                    } else {
                        ZipEntry nextEntry = zipInputStream.getNextEntry();
                        C111875Me c111875Me2 = null;
                        while (nextEntry != null) {
                            String name = nextEntry.getName();
                            if (name.contains("__MACOSX") || nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                                zipInputStream.closeEntry();
                            } else if (nextEntry.getName().contains(".json")) {
                                c111875Me2 = (C111875Me) A03(new C111855Mc(new C5MW(C5MS.A02(zipInputStream))), null, str2, str3, false).A00;
                            } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(AbstractC50862Ofx.A00(12))) {
                                String[] strArrSplit = name.split("/");
                                mapA0w.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                            } else if (name.contains(".ttf") || name.contains(".otf")) {
                                String[] strArrSplit2 = name.split("/");
                                String str4 = strArrSplit2[strArrSplit2.length - 1];
                                String str5 = str4.split("\\.")[0];
                                File fileA0F = AnonymousClass001.A0F(context.getCacheDir(), str4);
                                try {
                                    fileOutputStream = new FileOutputStream(fileA0F);
                                    try {
                                        fileOutputStream2 = new FileOutputStream(fileA0F);
                                    } finally {
                                    }
                                } catch (Throwable th) {
                                    QSc.A01(AbstractC10760Rg.A12("Unable to save font ", str5, " to the temporary file: ", str4, ". "), th);
                                }
                                try {
                                    byte[] bArr = new byte[4096];
                                    while (true) {
                                        int i = zipInputStream.read(bArr);
                                        if (i == -1) {
                                            break;
                                        }
                                        fileOutputStream2.write(bArr, 0, i);
                                    }
                                    fileOutputStream2.flush();
                                    fileOutputStream2.close();
                                    fileOutputStream.close();
                                    Typeface typefaceCreateFromFile = Typeface.createFromFile(fileA0F);
                                    if (!fileA0F.delete()) {
                                        QSc.A00(AbstractC10760Rg.A0k("Failed to delete temp font file ", fileA0F.getAbsolutePath(), "."));
                                    }
                                    mapA0w2.put(str5, typefaceCreateFromFile);
                                } catch (Throwable th2) {
                                    try {
                                        fileOutputStream2.close();
                                    } catch (Throwable th3) {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                                    }
                                    throw th2;
                                }
                            }
                            nextEntry = zipInputStream.getNextEntry();
                        }
                        if (c111875Me2 == null) {
                            c5np = new C5NP((Throwable) AnonymousClass001.A0L("Unable to parse composition"));
                        } else {
                            Iterator itA10 = AnonymousClass001.A10(mapA0w);
                            while (itA10.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                String strA0j = AnonymousClass001.A0j(entryA13);
                                Iterator itA0u = C18O.A0u(c111875Me2.A01());
                                while (true) {
                                    if (itA0u.hasNext()) {
                                        C7Z2 c7z2 = (C7Z2) itA0u.next();
                                        if (c7z2.A04.equals(strA0j)) {
                                            c7z2.A02 = AbstractC111935Mk.A02((Bitmap) entryA13.getValue(), c7z2.A01, c7z2.A00);
                                            break;
                                        }
                                    }
                                }
                            }
                            Iterator itA102 = AnonymousClass001.A10(mapA0w2);
                            while (itA102.hasNext()) {
                                Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                                Iterator itA0u2 = C18O.A0u(c111875Me2.A0A);
                                boolean z = false;
                                while (itA0u2.hasNext()) {
                                    C52525Pos c52525Pos = (C52525Pos) itA0u2.next();
                                    if (c52525Pos.A01.equals(entryA132.getKey())) {
                                        c52525Pos.A00 = (Typeface) entryA132.getValue();
                                        z = true;
                                    }
                                }
                                if (!z) {
                                    QSc.A00(AbstractC10760Rg.A0k("Parsed font for ", AnonymousClass001.A0j(entryA132), " however it was not found in the animation."));
                                }
                            }
                            if (mapA0w.isEmpty()) {
                                Iterator itA12 = AnonymousClass001.A12(c111875Me2.A01());
                                while (itA12.hasNext()) {
                                    C7Z2 c7z22 = (C7Z2) C18P.A0g(itA12);
                                    if (c7z22 != null) {
                                        String str6 = c7z22.A04;
                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                        options.inScaled = true;
                                        options.inDensity = 160;
                                        if (str6.startsWith("data:") && str6.indexOf("base64,") > 0) {
                                            try {
                                                byte[] bArrDecode = Base64.decode(str6.substring(str6.indexOf(44) + 1), 0);
                                                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                                                if (bitmapDecodeByteArray != null) {
                                                    c7z22.A02 = AbstractC111935Mk.A02(bitmapDecodeByteArray, c7z22.A01, c7z22.A00);
                                                }
                                            } catch (IllegalArgumentException e) {
                                                QSc.A01(AbstractC50862Ofx.A00(221), e);
                                            }
                                        }
                                    }
                                    c5np = null;
                                }
                                if (str != null) {
                                    C5MM.A01.A00.A05(str, c111875Me2);
                                }
                                c5np = new C5NP(c111875Me2);
                            } else {
                                if (str != null) {
                                }
                                c5np = new C5NP(c111875Me2);
                            }
                        }
                    }
                } catch (IOException e2) {
                    c5np = new C5NP((Throwable) e2);
                }
            }
            return c5np;
        } finally {
            AbstractC111935Mk.A04(zipInputStream);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0014 A[Catch: Exception -> 0x0036, all -> 0x0042, TryCatch #1 {Exception -> 0x0036, blocks: (B:3:0x0002, B:5:0x000e, B:6:0x0014, B:8:0x0029, B:9:0x0030), top: B:20:0x0002, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C5NP A03(C7BF c7bf, String str, String str2, String str3, boolean z) throws IOException {
        C5NP c5np;
        try {
            if (str != null) {
                try {
                    C111875Me c111875Me = (C111875Me) C5MM.A01.A00.A03(str);
                    if (c111875Me != null) {
                        c5np = new C5NP(c111875Me);
                    } else {
                        C5MJ c5mj = (C5MJ) AbstractC272018e.A05(82585);
                        c5mj.A06(str2, str3);
                        C111875Me c111875MeA00 = AbstractC111885Mf.A00(c7bf);
                        c5mj.A05(str2, str3);
                        if (str != null) {
                            C5MM.A01.A00.A05(str, c111875MeA00);
                        }
                        c5np = new C5NP(c111875MeA00);
                    }
                } catch (Exception e) {
                    c5np = new C5NP((Throwable) e);
                }
            }
            return c5np;
        } finally {
            if (z) {
                AbstractC111935Mk.A04(c7bf);
            }
        }
    }

    public static C5NP A04(InputStream inputStream, String str, String str2, String str3) {
        return A03(new C111855Mc(new C5MW(C5MS.A02(inputStream))), str, str2, str3, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C5MN A05(Runnable runnable, String str, Callable callable) {
        C5MN c5mn;
        if (str == null) {
            c5mn = new C5MN(callable, false);
            if (str != null) {
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                c5mn.A03(new C22495AmZ(str, atomicBoolean, 0));
                c5mn.A02(new C22495AmZ(str, atomicBoolean, 1));
                if (!atomicBoolean.get()) {
                    Map map = A00;
                    map.put(str, c5mn);
                    if (map.size() == 1) {
                        A08();
                        return c5mn;
                    }
                }
            }
        } else {
            Object objA03 = C5MM.A01.A00.A03(str);
            c5mn = objA03 != null ? new C5MN(objA03) : null;
            Map map2 = A00;
            if (map2.containsKey(str)) {
                c5mn = (C5MN) map2.get(str);
            }
            if (c5mn != null) {
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
        return c5mn;
    }

    public static Boolean A06(InterfaceC56221RyP interfaceC56221RyP, byte[] bArr) {
        try {
            InterfaceC56221RyP interfaceC56221RyPCgp = interfaceC56221RyP.Cgp();
            for (byte b : bArr) {
                if (interfaceC56221RyPCgp.readByte() != b) {
                    return false;
                }
            }
            interfaceC56221RyPCgp.close();
            return AnonymousClass001.A0K();
        } catch (Exception | NoSuchMethodError unused) {
            return false;
        }
    }

    public static String A07(Context context, int i) {
        return AbstractC10760Rg.A0h("rawRes", (context.getResources().getConfiguration().uiMode & 48) == 32 ? "_night_" : "_day_", i);
    }

    public static void A08() {
        ArrayList arrayList = new ArrayList(A03);
        if (0 < arrayList.size()) {
            arrayList.get(0);
            throw AnonymousClass001.A0R(AbstractC50862Ofx.A00(259));
        }
    }

    public static void A09(char[] cArr, byte b, byte b2, byte b3, byte b4, int i) {
        if (b2 > -65 || (((b << 28) + (b2 + 112)) >> 30) != 0 || b3 > -65 || b4 > -65) {
            throw AnonymousClass001.A0L("Invalid UTF-8");
        }
        int i2 = ((b & 7) << 18) | ((b2 & 63) << 12) | ((b3 & 63) << 6) | (b4 & 63);
        cArr[i] = (char) ((i2 >>> 10) + 55232);
        cArr[i + 1] = (char) ((i2 & 1023) + 56320);
    }

    public static void A0A(char[] cArr, byte b, byte b2, byte b3, int i) {
        if (b2 > -65 || (b != -32 ? !(b != -19 || b2 < -96) : b2 < -96) || b3 > -65) {
            throw AnonymousClass001.A0L("Invalid UTF-8");
        }
        cArr[i] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
    }
}
