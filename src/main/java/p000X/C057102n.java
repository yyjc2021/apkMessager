package p000X;

import android.util.Base64OutputStream;
import dalvik.annotation.optimization.NeverInline;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* renamed from: X.02n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C057102n {
    public static final Map A02 = new HashMap();
    public final Object A00 = new Object();
    public final InterfaceC12750aj A01;

    public final void A03(Map map) throws IOException {
        C24750yX.A0G(map, 0);
        File file = (File) this.A01.get();
        if (file.exists()) {
            try {
                try {
                    DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(file), 512));
                    try {
                        A00(dataInputStream, map);
                        dataInputStream.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            C0GM.A00(dataInputStream, th);
                            throw th2;
                        }
                    }
                } catch (C79133m1 | ArrayStoreException | IllegalArgumentException e) {
                    A01(file, e, true);
                }
            } catch (IOException e2) {
                A01(file, e2, false);
            }
        }
    }

    @NeverInline
    private final void A01(File file, Throwable th, boolean z) {
        try {
            C18960nH.A08(C057102n.class, "Failed to read or parse SharedPreferences from: %s; Raw file: %s", th, file.getAbsolutePath(), A02());
            if (z) {
                file.delete();
            }
        } catch (Throwable th2) {
            AbstractC22810u3.A01(th2, th);
            C18960nH.A0H("LightSharedPreferencesStorage", "Error while logging exception", th2);
        }
    }

    public final String A02() throws IOException {
        try {
            File file = (File) this.A01.get();
            FileInputStream fileInputStream = new FileInputStream(file);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) file.length());
            Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 0);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        base64OutputStream.close();
                        String string = byteArrayOutputStream.toString("UTF-8");
                        C24750yX.A0C(string);
                        return string;
                    }
                    base64OutputStream.write(bArr, 0, i);
                }
            } finally {
                fileInputStream.close();
                base64OutputStream.close();
            }
        } catch (IOException e) {
            String message = e.getMessage();
            if (message == null) {
                message = "description N/A";
            }
            C18960nH.A0I("LightSharedPreferencesStorage", "Error reading raw preferences file", e);
            return AbstractC10760Rg.A0a("[I/O error: ", message, ']');
        }
    }

    public C057102n(InterfaceC12750aj interfaceC12750aj) {
        this.A01 = interfaceC12750aj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.AbstractCollection, java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Boolean] */
    public static final void A00(DataInputStream dataInputStream, Map map) throws Exception {
        ?? utf;
        int unsignedByte = dataInputStream.readUnsignedByte();
        if (unsignedByte != 1) {
            final String strA0V = AbstractC10760Rg.A0V("Expected version 1; got ", unsignedByte);
            throw new Exception(strA0V) { // from class: X.3m1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(strA0V);
                    C24750yX.A0G(strA0V, 1);
                }
            };
        }
        int i = dataInputStream.readInt();
        while (true) {
            int i2 = i - 1;
            if (i <= 0) {
                return;
            }
            int unsignedByte2 = dataInputStream.readUnsignedByte();
            String utf2 = dataInputStream.readUTF();
            switch (unsignedByte2) {
                case 0:
                    utf = Boolean.valueOf(dataInputStream.readBoolean());
                    break;
                case 1:
                    utf = Integer.valueOf(dataInputStream.readInt());
                    break;
                case 2:
                    utf = Long.valueOf(dataInputStream.readLong());
                    break;
                case 3:
                    utf = Float.valueOf(dataInputStream.readFloat());
                    break;
                case 4:
                    utf = Double.valueOf(dataInputStream.readDouble());
                    break;
                case 5:
                    utf = dataInputStream.readUTF();
                    break;
                case 6:
                    int i3 = dataInputStream.readInt();
                    utf = new HashSet(i3);
                    while (true) {
                        int i4 = i3 - 1;
                        if (i3 > 0) {
                            String utf3 = dataInputStream.readUTF();
                            C24750yX.A0C(utf3);
                            utf.add(utf3);
                            i3 = i4;
                        }
                    }
                    break;
                default:
                    throw AbstractC10760Rg.A03("Unsupported type with ordinal: ", unsignedByte2);
            }
            map.put(utf2, utf);
            i = i2;
        }
    }
}
