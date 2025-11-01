package p000X;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.1lP */
/* loaded from: classes2.dex */
public final class C38421lP {
    public static final Class[] A09 = new Class[0];
    public C3LL A00;
    public List A01;
    public boolean A02;
    public Class[] A03;
    public final AbstractC72713Vx A04;
    public final AbstractC38111ku A05;
    public final AbstractC63372to A06;
    public final C38381lL A07;
    public final C61082po A08;

    public C38421lP(C61082po c61082po) {
        AbstractC38111ku abstractC38111ku = c61082po.A0E;
        C38381lL c38381lL = c61082po.A0H;
        this.A05 = abstractC38111ku;
        this.A08 = c61082po;
        AbstractC63372to abstractC63372to = c61082po.A0F;
        this.A06 = abstractC63372to;
        this.A04 = abstractC63372to.A02();
        this.A07 = c38381lL;
        AbstractC72713Vx abstractC72713Vx = c61082po.A0D;
        C3LL c3llA0M = abstractC72713Vx.A0M(c38381lL);
        this.A00 = c3llA0M != null ? abstractC72713Vx.A0N(c38381lL, c3llA0M) : c3llA0M;
    }

    public static InterfaceC55881Rrc A00(C38421lP c38421lP, Object obj) {
        if (obj instanceof InterfaceC55881Rrc) {
            return (InterfaceC55881Rrc) obj;
        }
        if (!(obj instanceof Class)) {
            throw C18O.A0X("AnnotationIntrospector returned Converter definition of type ", AnonymousClass001.A0Y(obj), "; expected type Converter or Class<Converter> instead");
        }
        Class cls = (Class) obj;
        if (cls == AbstractC72453Ul.class || C38991mN.A0K(cls)) {
            return null;
        }
        if (InterfaceC55881Rrc.class.isAssignableFrom(cls)) {
            return (InterfaceC55881Rrc) C38991mN.A03(cls, c38421lP.A06.A07());
        }
        throw C18O.A0X(AbstractC76793hO.A00(261), cls.getName(), "; expected Class<Converter>");
    }

    public static List A01(C38421lP c38421lP) {
        List list = c38421lP.A01;
        if (list != null) {
            return list;
        }
        C61082po c61082po = c38421lP.A08;
        if (!c61082po.A0B) {
            C61082po.A03(c61082po);
        }
        ArrayList arrayList = new ArrayList(c61082po.A03.values());
        c38421lP.A01 = arrayList;
        return arrayList;
    }

    public C38801m1 A02() {
        C61082po c61082po = this.A08;
        return c61082po == null ? C38801m1.A01 : c61082po.A09();
    }

    public AbstractC65042x3 A03() {
        C61082po c61082po = this.A08;
        if (c61082po == null) {
            return null;
        }
        if (!c61082po.A0B) {
            C61082po.A03(c61082po);
        }
        LinkedList linkedList = c61082po.A09;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() <= 1 || C61082po.A08(linkedList)) {
            return (AbstractC65042x3) c61082po.A09.get(0);
        }
        C61082po.A04(c61082po, "Multiple 'as-value' properties defined (%s vs %s)", C18P.A1b(c61082po.A09));
        throw C0RU.createAndThrow();
    }

    public List A04() {
        Class clsA0I;
        List<C1084557k> list = C38381lL.A00(this.A07).A02;
        if (list.isEmpty()) {
            return list;
        }
        ArrayList arrayListA0q = null;
        for (C1084557k c1084557k : list) {
            Method method = c1084557k.A00;
            if (this.A05._class.isAssignableFrom(method.getReturnType())) {
                EnumC1085057r enumC1085057rA06 = this.A04.A06(c1084557k);
                if (enumC1085057rA06 == null || enumC1085057rA06 == EnumC1085057r.DISABLED) {
                    String name = method.getName();
                    if ((!"valueOf".equals(name) || c1084557k.A0F() != 1) && (!"fromString".equals(name) || c1084557k.A0F() != 1 || ((clsA0I = c1084557k.A0I(0)) != String.class && !CharSequence.class.isAssignableFrom(clsA0I)))) {
                    }
                }
                arrayListA0q = C18O.A0q(arrayListA0q);
                arrayListA0q.add(c1084557k);
            }
        }
        return arrayListA0q == null ? Collections.emptyList() : arrayListA0q;
    }

    public Class[] A05() {
        Class[] clsArrA0y;
        if (!this.A02) {
            this.A02 = true;
            AbstractC72713Vx abstractC72713Vx = this.A04;
            if (abstractC72713Vx == null) {
                clsArrA0y = null;
            } else {
                clsArrA0y = abstractC72713Vx.A0y(this.A07);
                if (clsArrA0y == null) {
                }
                this.A03 = clsArrA0y;
            }
            if (!this.A06.A09(EnumC38841m5.A0G)) {
                clsArrA0y = A09;
            }
            this.A03 = clsArrA0y;
        }
        return this.A03;
    }

    public C38421lP(AbstractC38111ku abstractC38111ku, AbstractC63372to abstractC63372to, C38381lL c38381lL, List list) {
        this.A05 = abstractC38111ku;
        this.A08 = null;
        this.A06 = abstractC63372to;
        this.A04 = abstractC63372to != null ? abstractC63372to.A02() : null;
        this.A07 = c38381lL;
        this.A01 = list;
    }
}
