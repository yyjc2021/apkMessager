package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.io.File;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.4sR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C103354sR {
    public static final Pattern A04;
    public static final Pattern A05;
    public static final String[] A06;
    public String A00;
    public String A01;
    public final Context A02;
    public final C103364sS A03;

    static {
        Pattern patternCompile = Pattern.compile("[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}");
        C24750yX.A0C(patternCompile);
        A04 = patternCompile;
        Pattern patternCompile2 = Pattern.compile("\\d+");
        C24750yX.A0C(patternCompile2);
        A05 = patternCompile2;
        A06 = new String[]{"-journal", "-journal", "-uid", "-wal", "-shm", "-selfcheck", ".dat", ".back", ".corrupt"};
    }

    public C103354sR(Context context) {
        File parentFile;
        C103364sS c103364sS;
        String str;
        C24750yX.A0G(context, 1);
        Context applicationContext = context.getApplicationContext();
        C24750yX.A0C(applicationContext);
        this.A02 = applicationContext;
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        if (applicationInfo == null || (str = applicationInfo.dataDir) == null || str.length() == 0) {
            File cacheDir = applicationContext.getCacheDir();
            parentFile = cacheDir == null ? null : cacheDir.getParentFile();
            c103364sS = null;
            if (parentFile != null) {
            }
            this.A03 = c103364sS;
        }
        parentFile = new File(str);
        c103364sS = new C103364sS(parentFile);
        this.A03 = c103364sS;
    }

    public String A00(File file) throws IOException {
        String name = file.getName();
        C24750yX.A0F(name);
        C24750yX.A0G(name, 1);
        Pattern pattern = A05;
        if (C18O.A1V(name, pattern)) {
            name = "__id__";
        }
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (this.A01 == null) {
                File parentFile2 = this.A02.getDatabasePath("ignore").getParentFile();
                if (parentFile2 == null) {
                    String strA00 = this.A00;
                    if (strA00 == null) {
                        C103364sS c103364sS = this.A03;
                        if (c103364sS == null) {
                            throw AnonymousClass001.A0P("Sanitizer initialised without a valid path");
                        }
                        strA00 = C1SX.A00(c103364sS.A00);
                        this.A00 = strA00;
                    }
                    C24750yX.A0F(strA00);
                    parentFile2 = new File(strA00, "databases");
                }
                this.A01 = C1SX.A00(parentFile2);
            }
            if (C24750yX.areEqual(C1SX.A00(parentFile), this.A01)) {
                String[] strArr = A06;
                int i = 0;
                do {
                    String str = strArr[i];
                    C24750yX.A0Q(0, name, str);
                    if (name.endsWith(str)) {
                        name = AbstractC18140lj.A0Y(name, str, "");
                    }
                    i++;
                } while (i < 9);
            }
        }
        String strA01 = A01(file, name);
        C24750yX.A0G(strA01, 1);
        Matcher matcher = A04.matcher(strA01);
        if (matcher.find()) {
            strA01 = matcher.replaceAll("__hash__");
        }
        C24750yX.A0G(strA01, 1);
        String strReplaceAll = pattern.matcher(strA01).replaceAll("X");
        C24750yX.A0G(strReplaceAll, 0);
        String strReplace = strReplaceAll.replace(' ', '_');
        C24750yX.A0C(strReplace);
        return strReplace.length() >= 64 ? "__hash__" : strReplace;
    }

    public String A01(File file, String str) {
        C24750yX.A0G(str, 1);
        return str;
    }
}
