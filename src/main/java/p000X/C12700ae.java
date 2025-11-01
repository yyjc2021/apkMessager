package p000X;

import com.facebook.acra.asyncbroadcastreceiver.AsyncBroadcastReceiverObserver;
import com.facebook.common.dextricks.StringTreeSet;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;
import redex.C$StoreFenceHelper;

/* renamed from: X.0ae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C12700ae {
    public final Set A00;

    public static void A02(C12690ad c12690ad, List list) throws C12710af {
        String str;
        StringBuilder sbA0n;
        for (int i = 0; i < list.size(); i++) {
            String strA0e = (String) list.get(i);
            if (strA0e == null || strA0e.length() == 0) {
                str = "Empty component name.";
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Failed to parse AndroidManifest.xml in ");
                sbA0k.append(c12690ad.A01);
                sbA0k.append(": ");
                throw new C12710af(AnonymousClass001.A0e(str, sbA0k));
            }
            String str2 = c12690ad.A02;
            if (str2 == null || str2.length() == 0) {
                str = "Package name is empty.";
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("Failed to parse AndroidManifest.xml in ");
                sbA0k2.append(c12690ad.A01);
                sbA0k2.append(": ");
                throw new C12710af(AnonymousClass001.A0e(str, sbA0k2));
            }
            int iIndexOf = strA0e.indexOf(46);
            if (iIndexOf == 0) {
                sbA0n = AnonymousClass001.A0k();
            } else if (iIndexOf < 0) {
                sbA0n = AnonymousClass001.A0n(str2);
                str2 = ".";
            } else {
                list.set(i, strA0e);
            }
            sbA0n.append(str2);
            strA0e = AnonymousClass001.A0e(strA0e, sbA0n);
            list.set(i, strA0e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.jar.JarFile, java.util.zip.ZipFile] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C12670ab A03(File file) throws Throwable {
        InputStream inputStream;
        ?? jarFile;
        Throwable th;
        String string;
        StringBuilder sbA0k;
        boolean z;
        String str;
        byte[] bArr;
        short sA03;
        int iA01;
        List list;
        InputStream inputStream2 = null;
        C12690ad c12690ad = new C12690ad();
        c12690ad.A01 = file;
        try {
            jarFile = new JarFile(file);
        } catch (C12710af e) {
            throw e;
        } catch (IOException e2) {
            e = e2;
            inputStream = null;
        } catch (Throwable th2) {
            throw th2;
        }
        try {
            ZipEntry entry = jarFile.getEntry("AndroidManifest.xml");
            if (entry == null) {
                throw new FileNotFoundException(AnonymousClass001.A0Z(file, "No manifest found in ", AnonymousClass001.A0k()));
            }
            InputStream inputStream3 = jarFile.getInputStream(entry);
            DataInputStream dataInputStream = new DataInputStream(inputStream3);
            C12660aa c12660aa = new C12660aa();
            c12660aa.A03 = dataInputStream;
            c12660aa.A02 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c12660aa.A01 = Integer.MIN_VALUE;
            c12660aa.A00 = 0;
            short sA032 = c12660aa.A03();
            short sA033 = c12660aa.A03();
            int iA02 = c12660aa.A02();
            if (sA032 == 3) {
                c12660aa.A01 = iA02 - 8;
                c12660aa.A00 = 0;
                int i = sA033 - 8;
                if (i > 0) {
                    c12660aa.A04(i);
                }
                C12660aa c12660aa2 = new C12660aa();
                c12660aa2.A03 = null;
                c12660aa2.A02 = c12660aa;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                while (c12660aa.A00 < c12660aa.A01) {
                    c12660aa2.A01 = Integer.MIN_VALUE;
                    c12660aa2.A00 = 0;
                    short sA034 = c12660aa2.A03();
                    short sA035 = c12660aa2.A03();
                    c12660aa2.A01 = c12660aa2.A02() - 8;
                    c12660aa2.A00 = 0;
                    if (sA034 != 1) {
                        if (sA034 == 258) {
                            c12660aa2.A02();
                            c12660aa2.A02();
                            int i2 = sA035 - (c12660aa2.A00 + 8);
                            if (i2 > 0) {
                                c12660aa2.A04(i2);
                            }
                            int i3 = c12660aa2.A00;
                            c12660aa2.A02();
                            int iA022 = c12660aa2.A02();
                            short sA036 = c12660aa2.A03();
                            c12660aa2.A03();
                            short sA037 = c12660aa2.A03();
                            c12660aa2.A03();
                            c12660aa2.A03();
                            c12660aa2.A03();
                            int i4 = sA036 - (c12660aa2.A00 - i3);
                            if (i4 > 0) {
                                c12660aa2.A04(i4);
                            }
                            String strA00 = A00(c12690ad, iA022);
                            if ("manifest".equals(strA00) && c12690ad.A00 == 0) {
                                c12690ad.A0B = true;
                                HashMap mapA01 = A01(c12660aa2, c12690ad, sA037);
                                String str2 = (String) mapA01.get("package");
                                c12690ad.A02 = str2;
                                if (str2 != null) {
                                    String str3 = (String) mapA01.get("versionName");
                                    c12690ad.A04 = str3;
                                    if (str3 != null) {
                                        String str4 = (String) mapA01.get("versionCode");
                                        c12690ad.A03 = str4;
                                        if (str4 == null) {
                                            string = "manifest does not have version code specified.";
                                        }
                                        c12660aa2.A04(c12660aa2.A01 - c12660aa2.A00);
                                        c12690ad.A00++;
                                    } else {
                                        string = "manifest does not have version name specified.";
                                    }
                                } else {
                                    string = "manifest does not have package name specified.";
                                }
                            } else {
                                if ("application".equals(strA00) && c12690ad.A0B && c12690ad.A00 == 1) {
                                    c12690ad.A0A = true;
                                } else if (this.A00.contains(strA00) && c12690ad.A0A && c12690ad.A00 == 2) {
                                    Object obj = A01(c12660aa2, c12690ad, sA037).get("name");
                                    if (obj != null) {
                                        if ("activity".equals(strA00) || "activity-alias".equals(strA00)) {
                                            list = c12690ad.A05;
                                        } else if (AsyncBroadcastReceiverObserver.RECEIVER.equals(strA00)) {
                                            list = c12690ad.A07;
                                        } else if ("service".equals(strA00)) {
                                            list = c12690ad.A08;
                                        } else if ("provider".equals(strA00)) {
                                            list = c12690ad.A06;
                                        }
                                        list.add(obj);
                                    } else {
                                        string = AbstractC10760Rg.A0k("component tag ", strA00, " did not include name attribute.");
                                    }
                                }
                                c12660aa2.A04(c12660aa2.A01 - c12660aa2.A00);
                                c12690ad.A00++;
                            }
                        } else if (sA034 == 259) {
                            c12690ad.A00--;
                            c12660aa2.A02();
                            c12660aa2.A02();
                            int i5 = sA035 - (c12660aa2.A00 + 8);
                            if (i5 > 0) {
                                c12660aa2.A04(i5);
                            }
                            int iA023 = c12660aa2.A02();
                            int iA024 = c12660aa2.A02();
                            String strA002 = iA023 < 0 ? null : A00(c12690ad, iA023);
                            String strA003 = A00(c12690ad, iA024);
                            boolean zEquals = "http://schemas.android.com/apk/res/android".equals(strA002);
                            if (zEquals && "manifest".equals(strA003) && c12690ad.A00 == 0) {
                                c12690ad.A0B = false;
                            } else if (zEquals && "application".equals(strA003) && c12690ad.A00 == 1) {
                                c12690ad.A0A = false;
                            }
                        }
                        c12660aa2.A04(c12660aa2.A01 - c12660aa2.A00);
                    } else {
                        int iA025 = c12660aa2.A02();
                        int iA026 = c12660aa2.A02();
                        int iA027 = c12660aa2.A02();
                        int iA028 = c12660aa2.A02();
                        c12660aa2.A02();
                        int i6 = sA035 - (c12660aa2.A00 + 8);
                        if (i6 >= 0) {
                            if (i6 > 0) {
                                c12660aa2.A04(i6);
                            }
                            HashMap mapA0w = AnonymousClass001.A0w();
                            for (int i7 = 0; i7 < iA025; i7++) {
                                AnonymousClass001.A1E(Integer.valueOf(c12660aa2.A02()), mapA0w, i7);
                            }
                            c12660aa2.A04(iA026 * 4);
                            int i8 = (iA028 - 8) - c12660aa2.A00;
                            if (i8 >= 0) {
                                if (i8 > 0) {
                                    c12660aa2.A04(i8);
                                }
                                if ((iA027 & 256) != 0) {
                                    z = true;
                                    str = "UTF-8";
                                } else {
                                    z = false;
                                    str = "UTF-16LE";
                                }
                                Charset charsetForName = Charset.forName(str);
                                for (int i9 = 0; i9 < iA025; i9++) {
                                    i8 = (c12660aa2.A00 + 8) - iA028;
                                    Integer numValueOf = Integer.valueOf(i8);
                                    if (mapA0w.containsKey(numValueOf)) {
                                        Object obj2 = mapA0w.get(numValueOf);
                                        string = "each string is expected to end with \\0 terminator.";
                                        if (z) {
                                            int i10 = 0;
                                            do {
                                                iA01 = c12660aa2.A01();
                                                if ((iA01 & 128) != 0) {
                                                    iA01 = ((iA01 & StringTreeSet.OFFSET_BASE_ENCODING) << 8) | c12660aa2.A01();
                                                }
                                                i10++;
                                            } while (i10 < 2);
                                            bArr = new byte[iA01];
                                            c12660aa2.A05(bArr);
                                            sA03 = c12660aa2.A01();
                                        } else {
                                            int iA03 = c12660aa2.A03();
                                            if ((32768 & iA03) != 0) {
                                                iA03 = ((iA03 & 32767) << 16) | c12660aa2.A03();
                                            }
                                            bArr = new byte[iA03 * 2];
                                            c12660aa2.A05(bArr);
                                            sA03 = c12660aa2.A03();
                                        }
                                        if (sA03 == 0) {
                                            c12690ad.A09.put(obj2, new String(bArr, charsetForName));
                                        }
                                    } else {
                                        sbA0k = AnonymousClass001.A0k();
                                        sbA0k.append("offset doesn't match string index: offset=");
                                    }
                                }
                                c12660aa2.A04(c12660aa2.A01 - c12660aa2.A00);
                                c12660aa2.A04(c12660aa2.A01 - c12660aa2.A00);
                            } else {
                                sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("consumed too much data from string index table: ");
                            }
                            sbA0k.append(i8);
                        } else {
                            sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("consumed too much data from string header: ");
                            sbA0k.append(i6);
                        }
                        string = sbA0k.toString();
                    }
                }
                List list2 = c12690ad.A05;
                A02(c12690ad, list2);
                List list3 = c12690ad.A07;
                A02(c12690ad, list3);
                List list4 = c12690ad.A06;
                A02(c12690ad, list4);
                List list5 = c12690ad.A08;
                A02(c12690ad, list5);
                String str5 = c12690ad.A02;
                String str6 = c12690ad.A03;
                String str7 = c12690ad.A04;
                C12670ab c12670ab = new C12670ab();
                c12670ab.A00 = str5;
                c12670ab.A01 = str6;
                c12670ab.A02 = str7;
                c12670ab.A03 = list2;
                c12670ab.A05 = list3;
                c12670ab.A04 = list4;
                c12670ab.A06 = list5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (inputStream3 != null) {
                    inputStream3.close();
                }
                jarFile.close();
                return c12670ab;
            }
            string = "stream is not an xml resource.";
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append("Failed to parse AndroidManifest.xml in ");
            sbA0k2.append(c12690ad.A01);
            sbA0k2.append(": ");
            throw new C12710af(AnonymousClass001.A0e(string, sbA0k2));
        } catch (C12710af e3) {
            throw e3;
        } catch (IOException e4) {
            e = e4;
            inputStream = null;
            inputStream2 = jarFile;
            try {
                throw new C12710af(AnonymousClass001.A0Z(file, "Failed to parse manifest from ", AnonymousClass001.A0k()), e);
            } catch (Throwable th3) {
                th = th3;
                jarFile = inputStream2;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                if (jarFile != 0) {
                    throw th;
                }
                jarFile.close();
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            if (inputStream2 != null) {
            }
            if (jarFile != 0) {
            }
        }
    }

    public static String A00(C12690ad c12690ad, int i) {
        String strA0c = AnonymousClass001.A0c(Integer.valueOf(i), c12690ad.A09);
        if (strA0c != null) {
            return strA0c;
        }
        throw AnonymousClass001.A0P(AbstractC10760Rg.A0V("String not found: ", i));
    }

    public C12700ae() {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        hashSetA0x.add("activity");
        hashSetA0x.add("activity-alias");
        hashSetA0x.add(AsyncBroadcastReceiverObserver.RECEIVER);
        hashSetA0x.add("service");
        hashSetA0x.add("provider");
        this.A00 = Collections.unmodifiableSet(hashSetA0x);
    }

    public static HashMap A01(C12660aa c12660aa, C12690ad c12690ad, int i) throws IOException {
        String strA00;
        HashMap mapA0w = AnonymousClass001.A0w();
        for (int i2 = 0; i2 < i; i2++) {
            int iA02 = c12660aa.A02();
            int iA022 = c12660aa.A02();
            int iA023 = c12660aa.A02();
            int i3 = c12660aa.A00;
            short sA03 = c12660aa.A03();
            c12660aa.A01();
            c12660aa.A01();
            int iA024 = c12660aa.A02();
            int i4 = sA03 - (c12660aa.A00 - i3);
            if (i4 > 0) {
                c12660aa.A04(i4);
            }
            if (iA02 >= 0) {
                A00(c12690ad, iA02);
            }
            String strA002 = A00(c12690ad, iA022);
            if (iA023 < 0) {
                strA00 = Integer.toString(iA024);
                if (strA00 != null) {
                }
            } else {
                strA00 = A00(c12690ad, iA023);
            }
            mapA0w.put(strA002, strA00);
        }
        return mapA0w;
    }
}
