package p000X;

/* renamed from: X.0pl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC20400pl {
    public static boolean A00(char c) {
        return C0a6.A00(C0RG.A00) == c || C0a6.A00(C0RG.A0Y) == c || C0a6.A00(C0RG.A0C) == c || C0a6.A00(C0RG.A0N) == c || C0a6.A00(C0RG.A0j) == c || C0a6.A00(C0RG.A01) == c;
    }

    public static boolean A01(EnumC20410pm enumC20410pm, char c) {
        for (EnumC20420pn enumC20420pn : EnumC20420pn.values()) {
            if (enumC20420pn.mSymbol == c) {
                return enumC20420pn.mCrashType == enumC20410pm;
            }
        }
        return false;
    }
}
