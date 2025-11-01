package p000X;

import java.io.File;
import java.io.IOException;
import java.util.regex.Pattern;

/* renamed from: X.1BB, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1BB {
    public static final Pattern A00 = Pattern.compile("(\\d+)\\.mctable");

    public static String A00(int i, String str, String str2) {
        String strA0k = AbstractC10760Rg.A0k(str2.isEmpty() ? "" : AbstractC10760Rg.A0Z("_", str2), ".data", "/");
        if (i == 1) {
            str = "sessionless";
        } else if (i != 2 && i != 3 && i != 4) {
            str = AbstractC10760Rg.A0F(i, "u", "_", str);
        }
        return AbstractC10760Rg.A0Z(str, strA0k);
    }

    public static String A01(File file) throws IOException {
        try {
            String canonicalPath = file.getCanonicalPath();
            if (!canonicalPath.endsWith("/")) {
                canonicalPath = AbstractC10760Rg.A0Z(canonicalPath, "/");
            }
            return AbstractC10760Rg.A0x(canonicalPath, "mobileconfig", "".isEmpty() ? "" : AbstractC10760Rg.A0Z("_", ""), "/");
        } catch (IOException e) {
            C18960nH.A0N("MobileConfigFilesOnDiskUtils", "In getBufferPath, failed to get canonical path for data dir %s: %s", file, e);
            return "";
        }
    }
}
