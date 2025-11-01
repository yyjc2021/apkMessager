package p000X;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: X.N6b */
/* loaded from: classes9.dex */
public abstract class AbstractC48461N6b {
    public AbstractC48461N6b() {
        throw C0RU.createAndThrow();
    }

    public static NN0 A00() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        String str;
        ClassLoader classLoader = AbstractC48461N6b.class.getClassLoader();
        if (NN0.class.equals(NN0.class)) {
            str = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
        } else {
            if (!NN0.class.getPackage().equals(AbstractC48461N6b.class.getPackage())) {
                throw AnonymousClass001.A0L(NN0.class.getName());
            }
            str = String.format("%s.BlazeGenerated%sLoader", NN0.class.getPackage().getName(), NN0.class.getSimpleName());
        }
        try {
            try {
                try {
                    try {
                        Class.forName(str, true, classLoader).getConstructor(null).newInstance(null);
                        throw AnonymousClass001.A0R("zza");
                    } catch (IllegalAccessException e) {
                        throw new IllegalStateException(e);
                    } catch (NoSuchMethodException e2) {
                        throw new IllegalStateException(e2);
                    }
                } catch (InstantiationException e3) {
                    throw new IllegalStateException(e3);
                }
            } catch (InvocationTargetException e4) {
                throw new IllegalStateException(e4);
            }
        } catch (ClassNotFoundException unused) {
            Iterator it = ServiceLoader.load(AbstractC48461N6b.class, classLoader).iterator();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            while (it.hasNext()) {
                try {
                    it.next();
                    throw AnonymousClass001.A0R("zza");
                } catch (ServiceConfigurationError e5) {
                    Logger.getLogger(C51904PMl.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(String.valueOf(NN0.class.getSimpleName())), (Throwable) e5);
                }
            }
            if (arrayListA0t.size() == 1) {
                return (NN0) arrayListA0t.get(0);
            }
            if (arrayListA0t.size() == 0) {
                return null;
            }
            try {
                return (NN0) NN0.class.getMethod("combine", Collection.class).invoke(null, arrayListA0t);
            } catch (IllegalAccessException e6) {
                throw new IllegalStateException(e6);
            } catch (NoSuchMethodException e7) {
                throw new IllegalStateException(e7);
            } catch (InvocationTargetException e8) {
                throw new IllegalStateException(e8);
            }
        }
    }
}
