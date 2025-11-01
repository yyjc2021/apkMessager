package p000X;

import android.webkit.MimeTypeMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0al, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C12770al {
    public static long A00;
    public static final C12770al A01 = new C12770al();
    public static final Object A02 = AnonymousClass001.A0S();

    public static final boolean A00(String str, List list) {
        if (list != null && str.length() != 0 && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                if (C24750yX.areEqual(strA0h, str)) {
                    return true;
                }
                if (C24750yX.A0W(strA0h, 1, str)) {
                    C24750yX.A0Q(0, strA0h, "/");
                    if (strA0h.endsWith("/")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @NeverInline
    public C12760ak A01(String str, List list) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        C24750yX.A0C(fileExtensionFromUrl);
        String strA00 = AbstractC156077Tt.A00(str);
        return new C12760ak(AnonymousClass001.A1N(A00(strA00, list) ? 1 : 0), fileExtensionFromUrl, strA00, "");
    }

    public C12770al(int i) {
    }

    public C12770al() {
    }
}
