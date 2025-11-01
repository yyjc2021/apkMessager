package p000X;

import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.3tJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C83133tJ {
    public static final C4EZ A08 = AbstractC38401lN.A01;
    public final AbstractC72713Vx A00;
    public final AbstractC38111ku A01;
    public final AbstractC63372to A02;
    public final InterfaceC76043eP A03;
    public final C38131kw A04;
    public final Class A05;
    public final Class A06;
    public final boolean A07;

    public C83133tJ(AbstractC38111ku abstractC38111ku, AbstractC63372to abstractC63372to, InterfaceC76043eP interfaceC76043eP) {
        this.A02 = abstractC63372to;
        this.A01 = abstractC38111ku;
        Class cls = abstractC38111ku._class;
        this.A05 = cls;
        this.A03 = interfaceC76043eP;
        this.A04 = abstractC38111ku.A0P();
        AbstractC72713Vx abstractC72713VxA02 = abstractC63372to.A08() ? abstractC63372to.A02() : null;
        this.A00 = abstractC72713VxA02;
        this.A06 = interfaceC76043eP != null ? interfaceC76043eP.AUU(cls) : null;
        this.A07 = (abstractC72713VxA02 == null || (C38991mN.A0L(cls) && abstractC38111ku.A0c())) ? false : true;
    }

    public static C38381lL A00(AbstractC38111ku abstractC38111ku, AbstractC63372to abstractC63372to, InterfaceC76043eP interfaceC76043eP) {
        if (abstractC38111ku.A0W()) {
            Class cls = abstractC38111ku._class;
            if (abstractC63372to == null || abstractC63372to.AUU(cls) == null) {
                return new C38381lL(abstractC38111ku._class);
            }
        }
        C83133tJ c83133tJ = new C83133tJ(abstractC38111ku, abstractC63372to, interfaceC76043eP);
        ArrayList arrayList = new ArrayList(8);
        AbstractC38111ku abstractC38111ku2 = c83133tJ.A01;
        Class cls2 = abstractC38111ku2._class;
        if (cls2 != Object.class) {
            if (cls2.isInterface()) {
                A07(abstractC38111ku2, arrayList, false);
            } else {
                A08(abstractC38111ku2, arrayList, false);
            }
        }
        C38391lM c38391lM = C38381lL.A0E;
        Class cls3 = c83133tJ.A05;
        Class cls4 = c83133tJ.A06;
        C4EZ c4ezA06 = c83133tJ.A06(arrayList);
        return new C38381lL(c83133tJ.A00, abstractC38111ku2, c83133tJ.A03, c83133tJ.A04, c83133tJ.A02._base._typeFactory, c4ezA06, cls3, cls4, arrayList, c83133tJ.A07);
    }

    public static C38381lL A01(AbstractC63372to abstractC63372to, InterfaceC76043eP interfaceC76043eP, Class cls) {
        return (cls.isArray() && abstractC63372to.AUU(cls) == null) ? new C38381lL(cls) : A02(new C83133tJ(abstractC63372to, interfaceC76043eP, cls));
    }

    public static C38381lL A02(C83133tJ c83133tJ) {
        List listEmptyList = Collections.emptyList();
        C38391lM c38391lM = C38381lL.A0E;
        Class cls = c83133tJ.A05;
        Class cls2 = c83133tJ.A06;
        C4EZ c4ezA06 = c83133tJ.A06(listEmptyList);
        return new C38381lL(c83133tJ.A00, null, c83133tJ.A03, c83133tJ.A04, c83133tJ.A02._base._typeFactory, c4ezA06, cls, cls2, listEmptyList, c83133tJ.A07);
    }

    private AbstractC38401lN A03(AbstractC38401lN abstractC38401lN, Class cls, Class cls2) {
        AbstractC38401lN abstractC38401lNA05 = A05(abstractC38401lN, C38991mN.A0P(cls2));
        ArrayList arrayList = new ArrayList(8);
        if (cls2 != cls) {
            while (true) {
                cls2 = cls2.getSuperclass();
                if (cls2 == null || cls2 == cls) {
                    break;
                }
                arrayList.add(cls2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            abstractC38401lNA05 = A05(abstractC38401lNA05, C38991mN.A0P((Class) it.next()));
        }
        return abstractC38401lNA05;
    }

    private AbstractC38401lN A04(AbstractC38401lN abstractC38401lN, Annotation annotation) {
        for (Annotation annotation2 : C38991mN.A0P(annotation.annotationType())) {
            if (!(annotation2 instanceof Target) && !(annotation2 instanceof Retention) && !abstractC38401lN.A03(annotation2)) {
                abstractC38401lN = abstractC38401lN.A00(annotation2);
                if (this.A00.A0x(annotation2)) {
                    abstractC38401lN = A04(abstractC38401lN, annotation2);
                }
            }
        }
        return abstractC38401lN;
    }

    private AbstractC38401lN A05(AbstractC38401lN abstractC38401lN, Annotation[] annotationArr) {
        if (annotationArr != null) {
            for (Annotation annotation : annotationArr) {
                if (!abstractC38401lN.A03(annotation)) {
                    abstractC38401lN = abstractC38401lN.A00(annotation);
                    if (this.A00.A0x(annotation)) {
                        abstractC38401lN = A04(abstractC38401lN, annotation);
                    }
                }
            }
        }
        return abstractC38401lN;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x006a, code lost:
    
        if (r8.A07 == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C4EZ A06(List list) {
        Class clsAUU;
        Annotation[] annotationArrA0P;
        Class cls;
        Class clsAUU2;
        Annotation[] annotationArrA0P2;
        if (this.A00 != null) {
            InterfaceC76043eP interfaceC76043eP = this.A03;
            boolean z = interfaceC76043eP != null && (!(interfaceC76043eP instanceof C38641ll) || ((C38641ll) interfaceC76043eP).A00());
            AbstractC38401lN abstractC38401lNA03 = C83143tK.A00;
            Class cls2 = this.A06;
            if (cls2 != null) {
                abstractC38401lNA03 = A03(abstractC38401lNA03, this.A05, cls2);
            }
            boolean z2 = this.A07;
            if (z2 && (annotationArrA0P2 = C38991mN.A0P(this.A05)) != null && 0 < annotationArrA0P2.length) {
                abstractC38401lNA03 = A05(abstractC38401lNA03, annotationArrA0P2);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC38111ku abstractC38111ku = (AbstractC38111ku) it.next();
                if (z && (clsAUU2 = interfaceC76043eP.AUU((cls = abstractC38111ku._class))) != null) {
                    abstractC38401lNA03 = A03(abstractC38401lNA03, cls, clsAUU2);
                }
                if (z2 && (annotationArrA0P = C38991mN.A0P(abstractC38111ku._class)) != null && 0 < annotationArrA0P.length) {
                    abstractC38401lNA03 = A05(abstractC38401lNA03, annotationArrA0P);
                }
            }
            if (z && (clsAUU = interfaceC76043eP.AUU(Object.class)) != null) {
                abstractC38401lNA03 = A03(abstractC38401lNA03, Object.class, clsAUU);
            }
            return abstractC38401lNA03.A02();
        }
        return A08;
    }

    public static void A07(AbstractC38111ku abstractC38111ku, List list, boolean z) {
        int length;
        Class cls = abstractC38111ku._class;
        if (z) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((AbstractC38111ku) list.get(i))._class == cls) {
                    return;
                }
            }
            list.add(abstractC38111ku);
            if (cls == List.class || cls == Map.class) {
                return;
            }
        }
        AbstractC38111ku[] abstractC38111kuArr = ((C4F1) abstractC38111ku)._superInterfaces;
        Iterator it = ((abstractC38111kuArr == null || (length = abstractC38111kuArr.length) == 0) ? Collections.emptyList() : length != 1 ? Arrays.asList(abstractC38111kuArr) : Collections.singletonList(abstractC38111kuArr[0])).iterator();
        while (it.hasNext()) {
            A07((AbstractC38111ku) it.next(), list, true);
        }
    }

    public static void A08(AbstractC38111ku abstractC38111ku, List list, boolean z) {
        int length;
        Class cls = abstractC38111ku._class;
        if (cls == Object.class || cls == Enum.class) {
            return;
        }
        if (z) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((AbstractC38111ku) list.get(i))._class == cls) {
                    return;
                }
            }
            list.add(abstractC38111ku);
        }
        AbstractC38111ku[] abstractC38111kuArr = ((C4F1) abstractC38111ku)._superInterfaces;
        Iterator it = ((abstractC38111kuArr == null || (length = abstractC38111kuArr.length) == 0) ? Collections.emptyList() : length != 1 ? Arrays.asList(abstractC38111kuArr) : Collections.singletonList(abstractC38111kuArr[0])).iterator();
        while (it.hasNext()) {
            A07((AbstractC38111ku) it.next(), list, true);
        }
        AbstractC38111ku abstractC38111kuA0E = abstractC38111ku.A0E();
        if (abstractC38111kuA0E != null) {
            A08(abstractC38111kuA0E, list, true);
        }
    }

    public C83133tJ(AbstractC63372to abstractC63372to, InterfaceC76043eP interfaceC76043eP, Class cls) {
        this.A02 = abstractC63372to;
        this.A01 = null;
        this.A05 = cls;
        this.A03 = interfaceC76043eP;
        this.A04 = C38131kw.A00;
        this.A00 = abstractC63372to.A08() ? abstractC63372to.A02() : null;
        this.A06 = interfaceC76043eP.AUU(cls);
        this.A07 = AnonymousClass001.A1S(this.A00);
    }
}
