package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.391, reason: invalid class name */
/* loaded from: classes2.dex */
public final class AnonymousClass391 {
    public static final /* synthetic */ AnonymousClass391[] A00;
    public static final AnonymousClass391 A01;
    public final String callerName = "DeviceInfoPeriodicReporter";

    static {
        AnonymousClass391 anonymousClass391 = new AnonymousClass391();
        A01 = anonymousClass391;
        A00 = new AnonymousClass391[]{anonymousClass391};
    }

    public static AnonymousClass391 valueOf(String str) {
        return (AnonymousClass391) Enum.valueOf(AnonymousClass391.class, str);
    }

    public static AnonymousClass391[] values() {
        return (AnonymousClass391[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.callerName;
    }
}
