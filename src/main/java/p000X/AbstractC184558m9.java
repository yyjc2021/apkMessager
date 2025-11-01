package p000X;

import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.google.common.collect.ArrayListMultimap;
import java.util.Collection;
import java.util.Map;

/* renamed from: X.8m9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC184558m9 {
    public static final ArrayListMultimap A00(C4G6 c4g6) {
        ArrayListMultimap arrayListMultimap = new ArrayListMultimap();
        Map mapAA8 = c4g6.AA8();
        C24750yX.A0C(mapAA8);
        for (Map.Entry entry : mapAA8.entrySet()) {
            String str = (String) entry.getKey();
            for (Object obj : (Collection) entry.getValue()) {
                if (str == null) {
                    C24750yX.A0F(str);
                }
                arrayListMultimap.Cjv(new Reaction(str, C0RG.A00), obj);
            }
        }
        return arrayListMultimap;
    }
}
