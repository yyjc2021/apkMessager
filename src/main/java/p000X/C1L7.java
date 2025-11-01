package p000X;

import android.content.Context;
import java.io.File;

/* renamed from: X.1L7, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1L7 {
    public static final String A02;
    public static final String A03;
    public static final String A04;
    public final Context A00;
    public final String A01;

    static {
        String str = File.separator;
        A04 = AbstractC10760Rg.A0Z(str, "locagg");
        A02 = AbstractC10760Rg.A0Z(str, "active");
        A03 = AbstractC10760Rg.A0Z(str, "stash");
    }

    public C1L7(Context context, String str) {
        this.A00 = context;
        this.A01 = str;
    }

    public static String A00(C1L7 c1l7, String str) {
        return AbstractC10760Rg.A12(c1l7.A00.getDir("qpl", 0).getPath(), A04, "_", c1l7.A01, str);
    }

    public void A01() {
        File fileA0G = AnonymousClass001.A0G(A00(this, A03));
        if (fileA0G.exists()) {
            File[] fileArrListFiles = fileA0G.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    file.delete();
                }
            }
            fileA0G.delete();
        }
    }
}
