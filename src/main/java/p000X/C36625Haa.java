package p000X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.Haa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36625Haa implements InterfaceC44380Kvi {
    public final InterfaceC44380Kvi A00;

    public C36625Haa(InterfaceC44380Kvi interfaceC44380Kvi) {
        this.A00 = interfaceC44380Kvi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.util.AbstractMap, java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.util.AbstractMap, java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    @Override // p000X.InterfaceC44380Kvi
    public Object ASD(C36624HaZ c36624HaZ, C44871L9k c44871L9k, UBH ubh) {
        Object objA00;
        double dLog;
        Collection collectionKeySet;
        String string;
        if (ubh instanceof C36683HbW) {
            int i = ((C36683HbW) ubh).A00;
            int i2 = 0;
            if (i != 17585) {
                if (i == 18332) {
                    Object objA02 = c44871L9k.A02(0);
                    C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.Number");
                    dLog = Math.log(((Number) objA02).doubleValue());
                } else {
                    if (i != 19599) {
                        if (i == 19601) {
                            collectionKeySet = ((Map) c44871L9k.A02(0)).keySet();
                        } else if (i == 19604) {
                            objA00 = new HashMap();
                            List list = c44871L9k.A00;
                            int size = list.size();
                            while (i2 < size) {
                                Map map = (Map) list.get(i2);
                                if (map != null) {
                                    objA00.putAll(map);
                                }
                                i2++;
                            }
                        } else {
                            if (i != 19610) {
                                if (i == 20230) {
                                    Object objA022 = c44871L9k.A02(0);
                                    C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.String");
                                    Object objA023 = c44871L9k.A02(1);
                                    C24750yX.A0K(objA023, "null cannot be cast to non-null type kotlin.String");
                                    return Boolean.valueOf(AbstractC18130li.A0V((String) objA022, (String) objA023, false));
                                }
                                if (i == 20238) {
                                    List list2 = c44871L9k.A00;
                                    String str = (String) list2.get(0);
                                    Object obj = list2.get(1);
                                    if (obj == null) {
                                        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                                        throw C0RU.createAndThrow();
                                    }
                                    List list3 = (List) obj;
                                    StringBuilder sb = new StringBuilder();
                                    if (str == null) {
                                        throw AnonymousClass001.A0L("delimeter must not be null");
                                    }
                                    int size2 = list3.size();
                                    while (i2 < size2) {
                                        String str2 = (String) list3.get(i2);
                                        if (str2 == null) {
                                            throw AnonymousClass001.A0L("element must not be null");
                                        }
                                        sb.append(str2);
                                        if (i2 < list3.size() - 1) {
                                            sb.append(str);
                                        }
                                        i2++;
                                    }
                                    return sb.toString();
                                }
                                if (i == 20257) {
                                    List list4 = c44871L9k.A00;
                                    Object obj2 = list4.get(0);
                                    C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.String");
                                    Object obj3 = list4.get(1);
                                    C24750yX.A0K(obj3, "null cannot be cast to non-null type kotlin.String");
                                    return Boolean.valueOf(AbstractC18140lj.A0d((String) obj2, (String) obj3, false));
                                }
                                if (i == 20263) {
                                    Object objA024 = c44871L9k.A02(0);
                                    C24750yX.A0K(objA024, "null cannot be cast to non-null type kotlin.Number");
                                    long jA07 = AnonymousClass001.A07(objA024);
                                    Object objA025 = c44871L9k.A02(1);
                                    C24750yX.A0K(objA025, "null cannot be cast to non-null type kotlin.Number");
                                    long jA01 = AnonymousClass001.A01(objA025);
                                    if (jA01 < 2 || jA01 > 36) {
                                        throw AnonymousClass001.A0L("radix parameter of string.ValueOfNumberInBase must be between 2 and 36");
                                    }
                                    int i3 = (int) jA01;
                                    if (2 > i3 || i3 >= 37) {
                                        StringBuilder sbA0k = AnonymousClass001.A0k();
                                        sbA0k.append("radix ");
                                        sbA0k.append(i3);
                                        sbA0k.append(" was not in valid range ");
                                        sbA0k.append(new C066307b(2, 36));
                                        throw C18O.A0R(sbA0k);
                                    }
                                    string = Long.toString(jA07, i3);
                                } else if (i == 18335) {
                                    Object objA026 = c44871L9k.A02(0);
                                    C24750yX.A0K(objA026, "null cannot be cast to non-null type kotlin.Number");
                                    double dDoubleValue = ((Number) objA026).doubleValue();
                                    Object objA027 = c44871L9k.A02(1);
                                    C24750yX.A0K(objA027, "null cannot be cast to non-null type kotlin.Number");
                                    dLog = Math.pow(dDoubleValue, ((Number) objA027).doubleValue());
                                } else if (i == 18336) {
                                    Object objA028 = c44871L9k.A02(0);
                                    C24750yX.A0K(objA028, "null cannot be cast to non-null type kotlin.Number");
                                    dLog = Math.sqrt(((Number) objA028).doubleValue());
                                } else if (i == 20259) {
                                    Object obj4 = c44871L9k.A00.get(0);
                                    C24750yX.A0K(obj4, "null cannot be cast to non-null type kotlin.String");
                                    string = ((String) obj4).toLowerCase(Locale.ROOT);
                                } else if (i == 20260) {
                                    Object obj5 = c44871L9k.A00.get(0);
                                    if (obj5 == null) {
                                        C24750yX.A0K(obj5, "null cannot be cast to non-null type kotlin.String");
                                        throw C0RU.createAndThrow();
                                    }
                                    string = ((String) obj5).toUpperCase(Locale.ROOT);
                                }
                                C24750yX.A0C(string);
                                return string;
                            }
                            collectionKeySet = ((Map) c44871L9k.A02(0)).values();
                        }
                        return new ArrayList(collectionKeySet);
                    }
                    Map map2 = (Map) c44871L9k.A02(0);
                    LDQ ldq = (LDQ) c44871L9k.A02(1);
                    objA00 = new HashMap();
                    for (Map.Entry entry : map2.entrySet()) {
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        C36443HSz c36443HSz = new C36443HSz();
                        c36443HSz.A04(key, 0);
                        c36443HSz.A04(value, 1);
                        try {
                            if (AbstractC36841HeB.A01(AbstractC36681HbU.A00(c36624HaZ, new C44871L9k(c36443HSz.A00), ldq.A00))) {
                                objA00.put(key, value);
                            }
                        } catch (C43276Kc6 e) {
                            throw AnonymousClass001.A0U(e);
                        }
                    }
                }
                return AbstractC36841HeB.A00(dLog);
            }
            List list5 = c44871L9k.A00;
            List list6 = (List) list5.get(0);
            LDQ ldq2 = (LDQ) c44871L9k.A02(1);
            objA00 = list5.get(2);
            if (list6 != null) {
                int size3 = list6.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    C36443HSz c36443HSz2 = new C36443HSz();
                    c36443HSz2.A04(objA00, 0);
                    c36443HSz2.A04(list6.get(i4), 1);
                    c36443HSz2.A04(Integer.valueOf(i4), 2);
                    try {
                        objA00 = AbstractC36681HbU.A00(c36624HaZ, new C44871L9k(c36443HSz2.A00), ldq2.A00);
                    } catch (C43276Kc6 e2) {
                        throw AnonymousClass001.A0U(e2);
                    }
                }
            }
            return objA00;
        }
        InterfaceC44380Kvi interfaceC44380Kvi = this.A00;
        if (interfaceC44380Kvi != null) {
            return interfaceC44380Kvi.ASD(c36624HaZ, c44871L9k, ubh);
        }
        throw new C43275Kc4(AnonymousClass001.A0Z(ubh, "unknown function ", AnonymousClass001.A0k()));
    }
}
