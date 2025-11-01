package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.KEn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42618KEn implements InterfaceC44590KzA {
    public Object A00;
    public final List A01 = C18N.A11();

    public C42618KEn(Object obj) {
        if (obj instanceof Map) {
            this.A00 = new HashMap((Map) obj);
        } else {
            this.A00 = obj;
        }
    }

    public static J02 A00(String str, Locale locale, Object[] objArr) {
        return new J02(String.format(locale, str, objArr));
    }

    public static Integer A01(Object obj, List list) throws J02 {
        if (obj instanceof Integer) {
            Integer num = (Integer) obj;
            if (num.intValue() < list.size()) {
                return num;
            }
        } else {
            if (!(obj instanceof String)) {
                throw AnonymousClass001.A0T(String.format(Locale.getDefault(), "Infra error: Found key in state's key path that is neither an integer nor a string, but %s. Please report to the Native Template Users group with the error stack trace.", obj == null ? StrictModeDI.empty : obj.getClass().toString()));
            }
            String str = (String) obj;
            if (str.charAt(0) != ':') {
                throw A00("De-referencing a vec requires an integer key. Found: key \"%s\" while de-referencing vec:\n%s\nSee https://fburl.com/nt_state_debug for tips to resolve this bug.", Locale.getDefault(), new Object[]{obj, list.toString()});
            }
            String strSubstring = str.substring(1);
            for (int i = 0; i < list.size(); i++) {
                Object obj2 = list.get(i);
                if (!(obj2 instanceof Map)) {
                    throw A00("Elements in keyed vector needs to be shapes. Found:\n%s\nSee https://fburl.com/nt_state_debug for tips to resolve this bug.", Locale.getDefault(), new Object[]{obj2.toString()});
                }
                if (((Map) obj2).get("__key").equals(strSubstring)) {
                    return Integer.valueOf(i);
                }
            }
        }
        return null;
    }

    private Object A02(JOA joa, Object obj) throws J02 {
        Object[] objArr = joa.A00;
        int length = objArr.length;
        if (length == 0) {
            throw AnonymousClass001.A0L("The key path is empty. Cannot get non leaf keys.");
        }
        for (Object obj2 : Arrays.copyOfRange(objArr, 0, length - 1)) {
            obj = A03(obj2, obj);
        }
        return obj;
    }

    private Object A03(Object obj, Object obj2) throws J02 {
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            if (map.containsKey(obj)) {
                return map.get(obj);
            }
            throw A00("Cannot find key \"%s\" in dict:\n%s\nSee https://fburl.com/nt_state_debug for tips to resolve this bug.", Locale.getDefault(), new Object[]{obj, map.toString()});
        }
        if (!(obj2 instanceof List)) {
            Locale locale = Locale.getDefault();
            Object[] objArr = {obj.toString()};
            if (obj2 == null) {
                throw A00("Trying to traverse object with key %s but the object is null.\nSee https://fburl.com/nt_state_debug for tips to resolve this bug.", locale, objArr);
            }
            throw A00("Trying to traverse object with key %s but the object is neither a dict or a vec.\nSee https://fburl.com/nt_state_debug for tips to resolve this bug.", locale, objArr);
        }
        List list = (List) obj2;
        Integer numA01 = A01(obj, list);
        if (numA01 != null) {
            return list.get(numA01.intValue());
        }
        if (obj instanceof Integer) {
            throw A00("Cannot find key %d in vec:\n%s\nSee https://fburl.com/nt_state_debug for tips to resolve this bug.", Locale.getDefault(), new Object[]{obj, list.toString()});
        }
        boolean z = obj instanceof String;
        Locale locale2 = Locale.getDefault();
        if (z) {
            throw A00("Cannot find key \"%s\" in keyed vec:\n%s\nSee https://fburl.com/nt_state_debug for tips to resolve this bug.", locale2, new Object[]{obj, list.toString()});
        }
        throw AnonymousClass001.A0T(String.format(locale2, "Infra error: Found key in state's key path that is neither an integer nor a string. Please report to the Native Template Users group with the error stack trace.", new Object[0]));
    }

    @Override // p000X.InterfaceC44590KzA
    public void A6S(C36598Ha9 c36598Ha9, InterfaceC44312KuX interfaceC44312KuX) {
        if (interfaceC44312KuX.Bmj(this)) {
            this.A01.add(interfaceC44312KuX);
        } else {
            C18960nH.A02(C42618KEn.class, "Could not register state listener");
        }
    }

    @Override // p000X.InterfaceC44590KzA
    public boolean ASi(C36598Ha9 c36598Ha9, JOA joa) throws JSONException, J02 {
        Boolean boolA0K;
        Object[] objArr = joa.A00;
        int length = objArr.length;
        if (length == 0) {
            throw AnonymousClass001.A0L("It's invalid to check existence with empty keypath.");
        }
        try {
            Object obj = objArr[length - 1];
            Object objA02 = A02(joa, this.A00);
            if (objA02 instanceof Map) {
                Map map = (Map) objA02;
                boolA0K = AnonymousClass001.A0K();
                if (map.containsKey(obj)) {
                    map.get(obj);
                } else {
                    boolA0K = C18N.A0g();
                }
            } else {
                if (!(objA02 instanceof List)) {
                    if (objA02 == JSONObject.NULL || objA02 == null) {
                        throw A00("Trying to traverse object with key %s but the object is null.\nSee https://fburl.com/nt_state_debug for tips to resolve this bug.", Locale.getDefault(), new Object[]{obj.toString()});
                    }
                    throw A00("Trying to traverse object with key %s but the object is neither a dict or a vec.\nSee https://fburl.com/nt_state_debug for tips to resolve this bug.", Locale.getDefault(), new Object[]{obj.toString()});
                }
                List list = (List) objA02;
                boolA0K = AnonymousClass001.A0K();
                Integer numA01 = A01(obj, list);
                if (numA01 != null) {
                    list.get(numA01.intValue());
                } else {
                    if (!(obj instanceof Integer) && !(obj instanceof String)) {
                        throw AnonymousClass001.A0T(String.format(Locale.getDefault(), "Infra error: Found key in state's key path that is neither an integer nor a string. Please report to the Native Template Users group with the error stack trace.", new Object[0]));
                    }
                    boolA0K = false;
                }
            }
            return boolA0K.booleanValue();
        } catch (J02 e) {
            KER.A00(c36598Ha9.A02.A02(), e, null, true);
            return false;
        }
    }

    @Override // p000X.InterfaceC44590KzA
    public synchronized Object Asd(C36598Ha9 c36598Ha9) {
        return this.A00;
    }

    @Override // p000X.InterfaceC44590KzA
    public Object BMc(C36598Ha9 c36598Ha9, JOA joa) throws JSONException {
        Object[] objArr = joa.A00;
        int length = objArr.length;
        if (length == 0) {
            return this.A00;
        }
        try {
            return A03(objArr[length - 1], A02(joa, this.A00));
        } catch (J02 e) {
            KER.A00(c36598Ha9.A02.A02(), e, null, true);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d1  */
    @Override // p000X.InterfaceC44590KzA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object D62(C36598Ha9 c36598Ha9, JOA joa, Object obj) throws JSONException {
        Object objA0v;
        int length;
        if (joa.A00.length == 0) {
            return obj;
        }
        Object obj2 = this.A00;
        if (!(obj2 instanceof Map)) {
            if (obj2 instanceof List) {
                objA0v = AnonymousClass001.A0v((Collection) obj2);
            }
            Object[] objArr = joa.A00;
            length = objArr.length;
            if (length != 0) {
                throw AnonymousClass001.A0L("The key path is empty. Cannot get the leaf key.");
            }
            Object obj3 = objArr[length - 1];
            try {
                Object objA02 = A02(joa, obj2);
                if (objA02 instanceof Map) {
                    Map map = (Map) objA02;
                    if (map.containsKey(obj3)) {
                        map.put(obj3, obj);
                        return obj2;
                    }
                    KER.A00(c36598Ha9.A02.A02(), A00("Cannot find key %s in dict:\n%s\nSee https://fburl.com/nt_state_debug for tips to resolve this bug.", Locale.getDefault(), new Object[]{obj3, map.toString()}), null, true);
                    return obj2;
                }
                if (!(objA02 instanceof List)) {
                    throw AnonymousClass001.A0L(String.format(Locale.getDefault(), "Unable to update object of type %s (at key: %s)- expected list or map.", objA02 == null ? StrictModeDI.empty : AnonymousClass001.A0X(objA02), obj3));
                }
                List list = (List) objA02;
                Integer numA01 = A01(obj3, list);
                if (numA01 == null) {
                    KER.A00(c36598Ha9.A02.A02(), A00("not a valid num or key", Locale.getDefault(), new Object[]{obj3}), null, true);
                    return obj2;
                }
                int iIntValue = numA01.intValue();
                if (iIntValue < list.size()) {
                    list.set(iIntValue, obj);
                    return obj2;
                }
                KER.A00(c36598Ha9.A02.A02(), A00("Cannot find key %d in vec:\n%s\nSee https://fburl.com/nt_state_debug for tips to resolve this bug.", Locale.getDefault(), new Object[]{numA01, list.toString()}), null, true);
                return obj2;
            } catch (J02 e) {
                KER.A00(c36598Ha9.A02.A02(), e, null, true);
                return obj2;
            }
        }
        objA0v = new HashMap((Map) obj2);
        obj2 = objA0v;
        Object[] objArr2 = joa.A00;
        length = objArr2.length;
        if (length != 0) {
        }
    }

    @Override // p000X.InterfaceC44590KzA
    public void DJ1(Object obj) {
        synchronized (this) {
            if (obj instanceof Map) {
                HashMap map = new HashMap((Map) this.A00);
                map.putAll((Map) obj);
                obj = Collections.unmodifiableMap(map);
            }
            this.A00 = obj;
        }
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            if (!((InterfaceC44312KuX) it.next()).Bmj(this)) {
                it.remove();
            }
        }
    }
}
