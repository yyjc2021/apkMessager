package p000X;

import android.content.res.AssetManager;
import android.os.Build;
import androidx.core.view.inputmethod.EditorInfoCompat;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.BitSet;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* renamed from: X.0YX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0YX {
    public boolean A00 = false;
    public byte[] A01;
    public C0YY[] A02;
    public final AssetManager A03;
    public final InterfaceC12290Yc A04;
    public final File A05;
    public final String A06;
    public final byte[] A07;
    public final Executor A08;

    public static void A01(final C0YX c0yx, final Object obj, final int i) {
        c0yx.A08.execute(new Runnable() { // from class: X.0YW
            public static final String __redex_internal_original_name = "DeviceProfileWriter$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                C0YX c0yx2 = this.A01;
                c0yx2.A04.CQX(i, obj);
            }
        });
    }

    public static byte[] A02(InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 < 0) {
                throw AnonymousClass001.A0P(AbstractC10760Rg.A0V("Not enough bytes to read: ", i));
            }
            i2 += i3;
        }
        return bArr;
    }

    public static byte[] A03(InputStream inputStream, int i, int i2) {
        byte[] bArr;
        byte[] bArr2;
        int i3;
        int iInflate;
        Inflater inflater = new Inflater();
        try {
            bArr = new byte[i2];
            bArr2 = new byte[EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH];
            i3 = 0;
            iInflate = 0;
        } finally {
        }
        while (!inflater.finished() && !inflater.needsDictionary() && i3 < i) {
            int i4 = inputStream.read(bArr2);
            if (i4 < 0) {
                throw AnonymousClass001.A0P(AbstractC10760Rg.A0i("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected ", " bytes", i));
            }
            inflater.setInput(bArr2, 0, i4);
            try {
                iInflate += inflater.inflate(bArr, iInflate, i2 - iInflate);
                i3 += i4;
            } catch (DataFormatException e) {
                throw AnonymousClass001.A0P(e.getMessage());
            }
            inflater.end();
        }
        if (i3 != i) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0C(i, i3, "Didn't read enough bytes during decompression. expected=", " actual="));
        }
        if (inflater.finished()) {
            return bArr;
        }
        throw AnonymousClass001.A0P("Inflater did not finish");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x01ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v13, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v16, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r1v27, types: [byte[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0YX A04() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        InterfaceC12290Yc interfaceC12290Yc;
        int i;
        C0YY[] c0yyArr;
        InterfaceC12290Yc interfaceC12290Yc2;
        int i2;
        FileInputStream fileInputStreamCreateInputStream;
        String str;
        String strA0Z;
        String str2;
        String str3;
        InterfaceC12290Yc interfaceC12290Yc3;
        C0YY[] c0yyArr2;
        String str4;
        if (!this.A00) {
            throw AnonymousClass001.A0P("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
        byte[] bArr = this.A07;
        AssetManager assetManager = this.A03;
        try {
            try {
                FileInputStream fileInputStreamCreateInputStream2 = assetManager.openFd("dexopt/baseline.prof").createInputStream();
                if (fileInputStreamCreateInputStream2 != null) {
                    try {
                        try {
                        } catch (IOException e) {
                            interfaceC12290Yc3 = this.A04;
                            interfaceC12290Yc3.CQX(7, e);
                            try {
                                fileInputStreamCreateInputStream2.close();
                            } catch (IOException e2) {
                                interfaceC12290Yc3.CQX(7, e2);
                            }
                            c0yyArr2 = null;
                            this.A02 = c0yyArr2;
                            c0yyArr = this.A02;
                            if (c0yyArr != null) {
                            }
                            return this;
                        } catch (IllegalStateException e3) {
                            interfaceC12290Yc3 = this.A04;
                            interfaceC12290Yc3.CQX(8, e3);
                            fileInputStreamCreateInputStream2.close();
                            c0yyArr2 = null;
                            this.A02 = c0yyArr2;
                            c0yyArr = this.A02;
                            if (c0yyArr != null) {
                            }
                            return this;
                        }
                        if (!Arrays.equals(C0Yg.A00, A02(fileInputStreamCreateInputStream2, 4))) {
                            throw AnonymousClass001.A0P("Invalid magic");
                        }
                        byte[] bArr2 = C0Yh.A05;
                        byte[] bArrA02 = A02(fileInputStreamCreateInputStream2, 4);
                        String str5 = this.A06;
                        if (Arrays.equals(bArrA02, bArr2)) {
                            int iA00 = (int) A00(fileInputStreamCreateInputStream2, 1);
                            byte[] bArrA03 = A03(fileInputStreamCreateInputStream2, (int) A00(fileInputStreamCreateInputStream2, 4), (int) A00(fileInputStreamCreateInputStream2, 4));
                            if (fileInputStreamCreateInputStream2.read() <= 0) {
                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrA03);
                                try {
                                    if (byteArrayInputStream.available() == 0) {
                                        c0yyArr2 = new C0YY[0];
                                    } else {
                                        c0yyArr2 = new C0YY[iA00];
                                        for (int i3 = 0; i3 < iA00; i3++) {
                                            int iA002 = (int) A00(byteArrayInputStream, 2);
                                            int iA003 = (int) A00(byteArrayInputStream, 2);
                                            long jA00 = A00(byteArrayInputStream, 4);
                                            c0yyArr2[i3] = new C0YY(str5, new String(A02(byteArrayInputStream, iA002), StandardCharsets.UTF_8), new TreeMap(), new int[iA003], iA003, (int) jA00, (int) A00(byteArrayInputStream, 4), A00(byteArrayInputStream, 4));
                                        }
                                        for (int i4 = 0; i4 < iA00; i4++) {
                                            C0YY c0yy = c0yyArr2[i4];
                                            int iAvailable = byteArrayInputStream.available() - c0yy.A03;
                                            int iA004 = 0;
                                            while (byteArrayInputStream.available() > iAvailable) {
                                                iA004 += (int) A00(byteArrayInputStream, 2);
                                                c0yy.A08.put(Integer.valueOf(iA004), 1);
                                                for (int iA005 = (int) A00(byteArrayInputStream, 2); iA005 > 0; iA005--) {
                                                    A00(byteArrayInputStream, 2);
                                                    int iA006 = (int) A00(byteArrayInputStream, 1);
                                                    if (iA006 != 6 && iA006 != 7) {
                                                        while (iA006 > 0) {
                                                            A02(byteArrayInputStream, 1);
                                                            for (int iA007 = (int) A00(byteArrayInputStream, 1); iA007 > 0; iA007--) {
                                                                A00(byteArrayInputStream, 2);
                                                            }
                                                            iA006--;
                                                        }
                                                    }
                                                }
                                            }
                                            if (byteArrayInputStream.available() != iAvailable) {
                                                throw AnonymousClass001.A0P("Read too much data during profile line parse");
                                            }
                                            int i5 = c0yy.A00;
                                            int[] iArr = new int[i5];
                                            int iA008 = 0;
                                            for (int i6 = 0; i6 < i5; i6++) {
                                                iA008 += (int) A00(byteArrayInputStream, 2);
                                                iArr[i6] = iA008;
                                            }
                                            c0yy.A02 = iArr;
                                            int i7 = c0yy.A04;
                                            BitSet bitSetValueOf = BitSet.valueOf(A02(byteArrayInputStream, ((((i7 * 2) + 8) - 1) & (-8)) / 8));
                                            for (int i8 = 0; i8 < i7; i8++) {
                                                int i9 = bitSetValueOf.get(i8) ? 2 : 0;
                                                if (bitSetValueOf.get(i8 + i7)) {
                                                    i9 |= 4;
                                                } else {
                                                    if (i9 != 0) {
                                                    }
                                                }
                                                TreeMap treeMap = c0yy.A08;
                                                Integer num = (Integer) treeMap.get(Integer.valueOf(i8));
                                                if (num == null) {
                                                    num = 0;
                                                }
                                                treeMap.put(Integer.valueOf(i8), Integer.valueOf(i9 | num.intValue()));
                                            }
                                        }
                                    }
                                    byteArrayInputStream.close();
                                    try {
                                        fileInputStreamCreateInputStream2.close();
                                    } catch (IOException e4) {
                                        this.A04.CQX(7, e4);
                                    }
                                    this.A02 = c0yyArr2;
                                } catch (Throwable th) {
                                    try {
                                        byteArrayInputStream.close();
                                        throw th;
                                    } catch (Throwable th2) {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                        throw th;
                                    }
                                }
                            } else {
                                str4 = "Content found after the end of file";
                            }
                        } else {
                            str4 = "Unsupported version";
                        }
                        throw AnonymousClass001.A0P(str4);
                    } catch (Throwable th3) {
                        try {
                            fileInputStreamCreateInputStream2.close();
                            throw th3;
                        } catch (IOException e5) {
                            this.A04.CQX(7, e5);
                            throw th3;
                        }
                    }
                }
            } catch (FileNotFoundException e6) {
                e = e6;
                interfaceC12290Yc = this.A04;
                i = 6;
                interfaceC12290Yc.CQX(i, e);
                c0yyArr = this.A02;
                if (c0yyArr != null) {
                    try {
                        try {
                            fileInputStreamCreateInputStream = assetManager.openFd("dexopt/baseline.profm").createInputStream();
                            if (fileInputStreamCreateInputStream != null) {
                            }
                        } catch (FileNotFoundException e7) {
                            e = e7;
                            interfaceC12290Yc2 = this.A04;
                            i2 = 9;
                            interfaceC12290Yc2.CQX(i2, e);
                            return this;
                        } catch (IOException e8) {
                            e = e8;
                            interfaceC12290Yc2 = this.A04;
                            i2 = 7;
                            interfaceC12290Yc2.CQX(i2, e);
                            return this;
                        } catch (IllegalStateException e9) {
                            e = e9;
                            this.A02 = null;
                            interfaceC12290Yc2 = this.A04;
                            i2 = 8;
                            interfaceC12290Yc2.CQX(i2, e);
                            return this;
                        }
                    } catch (FileNotFoundException e10) {
                        String message = e10.getMessage();
                        if (message != null) {
                            message.contains("compressed");
                            return this;
                        }
                    }
                }
                return this;
            } catch (IOException e11) {
                e = e11;
                interfaceC12290Yc = this.A04;
                i = 7;
                interfaceC12290Yc.CQX(i, e);
                c0yyArr = this.A02;
                if (c0yyArr != null) {
                }
                return this;
            }
        } catch (FileNotFoundException e12) {
            String message2 = e12.getMessage();
            if (message2 != null) {
                message2.contains("compressed");
            }
        }
        c0yyArr = this.A02;
        if (c0yyArr != null && Build.VERSION.SDK_INT >= 31) {
            fileInputStreamCreateInputStream = assetManager.openFd("dexopt/baseline.profm").createInputStream();
            if (fileInputStreamCreateInputStream != null) {
                try {
                    ?? A03 = C0Yg.A01;
                    if (!Arrays.equals((byte[]) A03, A02(fileInputStreamCreateInputStream, 4))) {
                        throw AnonymousClass001.A0P("Invalid magic");
                    }
                    byte[] bArrA022 = A02(fileInputStreamCreateInputStream, 4);
                    byte[] bArr3 = C0Yh.A00;
                    try {
                        if (Arrays.equals(bArrA022, bArr3)) {
                            if (Arrays.equals(C0Yh.A06, bArr)) {
                                str = "Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher";
                                throw AnonymousClass001.A0P(str);
                            }
                            if (Arrays.equals(bArrA022, bArr3)) {
                                int iA009 = (int) A00(fileInputStreamCreateInputStream, 1);
                                A03 = A03(fileInputStreamCreateInputStream, (int) A00(fileInputStreamCreateInputStream, 4), (int) A00(fileInputStreamCreateInputStream, 4));
                                if (fileInputStreamCreateInputStream.read() <= 0) {
                                    ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(A03);
                                    try {
                                        if (byteArrayInputStream2.available() != 0) {
                                            if (iA009 == c0yyArr.length) {
                                                String[] strArr = new String[iA009];
                                                int[] iArr2 = new int[iA009];
                                                for (int i10 = 0; i10 < iA009; i10++) {
                                                    int iA0010 = (int) A00(byteArrayInputStream2, 2);
                                                    iArr2[i10] = (int) A00(byteArrayInputStream2, 2);
                                                    strArr[i10] = new String(A02(byteArrayInputStream2, iA0010), StandardCharsets.UTF_8);
                                                }
                                                for (int i11 = 0; i11 < iA009; i11++) {
                                                    C0YY c0yy2 = c0yyArr[i11];
                                                    if (c0yy2.A07.equals(strArr[i11])) {
                                                        int i12 = iArr2[i11];
                                                        c0yy2.A00 = i12;
                                                        int[] iArr3 = new int[i12];
                                                        int iA0011 = 0;
                                                        for (int i13 = 0; i13 < i12; i13++) {
                                                            iA0011 += (int) A00(byteArrayInputStream2, 2);
                                                            iArr3[i13] = iA0011;
                                                        }
                                                        c0yy2.A02 = iArr3;
                                                    } else {
                                                        str3 = "Order of dexfiles in metadata did not match baseline";
                                                    }
                                                }
                                            } else {
                                                str3 = "Mismatched number of dex files found in metadata";
                                            }
                                            throw AnonymousClass001.A0P(str3);
                                        }
                                        c0yyArr = new C0YY[0];
                                        byteArrayInputStream2.close();
                                        this.A02 = c0yyArr;
                                        fileInputStreamCreateInputStream.close();
                                        return this;
                                    } catch (Throwable th4) {
                                        byteArrayInputStream2.close();
                                        throw th4;
                                    }
                                }
                                str2 = "Content found after the end of file";
                            } else {
                                str2 = "Unsupported meta version";
                            }
                            throw AnonymousClass001.A0P(str2);
                        }
                        if (!Arrays.equals(bArrA022, C0Yh.A01)) {
                            str = "Unsupported meta version";
                            throw AnonymousClass001.A0P(str);
                        }
                        int iA0012 = (int) A00(fileInputStreamCreateInputStream, 2);
                        A03 = A03(fileInputStreamCreateInputStream, (int) A00(fileInputStreamCreateInputStream, 4), (int) A00(fileInputStreamCreateInputStream, 4));
                        if (fileInputStreamCreateInputStream.read() > 0) {
                            throw AnonymousClass001.A0P("Content found after the end of file");
                        }
                        ByteArrayInputStream byteArrayInputStream3 = new ByteArrayInputStream(A03);
                        try {
                            if (byteArrayInputStream3.available() != 0) {
                                int length = c0yyArr.length;
                                if (iA0012 != length) {
                                    strA0Z = "Mismatched number of dex files found in metadata";
                                } else {
                                    for (int i14 = 0; i14 < iA0012; i14++) {
                                        A00(byteArrayInputStream3, 2);
                                        String str6 = new String(A02(byteArrayInputStream3, (int) A00(byteArrayInputStream3, 2)), StandardCharsets.UTF_8);
                                        long jA002 = A00(byteArrayInputStream3, 4);
                                        int iA0013 = (int) A00(byteArrayInputStream3, 2);
                                        if (length > 0) {
                                            String strA0W = str6;
                                            int iIndexOf = str6.indexOf("!");
                                            if (iIndexOf < 0) {
                                                iIndexOf = str6.indexOf(":");
                                            }
                                            if (iIndexOf > 0) {
                                                strA0W = AnonymousClass001.A0W(iIndexOf, str6);
                                            }
                                            int i15 = 0;
                                            do {
                                                C0YY c0yy3 = c0yyArr[i15];
                                                if (c0yy3.A07.equals(strA0W)) {
                                                    c0yy3.A01 = jA002;
                                                    int[] iArr4 = new int[iA0013];
                                                    int iA0014 = 0;
                                                    for (int i16 = 0; i16 < iA0013; i16++) {
                                                        iA0014 += (int) A00(byteArrayInputStream3, 2);
                                                        iArr4[i16] = iA0014;
                                                    }
                                                    if (Arrays.equals(bArr, C0Yh.A02)) {
                                                        c0yy3.A00 = iA0013;
                                                        c0yy3.A02 = iArr4;
                                                    }
                                                } else {
                                                    i15++;
                                                }
                                            } while (i15 < length);
                                        }
                                        strA0Z = AbstractC10760Rg.A0Z("Missing profile key: ", str6);
                                    }
                                }
                                throw AnonymousClass001.A0P(strA0Z);
                            }
                            c0yyArr = new C0YY[0];
                            byteArrayInputStream3.close();
                            this.A02 = c0yyArr;
                            fileInputStreamCreateInputStream.close();
                            return this;
                        } catch (Throwable th5) {
                            byteArrayInputStream3.close();
                            throw th5;
                        }
                    } catch (Throwable th6) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(A03, th6);
                        throw A03;
                    }
                } catch (Throwable th7) {
                    try {
                        fileInputStreamCreateInputStream.close();
                    } catch (Throwable th8) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th7, th8);
                    }
                    throw th7;
                }
            }
        }
        return this;
    }

    public C0YX(AssetManager assetManager, InterfaceC12290Yc interfaceC12290Yc, File file, String str, Executor executor) {
        this.A03 = assetManager;
        this.A08 = executor;
        this.A04 = interfaceC12290Yc;
        this.A06 = str;
        this.A05 = file;
        this.A07 = Build.VERSION.SDK_INT >= 31 ? C0Yh.A06 : C0Yh.A05;
    }

    public static long A00(InputStream inputStream, int i) throws IOException {
        byte[] bArrA02 = A02(inputStream, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += (bArrA02[i2] & 255) << (i2 * 8);
        }
        return j;
    }
}
