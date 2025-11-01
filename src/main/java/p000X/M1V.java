package p000X;

import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public final class M1V extends C103354sR {
    public static final Pattern A00 = Pattern.compile("(\\w+)_\\p{XDigit}+");

    @Override // p000X.C103354sR
    public String A01(File file, String str) {
        String strGroup;
        File parentFile = file.getParentFile();
        if (parentFile != null && parentFile.getName().equalsIgnoreCase("modules")) {
            Matcher matcher = A00.matcher(str);
            if (matcher.matches() && (strGroup = matcher.group(1)) != null) {
                return strGroup;
            }
        }
        return str;
    }
}
