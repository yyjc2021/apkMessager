package p000X;

import java.io.File;

/* renamed from: X.3Em, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3Em {
    public static String A00(File file) {
        if (!file.getName().endsWith(".apk")) {
            throw AnonymousClass001.A0L("Non-apk found in splits directory.");
        }
        String name = file.getName();
        String str = "";
        String strReplaceFirst = name.replaceFirst("(_\\d+)?\\.apk", "");
        if (strReplaceFirst.equals("base-master") || strReplaceFirst.equals("base-main")) {
            return "";
        }
        String str2 = "base-";
        if (strReplaceFirst.startsWith("base-")) {
            str = "config.";
        } else {
            strReplaceFirst = strReplaceFirst.replace("-", ".config.").replace(".config.master", "");
            str2 = ".config.main";
        }
        return strReplaceFirst.replace(str2, str);
    }
}
