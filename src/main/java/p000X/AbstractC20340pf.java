package p000X;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: X.0pf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC20340pf {
    public static char A00(File file) {
        EnumC20420pn enumC20420pn;
        RandomAccessFile randomAccessFile;
        if (file.exists()) {
            try {
                randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                } finally {
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateNativeParser", e, null);
                C18960nH.A0I("lacrima", "Reading AppStateNativeParser failed", e);
            }
            if (randomAccessFile.length() != 0) {
                char c = (char) randomAccessFile.readByte();
                randomAccessFile.close();
                return c;
            }
            randomAccessFile.close();
            enumC20420pn = EnumC20420pn.A0A;
        } else {
            enumC20420pn = EnumC20420pn.A0Z;
        }
        return enumC20420pn.mSymbol;
    }
}
