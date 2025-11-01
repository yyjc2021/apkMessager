package p000X;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class D28 {
    public static final Map A00;

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        A00 = mapA0w;
        mapA0w.put("669501923132281", 2132033514);
        mapA0w.put("856119944401477", 2132033515);
        mapA0w.put("557948687649549", 2132033516);
        mapA0w.put("726891670711210", 2132033513);
        mapA0w.put("245800698877618", 2132033511);
        mapA0w.put("678353922211749", 2132033509);
        mapA0w.put("847909358556595", 2132033518);
        mapA0w.put("818703164807551", 2132033517);
        mapA0w.put("665788383491047", 2132033510);
        mapA0w.put("749563621732178", 2132033512);
    }

    public static String A00(Context context, String str) {
        Number numberA0m = C18N.A0m(str, A00);
        if (numberA0m == null) {
            return null;
        }
        return context.getString(numberA0m.intValue());
    }
}
