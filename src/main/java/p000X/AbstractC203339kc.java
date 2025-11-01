package p000X;

/* renamed from: X.9kc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203339kc {
    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC22275Aiv A00(String str) {
        EnumC198509Zh enumC198509Zh;
        EnumC32538FOo[] enumC32538FOoArrValues = EnumC32538FOo.values();
        int length = enumC32538FOoArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                EnumC198509Zh[] enumC198509ZhArrValues = EnumC198509Zh.values();
                int length2 = enumC198509ZhArrValues.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    enumC198509Zh = enumC198509ZhArrValues[i2];
                    if (!C24750yX.areEqual(enumC198509Zh.name(), str)) {
                    }
                }
                return null;
            }
            enumC198509Zh = enumC32538FOoArrValues[i];
            if (C24750yX.areEqual(enumC198509Zh.name(), str)) {
                break;
            }
            i++;
        }
        return enumC198509Zh;
    }
}
