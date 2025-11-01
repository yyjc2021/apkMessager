package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.SUm, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56752SUm {
    public static final /* synthetic */ EnumC56752SUm[] A00;
    public static final EnumC56752SUm A01;

    static {
        EnumC56752SUm enumC56752SUm = new EnumC56752SUm();
        A01 = enumC56752SUm;
        A00 = new EnumC56752SUm[]{enumC56752SUm};
    }

    public static EnumC56752SUm valueOf(String str) {
        return (EnumC56752SUm) Enum.valueOf(EnumC56752SUm.class, str);
    }

    public static EnumC56752SUm[] values() {
        return (EnumC56752SUm[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }
}
