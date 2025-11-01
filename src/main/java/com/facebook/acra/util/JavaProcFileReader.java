package com.facebook.acra.util;

import android.os.Process;
import com.facebook.acra.util.ProcFileReader;
import com.facebook.common.dextricks.Constants;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C18960nH;

/* loaded from: classes.dex */
public class JavaProcFileReader extends ProcFileReader {
    public static final String FD_DIR_STRING = "/fd/";
    public static final String LS_SYMLINK_ARROW = " -> ";
    public static final String PIPE_STRING = "pipe";
    public static final String SOCKET_STRING = "socket";
    public static final String TAG = "JavaProcFileReader";
    public static JavaProcFileReader sInstance;
    public static final String FD_DIR = String.format("/proc/%s/fd", AnonymousClass001.A1Z(Process.myPid()));
    public static final int[] PROC_OPEN_FD_LIMITS_FORMAT = {32, 32, 288, 4384, 4384, 288};

    public static int findNewLineOrEnd(byte[] bArr, int i) {
        byte b;
        int length = bArr.length;
        if (i >= length) {
            return -1;
        }
        while (i < length - 1 && (b = bArr[i]) != 10 && b != 0) {
            i++;
        }
        return i;
    }

    public static boolean startsWithOffset(byte[] bArr, int i, byte[] bArr2) {
        int length = bArr.length - i;
        int length2 = bArr2.length;
        if (length < length2) {
            return false;
        }
        for (int i2 = 0; i2 < length2; i2++) {
            if (bArr[i2 + i] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    public static synchronized JavaProcFileReader getInstance() {
        JavaProcFileReader javaProcFileReader;
        javaProcFileReader = sInstance;
        if (javaProcFileReader == null) {
            javaProcFileReader = new JavaProcFileReader();
            sInstance = javaProcFileReader;
        }
        return javaProcFileReader;
    }

    @Override // com.facebook.acra.util.ProcFileReader
    public int getOpenFDCount() {
        try {
            String[] list = AnonymousClass001.A0G(FD_DIR).list();
            if (list != null) {
                return list.length;
            }
            return -1;
        } catch (SecurityException e) {
            C18960nH.A0E(TAG, e.getMessage());
            return -2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00e7 A[SYNTHETIC] */
    @Override // com.facebook.acra.util.ProcFileReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ProcFileReader.OpenFDLimits getOpenFDLimits() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        int i;
        boolean z;
        byte b;
        byte[] bArr = new byte[Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED];
        byte[] bytes = "Max open files".getBytes();
        String[] strArr = new String[2];
        try {
            FileInputStream fileInputStream = new FileInputStream("/proc/self/limits");
            try {
                int i2 = fileInputStream.read(bArr, 0, 8191);
                bArr[i2] = 0;
                fileInputStream.close();
                int i3 = 0;
                while (true) {
                    if ((i2 - 1) - i3 <= bytes.length) {
                        break;
                    }
                    int iFindNewLineOrEnd = findNewLineOrEnd(bArr, i3);
                    if (startsWithOffset(bArr, i3, bytes)) {
                        int[] iArr = PROC_OPEN_FD_LIMITS_FORMAT;
                        int length = iArr.length;
                        int iMax = Math.max(2, Math.max(0, 0));
                        int i4 = i3;
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < length) {
                            int i7 = iArr[i5];
                            if ((i7 & 512) == 0) {
                                if ((i7 & 1024) != 0) {
                                    if (bArr[i3] != 34) {
                                        i7 &= -1025;
                                    }
                                }
                                byte b2 = (char) (i7 & 255);
                                if (i4 >= iFindNewLineOrEnd) {
                                    if ((i7 & 512) != 0) {
                                        i = i4;
                                        while (i < iFindNewLineOrEnd && bArr[i] != 41) {
                                            i++;
                                        }
                                    } else {
                                        i = i4;
                                        if ((i7 & 1024) == 0) {
                                            i = -1;
                                            i3 = i4;
                                            while (i3 < iFindNewLineOrEnd && bArr[i3] != b2) {
                                                i3++;
                                            }
                                            if (i < 0) {
                                                i = i3;
                                            }
                                            if (i3 < iFindNewLineOrEnd) {
                                                i3++;
                                                if ((i7 & 256) != 0) {
                                                    while (i3 < iFindNewLineOrEnd && bArr[i3] == b2) {
                                                        i3++;
                                                    }
                                                }
                                            }
                                            if ((i7 & 28672) != 0) {
                                                if (i < 8192) {
                                                    z = true;
                                                    b = bArr[i];
                                                    bArr[i] = 0;
                                                } else {
                                                    z = false;
                                                    b = 0;
                                                }
                                                if ((i7 & 4096) != 0 && i6 < 2) {
                                                    int i8 = i4;
                                                    while (true) {
                                                        if (i8 >= 8192) {
                                                            i8 = Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                                                            break;
                                                        }
                                                        if (bArr[i8] == 0) {
                                                            break;
                                                        }
                                                        i8++;
                                                    }
                                                    strArr[i6] = new String(bArr, i4, i8 - i4);
                                                }
                                                if (z) {
                                                    bArr[i] = b;
                                                }
                                                i6++;
                                                if (i6 >= iMax) {
                                                    break;
                                                }
                                            }
                                            i5++;
                                            i4 = i3;
                                        } else {
                                            while (bArr[i] != 34 && i < iFindNewLineOrEnd) {
                                                i++;
                                            }
                                        }
                                    }
                                    i3 = i + 1;
                                    while (i3 < iFindNewLineOrEnd) {
                                        i3++;
                                    }
                                    if (i < 0) {
                                    }
                                    if (i3 < iFindNewLineOrEnd) {
                                    }
                                    if ((i7 & 28672) != 0) {
                                    }
                                    i5++;
                                    i4 = i3;
                                }
                            }
                            i4 = i3 + 1;
                            byte b22 = (char) (i7 & 255);
                            if (i4 >= iFindNewLineOrEnd) {
                            }
                        }
                        return new ProcFileReader.OpenFDLimits(Integer.parseInt(strArr[0]), Integer.parseInt(strArr[1]));
                    }
                    i3 = iFindNewLineOrEnd + 1;
                }
                return null;
            } finally {
            }
        } catch (IOException e) {
            C18960nH.A0R(TAG, e, "Failed to read /proc/self/limits");
            return null;
        }
    }

    @Override // com.facebook.acra.util.ProcFileReader
    public String getOpenFileDescriptors() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        try {
            String[] strArrSplit = CommandOutputCollector.collect("/system/bin/ls", "-l", String.format(FD_DIR, new Object[0])).split("\n");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (int i = 1; i < strArrSplit.length; i++) {
                String str = strArrSplit[i];
                int iLastIndexOf = str.lastIndexOf(LS_SYMLINK_ARROW);
                if (iLastIndexOf != -1) {
                    String strSubstring = str.substring(iLastIndexOf + 4);
                    int iLastIndexOf2 = strSubstring.lastIndexOf(FD_DIR_STRING);
                    String strSubstring2 = iLastIndexOf2 == -1 ? strSubstring : strSubstring.substring(iLastIndexOf2 + 4);
                    if (strSubstring2.startsWith(PIPE_STRING)) {
                        strSubstring = PIPE_STRING;
                    } else if (strSubstring2.startsWith(SOCKET_STRING)) {
                        strSubstring = SOCKET_STRING;
                    }
                    Counter counter = (Counter) linkedHashMap.get(strSubstring);
                    if (counter == null) {
                        counter = new Counter();
                        linkedHashMap.put(strSubstring, counter);
                    }
                    counter.count++;
                }
            }
            Iterator itA10 = AnonymousClass001.A10(linkedHashMap);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                sbA0k.append(AnonymousClass001.A0j(entryA13));
                sbA0k.append(" ");
                sbA0k.append(((Counter) entryA13.getValue()).count);
                sbA0k.append("\n");
            }
            return sbA0k.toString();
        } catch (IOException | IndexOutOfBoundsException | SecurityException e) {
            C18960nH.A0Q(TAG, e, "Exception caught while reading open file descriptors");
            return e.getMessage() != null ? e.getMessage() : "Exception caught while reading open file descriptors";
        }
    }

    public class Counter {
        public int count;

        public /* synthetic */ Counter(AbstractC00871 abstractC00871) {
        }

        public Counter() {
        }
    }
}
