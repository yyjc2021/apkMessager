package p000X;

import java.io.Serializable;
import java.lang.reflect.TypeVariable;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.1kw */
/* loaded from: classes2.dex */
public final class C38131kw implements Serializable {
    public static final C38131kw A00;
    public static final AbstractC38111ku[] A01;
    public static final String[] A02;
    public static final long serialVersionUID = 1;
    public final int _hashCode;
    public final String[] _names;
    public final AbstractC38111ku[] _types;
    public final String[] _unboundVariables;

    static {
        String[] strArr = new String[0];
        A02 = strArr;
        AbstractC38111ku[] abstractC38111kuArr = new AbstractC38111ku[0];
        A01 = abstractC38111kuArr;
        A00 = new C38131kw(abstractC38111kuArr, strArr, null);
    }

    public C38131kw(AbstractC38111ku[] abstractC38111kuArr, String[] strArr, String[] strArr2) {
        strArr = strArr == null ? A02 : strArr;
        this._names = strArr;
        abstractC38111kuArr = abstractC38111kuArr == null ? A01 : abstractC38111kuArr;
        this._types = abstractC38111kuArr;
        int length = strArr.length;
        int length2 = abstractC38111kuArr.length;
        if (length != length2) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0q("Mismatching names (", "), types (", ")", length, length2));
        }
        this._unboundVariables = strArr2;
        this._hashCode = Arrays.hashCode(abstractC38111kuArr);
    }

    public static C38131kw A00(AbstractC38111ku abstractC38111ku, AbstractC38111ku abstractC38111ku2, Class cls) {
        int length;
        TypeVariable[] typeVariableArr = C83653uW.A00;
        TypeVariable[] typeParameters = cls == Map.class ? C83653uW.A07 : cls == HashMap.class ? C83653uW.A03 : cls == LinkedHashMap.class ? C83653uW.A05 : cls.getTypeParameters();
        if (typeParameters == null) {
            length = 0;
        } else {
            length = typeParameters.length;
            if (length == 2) {
                return new C38131kw(new AbstractC38111ku[]{abstractC38111ku, abstractC38111ku2}, new String[]{typeParameters[0].getName(), typeParameters[1].getName()}, null);
            }
        }
        throw AnonymousClass001.A0L(AbstractC10760Rg.A0H(length, "Cannot create TypeBindings for class ", cls.getName(), " with 2 type parameters: class expects "));
    }

    public static C38131kw A01(AbstractC38111ku abstractC38111ku, Class cls) {
        int length;
        TypeVariable[] typeVariableArr = C83653uW.A00;
        TypeVariable[] typeParameters = cls == Collection.class ? C83653uW.A02 : cls == List.class ? C83653uW.A06 : cls == ArrayList.class ? C83653uW.A01 : cls == AbstractList.class ? C83653uW.A00 : cls == Iterable.class ? C83653uW.A04 : cls.getTypeParameters();
        if (typeParameters == null) {
            length = 0;
        } else {
            length = typeParameters.length;
            if (length == 1) {
                return new C38131kw(new AbstractC38111ku[]{abstractC38111ku}, new String[]{typeParameters[0].getName()}, null);
            }
        }
        throw AnonymousClass001.A0L(AbstractC10760Rg.A0H(length, "Cannot create TypeBindings for class ", cls.getName(), " with 1 type parameter: class expects "));
    }

    public static C38131kw A02(Class cls, AbstractC38111ku[] abstractC38111kuArr) {
        String[] strArr;
        int length;
        int i = 0;
        if (abstractC38111kuArr == null) {
            abstractC38111kuArr = A01;
        } else {
            int length2 = abstractC38111kuArr.length;
            if (length2 == 1) {
                return A01(abstractC38111kuArr[0], cls);
            }
            if (length2 == 2) {
                return A00(abstractC38111kuArr[0], abstractC38111kuArr[1], cls);
            }
        }
        TypeVariable[] typeParameters = cls.getTypeParameters();
        if (typeParameters == null || (length = typeParameters.length) == 0) {
            strArr = A02;
        } else {
            strArr = new String[length];
            do {
                strArr[i] = typeParameters[i].getName();
                i++;
            } while (i < length);
        }
        int length3 = strArr.length;
        int length4 = abstractC38111kuArr.length;
        if (length3 == length4) {
            return new C38131kw(abstractC38111kuArr, strArr, null);
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        C18P.A1G(cls, "Cannot create TypeBindings for class ", sbA0k);
        sbA0k.append(" with ");
        sbA0k.append(length4);
        sbA0k.append(" type parameter");
        sbA0k.append(length4 == 1 ? "" : MDp.__redex_internal_original_name);
        sbA0k.append(": class expects ");
        sbA0k.append(length3);
        throw C18O.A0R(sbA0k);
    }

    public List A03() {
        AbstractC38111ku[] abstractC38111kuArr = this._types;
        if (abstractC38111kuArr.length == 0) {
            return Collections.emptyList();
        }
        List listAsList = Arrays.asList(abstractC38111kuArr);
        if (!listAsList.contains(null)) {
            return listAsList;
        }
        ArrayList arrayListA0v = AnonymousClass001.A0v(listAsList);
        for (int i = 0; i < arrayListA0v.size(); i++) {
            if (arrayListA0v.get(i) == null) {
                arrayListA0v.set(i, C38101kt.A05);
            }
        }
        return arrayListA0v;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (C38991mN.A0M(getClass(), obj)) {
                C38131kw c38131kw = (C38131kw) obj;
                if (this._hashCode != c38131kw._hashCode || !Arrays.equals(this._types, c38131kw._types)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this._hashCode;
    }

    public Object readResolve() {
        String[] strArr = this._names;
        return (strArr == null || strArr.length == 0) ? A00 : this;
    }

    public String toString() {
        String string;
        int length = this._types.length;
        if (length == 0) {
            return "<>";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('<');
        int i = 0;
        while (true) {
            AbstractC38111ku abstractC38111ku = this._types[i];
            if (abstractC38111ku == null) {
                string = "?";
            } else {
                StringBuilder sbA0l = AnonymousClass001.A0l(40);
                abstractC38111ku.A0R(sbA0l);
                string = sbA0l.toString();
            }
            sbA0k.append(string);
            i++;
            if (i >= length) {
                return AnonymousClass001.A0g(sbA0k, '>');
            }
            if (i > 0) {
                sbA0k.append(',');
            }
        }
    }
}
