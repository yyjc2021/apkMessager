package p000X;

import com.crossapp.graphql.facebook.enums.stringdefs.GraphQLAREffectMLModelAssetTypeSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.MkR, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47561MkR {
    public static final Map A00 = AnonymousClass001.A0w();
    public static final Map A01 = AnonymousClass001.A0w();

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator it = GraphQLAREffectMLModelAssetTypeSet.A00.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            String strA0Y = AbstractC18140lj.A0Y(strA0h, "_", "");
            Locale locale = Locale.ROOT;
            mapA0w.put(AbstractC44810L6p.A0u(locale, strA0Y), strA0h);
            A01.put(AbstractC44810L6p.A0u(locale, strA0h), strA0h);
        }
        for (C9ZA c9za : C9ZA.values()) {
            Object obj = mapA0w.get(AbstractC93754aD.A0t(c9za.toString()));
            if (obj != null) {
                A00.put(obj, c9za);
            }
        }
    }
}
