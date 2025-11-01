package p000X;

import java.util.List;

/* loaded from: classes7.dex */
public final class GEQ {
    public static final String A00(String str, List list) {
        int i;
        if (!"fb-messenger".equals(str) || list.isEmpty()) {
            i = 1;
            if (list.size() <= 1) {
                return null;
            }
        } else {
            i = 0;
        }
        return C18N.A0w(list, i);
    }
}
