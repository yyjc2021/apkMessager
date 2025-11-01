package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.util.Log;
import com.facebook.common.dextricks.DexStoreUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* renamed from: X.0Hv */
/* loaded from: classes.dex */
public abstract class AbstractC08990Hv {
    public static final InterfaceC12290Yc A00 = new InterfaceC12290Yc() { // from class: X.0Hw
        @Override // p000X.InterfaceC12290Yc
        public void CQX(int i, Object obj) {
        }
    };
    public static final InterfaceC12290Yc A01 = new InterfaceC12290Yc() { // from class: X.0Hx
        @Override // p000X.InterfaceC12290Yc
        public void CQX(int i, Object obj) {
            String str;
            switch (i) {
                case 1:
                    str = "RESULT_INSTALL_SUCCESS";
                    break;
                case 2:
                    str = "RESULT_ALREADY_INSTALLED";
                    break;
                case 3:
                    str = "RESULT_UNSUPPORTED_ART_VERSION";
                    break;
                case 4:
                    str = "RESULT_NOT_WRITABLE";
                    break;
                case 5:
                    str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                    break;
                case 6:
                    str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                    break;
                case 7:
                    str = "RESULT_IO_EXCEPTION";
                    break;
                case 8:
                    str = "RESULT_PARSE_EXCEPTION";
                    break;
                case 9:
                default:
                    str = "";
                    break;
                case 10:
                    str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                    break;
                case 11:
                    str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                    break;
            }
            if (i == 6 || i == 7 || i == 8) {
                Log.e("ProfileInstaller", str, (Throwable) obj);
            }
        }
    };

    public static byte[] A02(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    public static void A01(PackageInfo packageInfo, File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:323:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x043d A[Catch: all -> 0x04ea, PHI: r12
      0x043d: PHI (r12v7 byte[]) = (r12v6 byte[]), (r12v8 byte[]) binds: [B:421:0x0339, B:435:0x03bc] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #5 {all -> 0x04ea, blocks: (B:336:0x00b1, B:338:0x00c1, B:345:0x0127, B:354:0x0174, B:388:0x0270, B:389:0x028c, B:391:0x0292, B:392:0x02a0, B:397:0x02ae, B:399:0x02ba, B:400:0x02ca, B:402:0x02db, B:401:0x02ce, B:403:0x02e0, B:405:0x02e6, B:465:0x04cf, B:468:0x04e9, B:419:0x032e, B:420:0x0333, B:422:0x033b, B:424:0x0343, B:426:0x034d, B:427:0x038c, B:429:0x0392, B:430:0x03a4, B:432:0x03aa, B:433:0x03b3, B:434:0x03b6, B:436:0x03be, B:438:0x03c6, B:440:0x03cf, B:441:0x0409, B:443:0x040f, B:444:0x041c, B:446:0x0422, B:447:0x042b, B:448:0x042e, B:450:0x043d, B:452:0x0443, B:453:0x046f, B:457:0x047f, B:459:0x0491, B:462:0x04ae, B:464:0x04b4, B:467:0x04d9, B:461:0x049b, B:409:0x0302, B:413:0x0315, B:417:0x0328, B:356:0x0185, B:357:0x0192, B:359:0x0198, B:360:0x01aa, B:376:0x021a, B:378:0x0229, B:407:0x0300, B:384:0x025b, B:385:0x0260, B:387:0x0267, B:406:0x02f4), top: B:555:0x00b1, inners: #6, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0509  */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v24, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r1v32, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r1v33, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v38, types: [java.util.Map$Entry] */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v60 */
    /* JADX WARN: Type inference failed for: r1v61 */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r1v7, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(Context context, InterfaceC12290Yc interfaceC12290Yc, Executor executor, boolean z) {
        byte[] bArr;
        InterfaceC12290Yc interfaceC12290Yc2;
        int i;
        ?? byteArrayOutputStream;
        long j;
        int length;
        long length2;
        DataInputStream dataInputStream;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        boolean z2 = false;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        dataInputStream = new DataInputStream(new FileInputStream(file));
                    } catch (IOException unused) {
                    }
                    try {
                        long j2 = dataInputStream.readLong();
                        dataInputStream.close();
                        if (j2 != packageInfo.lastUpdateTime) {
                            context.getPackageName();
                            C0YX c0yx = new C0YX(assets, interfaceC12290Yc, new File(new File("/data/misc/profiles/cur/0", packageName), DexStoreUtils.BASELINE_PROFILE_NAME), name, executor);
                            File file2 = c0yx.A05;
                            if (file2.exists()) {
                                if (!file2.canWrite()) {
                                    C0YX.A01(c0yx, null, 4);
                                } else {
                                    c0yx.A00 = true;
                                    C0YX c0yxA04 = c0yx.A04();
                                    C0YY[] c0yyArr = c0yxA04.A02;
                                    ?? byteArray = c0yxA04.A07;
                                    if (c0yyArr != null) {
                                        if (c0yxA04.A00) {
                                            try {
                                                byteArrayOutputStream = new ByteArrayOutputStream();
                                            } catch (IOException e) {
                                                e = e;
                                                interfaceC12290Yc2 = c0yxA04.A04;
                                                i = 7;
                                                interfaceC12290Yc2.CQX(i, e);
                                                c0yxA04.A02 = null;
                                                bArr = c0yxA04.A01;
                                                if (bArr != null) {
                                                }
                                                AbstractC09860Na.A00(context, z2);
                                            } catch (IllegalStateException e2) {
                                                e = e2;
                                                interfaceC12290Yc2 = c0yxA04.A04;
                                                i = 8;
                                                interfaceC12290Yc2.CQX(i, e);
                                                c0yxA04.A02 = null;
                                                bArr = c0yxA04.A01;
                                                if (bArr != null) {
                                                }
                                                AbstractC09860Na.A00(context, z2);
                                            }
                                            try {
                                                byteArrayOutputStream.write(C0Yg.A00);
                                                byteArrayOutputStream.write(byteArray);
                                                byte[] bArr2 = C0Yh.A06;
                                                if (Arrays.equals((byte[]) byteArray, bArr2)) {
                                                    try {
                                                        byteArray = 3;
                                                        ArrayList arrayList = new ArrayList(3);
                                                        ArrayList arrayList2 = new ArrayList(3);
                                                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                                        int i2 = 2;
                                                        try {
                                                            int length3 = c0yyArr.length;
                                                            C0YZ.A00(byteArrayOutputStream2, 2, length3);
                                                            for (C0YY c0yy : c0yyArr) {
                                                                C0YZ.A00(byteArrayOutputStream2, 4, c0yy.A05);
                                                                C0YZ.A00(byteArrayOutputStream2, 4, c0yy.A01);
                                                                C0YZ.A00(byteArrayOutputStream2, 4, c0yy.A04);
                                                                String strA00 = C0Yg.A00(c0yy.A06, c0yy.A07, bArr2);
                                                                Charset charset = StandardCharsets.UTF_8;
                                                                int length4 = strA00.getBytes(charset).length;
                                                                C0YZ.A00(byteArrayOutputStream2, 2, length4);
                                                                i2 = i2 + 4 + 4 + 4 + 2 + length4;
                                                                byteArrayOutputStream2.write(strA00.getBytes(charset));
                                                            }
                                                            byteArray = byteArrayOutputStream2.toByteArray();
                                                            int length5 = byteArray.length;
                                                            if (i2 == length5) {
                                                                C0Yi c0Yi = new C0Yi(byteArray, false, C0RG.A00);
                                                                byteArrayOutputStream2.close();
                                                                arrayList.add(c0Yi);
                                                                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                                                                int i3 = 0;
                                                                for (int i4 = 0; i4 < length3; i4++) {
                                                                    try {
                                                                        C0YY c0yy2 = c0yyArr[i4];
                                                                        C0YZ.A00(byteArrayOutputStream3, 2, i4);
                                                                        C0YZ.A00(byteArrayOutputStream3, 2, c0yy2.A00);
                                                                        i3 = i3 + 2 + 2 + (c0yy2.A00 * 2);
                                                                        int[] iArr = c0yy2.A02;
                                                                        int length6 = iArr.length;
                                                                        int i5 = 0;
                                                                        int i6 = 0;
                                                                        while (i5 < length6) {
                                                                            int i7 = iArr[i5];
                                                                            C0YZ.A00(byteArrayOutputStream3, 2, i7 - i6);
                                                                            i5++;
                                                                            i6 = i7;
                                                                        }
                                                                    } catch (Throwable th) {
                                                                        byteArrayOutputStream3.close();
                                                                        throw th;
                                                                    }
                                                                }
                                                                byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
                                                                int length7 = byteArray2.length;
                                                                if (i3 == length7) {
                                                                    C0Yi c0Yi2 = new C0Yi(byteArray2, true, C0RG.A0C);
                                                                    byteArrayOutputStream3.close();
                                                                    arrayList.add(c0Yi2);
                                                                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                                                                    int i8 = 0;
                                                                    for (int i9 = 0; i9 < length3; i9++) {
                                                                        try {
                                                                            C0YY c0yy3 = c0yyArr[i9];
                                                                            it = c0yy3.A08.entrySet().iterator();
                                                                            int iIntValue = 0;
                                                                            while (it.hasNext()) {
                                                                                iIntValue |= ((Integer) ((Map.Entry) it.next()).getValue()).intValue();
                                                                            }
                                                                            ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                                                                            try {
                                                                                try {
                                                                                    int i10 = c0yy3.A04;
                                                                                    byte[] bArr3 = new byte[((((Integer.bitCount(iIntValue & (-2)) * i10) + 8) - 1) & (-8)) / 8];
                                                                                    for (?? it : c0yy3.A08.entrySet()) {
                                                                                        int iIntValue2 = ((Integer) it.getKey()).intValue();
                                                                                        int iIntValue3 = ((Integer) it.getValue()).intValue();
                                                                                        int i11 = 0;
                                                                                        for (int i12 = 1; i12 <= 4; i12 <<= 1) {
                                                                                            it = it;
                                                                                            if (i12 != 1) {
                                                                                                it = it;
                                                                                                if ((i12 & iIntValue) != 0) {
                                                                                                    int i13 = it;
                                                                                                    if ((i12 & iIntValue3) == i12) {
                                                                                                        int i14 = (i10 * i11) + iIntValue2;
                                                                                                        int i15 = i14 / 8;
                                                                                                        bArr3[i15] = (byte) ((1 << (i14 % 8)) | bArr3[i15]);
                                                                                                        i13 = i15;
                                                                                                    }
                                                                                                    i11++;
                                                                                                    it = i13;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    byteArrayOutputStream5.write(bArr3);
                                                                                    byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                                                                                    byteArrayOutputStream5.close();
                                                                                    ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                                                                                    try {
                                                                                        C0Yg.A02(c0yy3, byteArrayOutputStream6);
                                                                                        byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                                                                                        byteArrayOutputStream6.close();
                                                                                        C0YZ.A00(byteArrayOutputStream4, 2, i9);
                                                                                        int length8 = byteArray3.length + 2 + byteArray4.length;
                                                                                        C0YZ.A00(byteArrayOutputStream4, 4, length8);
                                                                                        C0YZ.A00(byteArrayOutputStream4, 2, iIntValue);
                                                                                        byteArrayOutputStream4.write(byteArray3);
                                                                                        byteArrayOutputStream4.write(byteArray4);
                                                                                        i8 = i8 + 2 + 4 + length8;
                                                                                    } catch (Throwable th2) {
                                                                                        byteArrayOutputStream6.close();
                                                                                        throw th2;
                                                                                    }
                                                                                } catch (Throwable th3) {
                                                                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(it, th3);
                                                                                    throw it;
                                                                                }
                                                                            } catch (Throwable th4) {
                                                                                byteArrayOutputStream5.close();
                                                                                throw th4;
                                                                            }
                                                                        } catch (Throwable th5) {
                                                                            byteArrayOutputStream4.close();
                                                                            throw th5;
                                                                        }
                                                                    }
                                                                    byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
                                                                    int length9 = byteArray5.length;
                                                                    if (i8 == length9) {
                                                                        C0Yi c0Yi3 = new C0Yi(byteArray5, true, C0RG.A0N);
                                                                        byteArrayOutputStream4.close();
                                                                        arrayList.add(c0Yi3);
                                                                        long size = 12 + (arrayList.size() * 16);
                                                                        C0YZ.A00(byteArrayOutputStream, 4, arrayList.size());
                                                                        for (int i16 = 0; i16 < arrayList.size(); i16++) {
                                                                            C0Yi c0Yi4 = (C0Yi) arrayList.get(i16);
                                                                            switch (c0Yi4.A00.intValue()) {
                                                                                case 0:
                                                                                    j = 0;
                                                                                    break;
                                                                                case 1:
                                                                                    j = 1;
                                                                                    break;
                                                                                case 2:
                                                                                    j = 2;
                                                                                    break;
                                                                                default:
                                                                                    j = 3;
                                                                                    break;
                                                                            }
                                                                            C0YZ.A00(byteArrayOutputStream, 4, j);
                                                                            C0YZ.A00(byteArrayOutputStream, 4, size);
                                                                            boolean z3 = c0Yi4.A01;
                                                                            byte[] bArr4 = c0Yi4.A02;
                                                                            if (z3) {
                                                                                length2 = bArr4.length;
                                                                                byte[] bArrA02 = A02(bArr4);
                                                                                arrayList2.add(bArrA02);
                                                                                length = bArrA02.length;
                                                                                C0YZ.A00(byteArrayOutputStream, 4, length);
                                                                            } else {
                                                                                arrayList2.add(bArr4);
                                                                                length = bArr4.length;
                                                                                C0YZ.A00(byteArrayOutputStream, 4, length);
                                                                                length2 = 0;
                                                                            }
                                                                            C0YZ.A00(byteArrayOutputStream, 4, length2);
                                                                            size += length;
                                                                        }
                                                                        for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                                                                            byteArrayOutputStream.write((byte[]) arrayList2.get(i17));
                                                                        }
                                                                    } else {
                                                                        throw AnonymousClass001.A0P(AbstractC10760Rg.A0C(i8, length9, "Expected size ", ", does not match actual size "));
                                                                    }
                                                                } else {
                                                                    throw AnonymousClass001.A0P(AbstractC10760Rg.A0C(i3, length7, "Expected size ", ", does not match actual size "));
                                                                }
                                                            } else {
                                                                throw AnonymousClass001.A0P(AbstractC10760Rg.A0C(i2, length5, "Expected size ", ", does not match actual size "));
                                                            }
                                                        } catch (Throwable th6) {
                                                            byteArrayOutputStream2.close();
                                                            throw th6;
                                                        }
                                                    } catch (Throwable th7) {
                                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(byteArray, th7);
                                                        throw byteArray;
                                                    }
                                                } else {
                                                    byte[] bArr5 = C0Yh.A05;
                                                    if (!Arrays.equals((byte[]) byteArray, bArr5)) {
                                                        byte[] bArr6 = C0Yh.A03;
                                                        if (Arrays.equals((byte[]) byteArray, bArr6)) {
                                                            C0YZ.A00(byteArrayOutputStream, 1, c0yyArr.length);
                                                            for (C0YY c0yy4 : c0yyArr) {
                                                                int size2 = c0yy4.A08.size() * 4;
                                                                String strA002 = C0Yg.A00(c0yy4.A06, c0yy4.A07, bArr6);
                                                                Charset charset2 = StandardCharsets.UTF_8;
                                                                C0YZ.A00(byteArrayOutputStream, 2, strA002.getBytes(charset2).length);
                                                                C0YZ.A00(byteArrayOutputStream, 2, c0yy4.A02.length);
                                                                C0YZ.A00(byteArrayOutputStream, 4, size2);
                                                                C0YZ.A00(byteArrayOutputStream, 4, c0yy4.A05);
                                                                byteArrayOutputStream.write(strA002.getBytes(charset2));
                                                                Iterator it2 = c0yy4.A08.keySet().iterator();
                                                                while (it2.hasNext()) {
                                                                    C0YZ.A00(byteArrayOutputStream, 2, AnonymousClass001.A02(it2.next()));
                                                                    C0YZ.A00(byteArrayOutputStream, 2, 0L);
                                                                }
                                                                int length10 = c0yy4.A02.length;
                                                                for (int i18 = 0; i18 < length10; i18++) {
                                                                    C0YZ.A00(byteArrayOutputStream, 2, r10[i18]);
                                                                }
                                                            }
                                                        } else {
                                                            bArr5 = C0Yh.A04;
                                                            if (!Arrays.equals((byte[]) byteArray, bArr5)) {
                                                                byte[] bArr7 = C0Yh.A02;
                                                                if (Arrays.equals((byte[]) byteArray, bArr7)) {
                                                                    C0YZ.A00(byteArrayOutputStream, 2, c0yyArr.length);
                                                                    for (C0YY c0yy5 : c0yyArr) {
                                                                        String strA003 = C0Yg.A00(c0yy5.A06, c0yy5.A07, bArr7);
                                                                        Charset charset3 = StandardCharsets.UTF_8;
                                                                        C0YZ.A00(byteArrayOutputStream, 2, strA003.getBytes(charset3).length);
                                                                        TreeMap treeMap = c0yy5.A08;
                                                                        C0YZ.A00(byteArrayOutputStream, 2, treeMap.size());
                                                                        C0YZ.A00(byteArrayOutputStream, 2, c0yy5.A02.length);
                                                                        C0YZ.A00(byteArrayOutputStream, 4, c0yy5.A05);
                                                                        byteArrayOutputStream.write(strA003.getBytes(charset3));
                                                                        Iterator it3 = treeMap.keySet().iterator();
                                                                        while (it3.hasNext()) {
                                                                            C0YZ.A00(byteArrayOutputStream, 2, AnonymousClass001.A02(it3.next()));
                                                                        }
                                                                        int length11 = c0yy5.A02.length;
                                                                        for (int i19 = 0; i19 < length11; i19++) {
                                                                            C0YZ.A00(byteArrayOutputStream, 2, r10[i19]);
                                                                        }
                                                                    }
                                                                } else {
                                                                    c0yxA04.A04.CQX(5, null);
                                                                    c0yxA04.A02 = null;
                                                                    byteArrayOutputStream.close();
                                                                }
                                                            } else {
                                                                int length12 = c0yyArr.length;
                                                                int i20 = 0;
                                                                int length13 = 0;
                                                                for (C0YY c0yy6 : c0yyArr) {
                                                                    length13 += C0Yg.A00(c0yy6.A06, c0yy6.A07, bArr5).getBytes(StandardCharsets.UTF_8).length + 16 + (c0yy6.A00 * 2) + c0yy6.A03 + (((((c0yy6.A04 * 2) + 8) - 1) & (-8)) / 8);
                                                                }
                                                                ByteArrayOutputStream byteArrayOutputStream7 = new ByteArrayOutputStream(length13);
                                                                if (!Arrays.equals(bArr5, C0Yh.A04)) {
                                                                    for (C0YY c0yy7 : c0yyArr) {
                                                                        C0Yg.A03(c0yy7, byteArrayOutputStream7, C0Yg.A00(c0yy7.A06, c0yy7.A07, bArr5));
                                                                    }
                                                                    while (i20 < length12) {
                                                                        C0Yg.A01(c0yyArr[i20], byteArrayOutputStream7);
                                                                        i20++;
                                                                    }
                                                                } else {
                                                                    while (i20 < length12) {
                                                                        C0YY c0yy8 = c0yyArr[i20];
                                                                        C0Yg.A03(c0yy8, byteArrayOutputStream7, C0Yg.A00(c0yy8.A06, c0yy8.A07, bArr5));
                                                                        C0Yg.A01(c0yy8, byteArrayOutputStream7);
                                                                        i20++;
                                                                    }
                                                                }
                                                                if (byteArrayOutputStream7.size() == length13) {
                                                                    byte[] byteArray6 = byteArrayOutputStream7.toByteArray();
                                                                    C0YZ.A00(byteArrayOutputStream, 1, length12);
                                                                    C0YZ.A00(byteArrayOutputStream, 4, byteArray6.length);
                                                                    byte[] bArrA022 = A02(byteArray6);
                                                                    C0YZ.A00(byteArrayOutputStream, 4, bArrA022.length);
                                                                    byteArrayOutputStream.write(bArrA022);
                                                                } else {
                                                                    throw AnonymousClass001.A0P(AbstractC10760Rg.A0C(byteArrayOutputStream7.size(), length13, "The bytes saved do not match expectation. actual=", " expected="));
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                c0yxA04.A01 = byteArrayOutputStream.toByteArray();
                                                byteArrayOutputStream.close();
                                                c0yxA04.A02 = null;
                                            } catch (Throwable th8) {
                                                try {
                                                    byteArrayOutputStream.close();
                                                } catch (Throwable th9) {
                                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th8, th9);
                                                }
                                                throw th8;
                                            }
                                        } else {
                                            throw AnonymousClass001.A0P("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                        }
                                    }
                                    bArr = c0yxA04.A01;
                                    if (bArr != null) {
                                        if (c0yxA04.A00) {
                                            try {
                                                try {
                                                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                                                    try {
                                                        FileOutputStream fileOutputStream = new FileOutputStream(c0yxA04.A05);
                                                        try {
                                                            FileChannel channel = fileOutputStream.getChannel();
                                                            try {
                                                                FileLock fileLockTryLock = channel.tryLock();
                                                                if (fileLockTryLock != null) {
                                                                    try {
                                                                        if (fileLockTryLock.isValid()) {
                                                                            byte[] bArr8 = new byte[512];
                                                                            while (true) {
                                                                                int i21 = byteArrayInputStream.read(bArr8);
                                                                                if (i21 > 0) {
                                                                                    fileOutputStream.write(bArr8, 0, i21);
                                                                                } else {
                                                                                    C0YX.A01(c0yxA04, null, 1);
                                                                                    fileLockTryLock.close();
                                                                                    channel.close();
                                                                                    fileOutputStream.close();
                                                                                    byteArrayInputStream.close();
                                                                                    c0yxA04.A01 = null;
                                                                                    c0yxA04.A02 = null;
                                                                                    A01(packageInfo, filesDir);
                                                                                    if (z) {
                                                                                        z2 = true;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } finally {
                                                                    }
                                                                }
                                                                throw AnonymousClass001.A0H("Unable to acquire a lock on the underlying file channel.");
                                                            } finally {
                                                            }
                                                        } finally {
                                                        }
                                                    } catch (Throwable th10) {
                                                        try {
                                                            byteArrayInputStream.close();
                                                        } catch (Throwable th11) {
                                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th10, th11);
                                                        }
                                                        throw th10;
                                                    }
                                                } catch (FileNotFoundException e3) {
                                                    C0YX.A01(c0yxA04, e3, 6);
                                                    AbstractC09860Na.A00(context, z2);
                                                } catch (IOException e4) {
                                                    C0YX.A01(c0yxA04, e4, 7);
                                                    AbstractC09860Na.A00(context, z2);
                                                }
                                            } finally {
                                                c0yxA04.A01 = null;
                                                c0yxA04.A02 = null;
                                            }
                                        }
                                        throw AnonymousClass001.A0P("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    }
                                }
                            } else {
                                try {
                                    if (!file2.createNewFile()) {
                                        C0YX.A01(c0yx, null, 4);
                                    }
                                } catch (IOException unused2) {
                                    C0YX.A01(c0yx, null, 4);
                                }
                            }
                        } else {
                            interfaceC12290Yc.CQX(2, null);
                            context.getPackageName();
                        }
                    } finally {
                    }
                }
            }
            AbstractC09860Na.A00(context, z2);
        } catch (PackageManager.NameNotFoundException e5) {
            interfaceC12290Yc.CQX(7, e5);
            AbstractC09860Na.A00(context, false);
        }
    }
}
