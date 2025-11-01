package androidx.lifecycle;

import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC18140lj;
import p000X.AnonymousClass001;
import p000X.C09T;
import p000X.C09U;
import p000X.C0RU;
import p000X.C18O;
import p000X.C24750yX;

/* loaded from: classes2.dex */
public final class Lifecycling {
    public static final Lifecycling INSTANCE = new Lifecycling();
    public static final Map callbackCache = new HashMap();
    public static final Map classToAdapters = new HashMap();

    @NeverInline
    private final GeneratedAdapter createGeneratedAdapter(Constructor constructor, Object obj) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objNewInstance = constructor.newInstance(obj);
            C24750yX.A0F(objNewInstance);
            return (GeneratedAdapter) objNewInstance;
        } catch (IllegalAccessException e) {
            throw AnonymousClass001.A0U(e);
        } catch (InstantiationException e2) {
            throw AnonymousClass001.A0U(e2);
        } catch (InvocationTargetException e3) {
            throw AnonymousClass001.A0U(e3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0054 A[Catch: NoSuchMethodException -> 0x0075, ClassNotFoundException -> 0x007b, TryCatch #2 {ClassNotFoundException -> 0x007b, NoSuchMethodException -> 0x0075, blocks: (B:8:0x0016, B:10:0x0020, B:12:0x0026, B:13:0x002d, B:15:0x0030, B:21:0x0044, B:23:0x0054, B:24:0x005a, B:26:0x0071, B:20:0x003b), top: B:57:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071 A[Catch: NoSuchMethodException -> 0x0075, ClassNotFoundException -> 0x007b, TRY_LEAVE, TryCatch #2 {ClassNotFoundException -> 0x007b, NoSuchMethodException -> 0x0075, blocks: (B:8:0x0016, B:10:0x0020, B:12:0x0026, B:13:0x002d, B:15:0x0030, B:21:0x0044, B:23:0x0054, B:24:0x005a, B:26:0x0071, B:20:0x003b), top: B:57:0x0016 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int getObserverConstructorType(Class cls) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        ArrayList arrayListA0q;
        int i;
        String name;
        Constructor<?> declaredConstructor;
        Map map = callbackCache;
        Number number = (Number) map.get(cls);
        if (number != null) {
            return number.intValue();
        }
        if (cls.getCanonicalName() != null) {
            try {
                Package r0 = cls.getPackage();
                String canonicalName = cls.getCanonicalName();
                if (r0 != null) {
                    name = r0.getName();
                    if (name != null) {
                    }
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                name = "";
                int length = name.length();
                if (length != 0) {
                    if (canonicalName != null) {
                        canonicalName = canonicalName.substring(length + 1);
                        C24750yX.A0C(canonicalName);
                        String strA0Z = AbstractC10760Rg.A0Z(AbstractC18140lj.A0Y(canonicalName, ".", "_"), "_LifecycleAdapter");
                        if (length != 0) {
                        }
                        Class<?> cls2 = Class.forName(strA0Z);
                        C24750yX.A0K(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
                        declaredConstructor = cls2.getDeclaredConstructor(cls);
                        if (!declaredConstructor.isAccessible()) {
                        }
                        classToAdapters.put(cls, C24750yX.A07(declaredConstructor));
                    }
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                if (canonicalName == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                String strA0Z2 = AbstractC10760Rg.A0Z(AbstractC18140lj.A0Y(canonicalName, ".", "_"), "_LifecycleAdapter");
                if (length != 0) {
                    strA0Z2 = AbstractC10760Rg.A0b(name, strA0Z2, '.');
                }
                Class<?> cls22 = Class.forName(strA0Z2);
                C24750yX.A0K(cls22, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
                declaredConstructor = cls22.getDeclaredConstructor(cls);
                if (!declaredConstructor.isAccessible()) {
                    declaredConstructor.setAccessible(true);
                }
                classToAdapters.put(cls, C24750yX.A07(declaredConstructor));
            } catch (ClassNotFoundException unused) {
                if (!ClassesInfoCache.sInstance.hasLifecycleMethods(cls)) {
                    Class superclass = cls.getSuperclass();
                    if (superclass == null || !LifecycleObserver.class.isAssignableFrom(superclass)) {
                        arrayListA0q = null;
                    } else if (getObserverConstructorType(superclass) != 1) {
                        Object obj = classToAdapters.get(superclass);
                        C24750yX.A0F(obj);
                        arrayListA0q = AnonymousClass001.A0v((Collection) obj);
                    }
                    C09U c09uA00 = C09T.A00(cls.getInterfaces());
                    while (true) {
                        if (c09uA00.hasNext()) {
                            Class cls3 = (Class) c09uA00.next();
                            if (cls3 != null && LifecycleObserver.class.isAssignableFrom(cls3)) {
                                if (getObserverConstructorType(cls3) == 1) {
                                    break;
                                }
                                arrayListA0q = C18O.A0q(arrayListA0q);
                                Object obj2 = classToAdapters.get(cls3);
                                C24750yX.A0F(obj2);
                                arrayListA0q.addAll((Collection) obj2);
                            }
                        } else if (arrayListA0q != null) {
                            classToAdapters.put(cls, arrayListA0q);
                        }
                    }
                }
            } catch (NoSuchMethodException e) {
                throw AnonymousClass001.A0U(e);
            }
            i = 2;
        } else {
            i = 1;
        }
        map.put(cls, Integer.valueOf(i));
        return i;
    }

    public static final LifecycleEventObserver lifecycleEventObserver(Object obj) {
        LifecycleEventObserver reflectiveGenericLifecycleObserver;
        DefaultLifecycleObserver defaultLifecycleObserver;
        LifecycleEventObserver lifecycleEventObserver;
        boolean z = obj instanceof DefaultLifecycleObserver;
        if (obj instanceof LifecycleEventObserver) {
            if (z) {
                defaultLifecycleObserver = (DefaultLifecycleObserver) obj;
                lifecycleEventObserver = (LifecycleEventObserver) obj;
                reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter(defaultLifecycleObserver, lifecycleEventObserver);
            }
            return (LifecycleEventObserver) obj;
        }
        if (z) {
            defaultLifecycleObserver = (DefaultLifecycleObserver) obj;
            lifecycleEventObserver = null;
            reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter(defaultLifecycleObserver, lifecycleEventObserver);
        } else {
            Class<?> cls = obj.getClass();
            Lifecycling lifecycling = INSTANCE;
            if (lifecycling.getObserverConstructorType(cls) == 2) {
                Object obj2 = classToAdapters.get(cls);
                C24750yX.A0F(obj2);
                List list = (List) obj2;
                if (list.size() != 1) {
                    int size = list.size();
                    GeneratedAdapter[] generatedAdapterArr = new GeneratedAdapter[size];
                    for (int i = 0; i < size; i++) {
                        generatedAdapterArr[i] = lifecycling.createGeneratedAdapter((Constructor) list.get(i), obj);
                    }
                    obj = new CompositeGeneratedAdaptersObserver(generatedAdapterArr);
                    return (LifecycleEventObserver) obj;
                }
                reflectiveGenericLifecycleObserver = new SingleGeneratedAdapterObserver(lifecycling.createGeneratedAdapter((Constructor) list.get(0), obj));
            } else {
                reflectiveGenericLifecycleObserver = new ReflectiveGenericLifecycleObserver(obj);
            }
        }
        return reflectiveGenericLifecycleObserver;
    }
}
