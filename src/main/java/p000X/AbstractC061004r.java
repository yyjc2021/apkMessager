package p000X;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: X.04r */
/* loaded from: classes.dex */
public abstract class AbstractC061004r extends C14O {
    public static final int A00(Object[] objArr, Object obj) {
        C24750yX.A0G(objArr, 0);
        int i = 0;
        int length = objArr.length;
        if (obj == null) {
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
        } else {
            while (i < length) {
                if (obj.equals(objArr[i])) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0026, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int A01(Object[] objArr, Object obj) {
        C24750yX.A0G(objArr, 0);
        int length = objArr.length - 1;
        if (obj == null) {
            if (length >= 0) {
                while (true) {
                    int i = length - 1;
                    if (objArr[length] == null) {
                        break;
                    }
                    if (i < 0) {
                        break;
                    }
                    length = i;
                }
            }
            return -1;
        }
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                if (!obj.equals(objArr[length])) {
                    if (i2 < 0) {
                        break;
                    }
                    length = i2;
                } else {
                    break;
                }
            }
        }
        return -1;
    }

    public static final Object A02(Object[] objArr) {
        C24750yX.A0G(objArr, 0);
        if (objArr.length != 0) {
            return objArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final Object A03(Object[] objArr) {
        C24750yX.A0G(objArr, 0);
        int length = objArr.length;
        if (length != 0) {
            return objArr[length - 1];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final Object A04(Object[] objArr, int i) {
        C24750yX.A0G(objArr, 0);
        if (i < 0 || i >= objArr.length) {
            return null;
        }
        return objArr[i];
    }

    public static final String A05(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Function1 function1, Object[] objArr) throws IOException {
        C24750yX.A0G(objArr, 0);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(charSequence2);
        int i = 0;
        for (Object obj : objArr) {
            i++;
            if (i > 1) {
                sbA0k.append(charSequence);
            }
            AbstractC18320m2.A0o(sbA0k, obj, function1);
        }
        sbA0k.append(charSequence3);
        return sbA0k.toString();
    }

    public static final ArrayList A07(Object[] objArr) {
        return new ArrayList(new C05L(objArr, false));
    }

    public static final List A08(byte[] bArr) {
        int i = 0;
        C24750yX.A0G(bArr, 0);
        int length = bArr.length;
        if (length == 0) {
            return C17700kr.A00;
        }
        if (length == 1) {
            return C24750yX.A07(Byte.valueOf(bArr[0]));
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(length);
        do {
            arrayListA0u.add(Byte.valueOf(bArr[i]));
            i++;
        } while (i < length);
        return arrayListA0u;
    }

    public static final List A09(float[] fArr) {
        int i = 0;
        C24750yX.A0G(fArr, 0);
        int length = fArr.length;
        if (length == 0) {
            return C17700kr.A00;
        }
        if (length == 1) {
            return C24750yX.A07(Float.valueOf(fArr[0]));
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(length);
        do {
            arrayListA0u.add(Float.valueOf(fArr[i]));
            i++;
        } while (i < length);
        return arrayListA0u;
    }

    public static final List A0A(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return C17700kr.A00;
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(length);
        int i = 0;
        do {
            AnonymousClass001.A1J(arrayListA0u, iArr[i]);
            i++;
        } while (i < length);
        C0XM.A0D(arrayListA0u);
        return arrayListA0u;
    }

    public static final List A0B(int[] iArr) {
        int i = 0;
        int length = iArr.length;
        if (length == 0) {
            return C17700kr.A00;
        }
        if (length == 1) {
            return C24750yX.A07(Integer.valueOf(iArr[0]));
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(length);
        do {
            AnonymousClass001.A1J(arrayListA0u, iArr[i]);
            i++;
        } while (i < length);
        return arrayListA0u;
    }

    public static final List A0D(Object[] objArr) {
        C24750yX.A0G(objArr, 0);
        int length = objArr.length;
        if (length == 0) {
            return C17700kr.A00;
        }
        if (length != 1) {
            return A07(objArr);
        }
        List listSingletonList = Collections.singletonList(objArr[0]);
        C24750yX.A0C(listSingletonList);
        return listSingletonList;
    }

    public static final List A0E(Object[] objArr, int i) {
        int length = objArr.length;
        int i2 = length - i;
        if (i2 < 0 || i2 == 0) {
            return C17700kr.A00;
        }
        if (i2 >= length) {
            return A0D(objArr);
        }
        if (i2 == 1) {
            return C24750yX.A07(objArr[length - 1]);
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
        for (int i3 = length - i2; i3 < length; i3++) {
            arrayListA0u.add(objArr[i3]);
        }
        return arrayListA0u;
    }

    public static Set A0F(Object obj, Object[] objArr, int i, int i2) {
        System.arraycopy(obj, 0, objArr, i, i2);
        return A0G(objArr);
    }

    public static final Set A0G(Object[] objArr) {
        C24750yX.A0G(objArr, 0);
        int length = objArr.length;
        if (length == 0) {
            return C18170lm.A00;
        }
        if (length != 1) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(C03S.A00(length));
            A0H(linkedHashSet, objArr);
            return linkedHashSet;
        }
        Set setSingleton = Collections.singleton(objArr[0]);
        C24750yX.A0C(setSingleton);
        return setSingleton;
    }

    public static final void A0H(Collection collection, Object[] objArr) {
        for (Object obj : objArr) {
            collection.add(obj);
        }
    }

    public static final boolean A0I(Object obj, Object[] objArr) {
        C24750yX.A0G(objArr, 0);
        return A00(objArr, obj) >= 0;
    }

    public static final boolean A0J(int[] iArr, int i) {
        C24750yX.A0G(iArr, 0);
        int length = iArr.length;
        int i2 = 0;
        while (i2 < length) {
            if (i == iArr[i2]) {
                return i2 >= 0;
            }
            i2++;
        }
        return false;
    }

    public static final byte[] A0K(C066307b c066307b, byte[] bArr) {
        return c066307b.isEmpty() ? new byte[0] : C14O.A0Q(bArr, c066307b.A00, c066307b.A01 + 1);
    }

    public static final String A06(Function1 function1, byte[] bArr) {
        C24750yX.A0G(bArr, 0);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append((CharSequence) "");
        int i = 0;
        for (byte b : bArr) {
            i++;
            if (i > 1) {
                sbA0k.append((CharSequence) "");
            }
            sbA0k.append((CharSequence) function1.invoke(Byte.valueOf(b)));
        }
        sbA0k.append((CharSequence) "");
        return sbA0k.toString();
    }

    public static final List A0C(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
