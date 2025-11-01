package p000X;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;

/* renamed from: X.589, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass589 implements Iterable, Serializable {
    public static final long serialVersionUID = 2;
    public final Map _aliasDefs;
    public final Map _aliasMapping;
    public final boolean _caseInsensitive;
    public Object[] _hashArea;
    public int _hashMask;
    public final Locale _locale;
    public final AnonymousClass581[] _propsInOrder;
    public int _size;
    public int _spillCount;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.AbstractMap, java.util.HashMap] */
    public AnonymousClass589(Collection collection, Locale locale, Map map, boolean z) {
        ?? EmptyMap;
        this._caseInsensitive = z;
        this._propsInOrder = (AnonymousClass581[]) collection.toArray(new AnonymousClass581[collection.size()]);
        this._aliasDefs = map;
        this._locale = locale;
        if (map == null || map.isEmpty()) {
            EmptyMap = Collections.emptyMap();
        } else {
            EmptyMap = AnonymousClass001.A0w();
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                String strA0j = AnonymousClass001.A0j(entryA13);
                strA0j = z ? strA0j.toLowerCase(locale) : strA0j;
                Iterator it = ((List) entryA13.getValue()).iterator();
                while (it.hasNext()) {
                    String lowerCase = ((C38981mM) it.next())._simpleName;
                    if (z) {
                        lowerCase = lowerCase.toLowerCase(locale);
                    }
                    EmptyMap.put(lowerCase, strA0j);
                }
            }
        }
        this._aliasMapping = EmptyMap;
        A01(collection);
    }

    public static final int A00(AnonymousClass581 anonymousClass581, AnonymousClass589 anonymousClass589) {
        AnonymousClass581[] anonymousClass581Arr = anonymousClass589._propsInOrder;
        int length = anonymousClass581Arr.length;
        for (int i = 0; i < length; i++) {
            if (anonymousClass581Arr[i] == anonymousClass581) {
                return i;
            }
        }
        throw AnonymousClass001.A0P(AbstractC10760Rg.A0k("Illegal state: property '", anonymousClass581._propName._simpleName, "' missing from _propsInOrder"));
    }

    private void A01(Collection collection) {
        int i;
        int size = collection.size();
        this._size = size;
        if (size <= 5) {
            i = 8;
        } else {
            i = 16;
            if (size > 12) {
                i = 32;
                while (i < size + (size >> 2)) {
                    i += i;
                }
            }
        }
        this._hashMask = i - 1;
        int i2 = (i >> 1) + i;
        Object[] objArrCopyOf = new Object[i2 * 2];
        Iterator it = collection.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            AnonymousClass581 anonymousClass581 = (AnonymousClass581) it.next();
            if (anonymousClass581 != null) {
                boolean z = this._caseInsensitive;
                String lowerCase = anonymousClass581._propName._simpleName;
                if (z) {
                    lowerCase = lowerCase.toLowerCase(this._locale);
                }
                int iHashCode = lowerCase.hashCode() & this._hashMask;
                int i4 = iHashCode << 1;
                if (objArrCopyOf[i4] != null) {
                    i4 = ((iHashCode >> 1) + i) << 1;
                    if (objArrCopyOf[i4] != null) {
                        i4 = (i2 << 1) + i3;
                        i3 += 2;
                        if (i4 >= objArrCopyOf.length) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length + 4);
                        }
                    }
                }
                objArrCopyOf[i4] = lowerCase;
                objArrCopyOf[i4 + 1] = anonymousClass581;
            }
        }
        this._hashArea = objArrCopyOf;
        this._spillCount = i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AnonymousClass581 A02(String str) {
        int i;
        String str2;
        if (str == null) {
            throw AnonymousClass001.A0L("Cannot pass null property name");
        }
        if (this._caseInsensitive) {
            str = str.toLowerCase(this._locale);
        }
        int iHashCode = str.hashCode();
        int i2 = this._hashMask;
        int i3 = iHashCode & i2;
        int i4 = i3 << 1;
        Object[] objArr = this._hashArea;
        Object obj = objArr[i4];
        if (obj == str || str.equals(obj)) {
            i = i4 + 1;
        } else if (obj != null) {
            int i5 = i2 + 1;
            i4 = ((i3 >> 1) + i5) << 1;
            Object obj2 = objArr[i4];
            if (!str.equals(obj2)) {
                if (obj2 != null) {
                    i4 = (i5 + (i5 >> 1)) << 1;
                    int i6 = this._spillCount + i4;
                    while (i4 < i6) {
                        Object obj3 = objArr[i4];
                        if (obj3 == str || str.equals(obj3)) {
                            break;
                        }
                        i4 += 2;
                    }
                    str2 = (String) this._aliasMapping.get(str);
                    if (str2 != null) {
                        return null;
                    }
                    int iHashCode2 = str2.hashCode();
                    int i7 = this._hashMask;
                    int i8 = iHashCode2 & i7;
                    i4 = i8 << 1;
                    objArr = this._hashArea;
                    Object obj4 = objArr[i4];
                    if (!str2.equals(obj4)) {
                        if (obj4 == null) {
                            return null;
                        }
                        int i9 = i7 + 1;
                        int i10 = ((i8 >> 1) + i9) << 1;
                        Object obj5 = objArr[i10];
                        if (!str2.equals(obj5)) {
                            if (obj5 == null) {
                                return null;
                            }
                            i10 = (i9 + (i9 >> 1)) << 1;
                            int i11 = this._spillCount + i10;
                            while (i10 < i11) {
                                Object obj6 = objArr[i10];
                                if (obj6 != str2 && !str2.equals(obj6)) {
                                    i10 += 2;
                                }
                            }
                            return null;
                        }
                        i = i10 + 1;
                    }
                } else {
                    str2 = (String) this._aliasMapping.get(str);
                    if (str2 != null) {
                    }
                }
            }
            i = i4 + 1;
        }
        return (AnonymousClass581) objArr[i];
    }

    public AnonymousClass589 A03(AnonymousClass581 anonymousClass581) {
        boolean z = this._caseInsensitive;
        String lowerCase = anonymousClass581._propName._simpleName;
        if (z) {
            lowerCase = lowerCase.toLowerCase(this._locale);
        }
        Object[] objArr = this._hashArea;
        int length = objArr.length;
        for (int i = 1; i < length; i += 2) {
            AnonymousClass581 anonymousClass5812 = (AnonymousClass581) objArr[i];
            if (anonymousClass5812 != null && anonymousClass5812._propName._simpleName.equals(lowerCase)) {
                return new AnonymousClass589(anonymousClass581, this, i, A00(anonymousClass5812, this));
            }
        }
        return new AnonymousClass589(anonymousClass581, this, lowerCase, lowerCase.hashCode() & this._hashMask);
    }

    public void A04(AnonymousClass581 anonymousClass581) {
        ArrayList arrayListA0u = AnonymousClass001.A0u(this._size);
        boolean z = this._caseInsensitive;
        String lowerCase = anonymousClass581._propName._simpleName;
        if (z) {
            lowerCase = lowerCase.toLowerCase(this._locale);
        }
        Object[] objArr = this._hashArea;
        int length = objArr.length;
        boolean zEquals = false;
        for (int i = 1; i < length; i += 2) {
            AnonymousClass581 anonymousClass5812 = (AnonymousClass581) objArr[i];
            if (anonymousClass5812 != null) {
                if (zEquals || !(zEquals = lowerCase.equals(objArr[i - 1]))) {
                    arrayListA0u.add(anonymousClass5812);
                } else {
                    this._propsInOrder[A00(anonymousClass5812, this)] = null;
                }
            }
        }
        if (!zEquals) {
            throw new NoSuchElementException(AbstractC10760Rg.A0k("No entry '", anonymousClass581._propName._simpleName, "' found, can't remove"));
        }
        A01(arrayListA0u);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        ArrayList arrayList = new ArrayList(this._size);
        Object[] objArr = this._hashArea;
        int length = objArr.length;
        for (int i = 1; i < length; i += 2) {
            Object obj = objArr[i];
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList.iterator();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Properties=[");
        Iterator it = iterator();
        int i = 0;
        while (it.hasNext()) {
            AnonymousClass581 anonymousClass581 = (AnonymousClass581) it.next();
            int i2 = i + 1;
            if (i > 0) {
                AnonymousClass001.A1G(sbA0k);
            }
            sbA0k.append(anonymousClass581._propName._simpleName);
            sbA0k.append('(');
            sbA0k.append(anonymousClass581._type);
            sbA0k.append(')');
            i = i2;
        }
        sbA0k.append(']');
        if (!this._aliasDefs.isEmpty()) {
            sbA0k.append("(aliases: ");
            sbA0k.append(this._aliasDefs);
            sbA0k.append(")");
        }
        return sbA0k.toString();
    }

    public AnonymousClass589(AnonymousClass589 anonymousClass589, boolean z) {
        this._caseInsensitive = z;
        this._locale = anonymousClass589._locale;
        this._aliasDefs = anonymousClass589._aliasDefs;
        this._aliasMapping = anonymousClass589._aliasMapping;
        AnonymousClass581[] anonymousClass581Arr = anonymousClass589._propsInOrder;
        AnonymousClass581[] anonymousClass581Arr2 = (AnonymousClass581[]) Arrays.copyOf(anonymousClass581Arr, anonymousClass581Arr.length);
        this._propsInOrder = anonymousClass581Arr2;
        A01(Arrays.asList(anonymousClass581Arr2));
    }

    public AnonymousClass589(AnonymousClass581 anonymousClass581, AnonymousClass589 anonymousClass589, int i, int i2) {
        this._caseInsensitive = anonymousClass589._caseInsensitive;
        this._locale = anonymousClass589._locale;
        this._hashMask = anonymousClass589._hashMask;
        this._size = anonymousClass589._size;
        this._spillCount = anonymousClass589._spillCount;
        this._aliasDefs = anonymousClass589._aliasDefs;
        this._aliasMapping = anonymousClass589._aliasMapping;
        Object[] objArr = anonymousClass589._hashArea;
        this._hashArea = Arrays.copyOf(objArr, objArr.length);
        AnonymousClass581[] anonymousClass581Arr = anonymousClass589._propsInOrder;
        AnonymousClass581[] anonymousClass581Arr2 = (AnonymousClass581[]) Arrays.copyOf(anonymousClass581Arr, anonymousClass581Arr.length);
        this._propsInOrder = anonymousClass581Arr2;
        this._hashArea[i] = anonymousClass581;
        anonymousClass581Arr2[i2] = anonymousClass581;
    }

    public AnonymousClass589(AnonymousClass581 anonymousClass581, AnonymousClass589 anonymousClass589, String str, int i) {
        this._caseInsensitive = anonymousClass589._caseInsensitive;
        this._locale = anonymousClass589._locale;
        this._hashMask = anonymousClass589._hashMask;
        this._size = anonymousClass589._size;
        this._spillCount = anonymousClass589._spillCount;
        this._aliasDefs = anonymousClass589._aliasDefs;
        this._aliasMapping = anonymousClass589._aliasMapping;
        Object[] objArr = anonymousClass589._hashArea;
        this._hashArea = Arrays.copyOf(objArr, objArr.length);
        AnonymousClass581[] anonymousClass581Arr = anonymousClass589._propsInOrder;
        int length = anonymousClass581Arr.length;
        AnonymousClass581[] anonymousClass581Arr2 = (AnonymousClass581[]) Arrays.copyOf(anonymousClass581Arr, length + 1);
        this._propsInOrder = anonymousClass581Arr2;
        anonymousClass581Arr2[length] = anonymousClass581;
        int i2 = this._hashMask + 1;
        int i3 = i << 1;
        Object[] objArrCopyOf = this._hashArea;
        if (objArrCopyOf[i3] != null) {
            i3 = ((i >> 1) + i2) << 1;
            if (objArrCopyOf[i3] != null) {
                int i4 = this._spillCount;
                i3 = ((i2 + (i2 >> 1)) << 1) + i4;
                this._spillCount = i4 + 2;
                int length2 = objArrCopyOf.length;
                if (i3 >= length2) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, length2 + 4);
                    this._hashArea = objArrCopyOf;
                }
            }
        }
        objArrCopyOf[i3] = str;
        objArrCopyOf[i3 + 1] = anonymousClass581;
    }
}
