package p000X;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import org.microg.safeparcel.SafeParcelable;

/* loaded from: classes9.dex */
public final class LB8 implements Parcelable.Creator {
    public final Class A00;

    public LB8(Class cls) {
        this.A00 = cls;
    }

    public static int A00(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (i >> 16) & 65535 : parcel.readInt();
    }

    public static Parcelable.Creator A01(Class cls) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = cls.getDeclaredField("CREATOR");
            declaredField.setAccessible(true);
            return (Parcelable.Creator) declaredField.get(null);
        } catch (IllegalAccessException unused) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("CREATOR in ");
            sbA0k.append(cls);
            throw AnonymousClass001.A0T(AnonymousClass001.A0e(" is not accessible", sbA0k));
        } catch (NoSuchFieldException unused2) {
            throw AnonymousClass001.A0T(AnonymousClass001.A0e(" is an Parcelable without CREATOR", AbstractC44811L6q.A0o(cls)));
        }
    }

    public static Parcelable.Creator A02(Field field) {
        Class<?> type = field.getType();
        if (!(type.isArray() && (type = type.getComponentType()) == null) && Parcelable.class.isAssignableFrom(type)) {
            return A01(type);
        }
        throw AnonymousClass001.A0T(AnonymousClass001.A0e(" is not an Parcelable", AbstractC44811L6q.A0o(type)));
    }

    public static void A03(Parcel parcel, int i, int i2) {
        int iA00 = A00(parcel, i);
        if (iA00 == i2) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AnonymousClass000.A00(98));
        sbA0k.append(i2);
        sbA0k.append(" got ");
        sbA0k.append(iA00);
        sbA0k.append(" (0x");
        sbA0k.append(Integer.toHexString(iA00));
        throw new OK9(AnonymousClass001.A0e(")", sbA0k));
    }

    /* JADX WARN: Removed duplicated region for block: B:306:0x0264 A[Catch: Exception -> 0x0319, Exception -> 0x0390, NoSuchMethodException -> 0x0398, TryCatch #3 {Exception -> 0x0319, blocks: (B:235:0x00bf, B:237:0x00ce, B:238:0x00d1, B:239:0x00d9, B:240:0x00dc, B:241:0x00e0, B:243:0x00ec, B:244:0x00ee, B:248:0x0111, B:247:0x0104, B:346:0x030a, B:347:0x0318, B:250:0x0120, B:254:0x0134, B:253:0x0128, B:255:0x0138, B:259:0x014c, B:258:0x0140, B:260:0x0150, B:264:0x0164, B:263:0x0158, B:265:0x0169, B:269:0x017d, B:268:0x0171, B:270:0x0182, B:274:0x0196, B:273:0x018a, B:275:0x019b, B:276:0x01ac, B:277:0x01be, B:279:0x01ca, B:280:0x01d3, B:281:0x01e0, B:282:0x01f2, B:286:0x0206, B:285:0x01fa, B:287:0x020b, B:291:0x0225, B:290:0x0217, B:292:0x022a, B:294:0x0230, B:296:0x0238, B:298:0x023e, B:300:0x0248, B:301:0x0250, B:302:0x0254, B:303:0x0259, B:305:0x025f, B:307:0x0268, B:309:0x026e, B:306:0x0264, B:311:0x0279, B:313:0x027f, B:315:0x0287, B:319:0x0293, B:321:0x0299, B:322:0x029d, B:328:0x02b7, B:327:0x02ab, B:325:0x02a4, B:317:0x028d, B:329:0x02bc, B:333:0x02d6, B:332:0x02c8, B:334:0x02db, B:336:0x02e1, B:338:0x02e7, B:339:0x02eb, B:345:0x0305, B:344:0x02f9, B:342:0x02f2), top: B:370:0x00bf, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:309:0x026e A[Catch: Exception -> 0x0319, Exception -> 0x0390, NoSuchMethodException -> 0x0398, TryCatch #3 {Exception -> 0x0319, blocks: (B:235:0x00bf, B:237:0x00ce, B:238:0x00d1, B:239:0x00d9, B:240:0x00dc, B:241:0x00e0, B:243:0x00ec, B:244:0x00ee, B:248:0x0111, B:247:0x0104, B:346:0x030a, B:347:0x0318, B:250:0x0120, B:254:0x0134, B:253:0x0128, B:255:0x0138, B:259:0x014c, B:258:0x0140, B:260:0x0150, B:264:0x0164, B:263:0x0158, B:265:0x0169, B:269:0x017d, B:268:0x0171, B:270:0x0182, B:274:0x0196, B:273:0x018a, B:275:0x019b, B:276:0x01ac, B:277:0x01be, B:279:0x01ca, B:280:0x01d3, B:281:0x01e0, B:282:0x01f2, B:286:0x0206, B:285:0x01fa, B:287:0x020b, B:291:0x0225, B:290:0x0217, B:292:0x022a, B:294:0x0230, B:296:0x0238, B:298:0x023e, B:300:0x0248, B:301:0x0250, B:302:0x0254, B:303:0x0259, B:305:0x025f, B:307:0x0268, B:309:0x026e, B:306:0x0264, B:311:0x0279, B:313:0x027f, B:315:0x0287, B:319:0x0293, B:321:0x0299, B:322:0x029d, B:328:0x02b7, B:327:0x02ab, B:325:0x02a4, B:317:0x028d, B:329:0x02bc, B:333:0x02d6, B:332:0x02c8, B:334:0x02db, B:336:0x02e1, B:338:0x02e7, B:339:0x02eb, B:345:0x0305, B:344:0x02f9, B:342:0x02f2), top: B:370:0x00bf, outer: #4 }] */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        HashMap hashMap;
        Parcelable[] parcelableArr;
        Bundle bundle;
        ClassLoader systemClassLoader;
        int iA00;
        int iDataPosition;
        ArrayList arrayList;
        Parcelable parcelable;
        String string;
        int[] iArrCreateIntArray;
        byte[] bArrCreateByteArray;
        String[] strArrCreateStringArray;
        ArrayList<String> arrayListCreateStringArrayList;
        IBinder strongBinder;
        IBinder strongBinder2;
        try {
            Constructor declaredConstructor = this.A00.getDeclaredConstructor(null);
            boolean zIsAccessible = declaredConstructor.isAccessible();
            declaredConstructor.setAccessible(true);
            SafeParcelable safeParcelable = (SafeParcelable) declaredConstructor.newInstance(null);
            if (safeParcelable == null) {
                throw new NullPointerException();
            }
            Class<?> superclass = safeParcelable.getClass();
            SparseArray sparseArrayA0f = AbstractC36435HSq.A0f();
            while (superclass != null) {
                for (Field field : superclass.getDeclaredFields()) {
                    if (field.isAnnotationPresent(SafeParcelable.Field.class)) {
                        SafeParcelable.Field field2 = (SafeParcelable.Field) field.getAnnotation(SafeParcelable.Field.class);
                        if (field2 == null) {
                            throw new IllegalStateException();
                        }
                        int iValue = field2.value();
                        if (sparseArrayA0f.get(iValue) != null) {
                            throw AnonymousClass001.A0T(String.format("Field number %d is used twice in %s for fields %s and %s", Integer.valueOf(iValue), superclass.getName(), field.getName(), ((Field) sparseArrayA0f.get(iValue)).getName()));
                        }
                        sparseArrayA0f.put(iValue, field);
                    }
                }
                superclass = superclass.getSuperclass();
            }
            int i = parcel.readInt();
            int iA002 = A00(parcel, i);
            int iDataPosition2 = parcel.dataPosition();
            if ((i & 65535) != 20293) {
                throw new OK9(AbstractC10760Rg.A0Z(C18M.A00(716), Integer.toHexString(i)));
            }
            int i2 = iA002 + iDataPosition2;
            if (i2 < iDataPosition2 || i2 > parcel.dataSize()) {
                throw new OK9(AbstractC10760Rg.A0C(iDataPosition2, i2, C18M.A00(847), " end="));
            }
            while (parcel.dataPosition() < i2) {
                int i3 = parcel.readInt();
                int i4 = i3 & 65535;
                Field field3 = (Field) sparseArrayA0f.get(i4);
                if (field3 == null) {
                    parcel.setDataPosition(parcel.dataPosition() + A00(parcel, i3));
                } else {
                    try {
                        boolean zIsAccessible2 = field3.isAccessible();
                        field3.setAccessible(true);
                        if (field3.isAnnotationPresent(SafeParcelable.Field.class)) {
                            field3.getAnnotation(SafeParcelable.Field.class);
                        }
                        switch (LB4.A00(field3).intValue()) {
                            case 0:
                                Parcelable.Creator creatorA02 = A02(field3);
                                int iA003 = A00(parcel, i3);
                                if (iA003 == 0) {
                                    parcelable = null;
                                } else {
                                    int iDataPosition3 = parcel.dataPosition();
                                    parcelable = (Parcelable) creatorA02.createFromParcel(parcel);
                                    parcel.setDataPosition(iDataPosition3 + iA003);
                                }
                                field3.set(safeParcelable, parcelable);
                                field3.setAccessible(zIsAccessible2);
                                break;
                            case 1:
                                int iA004 = A00(parcel, i3);
                                if (iA004 == 0) {
                                    strongBinder = null;
                                } else {
                                    int iDataPosition4 = parcel.dataPosition();
                                    strongBinder = parcel.readStrongBinder();
                                    parcel.setDataPosition(iDataPosition4 + iA004);
                                }
                                field3.set(safeParcelable, strongBinder);
                                field3.setAccessible(zIsAccessible2);
                                break;
                            case 2:
                                int iA005 = A00(parcel, i3);
                                if (iA005 == 0) {
                                    arrayListCreateStringArrayList = null;
                                } else {
                                    int iDataPosition5 = parcel.dataPosition();
                                    arrayListCreateStringArrayList = parcel.createStringArrayList();
                                    parcel.setDataPosition(iDataPosition5 + iA005);
                                }
                                field3.set(safeParcelable, arrayListCreateStringArrayList);
                                field3.setAccessible(zIsAccessible2);
                                break;
                            case 3:
                                Class clsA00 = LB9.A00(field3);
                                if (clsA00 == null) {
                                    systemClassLoader = ClassLoader.getSystemClassLoader();
                                    iA00 = A00(parcel, i3);
                                    if (iA00 != 0) {
                                        iDataPosition = parcel.dataPosition();
                                        arrayList = parcel.readArrayList(systemClassLoader);
                                        parcel.setDataPosition(iDataPosition + iA00);
                                        field3.set(safeParcelable, arrayList);
                                        field3.setAccessible(zIsAccessible2);
                                        break;
                                    }
                                    arrayList = null;
                                    field3.set(safeParcelable, arrayList);
                                    field3.setAccessible(zIsAccessible2);
                                } else if (!Parcelable.class.isAssignableFrom(clsA00) || LB9.A02(field3)) {
                                    if (clsA00.getClassLoader() != null) {
                                        systemClassLoader = clsA00.getClassLoader();
                                    }
                                    iA00 = A00(parcel, i3);
                                    if (iA00 != 0) {
                                    }
                                    arrayList = null;
                                    field3.set(safeParcelable, arrayList);
                                    field3.setAccessible(zIsAccessible2);
                                } else {
                                    Parcelable.Creator creatorA01 = A01(clsA00);
                                    iA00 = A00(parcel, i3);
                                    if (iA00 != 0) {
                                        iDataPosition = parcel.dataPosition();
                                        arrayList = parcel.createTypedArrayList(creatorA01);
                                        parcel.setDataPosition(iDataPosition + iA00);
                                        field3.set(safeParcelable, arrayList);
                                        field3.setAccessible(zIsAccessible2);
                                    }
                                    arrayList = null;
                                    field3.set(safeParcelable, arrayList);
                                    field3.setAccessible(zIsAccessible2);
                                }
                                break;
                            case 4:
                                Class<?> clsA01 = LB9.A01(field3);
                                ClassLoader systemClassLoader2 = (((clsA01 == null || !Parcelable.class.isAssignableFrom(clsA01) || LB9.A02(field3)) && (clsA01 = field3.getDeclaringClass()) == null) || clsA01.getClassLoader() == null) ? ClassLoader.getSystemClassLoader() : clsA01.getClassLoader();
                                int iA006 = A00(parcel, i3);
                                if (iA006 == 0) {
                                    bundle = null;
                                } else {
                                    int iDataPosition6 = parcel.dataPosition();
                                    bundle = parcel.readBundle(systemClassLoader2);
                                    parcel.setDataPosition(iDataPosition6 + iA006);
                                }
                                field3.set(safeParcelable, bundle);
                                field3.setAccessible(zIsAccessible2);
                                break;
                            case 5:
                                Parcelable.Creator creatorA022 = A02(field3);
                                int iA007 = A00(parcel, i3);
                                if (iA007 == 0) {
                                    parcelableArr = null;
                                } else {
                                    int iDataPosition7 = parcel.dataPosition();
                                    parcelableArr = (Parcelable[]) parcel.createTypedArray(creatorA022);
                                    parcel.setDataPosition(iDataPosition7 + iA007);
                                }
                                field3.set(safeParcelable, parcelableArr);
                                field3.setAccessible(zIsAccessible2);
                                break;
                            case 6:
                                int iA008 = A00(parcel, i3);
                                if (iA008 == 0) {
                                    strArrCreateStringArray = null;
                                } else {
                                    int iDataPosition8 = parcel.dataPosition();
                                    strArrCreateStringArray = parcel.createStringArray();
                                    parcel.setDataPosition(iDataPosition8 + iA008);
                                }
                                field3.set(safeParcelable, strArrCreateStringArray);
                                field3.setAccessible(zIsAccessible2);
                                break;
                            case 7:
                                int iA009 = A00(parcel, i3);
                                if (iA009 == 0) {
                                    bArrCreateByteArray = null;
                                } else {
                                    int iDataPosition9 = parcel.dataPosition();
                                    bArrCreateByteArray = parcel.createByteArray();
                                    parcel.setDataPosition(iDataPosition9 + iA009);
                                }
                                field3.set(safeParcelable, bArrCreateByteArray);
                                field3.setAccessible(zIsAccessible2);
                                break;
                            case 8:
                                for (Class<?> cls : field3.getType().getDeclaredClasses()) {
                                    try {
                                        Method declaredMethod = cls.getDeclaredMethod("asInterface", IBinder.class);
                                        int iA0010 = A00(parcel, i3);
                                        if (iA0010 == 0) {
                                            strongBinder2 = null;
                                        } else {
                                            int iDataPosition10 = parcel.dataPosition();
                                            strongBinder2 = parcel.readStrongBinder();
                                            parcel.setDataPosition(iDataPosition10 + iA0010);
                                        }
                                        field3.set(safeParcelable, declaredMethod.invoke(null, strongBinder2));
                                        field3.setAccessible(zIsAccessible2);
                                        break;
                                    } catch (Exception unused) {
                                    }
                                }
                                throw AnonymousClass001.A0T(AnonymousClass001.A0Z(field3, "Field has broken interface: ", AnonymousClass001.A0k()));
                                break;
                            case 9:
                                int iA0011 = A00(parcel, i3);
                                if (iA0011 == 0) {
                                    iArrCreateIntArray = null;
                                } else {
                                    int iDataPosition11 = parcel.dataPosition();
                                    iArrCreateIntArray = parcel.createIntArray();
                                    parcel.setDataPosition(iDataPosition11 + iA0011);
                                }
                                field3.set(safeParcelable, iArrCreateIntArray);
                                field3.setAccessible(zIsAccessible2);
                                break;
                            case 10:
                                A03(parcel, i3, 4);
                                field3.set(safeParcelable, Integer.valueOf(parcel.readInt()));
                                field3.setAccessible(zIsAccessible2);
                                break;
                            case 11:
                                A03(parcel, i3, 8);
                                field3.set(safeParcelable, Long.valueOf(parcel.readLong()));
                                field3.setAccessible(zIsAccessible2);
                                break;
                            case 12:
                                A03(parcel, i3, 4);
                                field3.set(safeParcelable, Boolean.valueOf(AnonymousClass001.A1N(parcel.readInt())));
                                field3.setAccessible(zIsAccessible2);
                                break;
                            case 13:
                                A03(parcel, i3, 4);
                                field3.set(safeParcelable, AbstractC44811L6q.A0R(parcel));
                                field3.setAccessible(zIsAccessible2);
                                break;
                            case 14:
                                A03(parcel, i3, 8);
                                field3.set(safeParcelable, Double.valueOf(parcel.readDouble()));
                                field3.setAccessible(zIsAccessible2);
                                break;
                            case 15:
                                int iA0012 = A00(parcel, i3);
                                if (iA0012 == 0) {
                                    string = null;
                                } else {
                                    int iDataPosition12 = parcel.dataPosition();
                                    string = parcel.readString();
                                    parcel.setDataPosition(iDataPosition12 + iA0012);
                                }
                                field3.set(safeParcelable, string);
                                field3.setAccessible(zIsAccessible2);
                                break;
                            case 16:
                                Class clsA012 = LB9.A01(field3);
                                ClassLoader systemClassLoader3 = (clsA012 == null || clsA012.getClassLoader() == null) ? ClassLoader.getSystemClassLoader() : clsA012.getClassLoader();
                                int iA0013 = A00(parcel, i3);
                                if (iA0013 == 0) {
                                    hashMap = null;
                                } else {
                                    int iDataPosition13 = parcel.dataPosition();
                                    hashMap = parcel.readHashMap(systemClassLoader3);
                                    parcel.setDataPosition(iDataPosition13 + iA0013);
                                }
                                field3.set(safeParcelable, hashMap);
                                field3.setAccessible(zIsAccessible2);
                                break;
                            default:
                                field3.setAccessible(zIsAccessible2);
                                break;
                        }
                    } catch (Exception e) {
                        Log.w("SafeParcel", String.format("Error reading field: %d in %s, skipping.", Integer.valueOf(i4), superclass.getName()), e);
                        parcel.setDataPosition(parcel.dataPosition() + A00(parcel, i3));
                    }
                }
            }
            if (parcel.dataPosition() > i2) {
                throw AnonymousClass001.A0T(AbstractC10760Rg.A0V(C18M.A00(817), i2));
            }
            declaredConstructor.setAccessible(zIsAccessible);
            synchronized (AnonymousClass085.A00) {
            }
            return safeParcelable;
        } catch (NoSuchMethodException unused2) {
            throw AnonymousClass001.A0T("createObject() requires a default constructor");
        } catch (Exception e2) {
            throw C18N.A0r("Can't construct object", e2);
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        return (Object[]) Array.newInstance((Class<?>) this.A00, i);
    }
}
