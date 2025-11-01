package p000X;

import java.util.List;

/* renamed from: X.SnB, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57432SnB {
    public static final String A00(CharSequence charSequence, List list) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append((CharSequence) "");
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object string = list.get(i2);
            i++;
            if (i > 1) {
                sbA0k.append(charSequence);
            }
            if (string == null || (string instanceof CharSequence)) {
                sbA0k.append((CharSequence) string);
            } else if (string instanceof Character) {
                sbA0k.append(((Character) string).charValue());
            } else {
                string = string.toString();
                sbA0k.append((CharSequence) string);
            }
        }
        sbA0k.append((CharSequence) "");
        return sbA0k.toString();
    }
}
