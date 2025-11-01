package p000X;

import android.content.res.AssetManager;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import dalvik.annotation.optimization.NeverInline;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.CharBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* renamed from: X.1ZM, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1ZM {
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ad A[Catch: IOException -> 0x0185, NumberFormatException -> 0x0189, TryCatch #2 {IOException -> 0x0185, NumberFormatException -> 0x0189, blocks: (B:3:0x000c, B:6:0x0018, B:8:0x0025, B:10:0x002b, B:12:0x0031, B:14:0x003b, B:16:0x0047, B:18:0x004d, B:20:0x0065, B:22:0x006e, B:25:0x0075, B:27:0x007f, B:29:0x0087, B:31:0x0093, B:57:0x015f, B:32:0x009b, B:34:0x00a3, B:40:0x00c3, B:41:0x00c9, B:36:0x00ad, B:39:0x00b6, B:42:0x00cd, B:44:0x00d5, B:46:0x00db, B:48:0x00ec, B:50:0x00f2, B:52:0x0101, B:54:0x0107, B:56:0x0151, B:59:0x0163, B:61:0x0169, B:63:0x016f, B:65:0x0181), top: B:73:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C32381Zq A00(ReadableByteChannel readableByteChannel) {
        String str;
        ByteBuffer byteBufferAllocate;
        String str2;
        Object[] objArr;
        String strA0V;
        C32381Zq c32381Zq = new C32381Zq();
        try {
            byteBufferAllocate = ByteBuffer.allocate(2);
        } catch (IOException e) {
            e = e;
            str = "getHeaderInfoFromParamsMapFile: IOException";
            C18960nH.A0S("FileParsingUtils", e, str);
            return c32381Zq;
        } catch (NumberFormatException e2) {
            e = e2;
            str = "getHeaderInfoFromParamsMapFile: NumberFormatException while getting content from v2";
            C18960nH.A0S("FileParsingUtils", e, str);
            return c32381Zq;
        }
        if (readableByteChannel.read(byteBufferAllocate) == 2) {
            byteBufferAllocate.flip();
            CharBuffer charBufferDecode = Charset.forName("US-ASCII").decode(byteBufferAllocate);
            if (charBufferDecode == null) {
                C18960nH.A0G("FileParsingUtils", "getHeaderInfoFromParamsMapFile: failed to get first two byte");
                return c32381Zq;
            }
            String string = charBufferDecode.toString();
            if (string != null) {
                if (string.equals("v2")) {
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(128);
                    if (readableByteChannel.read(byteBufferAllocate2) < 0) {
                        C18960nH.A0G("FileParsingUtils", "getHeaderInfoFromParamsMapFile: failed to get first line");
                        return c32381Zq;
                    }
                    byteBufferAllocate2.flip();
                    String[] strArrSplit = Charset.forName("US-ASCII").decode(byteBufferAllocate2).toString().split("\\r?\\n");
                    int length = strArrSplit.length;
                    if (length != 0) {
                        String[] strArrSplit2 = strArrSplit[0].split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                        int length2 = strArrSplit2.length;
                        if (length2 >= 2) {
                            c32381Zq.A07 = strArrSplit2[1];
                        }
                        if (length2 >= 3) {
                            c32381Zq.A01 = Integer.parseInt(strArrSplit2[2]);
                        }
                        if (length >= 2) {
                            String str3 = strArrSplit[1];
                            if (str3.length() >= 2) {
                                String[] strArrSplit3 = str3.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                                String str4 = strArrSplit3[0];
                                if (str4.length() < 2) {
                                    str2 = "getHeaderInfoFromParamsMapFile: Second line had unexpected format: %s";
                                    objArr = new Object[]{str3};
                                } else {
                                    if (str4.charAt(0) == '*') {
                                        Character.isLetter(strArrSplit3[0].charAt(1));
                                        return c32381Zq;
                                    }
                                    str2 = "getHeaderInfoFromParamsMapFile: Second line didn't start with a config: %s";
                                    objArr = new Object[1];
                                    strA0V = strArrSplit[1];
                                }
                            } else {
                                str2 = "getHeaderInfoFromParamsMapFile: Failed when reading second line - %s";
                                objArr = new Object[1];
                                strA0V = length < 2 ? "Only one line read" : AbstractC10760Rg.A0V("Line too short - ", strArrSplit[1].length());
                            }
                            objArr[0] = strA0V;
                        }
                    }
                    return c32381Zq;
                }
                if (!string.equals("v4")) {
                    C18960nH.A0G("FileParsingUtils", "getSchemaHashFromMclistFile: failed to get header version");
                    return c32381Zq;
                }
                ByteBuffer byteBufferAllocate3 = ByteBuffer.allocate(28);
                byteBufferAllocate3.order(ByteOrder.LITTLE_ENDIAN);
                if (readableByteChannel.read(byteBufferAllocate3) != 28) {
                    C18960nH.A0G("FileParsingUtils", "getSchemaHashFromMclistFile: failed to get header required info");
                    return c32381Zq;
                }
                byteBufferAllocate3.flip();
                short s = byteBufferAllocate3.getShort();
                if (byteBufferAllocate3.getShort() != Short.MAX_VALUE) {
                    C18960nH.A0G("FileParsingUtils", "getSchemaHashFromMclistFile: magic mismatch");
                    return c32381Zq;
                }
                c32381Zq.A01 = byteBufferAllocate3.getShort() & 65535;
                c32381Zq.A05 = byteBufferAllocate3.getShort() & 65535;
                c32381Zq.A00 = byteBufferAllocate3.getShort() & 65535;
                c32381Zq.A03 = byteBufferAllocate3.getShort() & 65535;
                c32381Zq.A02 = byteBufferAllocate3.getShort() & 65535;
                c32381Zq.A06 = byteBufferAllocate3.getShort() & 65535;
                byteBufferAllocate3.position(24);
                c32381Zq.A04 = byteBufferAllocate3.getShort() & 65535;
                byteBufferAllocate3.position(26);
                short s2 = byteBufferAllocate3.getShort();
                ByteBuffer byteBufferAllocate4 = ByteBuffer.allocate(s2);
                int i = s2 + 30;
                if (s == i) {
                    if (readableByteChannel.read(byteBufferAllocate4) != s2) {
                        C18960nH.A0G("FileParsingUtils", "getSchemaHashFromMclistFile: failed to read hash");
                        return c32381Zq;
                    }
                    byteBufferAllocate4.flip();
                    c32381Zq.A07 = Charset.forName("US-ASCII").decode(byteBufferAllocate4).toString();
                    return c32381Zq;
                }
                str2 = "getSchemaHashFromMclistFile: header size doesn't match, in file: %d, read: %d";
                objArr = new Object[]{Integer.valueOf(s), Integer.valueOf(i)};
                C18960nH.A0P("FileParsingUtils", str2, objArr);
                return c32381Zq;
            }
        }
        C18960nH.A0G("FileParsingUtils", "getHeaderInfoFromParamsMapFile: failed to get first two chars");
        return c32381Zq;
    }

    public static String A01() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            FileInputStream fileInputStream = new FileInputStream("");
            try {
                String strA03 = A03(fileInputStream);
                fileInputStream.close();
                return strA03;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                }
                throw th;
            }
        } catch (FileNotFoundException e) {
            C18960nH.A0L("FileParsingUtils", "getFileContentAsString: failed. File does not exist: %s ", e, "");
            return "";
        } catch (IOException e2) {
            C18960nH.A0M("FileParsingUtils", "getFileContentAsString: failed for path: %s ", e2, "");
            return "";
        }
    }

    @NeverInline
    public static String A02(int i) {
        return i <= 2 ? "params_map_v4_u0.txt" : AbstractC10760Rg.A0k("params_map_v4_u", String.valueOf(i), ".txt");
    }

    public static String A03(InputStream inputStream) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charset.forName(StandardCharsets.UTF_8.name())));
            while (true) {
                try {
                    int i = bufferedReader.read();
                    if (i == -1) {
                        break;
                    }
                    sbA0k.append((char) i);
                } finally {
                }
            }
            bufferedReader.close();
        } catch (FileNotFoundException e) {
            C18960nH.A0L("FileParsingUtils", "getFileContentAsString: failed. File does not exist: %s ", e, inputStream);
        } catch (IOException e2) {
            C18960nH.A0J("FileParsingUtils", "getFileContentAsString: failed due to exception: ", e2);
        }
        return sbA0k.toString();
    }

    public static byte[] A04(AssetManager assetManager, String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        byte[] byteArray;
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            InputStream inputStreamOpen = assetManager.open(str, 3);
            if (inputStreamOpen == null) {
                return null;
            }
            try {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                } catch (IOException e) {
                    C18960nH.A0J("FileParsingUtils", "getFileContentAsByte: failed due to exception: ", e);
                    byteArray = null;
                }
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStreamOpen.read(bArr, 0, 1024);
                        if (i == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                    byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    inputStreamOpen.close();
                    return byteArray;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } finally {
            }
        } catch (IOException e2) {
            C18960nH.A0P("FileParsingUtils", "getFileContentAsByteFromAssets: failed to get file %s, due to exception: ", str, e2);
            return null;
        }
    }

    public static int[] A05(ReadableByteChannel readableByteChannel, int i) {
        if (i <= 0) {
            C18960nH.A0P("FileParsingUtils", "loadParamsArrayFromChannel: received unexpected param size: %d", AnonymousClass001.A1Z(i));
            return new int[0];
        }
        int[] iArr = new int[i];
        int i2 = i * 4;
        try {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i2);
            byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            if (readableByteChannel.read(byteBufferAllocateDirect) != i2) {
                C18960nH.A0P("FileParsingUtils", "populateTranslationTableNewToNew: Failed loading params_map v4 file, didn't read expected param size: %d", Integer.valueOf(i / 2));
            }
            byteBufferAllocateDirect.flip();
            byteBufferAllocateDirect.asIntBuffer().get(iArr);
            return iArr;
        } catch (IOException e) {
            C18960nH.A0S("FileParsingUtils", e, "buildTranslationTable load into array failed");
            return iArr;
        }
    }
}
