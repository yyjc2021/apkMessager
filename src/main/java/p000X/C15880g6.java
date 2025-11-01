package p000X;

import java.lang.reflect.Field;

/* renamed from: X.0g6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15880g6 extends AbstractC15860g4 {
    public static Class A01;
    public static boolean A02;
    public static boolean A03;
    public static Field[] A04;
    public static Field[] A05;
    public Object A00;

    public static Field[] A00(Class cls, Class cls2, String str, int i) throws SecurityException, ClassNotFoundException {
        Field[] fieldArr;
        Field[] fieldArr2 = new Field[i];
        int i2 = 0;
        while (i2 <= i) {
            int i3 = i2 + 1;
            String strA0V = AbstractC10760Rg.A0V(str, i3);
            try {
                fieldArr = null;
                Field fieldA07 = C17140ji.A07(null, cls, cls2, strA0V);
                if (fieldA07 != null) {
                    fieldA07.setAccessible(true);
                }
                fieldArr2[i2] = fieldA07;
            } catch (Exception e) {
                C09990Nr c09990Nr = AbstractC15890g7.A00;
                if (i3 <= 2) {
                    c09990Nr.A0D(e, "Could not find %s class needed field %s (%d of %d) on this platform", cls, strA0V, Integer.valueOf(i3), 2);
                    return fieldArr;
                }
                c09990Nr.A0A(e, "Could not find %s class field %s on this platform", cls, strA0V);
            }
            i2 = i3;
        }
        return fieldArr2;
    }

    @Override // p000X.AbstractC15860g4
    public Object A02() throws C17860lA {
        Field[] fieldArr = A05;
        AnonymousClass066.A00(fieldArr);
        Field field = fieldArr[0];
        if (field == null) {
            throw new C17860lA(String.format("Don't know how to access SomeArgs obj field for %s%d.", AnonymousClass001.A1a("arg", 1)));
        }
        try {
            return field.get(this.A00);
        } catch (Exception e) {
            String str = String.format("Cannot access SomeArgs obj field for %s%d.", AnonymousClass001.A1a("arg", 1));
            AbstractC15890g7.A00.A04(str, e);
            throw new C17860lA(str, e);
        }
    }

    @Override // p000X.AbstractC15860g4
    public int A01(int i) throws C17860lA {
        Field[] fieldArr = A04;
        AnonymousClass066.A00(fieldArr);
        Field field = fieldArr[i - 1];
        if (field == null) {
            throw new C17860lA(String.format("Don't know how to access SomeArgs int field for %s%d.", AnonymousClass001.A1a("argi", i)));
        }
        try {
            return field.getInt(this.A00);
        } catch (Exception e) {
            String str = String.format("Cannot access SomeArgs int field for %s%d.", AnonymousClass001.A1a("argi", i));
            AbstractC15890g7.A00.A04(str, e);
            throw new C17860lA(str, e);
        }
    }
}
