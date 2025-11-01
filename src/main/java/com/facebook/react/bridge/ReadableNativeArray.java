package com.facebook.react.bridge;

import java.util.ArrayList;
import java.util.Arrays;
import p000X.AnonymousClass001;
import p000X.C10M;
import p000X.C18N;
import p000X.C24750yX;
import p000X.InterfaceC55702Rn3;
import p000X.QV9;

/* loaded from: classes10.dex */
public class ReadableNativeArray extends NativeArray implements InterfaceC55702Rn3 {
    public static int A02;
    public ReadableType[] A00;
    public Object[] A01;

    private final Object[] A00() {
        Object[] objArrImportArray;
        Object[] objArr = this.A01;
        if (objArr != null) {
            return objArr;
        }
        synchronized (this) {
            objArrImportArray = this.A01;
            if (objArrImportArray == null) {
                objArrImportArray = importArray();
                this.A01 = objArrImportArray;
                A02++;
            }
        }
        return objArrImportArray;
    }

    private final native Object[] importArray();

    private final native Object[] importTypeArray();

    private final native boolean nativeEquals(ReadableNativeArray readableNativeArray);

    @Override // p000X.InterfaceC55702Rn3
    public ArrayList DEz() {
        Object obj;
        String str;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int length = A00().length;
        for (int i = 0; i < length; i++) {
            ReadableType[] readableTypeArr = this.A00;
            if (readableTypeArr == null) {
                synchronized (this) {
                    Object objCopyOf = this.A00;
                    if (objCopyOf == null) {
                        Object[] objArrImportTypeArray = importTypeArray();
                        objCopyOf = Arrays.copyOf(objArrImportTypeArray, objArrImportTypeArray.length, ReadableType[].class);
                        this.A00 = (ReadableType[]) objCopyOf;
                        A02++;
                    }
                    C24750yX.A0E(objCopyOf);
                    readableTypeArr = (ReadableType[]) objCopyOf;
                }
            }
            switch (readableTypeArr[i].ordinal()) {
                case 0:
                    arrayListA0t.add(null);
                case 1:
                    obj = A00()[i];
                    str = "null cannot be cast to non-null type kotlin.Boolean";
                    C24750yX.A0K(obj, str);
                    arrayListA0t.add(obj);
                case 2:
                    obj = A00()[i];
                    str = "null cannot be cast to non-null type kotlin.Double";
                    C24750yX.A0K(obj, str);
                    arrayListA0t.add(obj);
                case 3:
                    obj = A00()[i];
                    arrayListA0t.add(obj);
                case 4:
                    ReadableNativeMap readableNativeMap = (ReadableNativeMap) A00()[i];
                    arrayListA0t.add(readableNativeMap != null ? readableNativeMap.toHashMap() : null);
                case 5:
                    ReadableNativeArray readableNativeArray = (ReadableNativeArray) A00()[i];
                    arrayListA0t.add(readableNativeArray != null ? readableNativeArray.DEz() : null);
                default:
                    throw C18N.A16();
            }
        }
        return arrayListA0t;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ReadableNativeArray) {
            return QV9.A00.useNativeEqualsInNativeReadableArrayAndroid() ? nativeEquals((ReadableNativeArray) obj) : C10M.A0M(A00(), ((ReadableNativeArray) obj).A00());
        }
        return false;
    }

    public int hashCode() {
        return A00().hashCode();
    }
}
