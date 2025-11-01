package p000X;

import android.text.Editable;

/* renamed from: X.JGd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40484JGd {
    public static final void A00(Editable editable, String str, int i, int i2) {
        while (i < i2 && AbstractC36437HSs.A1a(editable, i)) {
            i++;
        }
        while (i2 > i && AbstractC36437HSs.A1a(editable, i2 - 1)) {
            i2--;
        }
        if (i != i2) {
            int length = editable.length();
            int i3 = i;
            for (int i4 = i2 - 1; i3 >= 0 && i4 < length && (!AbstractC36437HSs.A1a(editable, i3) || !AbstractC36437HSs.A1a(editable, i4)); i4++) {
                if (str.equals(Character.toString(editable.charAt(i3))) && str.equals(Character.toString(editable.charAt(i4)))) {
                    editable.delete(i3, i3 + 1);
                    editable.delete(i4 - 1, i4);
                    return;
                }
                i3--;
            }
            editable.insert(i, str);
            editable.insert(i2 + 1, str);
        }
    }
}
