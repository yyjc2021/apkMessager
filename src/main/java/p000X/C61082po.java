package p000X;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonKey;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* renamed from: X.2po */
/* loaded from: classes2.dex */
public final class C61082po {
    public C57R A00;
    public HashSet A01;
    public LinkedHashMap A02;
    public LinkedHashMap A03;
    public LinkedList A04;
    public LinkedList A05;
    public LinkedList A06;
    public LinkedList A07;
    public LinkedList A08;
    public LinkedList A09;
    public List A0A;
    public boolean A0B;
    public C38801m1 A0C;
    public final AbstractC72713Vx A0D;
    public final AbstractC38111ku A0E;
    public final AbstractC63372to A0F;
    public final AbstractC70093Je A0G;
    public final C38381lL A0H;
    public final C4BI A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;

    public C61082po(AbstractC38111ku abstractC38111ku, AbstractC63372to abstractC63372to, AbstractC70093Je abstractC70093Je, C38381lL c38381lL, boolean z) {
        AbstractC72713Vx abstractC72713VxA02;
        this.A0F = abstractC63372to;
        this.A0J = z;
        this.A0E = abstractC38111ku;
        this.A0H = c38381lL;
        this.A0K = abstractC38111ku.A0b();
        if (abstractC63372to.A08()) {
            this.A0L = true;
            abstractC72713VxA02 = abstractC63372to.A02();
        } else {
            abstractC72713VxA02 = AbstractC51878P7t.A00;
        }
        this.A0D = abstractC72713VxA02;
        this.A0I = abstractC63372to.A06(c38381lL, abstractC38111ku._class);
        this.A0G = abstractC70093Je;
    }

    private C1084057e A00(String str, Map map) {
        C1084057e c1084057e = (C1084057e) map.get(str);
        if (c1084057e != null) {
            return c1084057e;
        }
        AbstractC63372to abstractC63372to = this.A0F;
        AbstractC72713Vx abstractC72713Vx = this.A0D;
        boolean z = this.A0J;
        C38981mM c38981mMA00 = C38981mM.A00(str);
        C1084057e c1084057e2 = new C1084057e(abstractC72713Vx, c38981mMA00, c38981mMA00, abstractC63372to, z);
        map.put(str, c1084057e2);
        return c1084057e2;
    }

    private List A01(List list) {
        if (list.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC65052x4 abstractC65052x4 = (AbstractC65052x4) it.next();
            arrayList.add(new C1084957q(this.A0L ? this.A0D.A06(abstractC65052x4) : null, abstractC65052x4));
        }
        return arrayList;
    }

    private void A02(C72703Vw c72703Vw, AbstractC65042x3 abstractC65042x3) {
        if (c72703Vw != null) {
            Object obj = c72703Vw._id;
            LinkedHashMap linkedHashMapA10 = this.A02;
            if (linkedHashMapA10 == null) {
                linkedHashMapA10 = C18N.A10();
                this.A02 = linkedHashMapA10;
            }
            Object objPut = linkedHashMapA10.put(obj, abstractC65042x3);
            if (objPut == null || objPut.getClass() != abstractC65042x3.getClass()) {
                return;
            }
            A04(this, "Duplicate injectable value with id '%s' (of type %s)", obj, C38991mN.A07(obj));
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1001:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:1135:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:1153:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:1155:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:1159:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:1165:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:1198:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:1209:0x051b A[PHI: r6 r18
      0x051b: PHI (r6v199 X.57e) = (r6v202 X.57e), (r6v205 X.57e) binds: [B:1208:0x0519, B:1205:0x0503] A[DONT_GENERATE, DONT_INLINE]
      0x051b: PHI (r18v2 boolean) = (r18v4 boolean), (r18v6 boolean) binds: [B:1208:0x0519, B:1205:0x0503] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1229:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:1237:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:1276:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:1417:0x08c5  */
    /* JADX WARN: Removed duplicated region for block: B:1424:0x08e5  */
    /* JADX WARN: Removed duplicated region for block: B:1490:0x09cf  */
    /* JADX WARN: Removed duplicated region for block: B:1497:0x09e2 A[LOOP:19: B:1495:0x09dc->B:1497:0x09e2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:1500:0x09f4  */
    /* JADX WARN: Removed duplicated region for block: B:1506:0x0a0e  */
    /* JADX WARN: Removed duplicated region for block: B:1512:0x0a2b  */
    /* JADX WARN: Removed duplicated region for block: B:1526:0x0a5a  */
    /* JADX WARN: Removed duplicated region for block: B:1528:0x0a60  */
    /* JADX WARN: Removed duplicated region for block: B:1532:0x0a73 A[LOOP:22: B:1530:0x0a6d->B:1532:0x0a73, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:1533:0x0a81  */
    /* JADX WARN: Removed duplicated region for block: B:1536:0x0a91  */
    /* JADX WARN: Removed duplicated region for block: B:1549:0x0ac3  */
    /* JADX WARN: Removed duplicated region for block: B:1561:0x0b03  */
    /* JADX WARN: Removed duplicated region for block: B:1576:0x0b44  */
    /* JADX WARN: Removed duplicated region for block: B:1582:0x0b65  */
    /* JADX WARN: Removed duplicated region for block: B:1584:0x0b6b  */
    /* JADX WARN: Removed duplicated region for block: B:1682:0x0499 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1686:0x0474 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1756:0x0b68 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:899:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:957:0x0110 A[PHI: r10
      0x0110: PHI (r10v11 boolean) = (r10v10 boolean), (r10v13 boolean) binds: [B:937:0x00c8, B:939:0x00cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:968:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:995:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:998:0x01b6  */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15, types: [java.util.AbstractCollection] */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r24v0, types: [X.2po] */
    /* JADX WARN: Type inference failed for: r7v67, types: [X.2x4, X.3K1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(C61082po c61082po) {
        boolean z;
        Object objA03;
        String str;
        ?? r13;
        Boolean boolA0U;
        boolean zBooleanValue;
        Iterator it;
        boolean z2;
        String[] strArrValue;
        Collection<AbstractC65082x7> collectionValues;
        JsonPropertyOrder jsonPropertyOrder;
        Iterator itA11;
        JsonNaming jsonNaming;
        Class clsValue;
        C1084157g[] c1084157gArr;
        HashSet hashSet;
        EnumC1085357u enumC1085357uA0B;
        C1084157g c1084157g;
        C1084157g c1084157g2;
        C1084157g c1084157g3;
        C1084157g c1084157g4;
        C1084157g c1084157g5;
        C1084957q c1084957q;
        boolean z3;
        C1084057e c1084057e;
        String str2;
        List list;
        C4BI c4bi;
        AbstractC65052x4 abstractC65052x4;
        int iOrdinal;
        List listA0t;
        LinkedList linkedList;
        Class clsA0I;
        LinkedList linkedListA11;
        boolean zA00;
        EnumC38711ls enumC38711ls;
        JsonValue jsonValue;
        JsonKey jsonKey;
        JsonAnyGetter jsonAnyGetter;
        String name;
        boolean zA002;
        LinkedList linkedListA112;
        boolean z4;
        JsonAnyGetter jsonAnyGetter2;
        JsonValue jsonValue2;
        JsonKey jsonKey2;
        c61082po.A00 = new C57R();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AbstractC72713Vx abstractC72713Vx = c61082po.A0D;
        boolean z5 = c61082po.A0J;
        if (!z5) {
            z = c61082po.A0F.A09(EnumC38841m5.A06) ? false : true;
        }
        AbstractC63372to abstractC63372to = c61082po.A0F;
        boolean zA09 = abstractC63372to.A09(EnumC38841m5.A0M);
        C38381lL c38381lL = c61082po.A0H;
        for (C57W c57w : C38381lL.A02(c38381lL)) {
            Boolean bool = Boolean.TRUE;
            boolean z6 = abstractC72713Vx instanceof C38001kZ;
            if (bool.equals((!z6 || (jsonKey2 = (JsonKey) c57w.A07(JsonKey.class)) == null) ? null : Boolean.valueOf(jsonKey2.value()))) {
                LinkedList linkedListA113 = c61082po.A08;
                if (linkedListA113 == null) {
                    linkedListA113 = C18N.A11();
                    c61082po.A08 = linkedListA113;
                }
                linkedListA113.add(c57w);
            }
            if (bool.equals((!z6 || (jsonValue2 = (JsonValue) c57w.A07(JsonValue.class)) == null) ? null : Boolean.valueOf(jsonValue2.value()))) {
                linkedListA112 = c61082po.A09;
                if (linkedListA112 == null) {
                    linkedListA112 = C18N.A11();
                    c61082po.A09 = linkedListA112;
                }
            } else {
                boolean zEquals = bool.equals((!z6 || (jsonAnyGetter2 = (JsonAnyGetter) c57w.A07(JsonAnyGetter.class)) == null) ? null : Boolean.valueOf(jsonAnyGetter2.enabled()));
                boolean zEquals2 = bool.equals(abstractC72713Vx.A0V(c57w));
                if (zEquals) {
                    LinkedList linkedListA114 = c61082po.A04;
                    if (linkedListA114 == null) {
                        linkedListA114 = C18N.A11();
                        c61082po.A04 = linkedListA114;
                    }
                    linkedListA114.add(c57w);
                    if (zEquals2) {
                        linkedListA112 = c61082po.A06;
                        if (linkedListA112 == null) {
                        }
                    }
                } else if (zEquals2) {
                    linkedListA112 = c61082po.A06;
                    if (linkedListA112 == null) {
                        linkedListA112 = C18N.A11();
                        c61082po.A06 = linkedListA112;
                    }
                } else {
                    Field field = c57w.A00;
                    String name2 = field.getName();
                    if (name2 != null) {
                        C38981mM.A01(name2, null);
                        C38981mM c38981mMA0I = z5 ? abstractC72713Vx.A0I(c57w) : abstractC72713Vx.A0H(c57w);
                        boolean z7 = false;
                        if (c38981mMA0I != null) {
                            z7 = true;
                            if (c38981mMA0I.A02()) {
                                c38981mMA0I = C38981mM.A01(name2, null);
                                z4 = false;
                            } else {
                                z4 = z7;
                            }
                            boolean zA003 = c38981mMA0I != null ? true : ((C38701lr) c61082po.A0I)._fieldMinLevel.A00(field);
                            boolean zA0w = abstractC72713Vx.A0w(c57w);
                            if (Modifier.isTransient(field.getModifiers()) && !z7) {
                                if (zA09) {
                                    zA0w = true;
                                } else if (!zA0w) {
                                }
                            }
                            if (!z || c38981mMA0I != null || zA0w || !Modifier.isFinal(field.getModifiers())) {
                                C1084057e c1084057eA00 = c61082po.A00(name2, linkedHashMap);
                                c1084057eA00.A01 = new C1084157g(c38981mMA0I, c1084057eA00.A01, c57w, z4, zA003, zA0w);
                            }
                        }
                    }
                }
            }
            linkedListA112.add(c57w);
        }
        Iterator it2 = C38381lL.A01(c38381lL).iterator();
        while (it2.hasNext()) {
            C1084557k c1084557k = (C1084557k) it2.next();
            int iA0F = c1084557k.A0F();
            if (iA0F == 0) {
                Method method = c1084557k.A00;
                Class<?> returnType = method.getReturnType();
                if (returnType != Void.TYPE && (returnType != Void.class || abstractC63372to.A09(EnumC38841m5.A08))) {
                    Boolean bool2 = Boolean.TRUE;
                    boolean z8 = abstractC72713Vx instanceof C38001kZ;
                    if (bool2.equals((!z8 || (jsonAnyGetter = (JsonAnyGetter) c1084557k.A07(JsonAnyGetter.class)) == null) ? null : Boolean.valueOf(jsonAnyGetter.enabled()))) {
                        linkedListA11 = c61082po.A05;
                        if (linkedListA11 == null) {
                            linkedListA11 = C18N.A11();
                            c61082po.A05 = linkedListA11;
                        }
                    } else if (bool2.equals((!z8 || (jsonKey = (JsonKey) c1084557k.A07(JsonKey.class)) == null) ? null : Boolean.valueOf(jsonKey.value()))) {
                        linkedListA11 = c61082po.A08;
                        if (linkedListA11 == null) {
                            linkedListA11 = C18N.A11();
                            c61082po.A08 = linkedListA11;
                        }
                    } else if (bool2.equals((!z8 || (jsonValue = (JsonValue) c1084557k.A07(JsonValue.class)) == null) ? null : Boolean.valueOf(jsonValue.value()))) {
                        linkedListA11 = c61082po.A09;
                        if (linkedListA11 == null) {
                            linkedListA11 = C18N.A11();
                            c61082po.A09 = linkedListA11;
                        }
                    } else {
                        C38981mM c38981mMA0I2 = abstractC72713Vx.A0I(c1084557k);
                        boolean z9 = false;
                        AbstractC70093Je abstractC70093Je = c61082po.A0G;
                        String strA03 = abstractC70093Je.A03(c1084557k, method.getName());
                        if (c38981mMA0I2 != null) {
                            if (strA03 == null && (strA03 = abstractC70093Je.A02(c1084557k, method.getName())) == null) {
                                strA03 = method.getName();
                            }
                            if (c38981mMA0I2.A02()) {
                                c38981mMA0I2 = C38981mM.A01(strA03, null);
                            } else {
                                z9 = true;
                            }
                            zA00 = true;
                        } else {
                            if (strA03 == null) {
                                strA03 = abstractC70093Je.A02(c1084557k, method.getName());
                                if (strA03 != null) {
                                    enumC38711ls = ((C38701lr) c61082po.A0I)._isGetterMinLevel;
                                }
                            } else {
                                enumC38711ls = ((C38701lr) c61082po.A0I)._getterMinLevel;
                            }
                            zA00 = enumC38711ls.A00(method);
                        }
                        boolean zA0w2 = abstractC72713Vx.A0w(c1084557k);
                        C1084057e c1084057eA002 = c61082po.A00(strA03, linkedHashMap);
                        c1084057eA002.A02 = new C1084157g(c38981mMA0I2, c1084057eA002.A02, c1084557k, z9, zA00, zA0w2);
                    }
                    linkedListA11.add(c1084557k);
                }
            } else if (iA0F == 1) {
                C38981mM c38981mMA0H = abstractC72713Vx.A0H(c1084557k);
                boolean z10 = false;
                AbstractC70093Je abstractC70093Je2 = c61082po.A0G;
                if (c38981mMA0H != null) {
                    Method method2 = c1084557k.A00;
                    String name3 = method2.getName();
                    C83153tL c83153tL = (C83153tL) abstractC70093Je2;
                    String str3 = c83153tL.A00;
                    if (str3 == null || !name3.startsWith(str3)) {
                        name = method2.getName();
                        if (c38981mMA0H.A02()) {
                            z10 = true;
                        } else {
                            c38981mMA0H = C38981mM.A01(name, null);
                        }
                        zA002 = true;
                    } else {
                        boolean z11 = c83153tL.A01;
                        int length = str3.length();
                        name = z11 ? C83153tL.A01(name3, length) : C83153tL.A00(name3, length);
                        if (name == null) {
                        }
                        if (c38981mMA0H.A02()) {
                        }
                        zA002 = true;
                    }
                } else {
                    Method method3 = c1084557k.A00;
                    String name4 = method3.getName();
                    C83153tL c83153tL2 = (C83153tL) abstractC70093Je2;
                    String str4 = c83153tL2.A00;
                    if (str4 != null && name4.startsWith(str4)) {
                        boolean z12 = c83153tL2.A01;
                        int length2 = str4.length();
                        name = z12 ? C83153tL.A01(name4, length2) : C83153tL.A00(name4, length2);
                        if (name != null) {
                            zA002 = ((C38701lr) c61082po.A0I)._setterMinLevel.A00(method3);
                        }
                    }
                }
                boolean zA0w3 = abstractC72713Vx.A0w(c1084557k);
                C1084057e c1084057eA003 = c61082po.A00(name, linkedHashMap);
                c1084057eA003.A03 = new C1084157g(c38981mMA0H, c1084057eA003.A03, c1084557k, z10, zA002, zA0w3);
            } else if (iA0F == 2 && Boolean.TRUE.equals(abstractC72713Vx.A0V(c1084557k))) {
                linkedListA11 = c61082po.A07;
                if (linkedListA11 == null) {
                    linkedListA11 = C18N.A11();
                    c61082po.A07 = linkedListA11;
                }
                linkedListA11.add(c1084557k);
            }
        }
        if (!c38381lL.A09()) {
            C57R c57r = c61082po.A00;
            List listA01 = c61082po.A01(C38381lL.A00(c38381lL).A01);
            List listA012 = c61082po.A01(C38381lL.A00(c38381lL).A02);
            C1084957q c1084957qA00 = c61082po.A0K ? C3KU.A00(abstractC63372to, c38381lL, listA01) : null;
            Iterator it3 = listA01.iterator();
            while (it3.hasNext()) {
                if (((C1084957q) it3.next()).A00 == EnumC1085057r.DISABLED) {
                    it3.remove();
                }
            }
            Iterator it4 = listA012.iterator();
            while (it4.hasNext()) {
                if (((C1084957q) it4.next()).A00 == EnumC1085057r.DISABLED) {
                    it4.remove();
                }
            }
            Class cls = c61082po.A0E._class;
            Iterator it5 = listA012.iterator();
            while (it5.hasNext()) {
                C1084957q c1084957q2 = (C1084957q) it5.next();
                if (!c1084957q2.A05 && c1084957qA00 != c1084957q2) {
                    ?? r7 = c1084957q2.A04;
                    if (cls.isAssignableFrom(r7.A05()) && r7.A0F() == 1) {
                        String strA06 = r7.A06();
                        if ("valueOf".equals(strA06) || ("fromString".equals(strA06) && ((clsA0I = r7.A0I(0)) == String.class || CharSequence.class.isAssignableFrom(clsA0I)))) {
                        }
                    }
                    it5.remove();
                }
            }
            if (c61082po.A0L) {
                c61082po.A05(c57r, listA01, linkedHashMap, false);
                c61082po.A05(c57r, listA012, linkedHashMap, c57r.A00 != null);
            }
            if (c57r.A00 == null) {
                Iterator it6 = listA01.iterator();
                ?? EmptyList = 0;
                while (it6.hasNext()) {
                    C1084957q c1084957q3 = (C1084957q) it6.next();
                    c1084957q3.A00(abstractC63372to);
                    C38981mM[] c38981mMArr = c1084957q3.A02;
                    int length3 = c38981mMArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length3) {
                            break;
                        }
                        if (c38981mMArr[i] != null) {
                            it6.remove();
                            EmptyList = EmptyList;
                            if (EmptyList == 0) {
                                EmptyList = AnonymousClass001.A0u(4);
                            }
                            EmptyList.add(c1084957q3);
                        } else {
                            i++;
                        }
                    }
                }
                if (EmptyList == 0) {
                    EmptyList = Collections.emptyList();
                }
                if (c1084957qA00 == null || !EmptyList.contains(c1084957qA00)) {
                    Iterator it7 = EmptyList.iterator();
                    while (it7.hasNext()) {
                        c57r.A00(abstractC63372to, (C1084957q) it7.next(), "implicit");
                    }
                    if (c1084957qA00 != null) {
                        if (c57r.A00 == null && (listA01.remove(c1084957qA00) || listA012.remove(c1084957qA00))) {
                            iOrdinal = c1084957qA00.A00.ordinal();
                            if (iOrdinal == 1 && (iOrdinal == 3 || iOrdinal == 2 || c1084957qA00.A04.A0F() != 1 || (linkedList = c61082po.A09) == null || linkedList.isEmpty())) {
                                c57r.A00(abstractC63372to, c1084957qA00, AbstractC22351AkC.A00(44));
                            } else {
                                listA0t = c57r.A01;
                                if (listA0t == null) {
                                    listA0t = AnonymousClass001.A0t();
                                    c57r.A01 = listA0t;
                                }
                                listA0t.add(c1084957qA00);
                            }
                        }
                    }
                    C78103k0 c78103k0A04 = abstractC63372to.A04();
                    if (c57r.A00 == null && (((list = c57r.A01) == null || list.isEmpty()) && !c78103k0A04._requireCtorAnnotation && ((C38381lL.A00(c38381lL).A00 == null || c78103k0A04._singleArgMode == EnumC1085157s.PROPERTIES) && listA01.size() == 1))) {
                        C1084957q c1084957q4 = (C1084957q) listA01.get(0);
                        c4bi = c61082po.A0I;
                        abstractC65052x4 = c1084957q4.A04;
                        if (((C38701lr) c4bi)._creatorMinLevel.A00(abstractC65052x4.A0D())) {
                            c1084957q4.A00(abstractC63372to);
                            if (abstractC65052x4.A0F() != 1) {
                                if (c1084957q4.A01(abstractC63372to)) {
                                    listA01.remove(0);
                                    c57r.A00(abstractC63372to, c1084957q4, "implicit");
                                }
                            } else if (abstractC72713Vx == null || abstractC72713Vx.A05(abstractC65052x4.A0H(0)) == null) {
                                EnumC1085157s enumC1085157s = abstractC63372to.A04()._singleArgMode;
                                if (enumC1085157s != EnumC1085157s.DELEGATING) {
                                    if (enumC1085157s != EnumC1085157s.PROPERTIES) {
                                        C38981mM c38981mM = c1084957q4.A03[0];
                                        C1084057e c1084057e2 = (C1084057e) linkedHashMap.get(c38981mM == null ? null : c38981mM._simpleName);
                                        if (c1084057e2 != null && c1084057e2.A0a() && !c1084057e2.A0Z()) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                    c61082po.A06(listA01);
                    c61082po.A06(listA012);
                    c57r.A02 = listA01;
                    c57r.A03 = listA012;
                    c1084957q = c57r.A00;
                    if (c1084957q == null) {
                        c61082po.A0A = Collections.emptyList();
                    } else {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        c61082po.A0A = arrayListA0t;
                        AbstractC65052x4 abstractC65052x42 = c1084957q.A04;
                        int iA0F2 = abstractC65052x42.A0F();
                        for (int i2 = 0; i2 < iA0F2; i2++) {
                            C1085257t c1085257tA0H = abstractC65052x42.A0H(i2);
                            C38981mM c38981mM2 = c1084957q.A02[i2];
                            C38981mM c38981mMA00 = c1084957q.A03[i2];
                            if (c38981mM2 != null) {
                                z3 = true;
                                if (c38981mMA00 == null) {
                                    str2 = c38981mM2._simpleName;
                                    c1084057e = (C1084057e) linkedHashMap.get(str2);
                                    if (c1084057e == null) {
                                        c1084057e = new C1084057e(abstractC72713Vx, c38981mM2, c38981mM2, abstractC63372to, z5);
                                    }
                                    c38981mMA00 = c38981mM2;
                                    c1084057e.A00 = new C1084157g(c38981mMA00, c1084057e.A00, c1085257tA0H, z3, true, false);
                                    arrayListA0t.add(c1084057e);
                                }
                                linkedHashMap.put(str2, c1084057e);
                                if (z3) {
                                    c38981mMA00 = c38981mM2;
                                }
                                c1084057e.A00 = new C1084157g(c38981mMA00, c1084057e.A00, c1085257tA0H, z3, true, false);
                                arrayListA0t.add(c1084057e);
                            } else {
                                z3 = false;
                                if (c38981mMA00 == null) {
                                    c1084057e = null;
                                    arrayListA0t.add(c1084057e);
                                }
                            }
                            c38981mMA00 = C38981mM.A00(c38981mMA00._simpleName);
                            str2 = c38981mMA00._simpleName;
                            c1084057e = (C1084057e) linkedHashMap.get(str2);
                            if (c1084057e == null) {
                                c1084057e = new C1084057e(abstractC72713Vx, c38981mMA00, c38981mMA00, abstractC63372to, z5);
                                linkedHashMap.put(str2, c1084057e);
                            }
                            if (z3) {
                            }
                            c1084057e.A00 = new C1084157g(c38981mMA00, c1084057e.A00, c1085257tA0H, z3, true, false);
                            arrayListA0t.add(c1084057e);
                        }
                        c1084957q.A01 = arrayListA0t;
                    }
                } else {
                    c57r.A00(abstractC63372to, c1084957qA00, "implicit");
                    if (c57r.A00 == null) {
                        iOrdinal = c1084957qA00.A00.ordinal();
                        if (iOrdinal == 1) {
                            listA0t = c57r.A01;
                            if (listA0t == null) {
                            }
                            listA0t.add(c1084957qA00);
                        }
                    }
                    C78103k0 c78103k0A042 = abstractC63372to.A04();
                    if (c57r.A00 == null) {
                        C1084957q c1084957q42 = (C1084957q) listA01.get(0);
                        c4bi = c61082po.A0I;
                        abstractC65052x4 = c1084957q42.A04;
                        if (((C38701lr) c4bi)._creatorMinLevel.A00(abstractC65052x4.A0D())) {
                        }
                    }
                    c61082po.A06(listA01);
                    c61082po.A06(listA012);
                    c57r.A02 = listA01;
                    c57r.A03 = listA012;
                    c1084957q = c57r.A00;
                    if (c1084957q == null) {
                    }
                }
            } else {
                if (c1084957qA00 != null) {
                }
                C78103k0 c78103k0A0422 = abstractC63372to.A04();
                if (c57r.A00 == null) {
                }
                c61082po.A06(listA01);
                c61082po.A06(listA012);
                c57r.A02 = listA01;
                c57r.A03 = listA012;
                c1084957q = c57r.A00;
                if (c1084957q == null) {
                }
            }
        }
        Iterator it8 = linkedHashMap.values().iterator();
        while (it8.hasNext()) {
            C1084057e c1084057e3 = (C1084057e) it8.next();
            if (!c1084057e3.A0a()) {
                it8.remove();
            } else if (c1084057e3.A0Z()) {
                if (c61082po.A0K && !z5) {
                    c1084057e3.A0X();
                } else if (C1084057e.A08(c1084057e3.A01) || C1084057e.A08(c1084057e3.A02) || C1084057e.A08(c1084057e3.A03)) {
                    c1084057e3.A0X();
                    if (c1084057e3.A0O()) {
                    }
                } else {
                    for (C1084157g c1084157g6 = c1084057e3.A00; c1084157g6 != null; c1084157g6 = c1084157g6.A01) {
                        if (!c1084157g6.A03 && c1084157g6.A00 != null && c1084157g6.A04) {
                            c1084057e3.A0X();
                            if (c1084057e3.A0O()) {
                            }
                        }
                    }
                    it8.remove();
                }
                c61082po.A0A(c1084057e3.A0M());
            }
        }
        boolean zA092 = abstractC63372to.A09(EnumC38841m5.A0K);
        for (C1084057e c1084057e4 : linkedHashMap.values()) {
            C61082po c61082po2 = c61082po;
            if (z5) {
                c61082po2 = null;
            }
            EnumC1085357u enumC1085357u = EnumC1085357u.AUTO;
            AbstractC72713Vx abstractC72713Vx2 = c1084057e4.A04;
            if (abstractC72713Vx2 == null) {
                enumC1085357uA0B = enumC1085357u;
            } else if (c1084057e4.A08) {
                C1084157g c1084157g7 = c1084057e4.A02;
                if ((c1084157g7 == null || (enumC1085357uA0B = abstractC72713Vx2.A0B((C3K1) c1084157g7.A02)) == null || enumC1085357uA0B == enumC1085357u) && (((c1084157g4 = c1084057e4.A01) == null || (enumC1085357uA0B = abstractC72713Vx2.A0B((C3K1) c1084157g4.A02)) == null || enumC1085357uA0B == enumC1085357u) && ((c1084157g5 = c1084057e4.A00) == null || (enumC1085357uA0B = abstractC72713Vx2.A0B((C3K1) c1084157g5.A02)) == null || enumC1085357uA0B == enumC1085357u))) {
                    c1084157g3 = c1084057e4.A03;
                    if (c1084157g3 != null || (enumC1085357uA0B = abstractC72713Vx2.A0B((C3K1) c1084157g3.A02)) == null || enumC1085357uA0B == enumC1085357u) {
                    }
                }
                if (enumC1085357uA0B == null) {
                }
            } else {
                C1084157g c1084157g8 = c1084057e4.A00;
                if ((c1084157g8 == null || (enumC1085357uA0B = abstractC72713Vx2.A0B((C3K1) c1084157g8.A02)) == null || enumC1085357uA0B == enumC1085357u) && (((c1084157g = c1084057e4.A03) == null || (enumC1085357uA0B = abstractC72713Vx2.A0B((C3K1) c1084157g.A02)) == null || enumC1085357uA0B == enumC1085357u) && ((c1084157g2 = c1084057e4.A01) == null || (enumC1085357uA0B = abstractC72713Vx2.A0B((C3K1) c1084157g2.A02)) == null || enumC1085357uA0B == enumC1085357u))) {
                    c1084157g3 = c1084057e4.A02;
                    if (c1084157g3 != null) {
                    }
                    enumC1085357uA0B = enumC1085357u;
                }
                if (enumC1085357uA0B == null) {
                }
            }
            int iOrdinal2 = enumC1085357uA0B.ordinal();
            if (iOrdinal2 == 1) {
                if (c61082po2 != null) {
                    c61082po2.A0A(c1084057e4.A0M());
                    Iterator it9 = c1084057e4.A0W().iterator();
                    while (it9.hasNext()) {
                        c61082po2.A0A(((C38981mM) it9.next())._simpleName);
                    }
                }
                c1084057e4.A03 = null;
                c1084057e4.A00 = null;
                if (!c1084057e4.A08) {
                    c1084057e4.A01 = null;
                }
            } else if (iOrdinal2 != 3) {
                if (iOrdinal2 != 2) {
                    C1084157g c1084157gA03 = c1084057e4.A02;
                    if (c1084157gA03 != null) {
                        c1084157gA03 = c1084157gA03.A03();
                    }
                    c1084057e4.A02 = c1084157gA03;
                    C1084157g c1084157gA032 = c1084057e4.A00;
                    if (c1084157gA032 != null) {
                        c1084157gA032 = c1084157gA032.A03();
                    }
                    c1084057e4.A00 = c1084157gA032;
                    if (!zA092 || c1084157gA03 == null) {
                        C1084157g c1084157gA033 = c1084057e4.A01;
                        if (c1084157gA033 != null) {
                            c1084157gA033 = c1084157gA033.A03();
                        }
                        c1084057e4.A01 = c1084157gA033;
                        C1084157g c1084157gA034 = c1084057e4.A03;
                        if (c1084157gA034 != null) {
                            c1084157gA034 = c1084157gA034.A03();
                        }
                        c1084057e4.A03 = c1084157gA034;
                    }
                } else {
                    c1084057e4.A02 = null;
                    if (c1084057e4.A08) {
                        c1084057e4.A01 = null;
                    }
                }
            }
        }
        Iterator it10 = linkedHashMap.entrySet().iterator();
        LinkedList linkedListA115 = null;
        while (it10.hasNext()) {
            C1084057e c1084057e5 = (C1084057e) ((Map.Entry) it10.next()).getValue();
            Set setA0W = c1084057e5.A0W();
            if (!setA0W.isEmpty()) {
                it10.remove();
                if (linkedListA115 == null) {
                    linkedListA115 = C18N.A11();
                }
                if (setA0W.size() == 1) {
                    linkedListA115.add(new C1084057e((C38981mM) setA0W.iterator().next(), c1084057e5));
                } else {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    C1084057e.A06(c1084057e5.A01, c1084057e5, setA0W, mapA0w);
                    C1084057e.A06(c1084057e5.A02, c1084057e5, setA0W, mapA0w);
                    C1084057e.A06(c1084057e5.A03, c1084057e5, setA0W, mapA0w);
                    C1084057e.A06(c1084057e5.A00, c1084057e5, setA0W, mapA0w);
                    linkedListA115.addAll(mapA0w.values());
                }
            }
        }
        if (linkedListA115 != null) {
            Iterator it11 = linkedListA115.iterator();
            while (it11.hasNext()) {
                C1084057e c1084057e6 = (C1084057e) it11.next();
                String strA0M = c1084057e6.A0M();
                C1084057e c1084057e7 = (C1084057e) linkedHashMap.get(strA0M);
                if (c1084057e7 == null) {
                    linkedHashMap.put(strA0M, c1084057e6);
                } else {
                    c1084057e7.A0Y(c1084057e6);
                }
                if (A07(c1084057e6, c61082po.A0A) && (hashSet = c61082po.A01) != null) {
                    hashSet.remove(strA0M);
                }
            }
        }
        for (AbstractC65042x3 abstractC65042x3 : C38381lL.A02(c38381lL)) {
            c61082po.A02(abstractC72713Vx.A05(abstractC65042x3), abstractC65042x3);
        }
        Iterator it12 = C38381lL.A01(c38381lL).iterator();
        while (it12.hasNext()) {
            AbstractC65052x4 abstractC65052x43 = (AbstractC65052x4) it12.next();
            if (abstractC65052x43.A0F() == 1) {
                c61082po.A02(abstractC72713Vx.A05(abstractC65052x43), abstractC65052x43);
            }
        }
        for (C1084057e c1084057e8 : linkedHashMap.values()) {
            if (z5) {
                C1084157g c1084157g9 = c1084057e8.A02;
                C1084157g c1084157g10 = c1084057e8.A01;
                if (c1084157g9 != null) {
                    c1084057e8.A02 = C1084057e.A04(C1084057e.A03(c1084057e8, new C1084157g[]{c1084157g9, c1084157g10, c1084057e8.A00, c1084057e8.A03}, 0), c1084057e8.A02, c1084057e8);
                } else if (c1084157g10 != null) {
                    c1084157gArr = new C1084157g[]{c1084157g10, c1084057e8.A00, c1084057e8.A03};
                    c1084057e8.A01 = C1084057e.A04(C1084057e.A03(c1084057e8, c1084157gArr, 0), c1084057e8.A01, c1084057e8);
                }
            } else {
                C1084157g c1084157g11 = c1084057e8.A00;
                C1084157g c1084157g12 = c1084057e8.A03;
                C1084157g c1084157g13 = c1084057e8.A01;
                if (c1084157g11 != null) {
                    c1084057e8.A00 = C1084057e.A04(C1084057e.A03(c1084057e8, new C1084157g[]{c1084157g11, c1084157g12, c1084157g13, c1084057e8.A02}, 0), c1084057e8.A00, c1084057e8);
                } else if (c1084157g12 != null) {
                    c1084057e8.A03 = C1084057e.A04(C1084057e.A03(c1084057e8, new C1084157g[]{c1084157g12, c1084157g13, c1084057e8.A02}, 0), c1084057e8.A03, c1084057e8);
                } else if (c1084157g13 != null) {
                    c1084157gArr = new C1084157g[]{c1084157g13, c1084057e8.A02};
                    c1084057e8.A01 = C1084057e.A04(C1084057e.A03(c1084057e8, c1084157gArr, 0), c1084057e8.A01, c1084057e8);
                }
            }
        }
        boolean z13 = abstractC72713Vx instanceof C38001kZ;
        if (z13 && (jsonNaming = (JsonNaming) c38381lL.A07(JsonNaming.class)) != null && (clsValue = jsonNaming.value()) != null) {
            if (clsValue instanceof C72653Vp) {
                if (!c61082po.A0E.A0a() || c61082po.A09()._shape == EnumC38811m2.OBJECT) {
                    C1084057e[] c1084057eArr = (C1084057e[]) linkedHashMap.values().toArray(new C1084057e[linkedHashMap.size()]);
                    linkedHashMap.clear();
                    for (C1084057e c1084057e9 : c1084057eArr) {
                        C38981mM c38981mM3 = c1084057e9.A06;
                        if ((C1084057e.A07(c1084057e9.A01) || C1084057e.A07(c1084057e9.A02) || C1084057e.A07(c1084057e9.A03) || C1084057e.A07(c1084057e9.A00)) && !abstractC63372to.A09(EnumC38841m5.A05)) {
                            str = c38981mM3._simpleName;
                        } else if (z5) {
                            if (c1084057e9.A02 != null) {
                                c1084057e9.A0H();
                            } else {
                                if (c1084057e9.A0Q()) {
                                    c1084057e9.A0G();
                                }
                                str = c38981mM3._simpleName;
                            }
                            r13 = c38981mM3._simpleName;
                            if (r13 == 0 && !r13.equals(r13)) {
                                C38981mM c38981mM4 = c1084057e9.A06;
                                C38981mM c38981mM5 = r13.equals(c38981mM4._simpleName) ? c38981mM4 : new C38981mM(r13, c38981mM4._namespace);
                                c1084057e9 = c38981mM5 == c38981mM4 ? c1084057e9 : new C1084057e(c38981mM5, c1084057e9);
                                str = r13;
                            }
                        } else if (c1084057e9.A0R() || c1084057e9.A0P() || c1084057e9.A0Q() || c1084057e9.A02 != null) {
                            r13 = c38981mM3._simpleName;
                            if (r13 == 0) {
                                str = c38981mM3._simpleName;
                            }
                        }
                        C1084057e c1084057e10 = (C1084057e) linkedHashMap.get(str);
                        if (c1084057e10 == null) {
                            linkedHashMap.put(str, c1084057e9);
                        } else {
                            c1084057e10.A0Y(c1084057e9);
                        }
                        A07(c1084057e9, c61082po.A0A);
                    }
                }
            } else if (clsValue != C72653Vp.class) {
                if (!C72653Vp.class.isAssignableFrom(clsValue)) {
                    A04(c61082po, "AnnotationIntrospector returned Class %s; expected `Class<PropertyNamingStrategy>`", C38991mN.A07(clsValue));
                    throw C0RU.createAndThrow();
                }
                objA03 = C38991mN.A03(clsValue, abstractC63372to.A07());
            }
            for (C1084057e c1084057e11 : linkedHashMap.values()) {
                C1084157g c1084157gA00 = c1084057e11.A01;
                if (c1084157gA00 != null && c1084157gA00.A01 != null) {
                    c1084157gA00 = c1084157gA00.A00();
                }
                c1084057e11.A01 = c1084157gA00;
                C1084157g c1084157gA002 = c1084057e11.A02;
                if (c1084157gA002 != null && c1084157gA002.A01 != null) {
                    c1084157gA002 = c1084157gA002.A00();
                }
                c1084057e11.A02 = c1084157gA002;
                C1084157g c1084157gA003 = c1084057e11.A03;
                if (c1084157gA003 != null && c1084157gA003.A01 != null) {
                    c1084157gA003 = c1084157gA003.A00();
                }
                c1084057e11.A03 = c1084157gA003;
                C1084157g c1084157gA004 = c1084057e11.A00;
                if (c1084157gA004 != null && c1084157gA004.A01 != null) {
                    c1084157gA004 = c1084157gA004.A00();
                }
                c1084057e11.A00 = c1084157gA004;
            }
            if (c61082po.A0K && !z5) {
                itA11 = AnonymousClass001.A11(linkedHashMap);
                while (itA11.hasNext()) {
                    ((C1084057e) itA11.next()).A01 = null;
                }
            }
            if (abstractC63372to.A09(EnumC38841m5.A0X)) {
                Iterator itA10 = AnonymousClass001.A10(linkedHashMap);
                while (itA10.hasNext()) {
                    ((C1084057e) C18P.A0g(itA10)).A0V();
                }
            }
            boolA0U = abstractC72713Vx.A0U(c38381lL);
            if (boolA0U != null) {
                zBooleanValue = false;
                if ((abstractC63372to._mapperFeatures & EnumC38841m5.A0R._mask) != 0) {
                    zBooleanValue = true;
                }
            } else {
                zBooleanValue = boolA0U.booleanValue();
            }
            it = linkedHashMap.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    if (((AbstractC65082x7) it.next()).A0D()._index != null) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            strArrValue = (z13 || (jsonPropertyOrder = (JsonPropertyOrder) c38381lL.A07(JsonPropertyOrder.class)) == null) ? null : jsonPropertyOrder.value();
            if (!zBooleanValue || z2 || c61082po.A0A != null || strArrValue != null) {
                int size = linkedHashMap.size();
                Map treeMap = !zBooleanValue ? new TreeMap() : new LinkedHashMap(size + size);
                for (AbstractC65082x7 abstractC65082x7 : linkedHashMap.values()) {
                    treeMap.put(abstractC65082x7.A0M(), abstractC65082x7);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(size + size);
                if (strArrValue != null) {
                    for (String strA0M2 : strArrValue) {
                        Object objRemove = treeMap.remove(strA0M2);
                        Object obj = objRemove;
                        if (objRemove != null) {
                            linkedHashMap2.put(strA0M2, obj);
                            break;
                            break;
                        }
                        Iterator itA112 = AnonymousClass001.A11(linkedHashMap);
                        while (itA112.hasNext()) {
                            C1084057e c1084057e12 = (C1084057e) itA112.next();
                            if (strA0M2.equals(c1084057e12.A05._simpleName)) {
                                strA0M2 = c1084057e12.A0M();
                                obj = c1084057e12;
                                linkedHashMap2.put(strA0M2, obj);
                                break;
                            }
                        }
                    }
                }
                if (z2) {
                    TreeMap treeMap2 = new TreeMap();
                    Iterator itA12 = AnonymousClass001.A12(treeMap);
                    while (itA12.hasNext()) {
                        AbstractC65082x7 abstractC65082x72 = (AbstractC65082x7) C18P.A0g(itA12);
                        Integer num = abstractC65082x72.A0D()._index;
                        if (num != null) {
                            treeMap2.put(num, abstractC65082x72);
                            itA12.remove();
                        }
                    }
                    Iterator itA113 = AnonymousClass001.A11(treeMap2);
                    while (itA113.hasNext()) {
                        AbstractC65082x7 abstractC65082x73 = (AbstractC65082x7) itA113.next();
                        linkedHashMap2.put(abstractC65082x73.A0M(), abstractC65082x73);
                    }
                }
                collectionValues = c61082po.A0A;
                if (collectionValues != null) {
                    if (!zBooleanValue) {
                        for (AbstractC65082x7 abstractC65082x74 : collectionValues) {
                            if (abstractC65082x74 != null) {
                                String strA0M3 = abstractC65082x74.A0M();
                                if (treeMap.containsKey(strA0M3)) {
                                    linkedHashMap2.put(strA0M3, abstractC65082x74);
                                }
                            }
                        }
                    } else if (abstractC63372to.A09(EnumC38841m5.A0Q)) {
                        if (!abstractC63372to.A09(EnumC38841m5.A0P)) {
                            TreeMap treeMap3 = new TreeMap();
                            for (AbstractC65082x7 abstractC65082x75 : c61082po.A0A) {
                                if (abstractC65082x75 != null) {
                                    treeMap3.put(abstractC65082x75.A0M(), abstractC65082x75);
                                }
                            }
                            collectionValues = treeMap3.values();
                        }
                        while (r5.hasNext()) {
                        }
                    }
                }
                linkedHashMap2.putAll(treeMap);
                linkedHashMap.clear();
                linkedHashMap.putAll(linkedHashMap2);
            }
            c61082po.A03 = linkedHashMap;
            c61082po.A0B = true;
        }
        objA03 = abstractC63372to._base._propertyNamingStrategy;
        if (objA03 != null) {
        }
        while (r9.hasNext()) {
        }
        if (c61082po.A0K) {
            itA11 = AnonymousClass001.A11(linkedHashMap);
            while (itA11.hasNext()) {
            }
        }
        if (abstractC63372to.A09(EnumC38841m5.A0X)) {
        }
        boolA0U = abstractC72713Vx.A0U(c38381lL);
        if (boolA0U != null) {
        }
        it = linkedHashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
            }
        }
        if (z13) {
        }
        if (!zBooleanValue) {
            int size2 = linkedHashMap.size();
            if (!zBooleanValue) {
            }
            while (r5.hasNext()) {
            }
            LinkedHashMap linkedHashMap22 = new LinkedHashMap(size2 + size2);
            if (strArrValue != null) {
            }
            if (z2) {
            }
            collectionValues = c61082po.A0A;
            if (collectionValues != null) {
            }
            linkedHashMap22.putAll(treeMap);
            linkedHashMap.clear();
            linkedHashMap.putAll(linkedHashMap22);
        }
        c61082po.A03 = linkedHashMap;
        c61082po.A0B = true;
    }

    public static void A04(C61082po c61082po, String str, Object... objArr) {
        String str2 = String.format(str, objArr);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Problem with definition of ");
        sbA0k.append(c61082po.A0H);
        sbA0k.append(": ");
        throw AnonymousClass001.A0M(str2, sbA0k);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x005b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A05(C57R c57r, List list, Map map, boolean z) {
        int length;
        int i;
        AbstractC72713Vx abstractC72713Vx;
        String str;
        C1084057e c1084057e;
        AbstractC63372to abstractC63372to = this.A0F;
        C78103k0 c78103k0A04 = abstractC63372to.A04();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1084957q c1084957q = (C1084957q) it.next();
            if (c1084957q.A05) {
                it.remove();
                int iOrdinal = c1084957q.A00.ordinal();
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        AbstractC65052x4 abstractC65052x4 = c1084957q.A04;
                        if (abstractC65052x4.A0F() != 1) {
                            c1084957q.A00(abstractC63372to);
                            C38981mM[] c38981mMArr = c1084957q.A02;
                            length = c38981mMArr.length;
                            i = 0;
                            while (true) {
                                if (i < length) {
                                    if (c38981mMArr[i] != null) {
                                        break;
                                    } else {
                                        i++;
                                    }
                                } else {
                                    LinkedList linkedList = this.A09;
                                    if (linkedList == null || linkedList.isEmpty()) {
                                        if (abstractC65052x4.A0F() == 1) {
                                            C38981mM c38981mM = c1084957q.A03[0];
                                            if ((c38981mM == null || (str = c38981mM._simpleName) == null || (c1084057e = (C1084057e) map.get(str)) == null || !c1084057e.A0a() || c1084057e.A0Z()) && ((abstractC72713Vx = this.A0D) == null || abstractC72713Vx.A05(abstractC65052x4.A0H(0)) == null)) {
                                            }
                                        } else if (c1084957q.A01(abstractC63372to)) {
                                        }
                                    }
                                }
                            }
                        } else {
                            int iOrdinal2 = c78103k0A04._singleArgMode.ordinal();
                            if (iOrdinal2 != 0) {
                                if (iOrdinal2 != 1) {
                                    if (iOrdinal2 == 3) {
                                        throw C18O.A0T("Single-argument constructor (%s) is annotated but no 'mode' defined; `ConstructorDetector`configured with `SingleArgConstructor.REQUIRE_MODE`", new Object[]{abstractC65052x4});
                                    }
                                    c1084957q.A00(abstractC63372to);
                                    C38981mM[] c38981mMArr2 = c1084957q.A02;
                                    length = c38981mMArr2.length;
                                    i = 0;
                                    while (true) {
                                        if (i < length) {
                                        }
                                        i++;
                                    }
                                }
                            }
                        }
                    }
                    if (!z) {
                        c57r.A00(abstractC63372to, c1084957q, "explicit");
                    }
                }
                List listA0t = c57r.A01;
                if (listA0t == null) {
                    listA0t = AnonymousClass001.A0t();
                    c57r.A01 = listA0t;
                }
                listA0t.add(c1084957q);
            }
        }
    }

    private void A06(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1084957q c1084957q = (C1084957q) it.next();
            C4BI c4bi = this.A0I;
            if (!((C38701lr) c4bi)._creatorMinLevel.A00(c1084957q.A04.A0D())) {
                it.remove();
            }
        }
    }

    public static boolean A07(C1084057e c1084057e, List list) {
        C1085257t c1085257tA0J = c1084057e.A0J();
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                AbstractC65082x7 abstractC65082x7 = (AbstractC65082x7) list.get(i);
                if (abstractC65082x7 != null && abstractC65082x7.A0J() == c1085257tA0J) {
                    list.set(i, c1084057e);
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean A08(List list) {
        do {
            Object obj = list.get(0);
            Object obj2 = list.get(1);
            if (obj instanceof C57W) {
                if (!(obj2 instanceof C1084557k)) {
                    return false;
                }
                list.remove(0);
            } else {
                if (!(obj instanceof C1084557k) || !(obj2 instanceof C57W)) {
                    return false;
                }
                list.remove(1);
            }
        } while (list.size() > 1);
        return true;
    }

    private void A0A(String str) {
        if (this.A0J || str == null) {
            return;
        }
        HashSet hashSetA0x = this.A01;
        if (hashSetA0x == null) {
            hashSetA0x = AnonymousClass001.A0x();
            this.A01 = hashSetA0x;
        }
        hashSetA0x.add(str);
    }

    @NeverInline
    public C38801m1 A09() {
        C38801m1 c38801m1A00 = this.A0C;
        if (c38801m1A00 == null) {
            AbstractC72713Vx abstractC72713Vx = this.A0D;
            C38801m1 c38801m1A07 = abstractC72713Vx != null ? abstractC72713Vx.A07(this.A0H) : null;
            c38801m1A00 = this.A0F.A00(this.A0E._class);
            if (c38801m1A07 != null) {
                c38801m1A00 = c38801m1A07.A00(c38801m1A00);
            }
            this.A0C = c38801m1A00;
        }
        return c38801m1A00;
    }
}
