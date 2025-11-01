package p000X;

import android.content.Context;
import android.os.StrictMode;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;

/* renamed from: X.0vK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC23550vK {
    public static final HashMap A00(Context context) throws IOException {
        Object objValueOf;
        HashMap mapA0w = AnonymousClass001.A0w();
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            File fileA0F = AnonymousClass001.A0F(context.getDir("light_prefs", 0), context.getPackageName());
            fileA0F.mkdirs();
            File fileA0F2 = AnonymousClass001.A0F(fileA0F, "default_phone_id");
            if (!fileA0F2.exists()) {
                return mapA0w;
            }
            try {
                DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(fileA0F2), 512));
                try {
                    int unsignedByte = dataInputStream.readUnsignedByte();
                    if (unsignedByte != 1) {
                        throw AbstractC10760Rg.A03("Expected version 1; got ", unsignedByte);
                    }
                    int i = dataInputStream.readInt();
                    while (true) {
                        int i2 = i - 1;
                        if (i <= 0) {
                            dataInputStream.close();
                            return mapA0w;
                        }
                        int unsignedByte2 = dataInputStream.readUnsignedByte();
                        String utf = dataInputStream.readUTF();
                        if (unsignedByte2 == 0) {
                            objValueOf = Boolean.valueOf(dataInputStream.readBoolean());
                        } else if (unsignedByte2 == 1) {
                            objValueOf = Integer.valueOf(dataInputStream.readInt());
                        } else if (unsignedByte2 == 2) {
                            objValueOf = Long.valueOf(dataInputStream.readLong());
                        } else if (unsignedByte2 == 3) {
                            objValueOf = Float.valueOf(dataInputStream.readFloat());
                        } else if (unsignedByte2 == 4) {
                            objValueOf = Double.valueOf(dataInputStream.readDouble());
                        } else {
                            if (unsignedByte2 != 5) {
                                throw AbstractC10760Rg.A03("Unsupported type with ordinal: ", unsignedByte2);
                            }
                            objValueOf = dataInputStream.readUTF();
                        }
                        mapA0w.put(utf, objValueOf);
                        i = i2;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        C0GM.A00(dataInputStream, th);
                        throw th2;
                    }
                }
            } catch (IOException | ArrayStoreException unused) {
                fileA0F2.delete();
                return mapA0w;
            }
        } finally {
            if (threadPolicyAllowThreadDiskReads != null) {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            }
        }
    }
}
