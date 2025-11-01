package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import v2signature.V2SignatureNotFoundException;
import v2signature.V2SignatureUtils;
import v2signature.ZipFormatException;
import v2signature.ZipSection;

/* renamed from: X.4kC */
/* loaded from: classes4.dex */
public final class C99164kC {
    public Context A00;

    private final PackageInfo A00() {
        Context context = this.A00;
        context.getPackageName();
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                return packageManager.getPackageInfo(context.getPackageName(), 0);
            }
            throw AnonymousClass001.A0O();
        } catch (PackageManager.NameNotFoundException e) {
            C18960nH.A0Q("MetaInfReaderBase", e, "PackageManager couldn't fetch info");
            return null;
        }
    }

    public static final String A01(C99164kC c99164kC) {
        String str;
        Object[] objArr;
        String str2;
        PackageInfo packageInfoA00 = c99164kC.A00();
        if (packageInfoA00 == null) {
            str = "MetaInfReaderBase";
            objArr = new Object[]{c99164kC.A00.getPackageName()};
            str2 = "packageInfo is null for: %s";
        } else {
            ApplicationInfo applicationInfo = packageInfoA00.applicationInfo;
            if (applicationInfo != null) {
                return applicationInfo.publicSourceDir;
            }
            str = "MetaInfReaderBase";
            objArr = new Object[]{c99164kC.A00.getPackageName()};
            str2 = "applicationInfo is null for: %s";
        }
        C18960nH.A0N(str, str2, objArr);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x00a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A02(C99164kC c99164kC, String str, boolean z) throws IOException {
        String next;
        InputStream resourceAsStream;
        InputStream inputStream;
        String name;
        InputStream inputStream2 = null;
        try {
            resourceAsStream = c99164kC.getClass().getResourceAsStream(AbstractC10760Rg.A0N(str, '/'));
            inputStream = resourceAsStream;
            inputStream = resourceAsStream;
        } catch (Exception unused) {
            next = "FAILURE";
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    inputStream2.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
        if (resourceAsStream == null && z) {
            PackageInfo packageInfoA00 = c99164kC.A00();
            ZipInputStream zipInputStream = null;
            zipInputStream = null;
            if (packageInfoA00 == null) {
                C18960nH.A0N("MetaInfReaderBase", "packageInfo is null for: %s", c99164kC.A00.getPackageName());
            } else {
                ApplicationInfo applicationInfo = packageInfoA00.applicationInfo;
                if (applicationInfo == null) {
                    throw AnonymousClass001.A0O();
                }
                try {
                    zipInputStream = new ZipInputStream(new FileInputStream(applicationInfo.publicSourceDir));
                } catch (FileNotFoundException e) {
                    C18960nH.A0K("MetaInfReaderBase", "Can't get file %s", e, applicationInfo.publicSourceDir);
                }
            }
            if (zipInputStream == null) {
                inputStream = null;
                break;
            }
            do {
                try {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry == null) {
                        inputStream = null;
                        break;
                    }
                    name = nextEntry.getName();
                    if (name == null) {
                        throw AnonymousClass001.A0O();
                    }
                } catch (IOException e2) {
                    C18960nH.A0Q("MetaInfReaderBase", e2, "Threw entry reading zip");
                    try {
                        zipInputStream.close();
                    } catch (IOException unused3) {
                    }
                    inputStream = null;
                }
            } while (!name.equals(str));
            inputStream = zipInputStream;
            if (inputStream2 != null) {
                try {
                    inputStream2.close();
                } catch (IOException unused4) {
                }
            }
            return next;
        }
        inputStream2 = inputStream;
        if (inputStream == null) {
            next = "NO_FILE";
        } else {
            try {
                Scanner scannerUseDelimiter = new Scanner(inputStream).useDelimiter("\\A");
                if (scannerUseDelimiter.hasNext()) {
                    next = scannerUseDelimiter.next();
                    C24750yX.A0C(next);
                } else {
                    next = "";
                }
            } catch (Exception unused5) {
                next = "FAILURE";
            }
        }
        if (inputStream2 != null) {
        }
        return next;
    }

    public final String A03(boolean z, boolean z2) throws Throwable {
        String str;
        List listA0t;
        String strA01 = A01(this);
        if (strA01 == null) {
            return "V2_NO_FILE";
        }
        if (!V2SignatureUtils.A05(strA01)) {
            return A02(this, "META-INF/FBMETA", z);
        }
        if (!z2) {
            return C7Zg.A00(strA01);
        }
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                try {
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(strA01, "r");
                    try {
                        ZipSection zipSectionA03 = V2SignatureUtils.A03(randomAccessFile2, V2SignatureUtils.A01(randomAccessFile2));
                        C24750yX.A0F(zipSectionA03);
                        String str2 = "V2_MALFORM_TAG";
                        List listA04 = new C03L(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(C7Zg.A01(zipSectionA03), 0);
                        if (listA04.isEmpty()) {
                            listA0t = C17700kr.A00;
                        } else {
                            ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA04);
                            while (listIteratorA0z.hasPrevious()) {
                                if (C18P.A09(listIteratorA0z) != 0) {
                                    listA0t = C18P.A0t(listA04, listIteratorA0z);
                                    break;
                                }
                            }
                            listA0t = C17700kr.A00;
                        }
                        String[] strArrA1b = C18N.A1b(listA0t, 0);
                        if (strArrA1b.length == 2) {
                            String str3 = strArrA1b[1];
                            if (str3.length() > 0) {
                                str2 = str3;
                            }
                        }
                        randomAccessFile2.close();
                        return str2;
                    } catch (C5K4 unused) {
                        randomAccessFile = randomAccessFile2;
                        str = "V2_UNTAGGED";
                        if (randomAccessFile != null) {
                            randomAccessFile.close();
                        }
                        return str;
                    } catch (UnsupportedEncodingException unused2) {
                        randomAccessFile = randomAccessFile2;
                        str = "V2_ENCODE_ERROR";
                        if (randomAccessFile != null) {
                            randomAccessFile.close();
                        }
                        return str;
                    } catch (IOException e) {
                        e = e;
                        randomAccessFile = randomAccessFile2;
                        str = e instanceof FileNotFoundException ? "V2_NO_FILE" : "V2_IO_FAILED";
                        if (randomAccessFile != null) {
                            randomAccessFile.close();
                        }
                        return str;
                    } catch (V2SignatureNotFoundException unused3) {
                        randomAccessFile = randomAccessFile2;
                        str = "V2_SIGN_NOT_FOUND";
                        if (randomAccessFile != null) {
                            randomAccessFile.close();
                        }
                        return str;
                    } catch (ZipFormatException unused4) {
                        randomAccessFile = randomAccessFile2;
                        str = "V2_MALFORM_ZIP_FORMAT";
                        if (randomAccessFile != null) {
                            randomAccessFile.close();
                        }
                        return str;
                    } catch (Throwable th) {
                        th = th;
                        randomAccessFile = randomAccessFile2;
                        try {
                            randomAccessFile.close();
                            throw th;
                        } catch (IOException unused5) {
                            throw th;
                        }
                    }
                } catch (C5K4 unused6) {
                } catch (UnsupportedEncodingException unused7) {
                } catch (IOException e2) {
                    e = e2;
                } catch (V2SignatureNotFoundException unused8) {
                } catch (ZipFormatException unused9) {
                }
            } catch (Throwable th2) {
                th = th2;
                if (randomAccessFile == null) {
                    throw th;
                }
            }
        } catch (IOException unused10) {
        }
    }
}
