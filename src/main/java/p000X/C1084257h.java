package p000X;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.57h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1084257h extends C7BI {
    public final InterfaceC76043eP A00;
    public final boolean A01;

    public C1084257h(AbstractC72713Vx abstractC72713Vx, InterfaceC76043eP interfaceC76043eP, boolean z) {
        super(abstractC72713Vx);
        this.A00 = abstractC72713Vx == null ? null : interfaceC76043eP;
        this.A01 = z;
    }

    public static void A00(C1084257h c1084257h, C4BL c4bl, Class cls, Class cls2, Map map) {
        AbstractC38401lN abstractC38401lNA07;
        if (cls2 != null) {
            A01(c1084257h, c4bl, cls, cls2, map);
        }
        if (cls != null) {
            for (Method method : C38991mN.A0Q(cls)) {
                if (!Modifier.isStatic(method.getModifiers()) && !method.isSynthetic() && !method.isBridge() && method.getParameterTypes().length <= 2) {
                    C1084357i c1084357i = new C1084357i(method);
                    C1084457j c1084457j = (C1084457j) map.get(c1084357i);
                    if (c1084457j == null) {
                        if (((C7BI) c1084257h).A00 == null) {
                            abstractC38401lNA07 = C83143tK.A00;
                        } else {
                            Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
                            abstractC38401lNA07 = C83143tK.A00;
                            if (0 < declaredAnnotations.length) {
                                abstractC38401lNA07 = c1084257h.A07(declaredAnnotations);
                            }
                        }
                        C1084457j c1084457j2 = new C1084457j();
                        c1084457j2.A01 = c4bl;
                        c1084457j2.A02 = method;
                        c1084457j2.A00 = abstractC38401lNA07;
                        map.put(c1084357i, c1084457j2);
                    } else {
                        if (c1084257h.A01) {
                            c1084457j.A00 = c1084257h.A06(c1084457j.A00, method.getDeclaredAnnotations());
                        }
                        Method method2 = c1084457j.A02;
                        if (method2 == null) {
                            c1084457j.A02 = method;
                        } else if (Modifier.isAbstract(method2.getModifiers()) && !Modifier.isAbstract(method.getModifiers())) {
                            c1084457j.A02 = method;
                            c1084457j.A01 = c4bl;
                        }
                    }
                }
            }
        }
    }

    public static void A01(C1084257h c1084257h, C4BL c4bl, Class cls, Class cls2, Map map) {
        List listEmptyList;
        if (((C7BI) c1084257h).A00 != null) {
            C39001mO[] c39001mOArr = C38991mN.A01;
            if (cls2 == cls || cls2 == Object.class) {
                listEmptyList = Collections.emptyList();
            } else {
                listEmptyList = AnonymousClass001.A0u(8);
                C38991mN.A0F(cls2, cls, listEmptyList);
            }
            Iterator it = listEmptyList.iterator();
            while (it.hasNext()) {
                for (Method method : ((Class) it.next()).getDeclaredMethods()) {
                    if (!Modifier.isStatic(method.getModifiers()) && !method.isSynthetic() && !method.isBridge() && method.getParameterTypes().length <= 2) {
                        C1084357i c1084357i = new C1084357i(method);
                        C1084457j c1084457j = (C1084457j) map.get(c1084357i);
                        Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
                        if (c1084457j == null) {
                            AbstractC38401lN abstractC38401lNA07 = c1084257h.A07(declaredAnnotations);
                            C1084457j c1084457j2 = new C1084457j();
                            c1084457j2.A01 = c4bl;
                            c1084457j2.A02 = null;
                            c1084457j2.A00 = abstractC38401lNA07;
                            map.put(c1084357i, c1084457j2);
                        } else {
                            c1084457j.A00 = c1084257h.A06(c1084457j.A00, declaredAnnotations);
                        }
                    }
                }
            }
        }
    }
}
