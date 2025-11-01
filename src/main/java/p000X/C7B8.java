package p000X;

/* renamed from: X.7B8, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7B8 {
    public static final EnumC132026Jf A00(String str) {
        if (str != null && str.length() != 0) {
            for (EnumC132026Jf enumC132026Jf : EnumC132026Jf.values()) {
                if (C24750yX.areEqual(enumC132026Jf.value, str)) {
                    return enumC132026Jf;
                }
            }
        }
        return null;
    }
}
