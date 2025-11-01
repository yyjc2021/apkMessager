package com.facebook.graphql.calls;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.C066006y;
import p000X.C06T;
import p000X.C18O;

@JsonSerialize(using = GraphQlCallInputSerializer.class)
/* loaded from: classes9.dex */
public abstract class GraphQlCallInput {
    public static final AnonymousClass067 A02 = AnonymousClass067.A00();
    public AnonymousClass067 A01 = A02;
    public C06T A00 = null;

    public static Object A00(GraphQlCallInput graphQlCallInput, Object obj) {
        ArrayList arrayList;
        String string;
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof C066006y)) {
            if (!(obj instanceof C06T)) {
                return obj;
            }
            TreeMap treeMap = new TreeMap();
            A02((C06T) obj, graphQlCallInput, treeMap);
            return treeMap;
        }
        ArrayList arrayList2 = ((C066006y) obj).A00;
        if (arrayList2.size() > 0 && (arrayList2.get(0) instanceof C06T)) {
            arrayList = new ArrayList(arrayList2.size());
            for (int i = 0; i < arrayList2.size(); i++) {
                if (arrayList2.get(i) != null) {
                    arrayList.add(A00(graphQlCallInput, arrayList2.get(i)));
                }
            }
        } else if (arrayList2.size() <= 0 || !(arrayList2.get(0) instanceof C066006y)) {
            arrayList = new ArrayList(arrayList2.size());
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                Object obj2 = arrayList2.get(i2);
                if (obj2 == null) {
                    string = null;
                } else if ((obj2 instanceof Number) || (obj2 instanceof Boolean)) {
                    arrayList.add(obj2);
                } else {
                    string = obj2.toString();
                }
                arrayList.add(string);
            }
        } else {
            arrayList = AnonymousClass001.A0u(arrayList2.size());
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                if (arrayList2.get(i3) != null) {
                    arrayList.add(A00(graphQlCallInput, arrayList2.get(i3)));
                }
            }
        }
        return arrayList;
    }

    private void A01(C066006y c066006y, List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (Object obj : list) {
            if (obj != null) {
                if (obj instanceof List) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        A01(c066006y.A0C(), (List) it.next());
                    }
                    return;
                }
                if (obj instanceof String) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        C066006y.A00(c066006y, it2.next());
                    }
                    return;
                }
                if (obj instanceof Boolean) {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        C066006y.A00(c066006y, it3.next());
                    }
                    return;
                }
                if (obj instanceof Number) {
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        C066006y.A00(c066006y, it4.next());
                    }
                    return;
                }
                if (obj instanceof Enum) {
                    Iterator it5 = list.iterator();
                    while (it5.hasNext()) {
                        C066006y.A00(c066006y, it5.next().toString());
                    }
                    return;
                } else if (obj instanceof GraphQlCallInput) {
                    Iterator it6 = list.iterator();
                    while (it6.hasNext()) {
                        c066006y.A0E(((GraphQlCallInput) it6.next()).A03());
                    }
                    return;
                } else {
                    if (!(obj instanceof Map)) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        AnonymousClass001.A1D(obj, "List value type is not supported: ", sbA0k);
                        throw C18O.A0R(sbA0k);
                    }
                    Iterator it7 = list.iterator();
                    while (it7.hasNext()) {
                        A05(c066006y.A0D(), (Map) it7.next());
                    }
                    return;
                }
            }
        }
    }

    public static void A02(C06T c06t, GraphQlCallInput graphQlCallInput, Map map) {
        if (c06t != null) {
            for (int i = 0; i < c06t.A00; i++) {
                map.put(c06t.A0G(i), A00(graphQlCallInput, c06t.A0E(i)));
            }
        }
    }

    public C06T A03() {
        C06T c06t = this.A00;
        if (c06t != null) {
            return c06t;
        }
        C06T c06tA02 = this.A01.A02();
        this.A00 = c06tA02;
        return c06tA02;
    }

    public TreeMap A04() {
        TreeMap treeMap = new TreeMap();
        A02(this.A00, this, treeMap);
        return treeMap;
    }

    public void A05(C06T c06t, Map map) {
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            String value = entryA13.getValue();
            if (value != null) {
                if (value instanceof Boolean) {
                    value = AnonymousClass001.A1U(value) ? "true" : "false";
                } else if (!(value instanceof Number) && !(value instanceof String)) {
                    if (value instanceof Enum) {
                        value = value.toString();
                    } else if (value instanceof GraphQlCallInput) {
                        c06t.A0I(((GraphQlCallInput) value).A03(), strA0j);
                    } else if (value instanceof List) {
                        A01(c06t.A0C(strA0j), (List) value);
                    } else {
                        if (!(value instanceof Map)) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            AnonymousClass001.A1D(value, "Unexpected object value type ", sbA0k);
                            throw C18O.A0R(sbA0k);
                        }
                        A05(c06t.A0D(strA0j), (Map) value);
                    }
                }
                C06T.A00(c06t, value, strA0j);
            }
        }
    }

    public void A06(GraphQlCallInput graphQlCallInput, String str) {
        if (graphQlCallInput != null) {
            A03().A0I(graphQlCallInput.A03(), str);
        }
    }

    public void A07(String str, Boolean bool) {
        C06T.A00(A03(), bool, str);
    }

    public void A08(String str, Double d) {
        C06T.A00(A03(), d, str);
    }

    public void A09(String str, Integer num) {
        C06T.A00(A03(), num, str);
    }

    public void A0A(String str, String str2) {
        C06T.A00(A03(), str2, str);
    }

    public void A0B(String str, List list) {
        A01(A03().A0C(str), list);
    }
}
