package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.Map;

/* renamed from: X.0rY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC21380rY {
    public final Intent A00(Context context, AbstractC19670oU abstractC19670oU, String str, Map map) {
        C24750yX.A0G(context, 0);
        for (C08880Hk c08880Hk : C08860Hi.A02) {
            C08910Hn c08910HnA06 = c08880Hk.A06(context, str);
            if (c08910HnA06 != null) {
                if (map != null) {
                    c08910HnA06 = C08880Hk.A03(c08910HnA06, map);
                }
                Intent intent = c08910HnA06.A00;
                C08890Hl c08890Hl = c08910HnA06.A01;
                boolean z = abstractC19670oU instanceof C08850Hh;
                if (z ? AbstractC08920Ho.A00(context, c08890Hl, (C08850Hh) abstractC19670oU) : AbstractC08920Ho.A01(c08890Hl, (C18540mQ) abstractC19670oU)) {
                    if (z) {
                        Bundle extras = ((C08850Hh) abstractC19670oU).A00.getExtras();
                        Bundle bundle = new Bundle();
                        if (extras != null) {
                            ClassLoader classLoader = context.getClassLoader();
                            if (classLoader != null) {
                                bundle.setClassLoader(classLoader);
                            }
                            bundle.putAll(extras);
                            intent.putExtras(bundle);
                        }
                    }
                    if (intent.getComponent() == null) {
                        Class<?> cls = c08880Hk.getClass();
                        Map map2 = C08O.A03;
                        C24750yX.A0G(cls, 1);
                        C18960nH.A0N("UriResolver", "ERROR! resolve the empty class from uri %s by Plugin %s", str, AbstractC069208n.A01(cls));
                        return intent;
                    }
                    ComponentName component = intent.getComponent();
                    if (component != null) {
                        component.getClassName();
                    }
                    Class<?> cls2 = c08880Hk.getClass();
                    Map map3 = C08O.A03;
                    C24750yX.A0G(cls2, 1);
                    AbstractC069208n.A01(cls2);
                    return intent;
                }
            }
        }
        return null;
    }
}
