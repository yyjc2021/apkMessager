package p000X;

import android.util.SparseArray;

/* renamed from: X.2iB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57682iB {
    public Object A00;
    public final SparseArray A01 = new SparseArray(8);
    public final C1RS A02;

    public C57682iB(C1RS c1rs) {
        this.A02 = c1rs;
    }

    public static Object A00(C57682iB c57682iB, int i) {
        String str;
        int i2;
        Object obj = c57682iB.A00;
        if (obj == null) {
            throw AnonymousClass001.A0R("Attempting to use visitor without destination");
        }
        switch (i) {
            case 1:
                str = "string";
                i2 = 0;
                break;
            case 2:
            case 3:
                str = "int";
                i2 = 1;
                break;
            case 4:
                str = "string_array";
                i2 = 7;
                break;
            case 5:
            default:
                str = "int_array";
                i2 = 6;
                break;
            case 6:
                str = "double";
                i2 = 4;
                break;
            case 7:
                str = "double_array";
                i2 = 5;
                break;
            case 8:
                str = "bool";
                i2 = 2;
                break;
            case 9:
                str = "bool_array";
                i2 = 3;
                break;
        }
        SparseArray sparseArray = c57682iB.A01;
        Object obj2 = sparseArray.get(i2);
        if (obj2 != null) {
            return obj2;
        }
        C06T c06tA0D = ((C06T) obj).A0D(str);
        sparseArray.put(i2, c06tA0D);
        return c06tA0D;
    }
}
