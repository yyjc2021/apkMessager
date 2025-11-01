package p000X;

import java.io.File;
import java.io.IOException;

/* renamed from: X.04l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC060504l {
    public static void A00(File file, String str) throws IOException {
        try {
            new File(file, AbstractC10760Rg.A0Z(str, "_done")).createNewFile();
        } catch (IOException e) {
            AbstractC23000uN.A00().C3q("MarkAssembled", e, null);
        }
    }
}
