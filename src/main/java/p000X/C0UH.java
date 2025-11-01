package p000X;

import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.0UH */
/* loaded from: classes.dex */
public abstract class C0UH {
    public static void A00(Intent intent, AnonymousClass119 anonymousClass119, boolean z) {
        Bundle extras;
        StringBuilder sbA0k;
        String str;
        if (intent.getExtras() == null || (extras = intent.getExtras()) == null) {
            return;
        }
        Set<String> setKeySet = extras.keySet();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<String> it = setKeySet.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            Object obj = extras.get(strA0h);
            if (obj != null && C0FL.class.getClassLoader().equals(obj.getClass().getClassLoader())) {
                arrayListA0t.add(strA0h);
            }
        }
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            String strA0h2 = AnonymousClass001.A0h(it2);
            if (z) {
                sbA0k = AnonymousClass001.A0k();
                str = "Found an internal class in a different-key intent but not removing: ";
            } else {
                intent.removeExtra(strA0h2);
                sbA0k = AnonymousClass001.A0k();
                str = "Removed an internal class in a different-key intent: ";
            }
            AnonymousClass001.A1F(str, strA0h2, " => ", sbA0k);
            anonymousClass119.CqP("ExternalIntentSanitization", AnonymousClass001.A0b(extras.get(strA0h2), sbA0k), null);
        }
    }
}
