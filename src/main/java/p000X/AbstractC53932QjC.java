package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* renamed from: X.QjC, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53932QjC {
    public final boolean A00;
    public static final AbstractC53932QjC A09 = new C51518Oud(false);
    public static final AbstractC53932QjC A0D = new C51520Ouf();
    public static final AbstractC53932QjC A07 = new C51503OuO(true);
    public static final AbstractC53932QjC A08 = new C51504OuP(true);
    public static final AbstractC53932QjC A0C = new C51519Oue(false);
    public static final AbstractC53932QjC A0A = new C51505OuQ(true);
    public static final AbstractC53932QjC A0B = new C51506OuR(true);
    public static final AbstractC53932QjC A06 = new C51517Ouc(false);
    public static final AbstractC53932QjC A04 = new C51501OuM(true);
    public static final AbstractC53932QjC A05 = new C51502OuN(true);
    public static final AbstractC53932QjC A03 = new C51516Oub(false);
    public static final AbstractC53932QjC A01 = new C51499OuK(true);
    public static final AbstractC53932QjC A02 = new C51500OuL(true);
    public static final AbstractC53932QjC A0G = new C51521Oug(true);
    public static final AbstractC53932QjC A0E = new C51507OuS(true);
    public static final AbstractC53932QjC A0F = new C51508OuT(true);

    public AbstractC53932QjC(boolean z) {
        this.A00 = z;
    }

    public static List A00(Object obj, Collection collection) {
        List listSingletonList = Collections.singletonList(obj);
        if (collection != null) {
            C24750yX.A0C(listSingletonList);
            return AbstractC12100Xa.A0e(listSingletonList, collection);
        }
        C24750yX.A0C(listSingletonList);
        return listSingletonList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:180:0x022c, code lost:
    
        if (r4 != 0) goto L181;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [boolean[]] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A01(Bundle bundle, String str) {
        Object booleanArray;
        if (this instanceof C51521Oug) {
            C24750yX.A0I(bundle, str);
            if (!bundle.containsKey(str) || AbstractC33741cf.A01(str, bundle)) {
                return null;
            }
            String string = bundle.getString(str);
            if (string != null) {
                return string;
            }
        } else {
            if (this instanceof C51525Ouk) {
                C24750yX.A0I(bundle, str);
                return bundle.get(str);
            }
            if (this instanceof C51524Ouj) {
                C24750yX.A0I(bundle, str);
                return bundle.get(str);
            }
            if (this instanceof C51523Oui) {
                C24750yX.A0I(bundle, str);
                return bundle.get(str);
            }
            if (this instanceof C51522Ouh) {
                C24750yX.A0I(bundle, str);
                return bundle.get(str);
            }
            if (this instanceof C51520Ouf) {
                C24750yX.A0I(bundle, str);
                return Integer.valueOf(AbstractC33741cf.A00(bundle, str));
            }
            if (this instanceof C51519Oue) {
                C24750yX.A0I(bundle, str);
                long j = bundle.getLong(str, Long.MIN_VALUE);
                if (j != Long.MIN_VALUE || bundle.getLong(str, Long.MAX_VALUE) != Long.MAX_VALUE) {
                    return Long.valueOf(j);
                }
            } else {
                if (this instanceof C51518Oud) {
                    C24750yX.A0I(bundle, str);
                    return Integer.valueOf(AbstractC33741cf.A00(bundle, str));
                }
                if (this instanceof C51517Ouc) {
                    C24750yX.A0I(bundle, str);
                    float f = bundle.getFloat(str, Float.MIN_VALUE);
                    if (f != Float.MIN_VALUE || bundle.getFloat(str, Float.MAX_VALUE) != Float.MAX_VALUE) {
                        return Float.valueOf(f);
                    }
                } else if (this instanceof C51516Oub) {
                    boolean zA0Q = C24750yX.A0Q(0, bundle, str);
                    if (!bundle.containsKey(str) || AbstractC33741cf.A01(str, bundle)) {
                        return null;
                    }
                    boolean z = bundle.getBoolean(str, false);
                    if (z || bundle.getBoolean(str, zA0Q) != zA0Q) {
                        return Boolean.valueOf(z);
                    }
                } else if (this instanceof C51508OuT) {
                    C24750yX.A0I(bundle, str);
                    if (!bundle.containsKey(str) || AbstractC33741cf.A01(str, bundle)) {
                        return null;
                    }
                    String[] stringArray = bundle.getStringArray(str);
                    if (stringArray != null) {
                        return AbstractC061004r.A0D(stringArray);
                    }
                } else if (this instanceof C51507OuS) {
                    C24750yX.A0I(bundle, str);
                    if (!bundle.containsKey(str) || AbstractC33741cf.A01(str, bundle)) {
                        return null;
                    }
                    String[] stringArray2 = bundle.getStringArray(str);
                    if (stringArray2 != null) {
                        return stringArray2;
                    }
                } else if (this instanceof C51506OuR) {
                    int i = 0;
                    boolean zA0Q2 = C24750yX.A0Q(0, bundle, str);
                    if (!bundle.containsKey(str) || AbstractC33741cf.A01(str, bundle)) {
                        return null;
                    }
                    long[] longArray = bundle.getLongArray(str);
                    if (longArray != null) {
                        int length = longArray.length;
                        if (length != 0) {
                            if (length == zA0Q2) {
                                return C24750yX.A07(Long.valueOf(longArray[0]));
                            }
                            booleanArray = AnonymousClass001.A0u(length);
                            do {
                                C18N.A1R(booleanArray, longArray[i]);
                                i++;
                            } while (i < length);
                            return booleanArray;
                        }
                        return C17700kr.A00;
                    }
                } else if (this instanceof C51505OuQ) {
                    C24750yX.A0I(bundle, str);
                    if (!bundle.containsKey(str) || AbstractC33741cf.A01(str, bundle)) {
                        return null;
                    }
                    long[] longArray2 = bundle.getLongArray(str);
                    if (longArray2 != null) {
                        return longArray2;
                    }
                } else if (this instanceof C51504OuP) {
                    C24750yX.A0I(bundle, str);
                    if (!bundle.containsKey(str) || AbstractC33741cf.A01(str, bundle)) {
                        return null;
                    }
                    int[] intArray = bundle.getIntArray(str);
                    if (intArray != null) {
                        return AbstractC061004r.A0B(intArray);
                    }
                } else if (this instanceof C51503OuO) {
                    C24750yX.A0I(bundle, str);
                    if (!bundle.containsKey(str) || AbstractC33741cf.A01(str, bundle)) {
                        return null;
                    }
                    int[] intArray2 = bundle.getIntArray(str);
                    if (intArray2 != null) {
                        return intArray2;
                    }
                } else if (this instanceof C51502OuN) {
                    C24750yX.A0I(bundle, str);
                    if (!bundle.containsKey(str) || AbstractC33741cf.A01(str, bundle)) {
                        return null;
                    }
                    float[] floatArray = bundle.getFloatArray(str);
                    if (floatArray != null) {
                        return AbstractC061004r.A09(floatArray);
                    }
                } else if (this instanceof C51501OuM) {
                    C24750yX.A0I(bundle, str);
                    if (!bundle.containsKey(str) || AbstractC33741cf.A01(str, bundle)) {
                        return null;
                    }
                    float[] floatArray2 = bundle.getFloatArray(str);
                    if (floatArray2 != null) {
                        return floatArray2;
                    }
                } else if (this instanceof C51500OuL) {
                    boolean zA0Q3 = C24750yX.A0Q(0, bundle, str);
                    if (!bundle.containsKey(str) || AbstractC33741cf.A01(str, bundle)) {
                        return null;
                    }
                    boolean[] booleanArray2 = bundle.getBooleanArray(str);
                    if (booleanArray2 != null) {
                        int length2 = booleanArray2.length;
                        if (length2 != 0) {
                            if (length2 == zA0Q3) {
                                return C24750yX.A07(Boolean.valueOf(booleanArray2[0]));
                            }
                            booleanArray = AnonymousClass001.A0u(length2);
                            int i2 = 0;
                            do {
                                booleanArray.add(Boolean.valueOf(booleanArray2[i2]));
                                i2++;
                            } while (i2 < length2);
                            return booleanArray;
                        }
                        return C17700kr.A00;
                    }
                } else {
                    C24750yX.A0I(bundle, str);
                    if (!bundle.containsKey(str) || AbstractC33741cf.A01(str, bundle)) {
                        return null;
                    }
                    booleanArray = bundle.getBooleanArray(str);
                }
            }
        }
        AbstractC52910PvY.A00(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A02(String str) throws NumberFormatException {
        boolean z;
        int i;
        Object obj;
        if (this instanceof C51521Oug) {
            C24750yX.A0G(str, 0);
            if (str.equals(StrictModeDI.empty)) {
                return null;
            }
            return str;
        }
        if (this instanceof C51524Ouj) {
            throw AnonymousClass001.A0q("Arrays don't support default values.");
        }
        if (this instanceof C51523Oui) {
            throw AnonymousClass001.A0q("Parcelables don't support default values.");
        }
        if (this instanceof C51522Ouh) {
            throw AnonymousClass001.A0q("Arrays don't support default values.");
        }
        if (this instanceof C51525Ouk) {
            C51525Ouk c51525Ouk = (C51525Ouk) this;
            if (!(c51525Ouk instanceof C51514OuZ)) {
                throw AnonymousClass001.A0q("Serializables don't support default values.");
            }
            C24750yX.A0G(str, 0);
            Class cls = ((C51514OuZ) c51525Ouk).A00;
            Object[] enumConstants = cls.getEnumConstants();
            C24750yX.A0C(enumConstants);
            int length = enumConstants.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    obj = null;
                    break;
                }
                obj = enumConstants[i2];
                String strName = ((Enum) obj).name();
                if (strName != null && strName.equalsIgnoreCase(str)) {
                    break;
                }
                i2++;
            }
            Enum r1 = (Enum) obj;
            if (r1 != null) {
                return r1;
            }
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0y("Enum value ", str, " not found for type ", cls.getName(), '.'));
        }
        if (this instanceof C51520Ouf) {
            C24750yX.A0G(str, 0);
            i = C24750yX.A0W("0x", 1, str) ? Integer.parseInt(AbstractC93734aB.A18(str, 2), 16) : Integer.parseInt(str);
        } else {
            if (this instanceof C51519Oue) {
                C24750yX.A0G(str, 0);
                String strA05 = AbstractC44810L6p.A1a("L", str) ? C24750yX.A05(str, 0, str.length() - 1) : str;
                return Long.valueOf(C24750yX.A0W("0x", 1, str) ? Long.parseLong(AbstractC93734aB.A18(strA05, 2), 16) : Long.parseLong(strA05));
            }
            if (!(this instanceof C51518Oud)) {
                if (this instanceof C51517Ouc) {
                    C24750yX.A0G(str, 0);
                    return Float.valueOf(Float.parseFloat(str));
                }
                if (this instanceof C51516Oub) {
                    C24750yX.A0G(str, 0);
                    if (str.equals("true")) {
                        z = true;
                    } else {
                        if (!str.equals("false")) {
                            throw AnonymousClass001.A0L("A boolean NavType only accepts \"true\" or \"false\" values.");
                        }
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
                if (this instanceof C51508OuT) {
                    C24750yX.A0G(str, 0);
                    return C24750yX.A07(str);
                }
                if (this instanceof C51507OuS) {
                    C24750yX.A0G(str, 0);
                    return new String[]{str};
                }
                if (this instanceof C51506OuR) {
                    C24750yX.A0G(str, 0);
                    return C24750yX.A07(A0C.A02(str));
                }
                if (this instanceof C51505OuQ) {
                    C24750yX.A0G(str, 0);
                    return new long[]{AnonymousClass001.A07(A0C.A02(str))};
                }
                if (this instanceof C51504OuP) {
                    C24750yX.A0G(str, 0);
                    return C24750yX.A07(A09.A02(str));
                }
                if (this instanceof C51503OuO) {
                    C24750yX.A0G(str, 0);
                    return new int[]{AnonymousClass001.A01(A09.A02(str))};
                }
                if (this instanceof C51502OuN) {
                    C24750yX.A0G(str, 0);
                    return C24750yX.A07(A06.A02(str));
                }
                if (this instanceof C51501OuM) {
                    C24750yX.A0G(str, 0);
                    return new float[]{C18N.A00(A06.A02(str))};
                }
                if (this instanceof C51500OuL) {
                    C24750yX.A0G(str, 0);
                    return C24750yX.A07(A03.A02(str));
                }
                C24750yX.A0G(str, 0);
                return new boolean[]{AnonymousClass001.A1U(A03.A02(str))};
            }
            C24750yX.A0G(str, 0);
            if (C24750yX.A0W("0x", 1, str)) {
                i = Integer.parseInt(AbstractC93734aB.A18(str, 2), 16);
            }
        }
        return Integer.valueOf(i);
    }

    public String A03() {
        Class cls;
        if (this instanceof C51521Oug) {
            return "string";
        }
        if (this instanceof C51524Ouj) {
            cls = ((C51524Ouj) this).A00;
        } else if (this instanceof C51523Oui) {
            cls = ((C51523Oui) this).A00;
        } else if (this instanceof C51522Ouh) {
            cls = ((C51522Ouh) this).A00;
        } else {
            if (!(this instanceof C51525Ouk)) {
                return this instanceof C51520Ouf ? "reference" : this instanceof C51519Oue ? "long" : this instanceof C51518Oud ? "integer" : this instanceof C51517Ouc ? "float" : this instanceof C51516Oub ? "boolean" : this instanceof C51508OuT ? "List<String>" : this instanceof C51507OuS ? "string[]" : this instanceof C51506OuR ? "List<Long>" : this instanceof C51505OuQ ? "long[]" : this instanceof C51504OuP ? "List<Int>" : this instanceof C51503OuO ? "integer[]" : this instanceof C51502OuN ? "List<Float>" : this instanceof C51501OuM ? "float[]" : this instanceof C51500OuL ? "List<Boolean>" : "boolean[]";
            }
            C51525Ouk c51525Ouk = (C51525Ouk) this;
            cls = c51525Ouk instanceof C51514OuZ ? ((C51514OuZ) c51525Ouk).A00 : c51525Ouk.A00;
        }
        String name = cls.getName();
        C24750yX.A0C(name);
        return name;
    }

    public void A04(Bundle bundle, Object obj, String str) {
        if (this instanceof C51521Oug) {
            String str2 = (String) obj;
            C24750yX.A0I(bundle, str);
            if (str2 == null) {
                str2 = null;
            }
            bundle.putString(str, str2);
            return;
        }
        if (this instanceof C51525Ouk) {
            Serializable serializable = (Serializable) obj;
            AbstractC93764aE.A13(bundle, str, serializable);
            ((C51525Ouk) this).A00.cast(serializable);
            bundle.putSerializable(str, serializable);
            return;
        }
        if (this instanceof C51524Ouj) {
            Object obj2 = (Serializable[]) obj;
            C24750yX.A0I(bundle, str);
            ((C51524Ouj) this).A00.cast(obj2);
            bundle.putSerializable(str, (Serializable) obj2);
            return;
        }
        if (this instanceof C51523Oui) {
            C24750yX.A0I(bundle, str);
            ((C51523Oui) this).A00.cast(obj);
            if (obj == null || (obj instanceof Parcelable)) {
                bundle.putParcelable(str, (Parcelable) obj);
                return;
            } else {
                if (obj instanceof Serializable) {
                    bundle.putSerializable(str, (Serializable) obj);
                    return;
                }
                return;
            }
        }
        if (this instanceof C51522Ouh) {
            Parcelable[] parcelableArr = (Parcelable[]) obj;
            C24750yX.A0I(bundle, str);
            ((C51522Ouh) this).A00.cast(parcelableArr);
            bundle.putParcelableArray(str, parcelableArr);
            return;
        }
        if (this instanceof C51520Ouf) {
            int iA01 = AnonymousClass001.A01(obj);
            C24750yX.A0I(bundle, str);
            bundle.putInt(str, iA01);
            return;
        }
        if (this instanceof C51519Oue) {
            long jA07 = AnonymousClass001.A07(obj);
            C24750yX.A0I(bundle, str);
            bundle.putLong(str, jA07);
            return;
        }
        if (this instanceof C51518Oud) {
            int iA012 = AnonymousClass001.A01(obj);
            C24750yX.A0I(bundle, str);
            bundle.putInt(str, iA012);
            return;
        }
        if (this instanceof C51517Ouc) {
            float fA00 = C18N.A00(obj);
            C24750yX.A0I(bundle, str);
            bundle.putFloat(str, fA00);
            return;
        }
        if (this instanceof C51516Oub) {
            boolean zA1U = AnonymousClass001.A1U(obj);
            C24750yX.A0I(bundle, str);
            bundle.putBoolean(str, zA1U);
            return;
        }
        if (this instanceof C51508OuT) {
            List list = (List) obj;
            C18O.A1K(bundle, 0, str);
            if (list != null) {
                String[] strArrA1b = C18N.A1b(list, 0);
                C24750yX.A0G(strArrA1b, 2);
                bundle.putStringArray(str, strArrA1b);
                return;
            }
        } else if (this instanceof C51507OuS) {
            String[] strArr = (String[]) obj;
            C24750yX.A0I(bundle, str);
            if (strArr != null) {
                bundle.putStringArray(str, strArr);
                return;
            }
        } else if (this instanceof C51506OuR) {
            Collection collection = (Collection) obj;
            C24750yX.A0I(bundle, str);
            if (collection != null) {
                long[] jArrA19 = AbstractC12100Xa.A19(collection);
                C24750yX.A0G(jArrA19, 2);
                bundle.putLongArray(str, jArrA19);
                return;
            }
        } else if (this instanceof C51505OuQ) {
            long[] jArr = (long[]) obj;
            C24750yX.A0I(bundle, str);
            if (jArr != null) {
                bundle.putLongArray(str, jArr);
                return;
            }
        } else {
            if (this instanceof C51504OuP) {
                Collection collection2 = (Collection) obj;
                C24750yX.A0I(bundle, str);
                if (collection2 != null) {
                    int[] iArrA18 = AbstractC12100Xa.A18(collection2);
                    C24750yX.A0G(iArrA18, 2);
                    bundle.putIntArray(str, iArrA18);
                    return;
                }
                return;
            }
            if (this instanceof C51503OuO) {
                int[] iArr = (int[]) obj;
                C24750yX.A0I(bundle, str);
                if (iArr != null) {
                    bundle.putIntArray(str, iArr);
                    return;
                }
            } else if (this instanceof C51502OuN) {
                Collection collection3 = (Collection) obj;
                C24750yX.A0I(bundle, str);
                if (collection3 != null) {
                    float[] fArrA17 = AbstractC12100Xa.A17(collection3);
                    C24750yX.A0G(fArrA17, 2);
                    bundle.putFloatArray(str, fArrA17);
                    return;
                }
            } else if (this instanceof C51501OuM) {
                float[] fArr = (float[]) obj;
                C24750yX.A0I(bundle, str);
                if (fArr != null) {
                    bundle.putFloatArray(str, fArr);
                    return;
                }
            } else if (this instanceof C51500OuL) {
                Collection collection4 = (Collection) obj;
                C24750yX.A0I(bundle, str);
                if (collection4 != null) {
                    boolean[] zArrA1A = AbstractC12100Xa.A1A(collection4);
                    C24750yX.A0G(zArrA1A, 2);
                    bundle.putBooleanArray(str, zArrA1A);
                    return;
                }
            } else {
                boolean[] zArr = (boolean[]) obj;
                C24750yX.A0I(bundle, str);
                if (zArr != null) {
                    bundle.putBooleanArray(str, zArr);
                    return;
                }
            }
        }
        bundle.putString(str, null);
    }

    public String toString() {
        return A03();
    }
}
