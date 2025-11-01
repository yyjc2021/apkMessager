package p000X;

import android.media.ExifInterface;
import android.os.SystemClock;
import android.util.Base64;
import com.facebook.spherical.photo.metadata.SphericalPhotoData;
import com.facebook.spherical.photo.metadata.SphericalPhotoMetadata;
import com.facebook.spherical.photo.metadata.parser.NativeSphericalPhotoMetadata;
import com.facebook.spherical.photo.metadata.parser.NativeSphericalProcessing;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.zip.GZIPInputStream;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qi3, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53888Qi3 {
    public static int A02;
    public NativeSphericalProcessing A00;
    public final C0M4 A01 = C271818c.A00(98594);

    public static int A00(ExifInterface exifInterface, String str) throws NumberFormatException {
        String attribute;
        int i = 0;
        if (exifInterface == null || (attribute = exifInterface.getAttribute(str)) == null) {
            return 0;
        }
        try {
            i = Integer.parseInt(attribute);
            return i;
        } catch (NumberFormatException e) {
            AbstractC19000nL.A05("SphericalPhotoMetadataParser", e, AbstractC10760Rg.A0x("Failed to parse integer from EXIF tag: ", str, ", value: ", attribute));
            return i;
        }
    }

    private NativeSphericalProcessing A01() throws IOException {
        NativeSphericalProcessing nativeSphericalProcessing = this.A00;
        if (nativeSphericalProcessing != null) {
            return nativeSphericalProcessing;
        }
        this.A01.get();
        float fUptimeMillis = SystemClock.uptimeMillis();
        String strA03 = C53324QCg.A00;
        if (strA03 == "" || fUptimeMillis - C53324QCg.A01 > 1800000.0f) {
            C53324QCg.A01 = SystemClock.uptimeMillis();
            C1BN.A09();
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Base64.decode(C18O.A0k(C1CO.A08(), 36873329323343919L), 0));
                GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                StringWriter stringWriter = new StringWriter();
                InputStreamReader inputStreamReader = new InputStreamReader(gZIPInputStream);
                char[] cArr = new char[4096];
                while (true) {
                    int i = inputStreamReader.read(cArr);
                    if (i == -1) {
                        break;
                    }
                    stringWriter.write(cArr, 0, i);
                }
                strA03 = C24750yX.A03(stringWriter);
                stringWriter.close();
                inputStreamReader.close();
                gZIPInputStream.close();
                byteArrayInputStream.close();
            } catch (Exception e) {
                AbstractC19000nL.A04("Photos360QEHelper", "Failed to decode GZIP Base64 string", e);
                strA03 = "";
            }
            C53324QCg.A00 = strA03;
        }
        NativeSphericalProcessing nativeSphericalProcessing2 = new NativeSphericalProcessing();
        nativeSphericalProcessing2.mHybridData = NativeSphericalProcessing.initHybrid(strA03);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = nativeSphericalProcessing2;
        return nativeSphericalProcessing2;
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x01f0: IF  (r7 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:169:?, block:B:120:0x01f0 */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d8 A[Catch: FileNotFoundException -> 0x014e, all -> 0x01ef, TryCatch #5 {all -> 0x01ef, blocks: (B:26:0x005f, B:48:0x00bb, B:57:0x00d8, B:58:0x00dc, B:60:0x00e2, B:62:0x00ef, B:67:0x010f, B:69:0x0116, B:71:0x011c, B:75:0x0128, B:74:0x0125, B:76:0x012a, B:66:0x0105, B:50:0x00c0, B:51:0x00c8, B:53:0x00cd, B:83:0x0141, B:86:0x014d, B:85:0x0146, B:91:0x0152), top: B:138:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x017c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SphericalPhotoData A02(String str) throws NumberFormatException, IOException {
        ExifInterface exifInterface;
        FileInputStream fileInputStream;
        InputStream inputStream;
        boolean zNativeTryDeriveSphericalMetadata;
        int i;
        int i2;
        NativeSphericalPhotoMetadata nativeSphericalPhotoMetadata;
        String strA00;
        ArrayList arrayListA0t;
        byte[] bArr;
        int i3;
        String attribute;
        String attribute2;
        String attribute3;
        try {
            exifInterface = new ExifInterface(str);
        } catch (IOException e) {
            C18960nH.A0H("SphericalPhotoMetadataParser", "Error reading EXIF metadata from the file", e);
            exifInterface = null;
        }
        String str2 = "";
        String str3 = "";
        if (exifInterface != null && (attribute3 = exifInterface.getAttribute("Make")) != null) {
            str2 = attribute3;
        }
        String str4 = str3;
        if (exifInterface != null && (attribute2 = exifInterface.getAttribute("Model")) != null) {
            str4 = attribute2;
        }
        String str5 = str3;
        if (exifInterface != null && (attribute = exifInterface.getAttribute("FocalLength")) != null) {
            str5 = attribute;
        }
        int iA00 = A00(exifInterface, "ImageWidth");
        int iA002 = A00(exifInterface, "ImageLength");
        int iA003 = A00(exifInterface, "Orientation");
        if (iA00 != 0 && iA002 != 0) {
            try {
                try {
                    fileInputStream = new FileInputStream(str);
                } catch (FileNotFoundException e2) {
                    e = e2;
                    fileInputStream = null;
                } catch (Throwable th) {
                    throw th;
                }
                try {
                    strA00 = AbstractC36434HSp.A00(209);
                    try {
                    } catch (IOException unused) {
                    } catch (Throwable th2) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e3) {
                            AbstractC19000nL.A04("XMPUtil", strA00, e3);
                        }
                        throw th2;
                    }
                } catch (FileNotFoundException e4) {
                    e = e4;
                    C18960nH.A0K("XMPUtil", "Could not read file: %s", e, str);
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e5) {
                            AbstractC50863Ofy.A1P(e5, "XMPUtil", "Failed to close FileInputStream");
                        }
                    }
                    NativeSphericalPhotoMetadata nativeSphericalPhotoMetadata2 = new NativeSphericalPhotoMetadata();
                    zNativeTryDeriveSphericalMetadata = A01().nativeTryDeriveSphericalMetadata(str2, str4, str5, iA00, iA002, str3, iA003, nativeSphericalPhotoMetadata2);
                    SphericalPhotoMetadata sphericalPhotoMetadata = nativeSphericalPhotoMetadata2.toSphericalPhotoMetadata();
                    if (zNativeTryDeriveSphericalMetadata) {
                    }
                    if (iA003 >= 5) {
                    }
                    i = iA002;
                    i2 = iA00 / iA002;
                    if (i2 >= 2.5d) {
                    }
                    return null;
                }
                if (fileInputStream.read() == 255 && fileInputStream.read() == 216) {
                    arrayListA0t = AnonymousClass001.A0t();
                    while (true) {
                        int i4 = fileInputStream.read();
                        if (i4 != -1) {
                            if (i4 != 255) {
                                break;
                            }
                            do {
                                i3 = fileInputStream.read();
                            } while (i3 == 255);
                            if (i3 != -1) {
                                if (i3 != 218) {
                                    int i5 = fileInputStream.read();
                                    int i6 = fileInputStream.read();
                                    if (i5 != -1 && i6 != -1) {
                                        int i7 = (i5 << 8) | i6;
                                        if (i3 == 225) {
                                            QE4 qe4 = new QE4();
                                            int i8 = i7 - 2;
                                            byte[] bArr2 = new byte[i8];
                                            qe4.A00 = bArr2;
                                            fileInputStream.read(bArr2, 0, i8);
                                            arrayListA0t.add(qe4);
                                        } else {
                                            fileInputStream.skip(i7 - 2);
                                        }
                                    }
                                }
                            }
                        }
                        try {
                            fileInputStream.close();
                            break;
                        } catch (IOException e6) {
                            AbstractC19000nL.A04("XMPUtil", strA00, e6);
                        }
                    }
                    bArr = null;
                    if (arrayListA0t != null) {
                    }
                    fileInputStream.close();
                    if (bArr != null) {
                    }
                    NativeSphericalPhotoMetadata nativeSphericalPhotoMetadata22 = new NativeSphericalPhotoMetadata();
                    zNativeTryDeriveSphericalMetadata = A01().nativeTryDeriveSphericalMetadata(str2, str4, str5, iA00, iA002, str3, iA003, nativeSphericalPhotoMetadata22);
                    SphericalPhotoMetadata sphericalPhotoMetadata2 = nativeSphericalPhotoMetadata22.toSphericalPhotoMetadata();
                    if (zNativeTryDeriveSphericalMetadata) {
                    }
                    if (iA003 >= 5) {
                    }
                    i = iA002;
                    i2 = iA00 / iA002;
                    if (i2 >= 2.5d) {
                        nativeSphericalPhotoMetadata = new NativeSphericalPhotoMetadata();
                        if (A01().nativeTryDeriveSphericalMetadataWithFov(iA00, iA002, iA003, 55.0d, nativeSphericalPhotoMetadata)) {
                        }
                    }
                } else {
                    try {
                        fileInputStream.close();
                    } catch (IOException e7) {
                        AbstractC19000nL.A04("XMPUtil", strA00, e7);
                    }
                    arrayListA0t = null;
                    bArr = null;
                    if (arrayListA0t != null) {
                        Iterator it = arrayListA0t.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                QE4 qe42 = (QE4) it.next();
                                byte[] bArr3 = qe42.A00;
                                if (bArr3.length >= 29) {
                                    try {
                                        byte[] bArr4 = new byte[29];
                                        System.arraycopy(bArr3, 0, bArr4, 0, 29);
                                        if (new String(bArr4, "UTF-8").equals("http://ns.adobe.com/xap/1.0/\u0000")) {
                                            byte[] bArr5 = qe42.A00;
                                            int length = bArr5.length;
                                            int i9 = length - 1;
                                            while (true) {
                                                if (i9 >= 1) {
                                                    if (bArr5[i9] == 62 && bArr5[i9 - 1] != 63) {
                                                        length = i9 + 1;
                                                        break;
                                                    }
                                                    i9--;
                                                } else {
                                                    break;
                                                }
                                            }
                                            int i10 = length - 29;
                                            bArr = new byte[i10];
                                            System.arraycopy(bArr5, 29, bArr, 0, i10);
                                        }
                                    } catch (UnsupportedEncodingException e8) {
                                        AbstractC19000nL.A04("XMPUtil", "Failed to decode XMP header with UTF-8 encoding", e8);
                                    }
                                }
                            }
                        }
                    }
                    try {
                        fileInputStream.close();
                    } catch (IOException e9) {
                        AbstractC50863Ofy.A1P(e9, "XMPUtil", "Failed to close FileInputStream");
                    }
                    if (bArr != null) {
                        str3 = new String(bArr);
                    }
                    NativeSphericalPhotoMetadata nativeSphericalPhotoMetadata222 = new NativeSphericalPhotoMetadata();
                    zNativeTryDeriveSphericalMetadata = A01().nativeTryDeriveSphericalMetadata(str2, str4, str5, iA00, iA002, str3, iA003, nativeSphericalPhotoMetadata222);
                    SphericalPhotoMetadata sphericalPhotoMetadata22 = nativeSphericalPhotoMetadata222.toSphericalPhotoMetadata();
                    if (zNativeTryDeriveSphericalMetadata) {
                        if (!PhL.TRANSVERSE_CYLINDRICAL.toString().equals(sphericalPhotoMetadata22.A0H)) {
                            double d = sphericalPhotoMetadata22.A0D;
                            if (d == 0.0d || (sphericalPhotoMetadata22.A09 * 360.0d) / d < 100.0d) {
                            }
                            int i11 = A02 + 1;
                            A02 = i11;
                            SphericalPhotoData sphericalPhotoData = new SphericalPhotoData();
                            sphericalPhotoData.A00 = i11;
                            sphericalPhotoData.A02 = true;
                            sphericalPhotoData.A01 = sphericalPhotoMetadata22;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return sphericalPhotoData;
                        }
                    }
                    if (iA003 >= 5 || iA003 > 8) {
                        i = iA002;
                        i2 = iA00 / iA002;
                    } else {
                        i = iA00;
                        i2 = iA002 / iA00;
                    }
                    if (i2 >= 2.5d && i > 1500) {
                        nativeSphericalPhotoMetadata = new NativeSphericalPhotoMetadata();
                        if (A01().nativeTryDeriveSphericalMetadataWithFov(iA00, iA002, iA003, 55.0d, nativeSphericalPhotoMetadata)) {
                            sphericalPhotoMetadata22 = nativeSphericalPhotoMetadata.toSphericalPhotoMetadata();
                            int i112 = A02 + 1;
                            A02 = i112;
                            SphericalPhotoData sphericalPhotoData2 = new SphericalPhotoData();
                            sphericalPhotoData2.A00 = i112;
                            sphericalPhotoData2.A02 = true;
                            sphericalPhotoData2.A01 = sphericalPhotoMetadata22;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return sphericalPhotoData2;
                        }
                    }
                }
            } catch (Throwable th3) {
                if (inputStream == null) {
                    throw th3;
                }
                try {
                    inputStream.close();
                    throw th3;
                } catch (IOException e10) {
                    AbstractC50863Ofy.A1P(e10, "XMPUtil", "Failed to close FileInputStream");
                    throw th3;
                }
            }
        }
        return null;
    }
}
