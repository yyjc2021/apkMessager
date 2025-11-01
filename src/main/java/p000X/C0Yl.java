package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.orca.R;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0Yl, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0Yl {
    public static final Object A03 = AnonymousClass001.A0S();
    public static volatile C0Yl A04;
    public final Context A00;
    public final Set A02 = AnonymousClass001.A0x();
    public final Map A01 = AnonymousClass001.A0w();

    public static C0Yl A00(Context context) {
        if (A04 == null) {
            synchronized (A03) {
                if (A04 == null) {
                    A04 = new C0Yl(context);
                }
            }
        }
        return A04;
    }

    public void discoverAndInitialize(Bundle bundle) throws ClassNotFoundException {
        String string = this.A00.getString(R.string._name_removed__res_0x7f140218);
        if (bundle != null) {
            try {
                HashSet hashSetA0x = AnonymousClass001.A0x();
                Iterator itA0z = AnonymousClass001.A0z(bundle);
                while (itA0z.hasNext()) {
                    String str = (String) itA0z.next();
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (C0YF.class.isAssignableFrom(cls)) {
                            this.A02.add(cls);
                        }
                    }
                }
                Iterator it = this.A02.iterator();
                while (it.hasNext()) {
                    A01(this, (Class) it.next(), hashSetA0x);
                }
            } catch (ClassNotFoundException e) {
                throw new C12310Yp(e);
            }
        }
    }

    public C0Yl(Context context) {
        this.A00 = context.getApplicationContext();
    }

    public static Object A01(C0Yl c0Yl, Class cls, Set set) {
        Object objCreate;
        if (AbstractC12320Yq.A04()) {
            try {
                AbstractC12320Yq.A01(cls.getSimpleName());
            } finally {
                AbstractC12330Yr.A00();
            }
        }
        if (set.contains(cls)) {
            throw AnonymousClass001.A0P(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        Map map = c0Yl.A01;
        if (map.containsKey(cls)) {
            objCreate = map.get(cls);
        } else {
            set.add(cls);
            try {
                C0YF c0yf = (C0YF) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listDependencies = c0yf.dependencies();
                if (!listDependencies.isEmpty()) {
                    for (Class cls2 : listDependencies) {
                        if (!map.containsKey(cls2)) {
                            A01(c0Yl, cls2, set);
                        }
                    }
                }
                objCreate = c0yf.create(c0Yl.A00);
                set.remove(cls);
                map.put(cls, objCreate);
            } catch (Throwable th) {
                throw new C12310Yp(th);
            }
        }
        return objCreate;
    }
}
