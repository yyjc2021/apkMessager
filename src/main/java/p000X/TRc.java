package p000X;

import android.content.Context;
import android.graphics.Typeface;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class TRc {
    public static final Map A01 = AnonymousClass001.A0w();
    public static final Map A00 = AnonymousClass001.A0w();

    public static Integer A00(Context context, Typeface typeface) {
        Map map = A01;
        if (!map.containsKey(typeface)) {
            map.put(typeface, new C40738JQh(context, typeface));
        }
        C40738JQh c40738JQh = (C40738JQh) map.get(typeface);
        if (c40738JQh == null) {
            return null;
        }
        return c40738JQh.A00;
    }

    public static String A01(Context context, Typeface typeface) {
        Map map = A01;
        if (!map.containsKey(typeface)) {
            map.put(typeface, new C40738JQh(context, typeface));
        }
        C40738JQh c40738JQh = (C40738JQh) map.get(typeface);
        if (c40738JQh == null) {
            return null;
        }
        return c40738JQh.A01;
    }
}
