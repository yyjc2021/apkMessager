package p000X;

import com.fasterxml.jackson.databind.deser.AbstractDeserializer;
import com.fasterxml.jackson.databind.deser.BeanDeserializer;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.582 */
/* loaded from: classes4.dex */
public final class AnonymousClass582 {
    public C3BB A00;
    public AbstractC54710RJq A01;
    public AbstractC50874OgB A02;
    public C54706RJl A03;
    public C1084557k A04;
    public HashMap A05;
    public HashSet A06;
    public HashSet A07;
    public List A08;
    public boolean A09;
    public AnonymousClass581[] A0A;
    public final C38921mD A0B;
    public final C4MV A0C;
    public final C38421lP A0D;
    public final Map A0E = new LinkedHashMap();

    @NeverInline
    public AnonymousClass582(C4MV c4mv, C38421lP c38421lP) {
        this.A0D = c38421lP;
        this.A0C = c4mv;
        this.A0B = c4mv._config;
    }

    public static Map A00(AnonymousClass582 anonymousClass582, Collection collection) {
        Iterator it = collection.iterator();
        HashMap mapA0w = null;
        while (it.hasNext()) {
            AnonymousClass581 anonymousClass581 = (AnonymousClass581) it.next();
            List listA04 = anonymousClass581.A04(anonymousClass582.A0B);
            if (listA04 != null && !listA04.isEmpty()) {
                if (mapA0w == null) {
                    mapA0w = AnonymousClass001.A0w();
                }
                mapA0w.put(anonymousClass581._propName._simpleName, listA04);
            }
        }
        return mapA0w == null ? Collections.emptyMap() : mapA0w;
    }

    public static void A01(AnonymousClass582 anonymousClass582, IllegalArgumentException illegalArgumentException) {
        try {
            anonymousClass582.A0C.A0i(anonymousClass582.A0D, illegalArgumentException.getMessage(), C18N.A1Z());
            throw C0RU.createAndThrow();
        } catch (AbstractC51869P7k e) {
            if (e.getCause() == null) {
                e.initCause(illegalArgumentException);
            }
            throw e;
        }
    }

    public static void A02(AnonymousClass582 anonymousClass582, Collection collection) {
        C38921mD c38921mD = anonymousClass582.A0B;
        if (c38921mD.A07()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                try {
                    ((AnonymousClass581) it.next()).A0N(c38921mD);
                } catch (IllegalArgumentException e) {
                    A01(anonymousClass582, e);
                    throw C0RU.createAndThrow();
                }
            }
        }
        AbstractC54710RJq abstractC54710RJq = anonymousClass582.A01;
        if (abstractC54710RJq != null) {
            abstractC54710RJq._setter.A0E(c38921mD.A09(EnumC38841m5.A0L));
        }
        C1084557k c1084557k = anonymousClass582.A04;
        if (c1084557k != null) {
            c1084557k.A0E(c38921mD.A09(EnumC38841m5.A0L));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractDeserializer A03() {
        boolean z;
        boolean z2;
        C38421lP c38421lP = this.A0D;
        HashMap map = this.A05;
        Map map2 = this.A0E;
        AbstractDeserializer abstractDeserializer = new AbstractDeserializer();
        AbstractC38111ku abstractC38111ku = c38421lP.A05;
        abstractDeserializer._baseType = abstractC38111ku;
        abstractDeserializer._objectIdReader = this.A03;
        abstractDeserializer._backRefProperties = map;
        abstractDeserializer.A00 = map2;
        Class cls = abstractC38111ku._class;
        abstractDeserializer._acceptString = cls.isAssignableFrom(String.class);
        if (cls != Boolean.TYPE) {
            z = cls.isAssignableFrom(Boolean.class);
        }
        abstractDeserializer._acceptBoolean = z;
        if (cls != Integer.TYPE) {
            z2 = cls.isAssignableFrom(Integer.class);
        }
        abstractDeserializer._acceptInt = z2;
        abstractDeserializer._acceptDouble = cls == Double.TYPE || cls.isAssignableFrom(Double.class);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return abstractDeserializer;
    }

    public BeanDeserializer A04() {
        Collection collectionValues = this.A0E.values();
        A02(this, collectionValues);
        C38921mD c38921mD = this.A0B;
        Map mapA00 = A00(this, collectionValues);
        C38421lP c38421lP = this.A0D;
        Boolean boolA01 = c38421lP.A02().A01(AnonymousClass588.A00);
        AnonymousClass589 anonymousClass589 = new AnonymousClass589(collectionValues, c38921mD._base._locale, mapA00, boolA01 == null ? c38921mD.A09(EnumC38841m5.A02) : boolA01.booleanValue());
        Object[] objArr = anonymousClass589._hashArea;
        int length = objArr.length;
        int i = 0;
        for (int i2 = 1; i2 < length; i2 += 2) {
            AnonymousClass581 anonymousClass581 = (AnonymousClass581) objArr[i2];
            if (anonymousClass581 != null) {
                anonymousClass581.A0L(i);
                i++;
            }
        }
        boolean zA09 = c38921mD.A09(EnumC38841m5.A0G);
        boolean z = !zA09;
        if (zA09) {
            Iterator it = collectionValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((AnonymousClass581) it.next()).A0S()) {
                    z = true;
                    break;
                }
            }
        }
        C54706RJl c54706RJl = this.A03;
        if (c54706RJl != null) {
            anonymousClass589 = anonymousClass589.A03(new PJX(C57z.A02, c54706RJl));
        }
        return new BeanDeserializer(this, anonymousClass589, c38421lP, this.A05, this.A06, this.A07, this.A09, z);
    }

    public void A05(AbstractC38111ku abstractC38111ku, C38981mM c38981mM, AbstractC65042x3 abstractC65042x3, Object obj) {
        if (this.A08 == null) {
            this.A08 = AnonymousClass001.A0t();
        }
        C38921mD c38921mD = this.A0B;
        if (c38921mD.A07()) {
            try {
                abstractC65042x3.A0E(c38921mD.A09(EnumC38841m5.A0L));
            } catch (IllegalArgumentException e) {
                A01(this, e);
                throw C0RU.createAndThrow();
            }
        }
        List list = this.A08;
        C51879P7u c51879P7u = new C51879P7u(abstractC38111ku, C57z.A01, c38981mM, abstractC65042x3);
        c51879P7u._valueId = obj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(c51879P7u);
    }

    public void A06(AnonymousClass581 anonymousClass581) {
        Object objPut = this.A0E.put(anonymousClass581._propName._simpleName, anonymousClass581);
        if (objPut == null || objPut == anonymousClass581) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Duplicate property '");
        sbA0k.append(anonymousClass581._propName._simpleName);
        sbA0k.append("' for ");
        throw AnonymousClass001.A0L(AnonymousClass001.A0b(this.A0D.A05, sbA0k));
    }
}
