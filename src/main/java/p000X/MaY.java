package p000X;

import java.io.File;
import java.io.FileInputStream;
import java.net.URI;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class MaY {
    public static final C864240o A00(String str, String str2) {
        File file = C24750yX.A0W("file://", 1, str2) ? new File(URI.create(str2)) : AnonymousClass001.A0G(str2);
        FileInputStream fileInputStream = new FileInputStream(file);
        String name = file.getName();
        C864540r c864540r = new C864540r("image/jpeg");
        c864540r.A00 = fileInputStream;
        c864540r.A01 = name;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C864240o(c864540r, str);
    }
}
