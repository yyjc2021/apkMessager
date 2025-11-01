package p000X;

/* renamed from: X.5oa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC121925oa {
    public static final EnumC77883jb A00(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.equalsIgnoreCase("NORMAL")) {
            return EnumC77883jb.A03;
        }
        if (str.equalsIgnoreCase("LARGE_BUTTON")) {
            return EnumC77883jb.A02;
        }
        return null;
    }
}
