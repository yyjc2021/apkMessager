package p000X;

import android.content.res.Resources;
import android.text.Html;
import android.text.Spanned;

/* renamed from: X.0WA, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0WA {
    public static Spanned A00(Resources resources, String[] strArr, int i) throws Resources.NotFoundException {
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            strArr2[i2] = Html.escapeHtml(strArr[i2]);
        }
        String string = resources.getString(i, strArr2);
        if (string == null) {
            string = "";
        }
        return Html.fromHtml(string);
    }
}
