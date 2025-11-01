package p000X;

import java.io.File;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class Q7E {
    public static final QQ1 A00(File file) throws NumberFormatException {
        long jLastModified = file.lastModified();
        if (jLastModified <= 0) {
            throw new C5JP("Failed to get last modified time");
        }
        Pattern pattern = QQ1.A06;
        Matcher matcher = pattern.matcher(file.getName());
        if (!matcher.matches()) {
            throw new C55164Rbd(C18N.A0x(Locale.US, "QT filename %s did not match the expected pattern %s", Arrays.copyOf(new Object[]{file.getName(), pattern}, 2)));
        }
        String strGroup = matcher.group(1);
        if (strGroup == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int i = Integer.parseInt(strGroup);
        String strGroup2 = matcher.group(2);
        if (strGroup2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String strGroup3 = matcher.group(3);
        if (strGroup3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String strGroup4 = matcher.group(4);
        if (strGroup4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        QQ1 qq1 = new QQ1();
        qq1.A02 = file;
        qq1.A00 = i;
        qq1.A04 = strGroup2;
        qq1.A05 = strGroup3;
        qq1.A03 = strGroup4;
        qq1.A01 = jLastModified;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return qq1;
    }
}
