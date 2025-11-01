package org.slf4j;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.LoggerFactory;
import p000X.AbstractC10760Rg;
import p000X.AbstractC69203Et;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C3A8;
import p000X.C3MT;
import p000X.C3b2;
import p000X.C3b3;
import p000X.C58992lK;
import p000X.C74373b0;
import p000X.InterfaceC75513dB;
import p000X.InterfaceC76343f7;

/* loaded from: classes2.dex */
public final class LoggerFactory {
    public static final String[] A02;
    public static volatile int A03;
    public static volatile InterfaceC76343f7 A04;
    public static final C3b3 A01 = new C3b3();
    public static final C3b2 A00 = new InterfaceC76343f7() { // from class: X.3b2
        public final InterfaceC76103eV A00 = new C59002lL();
        public final C3H3 A01 = new C3H3();
        public final InterfaceC75523dC A02 = new C3b1();

        @Override // p000X.InterfaceC76343f7
        public InterfaceC76103eV Ax3() {
            return this.A00;
        }

        @Override // p000X.InterfaceC76343f7
        public InterfaceC75523dC AxX() {
            return this.A02;
        }

        @Override // p000X.InterfaceC76343f7
        public String BAT() {
            return "2.0.99";
        }
    };

    /* JADX WARN: Type inference failed for: r0v1, types: [X.3b2] */
    static {
        try {
            System.getProperty("slf4j.detectLoggerNameMismatch");
        } catch (SecurityException unused) {
        }
        A02 = new String[]{"2.0"};
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x006f A[Catch: Exception -> 0x0245, TryCatch #3 {Exception -> 0x0245, blocks: (B:116:0x0000, B:118:0x0013, B:120:0x0019, B:122:0x0033, B:123:0x0040, B:141:0x00ae, B:142:0x00b1, B:144:0x00b8, B:145:0x00c1, B:147:0x00c7, B:148:0x00e1, B:149:0x00e6, B:151:0x00ec, B:153:0x0106, B:158:0x0112, B:160:0x0136, B:182:0x01e1, B:183:0x01e3, B:189:0x020a, B:191:0x0219, B:193:0x021f, B:194:0x0226, B:190:0x0216, B:196:0x0230, B:202:0x0244, B:161:0x0145, B:163:0x0163, B:201:0x023e, B:164:0x0171, B:165:0x0188, B:168:0x0190, B:170:0x0199, B:172:0x019f, B:175:0x01ad, B:177:0x01b3, B:178:0x01bc, B:180:0x01c2, B:181:0x01dc, B:169:0x0195, B:174:0x01a8, B:130:0x0062, B:129:0x0054, B:131:0x006f, B:133:0x0075, B:134:0x007b, B:135:0x007f, B:137:0x0085, B:139:0x008e, B:140:0x00a2), top: B:210:0x0000, inners: #0, #4, #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00() {
        C58992lK c58992lK;
        Map map;
        try {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            final ClassLoader classLoader = LoggerFactory.class.getClassLoader();
            String property = System.getProperty("slf4j.provider");
            if (property == null || property.isEmpty()) {
                Iterator it = (System.getSecurityManager() == null ? ServiceLoader.load(InterfaceC76343f7.class, classLoader) : (ServiceLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: X.3aS
                    @Override // java.security.PrivilegedAction
                    public final Object run() {
                        ClassLoader classLoader2 = classLoader;
                        int i = LoggerFactory.A03;
                        return ServiceLoader.load(InterfaceC76343f7.class, classLoader2);
                    }
                })).iterator();
                while (it.hasNext()) {
                    try {
                        arrayListA0t.add(it.next());
                    } catch (ServiceConfigurationError e) {
                        C3MT.A00().println(AbstractC10760Rg.A0Z("SLF4J(E): ", AbstractC10760Rg.A1C("A service provider failed to instantiate:\n", e)));
                    }
                }
            } else {
                try {
                    String str = String.format("Attempting to load provider \"%s\" specified via \"%s\" system property", property, "slf4j.provider");
                    Integer num = C3MT.A00;
                    if (AbstractC69203Et.A00(C0RG.A01) >= AbstractC69203Et.A00(C3MT.A00)) {
                        C3MT.A00().println(AbstractC10760Rg.A0Z("SLF4J(I): ", str));
                    }
                    InterfaceC76343f7 interfaceC76343f7 = (InterfaceC76343f7) classLoader.loadClass(property).getConstructor(null).newInstance(null);
                    if (interfaceC76343f7 != null) {
                        arrayListA0t.add(interfaceC76343f7);
                    }
                } catch (ClassCastException e2) {
                    C3MT.A02(String.format("Specified SLF4JServiceProvider (%s) does not implement SLF4JServiceProvider interface", property), e2);
                } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e3) {
                    C3MT.A02(String.format("Failed to instantiate the specified SLF4JServiceProvider (%s)", property), e3);
                }
            }
            if (arrayListA0t.size() > 1) {
                C3MT.A01("Class path contains multiple SLF4J providers.");
                Iterator it2 = arrayListA0t.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Found provider [");
                    sbA0k.append(next);
                    C3MT.A01(AnonymousClass001.A0e("]", sbA0k));
                }
                C3MT.A01("See https://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
            }
            if (arrayListA0t.isEmpty()) {
                A03 = 4;
                C3MT.A01("No SLF4J providers were found.");
                C3MT.A01("Defaulting to no-operation (NOP) logger implementation");
                C3MT.A01("See https://www.slf4j.org/codes.html#noProviders for further details.");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                try {
                    ClassLoader classLoader2 = LoggerFactory.class.getClassLoader();
                    Enumeration<URL> systemResources = classLoader2 == null ? ClassLoader.getSystemResources("org/slf4j/impl/StaticLoggerBinder.class") : classLoader2.getResources("org/slf4j/impl/StaticLoggerBinder.class");
                    while (systemResources.hasMoreElements()) {
                        linkedHashSet.add(systemResources.nextElement());
                    }
                } catch (IOException e4) {
                    C3MT.A02("Error getting resources from path", e4);
                }
                if (!linkedHashSet.isEmpty()) {
                    C3MT.A01("Class path contains SLF4J bindings targeting slf4j-api versions 1.7.x or earlier.");
                    for (Object obj : linkedHashSet) {
                        StringBuilder sbA0k2 = AnonymousClass001.A0k();
                        sbA0k2.append("Ignoring binding found at [");
                        sbA0k2.append(obj);
                        C3MT.A01(AnonymousClass001.A0e("]", sbA0k2));
                    }
                    C3MT.A01("See https://www.slf4j.org/codes.html#ignoredBindings for an explanation.");
                }
            } else {
                A04 = (InterfaceC76343f7) arrayListA0t.get(0);
                C3A8.A00 = A04.AxX();
                A03 = 3;
                if (arrayListA0t.isEmpty()) {
                    throw AnonymousClass001.A0P("No providers were found which is impossible after successful initialization.");
                }
                if (arrayListA0t.size() > 1) {
                    StringBuilder sbA0k3 = AnonymousClass001.A0k();
                    sbA0k3.append("Actual provider is of type [");
                    sbA0k3.append(arrayListA0t.get(0));
                    String strA0e = AnonymousClass001.A0e("]", sbA0k3);
                    Integer num2 = C3MT.A00;
                    if (AbstractC69203Et.A00(C0RG.A01) >= AbstractC69203Et.A00(C3MT.A00)) {
                        C3MT.A00().println(AbstractC10760Rg.A0Z("SLF4J(I): ", strA0e));
                    }
                } else {
                    String strA0k = AbstractC10760Rg.A0k("Connected with provider of type [", AnonymousClass001.A0Y(arrayListA0t.get(0)), "]");
                    Integer num3 = C3MT.A00;
                    if (AbstractC69203Et.A00(C0RG.A00) >= AbstractC69203Et.A00(C3MT.A00)) {
                        C3MT.A00().println(AbstractC10760Rg.A0Z("SLF4J(D): ", strA0k));
                    }
                }
            }
            C3b3 c3b3 = A01;
            synchronized (c3b3) {
                try {
                    c58992lK = c3b3.A00;
                    map = c58992lK.A00;
                    Iterator it3 = AnonymousClass001.A0v(map.values()).iterator();
                    while (it3.hasNext()) {
                        C74373b0 c74373b0 = (C74373b0) it3.next();
                        c74373b0.A02 = getLogger(c74373b0.A00);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            LinkedBlockingQueue linkedBlockingQueue = c58992lK.A01;
            linkedBlockingQueue.size();
            ArrayList arrayListA0u = AnonymousClass001.A0u(128);
            while (linkedBlockingQueue.drainTo(arrayListA0u, 128) != 0) {
                Iterator it4 = arrayListA0u.iterator();
                if (it4.hasNext()) {
                    it4.next();
                    throw AnonymousClass001.A0R("getLogger");
                }
                arrayListA0u.clear();
            }
            map.clear();
            linkedBlockingQueue.clear();
        } catch (Exception e5) {
            A03 = 2;
            C3MT.A02("Failed to instantiate SLF4J LoggerFactory", e5);
            throw new IllegalStateException("Unexpected initialization failure", e5);
        }
    }

    public static InterfaceC75513dB getLogger(String str) {
        InterfaceC76343f7 interfaceC76343f7;
        if (A03 == 0) {
            synchronized (LoggerFactory.class) {
                if (A03 == 0) {
                    A03 = 1;
                    A00();
                    if (A03 == 3) {
                        try {
                            String strBAT = A04.BAT();
                            String[] strArr = A02;
                            if (!strBAT.startsWith(strArr[0])) {
                                C3MT.A01(AbstractC10760Rg.A0x("The requested version ", strBAT, " by your slf4j provider is not compatible with ", Arrays.asList(strArr).toString()));
                                C3MT.A01("See https://www.slf4j.org/codes.html#version_mismatch for further details.");
                            }
                        } catch (Throwable th) {
                            C3MT.A02("Unexpected problem occurred during version sanity check", th);
                        }
                    }
                }
            }
        }
        int i = A03;
        if (i == 1) {
            interfaceC76343f7 = A01;
        } else {
            if (i == 2) {
                throw AnonymousClass001.A0P("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also https://www.slf4j.org/codes.html#unsuccessfulInit");
            }
            if (i == 3) {
                interfaceC76343f7 = A04;
            } else {
                if (i != 4) {
                    throw AnonymousClass001.A0P("Unreachable code");
                }
                interfaceC76343f7 = A00;
            }
        }
        return interfaceC76343f7.Ax3().Ax2(str);
    }
}
