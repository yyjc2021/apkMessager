package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.nio.MappedByteBuffer;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0qi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20880qi {
    public static final byte[] A02 = new byte[100];
    public static final char[] A03 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public final Map A00;
    public final InterfaceC20660qI A01;

    public static void A01(File file, String str, String str2, Properties properties) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            properties.store(fileOutputStream, AbstractC10760Rg.A0Z(str2, str));
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v42, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.io.File[]] */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.0q9, java.io.RandomAccessFile] */
    public void A02(File file, String str, Properties properties, boolean z) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ?? ListFiles;
        long filePointer;
        String str2 = str;
        try {
            if ("perf".equals(str2)) {
                try {
                    Map map = this.A00;
                    C20670qJ c20670qJAIv = (C20670qJ) map.get(file.getPath());
                    if (c20670qJAIv == null) {
                        c20670qJAIv = this.A01.AIv(file, 4096);
                        if (c20670qJAIv == null) {
                            C0OO.A00(c20670qJAIv);
                            throw C0RU.createAndThrow();
                        }
                        map.put(file.getPath(), c20670qJAIv);
                    }
                    MappedByteBuffer mappedByteBuffer = c20670qJAIv.A00;
                    mappedByteBuffer.clear();
                    for (Map.Entry entry : properties.entrySet()) {
                        String string = entry.getKey().toString();
                        String string2 = entry.getValue().toString();
                        mappedByteBuffer.put(A00(string, true).getBytes("Ascii"));
                        mappedByteBuffer.put(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR.getBytes("Ascii"));
                        mappedByteBuffer.put(A00(string2, false).getBytes("Ascii"));
                        mappedByteBuffer.put("\n".getBytes("Ascii"));
                    }
                    mappedByteBuffer.put("#".getBytes("Ascii"));
                    return;
                } catch (Throwable th) {
                    ListFiles = "MappedPropStore";
                    AbstractC23000uN.A00().C3q("MappedPropStore", th, null);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    if (str == null) {
                        str2 = "";
                    }
                    try {
                        properties.store(fileOutputStream, AbstractC10760Rg.A0Z("fallover ", str2));
                        fileOutputStream.close();
                        return;
                    } catch (Throwable th2) {
                        fileOutputStream.close();
                        throw th2;
                    }
                }
            }
            File file2 = new File(AbstractC10760Rg.A0Z(file.getPath(), "_tmp"));
            if (str != null) {
                ?? A00 = C20580q9.A00(str2);
                synchronized (A00.A03) {
                    File file3 = A00.A02;
                    String strA0Z = AbstractC10760Rg.A0Z("Did you call FixedLengthFiles.init()? - pool: ", A00.A04);
                    if (file3 != null) {
                        boolean z2 = !A00.A02.getPath().equals(file2.getParent());
                        if (z2) {
                            ListFiles = A00.A02.listFiles();
                            try {
                                if (ListFiles != 0 && ListFiles.length > 0 && ListFiles[0].renameTo(file2)) {
                                    try {
                                        RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
                                        randomAccessFile.write("# ".getBytes("Ascii"));
                                        randomAccessFile.write(str2.getBytes("Ascii"));
                                        randomAccessFile.write("\n".getBytes("Ascii"));
                                        Iterator it = properties.entrySet().iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                Map.Entry entry2 = (Map.Entry) it.next();
                                                String string3 = entry2.getKey().toString();
                                                String string4 = entry2.getValue().toString();
                                                byte[] bytes = A00(string3, true).getBytes("Ascii");
                                                byte[] bytes2 = A00(string4, false).getBytes("Ascii");
                                                if (randomAccessFile.getFilePointer() + bytes.length + bytes2.length + 25 > randomAccessFile.length()) {
                                                    randomAccessFile.write("trimmed_report=true\n#".getBytes("Ascii"));
                                                    randomAccessFile.close();
                                                    A01(file2, str2, " store (too large) ", properties);
                                                    break;
                                                } else {
                                                    randomAccessFile.write(bytes);
                                                    randomAccessFile.write(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR.getBytes("Ascii"));
                                                    randomAccessFile.write(bytes2);
                                                    randomAccessFile.write("\n".getBytes("Ascii"));
                                                }
                                            } else {
                                                if (!z || randomAccessFile.length() > 100000) {
                                                    byte[] bytes3 = "# ".getBytes("Ascii");
                                                    do {
                                                        randomAccessFile.write(bytes3);
                                                        filePointer = randomAccessFile.getFilePointer();
                                                        bytes3 = A02;
                                                    } while (filePointer + 100 < randomAccessFile.length());
                                                    while (randomAccessFile.getFilePointer() + 100 < randomAccessFile.length()) {
                                                        randomAccessFile.writeByte(0);
                                                    }
                                                } else {
                                                    randomAccessFile.write("# ".getBytes("Ascii"));
                                                    randomAccessFile.write(new byte[(int) (randomAccessFile.length() - randomAccessFile.getFilePointer())]);
                                                }
                                                randomAccessFile.close();
                                            }
                                        }
                                        randomAccessFile.close();
                                    } catch (FileNotFoundException e) {
                                        AbstractC23000uN.A00().C3q("FixedLenFilesReserve", e, null);
                                        C18960nH.A0I("lacrima", "Cannot reserve file", e);
                                    }
                                }
                                A01(file2, str2, " store (reserve)", properties);
                            } finally {
                            }
                        } else {
                            C06D.A05(z2, "Destination file cannot be in the pool directory");
                        }
                    } else {
                        C06D.A03(file3, strA0Z);
                    }
                    throw C0RU.createAndThrow();
                }
            }
            A01(file2, "", "no pool", properties);
            if (!file2.renameTo(file)) {
                throw AnonymousClass001.A0H(AbstractC10760Rg.A0Z("Could not rename file: ", file.getName()));
            }
            return;
        } catch (Throwable th3) {
            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(ListFiles, th3);
            throw ListFiles;
        }
        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(ListFiles, th3);
        throw ListFiles;
    }

    public C20880qi(InterfaceC20660qI interfaceC20660qI) {
        this.A00 = new ConcurrentHashMap();
        this.A01 = interfaceC20660qI;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        if (r1 < r4) goto L11;
     */
    /* JADX WARN: Path cross not found for [B:10:0x001d, B:4:0x000e], limit reached: 38 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0075 -> B:8:0x0018). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0078 -> B:8:0x0018). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x007b -> B:8:0x0018). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x007e -> B:8:0x0018). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A00(String str, boolean z) {
        String str2;
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        int i = 0;
        if (!z) {
            if (length > 0) {
                if (str.charAt(0) != ' ') {
                    char cCharAt = str.charAt(i);
                    switch (cCharAt) {
                        case '\t':
                            str2 = "\\t";
                            break;
                        case '\n':
                            str2 = "\\n";
                            break;
                        case 11:
                        default:
                            if ((z && cCharAt == ' ') || cCharAt == '\\' || cCharAt == '#' || cCharAt == '!' || cCharAt == ':' || cCharAt == '=') {
                                sb.append('\\');
                            } else if (cCharAt < ' ' || cCharAt > '~') {
                                sb.append("\\u");
                                char[] cArr = A03;
                                sb.append(cArr[(cCharAt >>> '\f') & 15]);
                                sb.append(cArr[(cCharAt >>> '\b') & 15]);
                                sb.append(cArr[(cCharAt >>> 4) & 15]);
                                cCharAt = cArr[(cCharAt >>> 0) & 15];
                            }
                            sb.append(cCharAt);
                            i++;
                            break;
                        case '\f':
                            str2 = "\\f";
                            break;
                        case '\r':
                            str2 = "\\r";
                            break;
                    }
                } else {
                    str2 = "\\ ";
                }
                sb.append(str2);
                i++;
            }
            return sb.toString();
        }
    }

    public C20880qi() {
    }
}
