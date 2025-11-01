package p000X;

/* renamed from: X.7Uu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC156347Uu {
    public static final EnumC110885Ia A00(String str) {
        EnumC110885Ia enumC110885IaValueOf = null;
        if (str == null) {
            return null;
        }
        try {
            enumC110885IaValueOf = EnumC110885Ia.valueOf(str);
            return enumC110885IaValueOf;
        } catch (IllegalArgumentException e) {
            AbstractC19000nL.A04("PushSource", "Failed to convert string to PushSource enum", e);
            return enumC110885IaValueOf;
        }
    }
}
