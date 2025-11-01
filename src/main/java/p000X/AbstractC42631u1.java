package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlinx.coroutines.android.AndroidDispatcherFactory;

/* renamed from: X.1u1 */
/* loaded from: classes2.dex */
public abstract class AbstractC42631u1 {
    public static final AbstractC75223cg A00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlinx.coroutines.android.AndroidDispatcherFactory] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    static {
        ?? A01;
        AndroidDispatcherFactory androidDispatcherFactory;
        try {
            String property = System.getProperty("kotlinx.coroutines.fast.service.loader");
            if (property != null) {
                Boolean.parseBoolean(property);
            }
        } catch (SecurityException unused) {
        }
        Object next = null;
        try {
            A01 = new ArrayList(2);
            AndroidDispatcherFactory androidDispatcherFactory2 = null;
            try {
                androidDispatcherFactory = (AndroidDispatcherFactory) AndroidDispatcherFactory.class.cast(Class.forName("kotlinx.coroutines.android.AndroidDispatcherFactory", true, AndroidDispatcherFactory.class.getClassLoader()).getDeclaredConstructor(null).newInstance(null));
            } catch (ClassNotFoundException unused2) {
            }
            if (androidDispatcherFactory != null) {
                A01.add(androidDispatcherFactory);
                try {
                    androidDispatcherFactory2 = (AndroidDispatcherFactory) AndroidDispatcherFactory.class.cast(Class.forName("kotlinx.coroutines.test.internal.TestMainDispatcherFactory", true, AndroidDispatcherFactory.class.getClassLoader()).getDeclaredConstructor(null).newInstance(null));
                } catch (ClassNotFoundException unused3) {
                }
                if (androidDispatcherFactory2 != null) {
                    A01.add(androidDispatcherFactory2);
                }
            } else {
                A01 = AbstractC48471N6l.A01(AndroidDispatcherFactory.class.getClassLoader());
            }
        } catch (Throwable unused4) {
            A01 = AbstractC48471N6l.A01(AndroidDispatcherFactory.class.getClassLoader());
        }
        Iterator it = A01.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                do {
                    it.next();
                } while (it.hasNext());
            }
        }
        ?? r2 = (AndroidDispatcherFactory) next;
        if (r2 == 0) {
            throw AnonymousClass001.A0P("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
        }
        A00 = r2.createDispatcher(A01);
    }
}
