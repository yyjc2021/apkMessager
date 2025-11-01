package p000X;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.JlE */
/* loaded from: classes8.dex */
public final class C41655JlE {
    public C0NH A00 = C18O.A0D();

    public static final C41655JlE A00() {
        return new C41655JlE();
    }

    public void A01(Intent intent) {
        ClassLoader classLoader = C41655JlE.class.getClassLoader();
        ComponentName component = intent.getComponent();
        ClassLoader classLoader2 = C41655JlE.class.getClassLoader();
        if (component != null) {
            try {
                if (classLoader2.equals(Class.forName(component.getClassName()).getClassLoader())) {
                    return;
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            Set<String> setKeySet = extras.keySet();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator<String> it = setKeySet.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                Object obj = extras.get(strA0h);
                if (obj != null && classLoader.equals(C18O.A0Q(obj))) {
                    arrayListA0t.add(strA0h);
                }
            }
            Iterator it2 = arrayListA0t.iterator();
            while (it2.hasNext()) {
                String strA0h2 = AnonymousClass001.A0h(it2);
                Object obj2 = extras.get(strA0h2);
                C0NH c0nh = this.A00;
                String strA0Z = AbstractC10760Rg.A0Z("IntentSanitizer", ".sanitizeExternalIntent");
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("IntentSanitizer found an inner class in an external intent: ");
                sbA0k.append(strA0h2);
                C09E c09eA01 = C09D.A01(strA0Z, AnonymousClass001.A0Z(obj2, " => ", sbA0k));
                c09eA01.A04 = new RuntimeException();
                c0nh.DBH(new C09D(c09eA01));
                intent.removeExtra(strA0h2);
            }
        }
    }
}
