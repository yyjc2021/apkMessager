package p000X;

import android.content.Context;
import java.util.WeakHashMap;

/* renamed from: X.24S, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C24S {
    public final WeakHashMap A00 = new WeakHashMap(4);

    public String A00(Context context) {
        String string;
        WeakHashMap weakHashMap = this.A00;
        synchronized (weakHashMap) {
            string = (String) weakHashMap.get(context);
            if ("".equals(string)) {
                string = AbstractC066106z.A00().toString();
                weakHashMap.put(context, string);
            }
        }
        return string;
    }
}
